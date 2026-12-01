package com.arenadasbolinhas.jogo;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.DownloadManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.Settings;
import android.widget.Toast;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Atualização automática: ao abrir o jogo, olha a última versão publicada em
 * "Releases" no GitHub. Se o número for maior que o desta versão, pergunta se quer
 * atualizar, baixa o APK novo e abre o instalador do Android. O save continua,
 * porque a versão nova é assinada com a mesma chave.
 */
public class Updater {

    private static final String LATEST =
            "https://api.github.com/repos/Tiutei589/arena-das-bolinhas/releases/latest";
    private static final String APK_NAME = "ArenaDasBolinhas.apk";
    private static final long CHECK_EVERY_MS = 60 * 60 * 1000L;   // no máximo 1 vez por hora

    private final Activity act;
    private long lastCheck = 0;
    private boolean busy = false;
    private long downloadId = -1;
    private BroadcastReceiver receiver;

    public Updater(Activity act) {
        this.act = act;
    }

    /** chamado ao abrir e ao voltar para o jogo */
    public void check() {
        long now = System.currentTimeMillis();
        if (busy || now - lastCheck < CHECK_EVERY_MS) return;
        lastCheck = now;
        new Thread(this::fetch).start();
    }

    private void fetch() {
        try {
            HttpURLConnection c = (HttpURLConnection) new URL(LATEST).openConnection();
            c.setConnectTimeout(8000);
            c.setReadTimeout(8000);
            c.setRequestProperty("Accept", "application/vnd.github+json");
            if (c.getResponseCode() != 200) return;
            StringBuilder sb = new StringBuilder();
            try (BufferedReader r = new BufferedReader(new InputStreamReader(c.getInputStream(), "UTF-8"))) {
                String line;
                while ((line = r.readLine()) != null) sb.append(line);
            }
            JSONObject rel = new JSONObject(sb.toString());
            String tag = rel.optString("tag_name", "");          // ex.: v1.0.7
            int remote = buildOf(tag);
            if (remote <= BuildConfig.VERSION_CODE) return;
            String url = null;
            JSONArray assets = rel.optJSONArray("assets");
            for (int i = 0; assets != null && i < assets.length(); i++) {
                JSONObject a = assets.getJSONObject(i);
                if (a.optString("name").endsWith(".apk")) {
                    url = a.optString("browser_download_url");
                    break;
                }
            }
            if (url == null) return;
            final String apk = url;
            final String notes = rel.optString("body", "").trim();
            final String name = tag.startsWith("v") ? tag.substring(1) : tag;
            act.runOnUiThread(() -> ask(name, notes, apk));
        } catch (Exception ignored) {
            // sem internet ou GitHub fora do ar: tenta de novo na próxima vez
        }
    }

    /** "v1.0.12" → 12 */
    private static int buildOf(String tag) {
        try {
            return Integer.parseInt(tag.substring(tag.lastIndexOf('.') + 1).trim());
        } catch (Exception e) {
            return -1;
        }
    }

    private void ask(String name, String notes, String apk) {
        if (act.isFinishing()) return;
        String msg = "Tem uma versão nova do jogo: " + name + "\n(você está na " + BuildConfig.VERSION_NAME + ")";
        if (!notes.isEmpty()) msg += "\n\nNovidades:\n" + (notes.length() > 600 ? notes.substring(0, 600) + "…" : notes);
        msg += "\n\nSeu progresso continua salvo.";
        new AlertDialog.Builder(act)
                .setTitle("Atualização disponível!")
                .setMessage(msg)
                .setPositiveButton("ATUALIZAR", (d, w) -> download(apk))
                .setNegativeButton("DEPOIS", null)
                .show();
    }

    private void download(String url) {
        // Android 8+: o jogo precisa da permissão "instalar apps desconhecidos"
        if (Build.VERSION.SDK_INT >= 26 && !act.getPackageManager().canRequestPackageInstalls()) {
            Toast.makeText(act, "Permita instalar apps do Arena e toque em ATUALIZAR de novo", Toast.LENGTH_LONG).show();
            lastCheck = 0;   // pergunta de novo quando voltar para o jogo
            act.startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + act.getPackageName())));
            return;
        }
        busy = true;
        File old = new File(act.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS), APK_NAME);
        if (old.exists()) old.delete();
        DownloadManager dm = (DownloadManager) act.getSystemService(Context.DOWNLOAD_SERVICE);
        DownloadManager.Request req = new DownloadManager.Request(Uri.parse(url))
                .setTitle("Arena das Bolinhas")
                .setDescription("Baixando a versão nova…")
                .setMimeType("application/vnd.android.package-archive")
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE)
                .setDestinationInExternalFilesDir(act, Environment.DIRECTORY_DOWNLOADS, APK_NAME);
        downloadId = dm.enqueue(req);
        Toast.makeText(act, "Baixando a versão nova…", Toast.LENGTH_SHORT).show();

        receiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context ctx, Intent in) {
                long id = in.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -1);
                if (id != downloadId) return;
                unregister();
                busy = false;
                Uri file = dm.getUriForDownloadedFile(id);
                if (file == null) {
                    Toast.makeText(act, "Não deu para baixar. Tente de novo mais tarde.", Toast.LENGTH_LONG).show();
                    lastCheck = 0;
                    return;
                }
                Intent inst = new Intent(Intent.ACTION_VIEW)
                        .setDataAndType(file, "application/vnd.android.package-archive")
                        .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
                act.startActivity(inst);
            }
        };
        IntentFilter f = new IntentFilter(DownloadManager.ACTION_DOWNLOAD_COMPLETE);
        if (Build.VERSION.SDK_INT >= 33) act.registerReceiver(receiver, f, Context.RECEIVER_EXPORTED);
        else act.registerReceiver(receiver, f);
    }

    public void unregister() {
        if (receiver != null) {
            try { act.unregisterReceiver(receiver); } catch (Exception ignored) { }
            receiver = null;
        }
    }
}
