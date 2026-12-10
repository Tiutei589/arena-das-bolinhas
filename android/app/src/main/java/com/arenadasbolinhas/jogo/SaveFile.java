package com.arenadasbolinhas.jogo;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.Toast;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/**
 * Save em arquivo, fora dos dados do app (que o Android apaga ao desinstalar):
 * - backup(): cópia automática em Download/ArenaDasBolinhas/arena_save.json
 * - exportSave(): o jogador escolhe onde salvar uma cópia
 * - importSave(): o jogador escolhe um arquivo de save para carregar
 * O jogo chama isso pelo objeto JavaScript "ArenaNative".
 */
public class SaveFile {

    static final int REQ_EXPORT = 7101;
    static final int REQ_IMPORT = 7102;
    private static final String NAME = "arena_save.json";
    private static final String DIR = "ArenaDasBolinhas";

    private final Activity act;
    private final WebView web;
    private final SharedPreferences prefs;
    private String pendingExport;
    boolean pickerOpen = false;   // escolhendo arquivo: não é "sair do jogo"

    SaveFile(Activity act, WebView web) {
        this.act = act;
        this.web = web;
        this.prefs = act.getSharedPreferences("savefile", Activity.MODE_PRIVATE);
    }

    /** cópia automática (o jogo chama no máximo a cada 30 s e ao minimizar) */
    @JavascriptInterface
    public void backup(final String json) {
        if (json == null || json.length() < 10) return;
        new Thread(() -> {
            synchronized (SaveFile.this) {
                try {
                    writeBackup(json.getBytes(StandardCharsets.UTF_8));
                } catch (Exception ignored) {
                }
            }
        }).start();
    }

    private void writeBackup(byte[] data) throws Exception {
        ContentResolver cr = act.getContentResolver();
        // 1) arquivo que já usamos antes (criado por esta instalação ou escolhido ao importar)
        String saved = prefs.getString("uri", null);
        if (saved != null) {
            try (OutputStream o = cr.openOutputStream(Uri.parse(saved), "wt")) {
                if (o != null) {
                    o.write(data);
                    return;
                }
            } catch (Exception e) {
                prefs.edit().remove("uri").apply();   // apagado ou sem permissão: cria outro
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            // 2) Android 10+: cria na pasta Download/ArenaDasBolinhas (não precisa de permissão)
            ContentValues v = new ContentValues();
            v.put(MediaStore.MediaColumns.DISPLAY_NAME, NAME);
            v.put(MediaStore.MediaColumns.MIME_TYPE, "application/json");
            v.put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOWNLOADS + "/" + DIR);
            Uri u = cr.insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, v);
            if (u == null) return;
            try (OutputStream o = cr.openOutputStream(u, "wt")) {
                if (o != null) o.write(data);
            }
            prefs.edit().putString("uri", u.toString()).apply();
        } else {
            // Android 7–9: pasta do app no armazenamento (Android/data/...); use EXPORTAR para guardar fora
            File d = act.getExternalFilesDir(DIR);
            if (d == null) return;
            try (FileOutputStream o = new FileOutputStream(new File(d, NAME))) {
                o.write(data);
            }
        }
    }

    /** o jogador escolhe onde salvar uma cópia do save */
    @JavascriptInterface
    public void exportSave(final String json) {
        act.runOnUiThread(() -> {
            pendingExport = json;
            String day = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(new Date());
            Intent i = new Intent(Intent.ACTION_CREATE_DOCUMENT)
                    .addCategory(Intent.CATEGORY_OPENABLE)
                    .setType("application/json")
                    .putExtra(Intent.EXTRA_TITLE, "arena_save_" + day + ".json");
            try {
                pickerOpen = true;
                act.startActivityForResult(i, REQ_EXPORT);
            } catch (Exception e) {
                Toast.makeText(act, "Não deu para abrir os arquivos do celular", Toast.LENGTH_LONG).show();
            }
        });
    }

    /** o jogador escolhe um arquivo de save para carregar */
    @JavascriptInterface
    public void importSave() {
        act.runOnUiThread(() -> {
            Intent i = new Intent(Intent.ACTION_OPEN_DOCUMENT)
                    .addCategory(Intent.CATEGORY_OPENABLE)
                    .setType("*/*")
                    .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION
                            | Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
                    .putExtra(Intent.EXTRA_MIME_TYPES, new String[]{"application/json", "text/plain", "application/octet-stream"});
            try {
                pickerOpen = true;
                act.startActivityForResult(i, REQ_IMPORT);
            } catch (Exception e) {
                Toast.makeText(act, "Não deu para abrir os arquivos do celular", Toast.LENGTH_LONG).show();
            }
        });
    }

    /** resposta do seletor de arquivos (chamado pela MainActivity) */
    boolean onResult(int req, int res, Intent data) {
        if (req != REQ_EXPORT && req != REQ_IMPORT) return false;
        pickerOpen = false;
        if (res != Activity.RESULT_OK || data == null || data.getData() == null) return true;
        Uri u = data.getData();
        ContentResolver cr = act.getContentResolver();
        if (req == REQ_EXPORT) {
            try (OutputStream o = cr.openOutputStream(u, "wt")) {
                if (o != null && pendingExport != null) o.write(pendingExport.getBytes(StandardCharsets.UTF_8));
                Toast.makeText(act, "Progresso salvo no arquivo!", Toast.LENGTH_LONG).show();
            } catch (Exception e) {
                Toast.makeText(act, "Não deu para salvar o arquivo", Toast.LENGTH_LONG).show();
            }
            pendingExport = null;
            return true;
        }
        try (InputStream in = cr.openInputStream(u)) {
            if (in == null) return true;
            ByteArrayOutputStream b = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0 && b.size() < 8_000_000) b.write(buf, 0, n);
            String text = new String(b.toByteArray(), StandardCharsets.UTF_8);
            // continua gravando a cópia automática nesse mesmo arquivo, se o Android deixar
            try {
                int fl = data.getFlags() & (Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_GRANT_WRITE_URI_PERMISSION);
                cr.takePersistableUriPermission(u, fl);
                if ((fl & Intent.FLAG_GRANT_WRITE_URI_PERMISSION) != 0)
                    prefs.edit().putString("uri", u.toString()).apply();
            } catch (Exception ignored) {
            }
            web.evaluateJavascript("window.saveImported&&window.saveImported(" + JSONObject.quote(text) + ")", null);
        } catch (Exception e) {
            Toast.makeText(act, "Não deu para ler o arquivo", Toast.LENGTH_LONG).show();
        }
        return true;
    }
}
