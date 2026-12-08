package com.arenadasbolinhas.jogo;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;

/**
 * Atualização dentro do jogo: ao abrir, olha a última versão publicada em "Releases"
 * no GitHub. Se for mais nova, mostra um aviso NA TELA DO JOGO, baixa o APK com barra
 * de progresso (sem passar pelo gerenciador de downloads) e instala pelo PackageInstaller.
 * O Android ainda mostra a confirmação "Atualizar este app?" por cima do jogo; a partir
 * da 2ª atualização feita por aqui, no Android 12+, ele pode até atualizar sem perguntar.
 * O save continua, porque a versão nova é assinada com a mesma chave.
 */
public class Updater {

    public static final String ACTION_INSTALL = "com.arenadasbolinhas.jogo.INSTALL_RESULT";

    private static final String LATEST =
            "https://api.github.com/repos/Tiutei589/arena-das-bolinhas/releases/latest";
    private static final long CHECK_EVERY_MS = 60 * 60 * 1000L;   // no máximo 1 vez por hora

    private final Activity act;
    private final WebView web;
    private long lastCheck = 0;
    private boolean busy = false;
    private String pendingUrl = null;      // esperando a permissão de instalar
    private String offerUrl = null;        // versão oferecida na tela
    private File apkFile = null;           // já baixado (para "tentar de novo")

    public Updater(Activity act, WebView web) {
        this.act = act;
        this.web = web;
        web.addJavascriptInterface(this, "ArenaUpd");
        new File(act.getCacheDir(), "atualizacao.apk").delete();   // sobra de uma atualização já instalada
    }

    /** chamado ao abrir e ao voltar para o jogo */
    public void check() {
        if (busy) return;
        // voltou das configurações depois de permitir "instalar apps": continua sozinho
        if (pendingUrl != null && canInstall()) {
            String u = pendingUrl;
            pendingUrl = null;
            startDownload(u);
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastCheck < CHECK_EVERY_MS) return;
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
                while ((line = r.readLine()) != null) sb.append(line).append('\n');
            }
            JSONObject rel = new JSONObject(sb.toString());
            String tag = rel.optString("tag_name", "");          // ex.: v1.0.7
            if (buildOf(tag) <= BuildConfig.VERSION_CODE) return;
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
            String notes = rel.optString("body", "").trim();
            if (notes.length() > 600) notes = notes.substring(0, 600) + "…";
            String name = tag.startsWith("v") ? tag.substring(1) : tag;
            offerUrl = url;
            ui("ask", name, BuildConfig.VERSION_NAME, notes);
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

    // ---------- botões da tela de atualização (chamados pelo JavaScript) ----------

    @JavascriptInterface
    public void go() {
        act.runOnUiThread(() -> {
            if (apkFile != null && apkFile.exists()) { install(apkFile); return; }
            if (offerUrl != null) startDownload(offerUrl);
        });
    }

    @JavascriptInterface
    public void later() {
        act.runOnUiThread(() -> { busy = false; ui("hide"); });
    }

    // ---------- download com barra de progresso ----------

    private boolean canInstall() {
        return Build.VERSION.SDK_INT < 26 || act.getPackageManager().canRequestPackageInstalls();
    }

    private void startDownload(String url) {
        if (!canInstall()) {
            // Android 8+: o jogo precisa da permissão "instalar apps desconhecidos"
            pendingUrl = url;
            ui("perm");
            act.startActivity(new Intent(Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + act.getPackageName())));
            return;
        }
        busy = true;
        ui("prog", "0", "");
        new Thread(() -> {
            File out = new File(act.getCacheDir(), "atualizacao.apk");
            File tmp = new File(act.getCacheDir(), "atualizacao.part");
            try {
                HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
                c.setInstanceFollowRedirects(true);
                c.setConnectTimeout(15000);
                c.setReadTimeout(20000);
                int code = c.getResponseCode();
                // o GitHub manda para outro endereço (redirect); segue na mão se precisar
                for (int i = 0; i < 5 && (code == 301 || code == 302 || code == 303 || code == 307 || code == 308); i++) {
                    String loc = c.getHeaderField("Location");
                    c.disconnect();
                    c = (HttpURLConnection) new URL(new URL(c.getURL(), loc).toString()).openConnection();
                    c.setConnectTimeout(15000);
                    c.setReadTimeout(20000);
                    code = c.getResponseCode();
                }
                if (code != 200) throw new Exception("HTTP " + code);
                long total = c.getContentLengthLong();
                long done = 0, lastUi = 0;
                byte[] buf = new byte[64 * 1024];
                try (InputStream in = c.getInputStream(); OutputStream o = new FileOutputStream(tmp)) {
                    int n;
                    while ((n = in.read(buf)) > 0) {
                        o.write(buf, 0, n);
                        done += n;
                        long now = System.currentTimeMillis();
                        if (now - lastUi > 150) {
                            lastUi = now;
                            int pct = total > 0 ? (int) (done * 100 / total) : 0;
                            ui("prog", String.valueOf(pct), mb(done) + (total > 0 ? " / " + mb(total) : ""));
                        }
                    }
                }
                if (total > 0 && done < total) throw new Exception("incompleto");
                if (out.exists()) out.delete();
                if (!tmp.renameTo(out)) throw new Exception("arquivo");
                apkFile = out;
                act.runOnUiThread(() -> install(out));
            } catch (Exception e) {
                tmp.delete();
                busy = false;
                lastCheck = 0;
                ui("err", "Não deu para baixar. Confira a internet e tente de novo.");
            }
        }).start();
    }

    private static String mb(long b) {
        return String.format(Locale.forLanguageTag("pt-BR"), "%.1f MB", b / 1048576.0);
    }

    // ---------- instalação pelo PackageInstaller (sem abrir o gerenciador de arquivos) ----------

    private void install(File f) {
        busy = true;
        ui("inst");
        new Thread(() -> {
            try {
                PackageInstaller pi = act.getPackageManager().getPackageInstaller();
                PackageInstaller.SessionParams p =
                        new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
                p.setAppPackageName(act.getPackageName());
                if (Build.VERSION.SDK_INT >= 31)
                    p.setRequireUserAction(PackageInstaller.SessionParams.USER_ACTION_NOT_REQUIRED);
                int id = pi.createSession(p);
                try (PackageInstaller.Session s = pi.openSession(id)) {
                    try (InputStream in = new FileInputStream(f);
                         OutputStream o = s.openWrite("arena.apk", 0, f.length())) {
                        byte[] buf = new byte[64 * 1024];
                        int n;
                        while ((n = in.read(buf)) > 0) o.write(buf, 0, n);
                        s.fsync(o);
                    }
                    Intent cb = new Intent(act, MainActivity.class).setAction(ACTION_INSTALL);
                    int fl = PendingIntent.FLAG_UPDATE_CURRENT;
                    if (Build.VERSION.SDK_INT >= 31) fl |= PendingIntent.FLAG_MUTABLE;
                    PendingIntent done = PendingIntent.getActivity(act, 7, cb, fl);
                    s.commit(done.getIntentSender());
                }
            } catch (Exception e) {
                busy = false;
                ui("err", "Não deu para instalar. Toque em TENTAR DE NOVO.");
            }
        }).start();
    }

    /** resposta do instalador do Android (chega pelo onNewIntent da MainActivity) */
    @SuppressWarnings("deprecation")
    public void onInstallResult(Intent i) {
        int st = i.getIntExtra(PackageInstaller.EXTRA_STATUS, PackageInstaller.STATUS_FAILURE);
        if (st == PackageInstaller.STATUS_PENDING_USER_ACTION) {
            Intent confirm = (Intent) i.getParcelableExtra(Intent.EXTRA_INTENT);
            if (confirm != null) {
                confirm.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                try { act.startActivity(confirm); return; } catch (Exception ignored) { }
            }
            busy = false;
            ui("err", "Não deu para abrir o instalador. Toque em TENTAR DE NOVO.");
        } else if (st == PackageInstaller.STATUS_SUCCESS) {
            busy = false;
            ui("hide");
        } else if (st == PackageInstaller.STATUS_FAILURE_ABORTED) {
            busy = false;
            ui("err", "Instalação cancelada. A versão nova já está baixada.");
        } else {
            busy = false;
            if (apkFile != null) apkFile.delete();
            apkFile = null;
            String m = i.getStringExtra(PackageInstaller.EXTRA_STATUS_MESSAGE);
            ui("err", "O Android não aceitou a atualização" + (m != null ? " (" + m + ")" : "") + ".");
        }
    }

    // ---------- tela de atualização desenhada dentro do jogo ----------

    private void ui(String mode, String... a) {
        StringBuilder js = new StringBuilder(UI_JS).append("window.__arenaUpd(").append(JSONObject.quote(mode));
        for (String s : a) js.append(',').append(JSONObject.quote(s == null ? "" : s));
        js.append(");");
        final String code = js.toString();
        act.runOnUiThread(() -> { try { web.evaluateJavascript(code, null); } catch (Exception ignored) { } });
    }

    private static final String UI_JS = """
        if(!window.__arenaUpd){(function(){
          var css=document.createElement('style');
          css.textContent=
           '#arUpd{position:fixed;inset:0;z-index:2147483000;display:flex;align-items:center;justify-content:center;background:rgba(20,8,2,.78);font-family:"Baloo 2",system-ui,sans-serif;color:#fff3d9;-webkit-user-select:none;user-select:none}'+
           '#arUpd .bx{width:min(86vw,360px);background:linear-gradient(#7a3a16,#5a2a10);border:4px solid #3a1608;border-radius:20px;padding:18px 16px 16px;box-shadow:0 8px 0 #2a1206,0 14px 30px rgba(0,0,0,.6);text-align:center}'+
           '#arUpd h2{margin:0 0 4px;font-size:22px;font-weight:800;color:#ffd24a;text-shadow:0 2px 0 #3a1608;letter-spacing:.5px}'+
           '#arUpd .sub{font-size:13px;opacity:.85;margin-bottom:8px}'+
           '#arUpd .nt{max-height:32vh;overflow:auto;text-align:left;white-space:pre-wrap;font-size:13px;background:rgba(0,0,0,.25);border-radius:12px;padding:8px 10px;margin:8px 0 12px}'+
           '#arUpd .tr{height:22px;background:#2a1206;border:3px solid #3a1608;border-radius:12px;overflow:hidden;margin:12px 0 6px}'+
           '#arUpd .fl{height:100%;width:0;background:linear-gradient(#ffd24a,#ff8a1f);border-radius:8px;transition:width .15s}'+
           '#arUpd .row{display:flex;gap:10px;margin-top:10px}'+
           '#arUpd button{flex:1;font:800 16px "Baloo 2",system-ui,sans-serif;color:#fff;border:3px solid #3a1608;border-radius:14px;padding:9px 6px;background:#5cc84a;box-shadow:0 4px 0 #2e7a22;text-shadow:0 2px 0 rgba(0,0,0,.35)}'+
           '#arUpd button.n{background:#a0643a;box-shadow:0 4px 0 #5a2a10}'+
           '#arUpd button:active{transform:translateY(3px);box-shadow:0 1px 0 #2e7a22}';
          document.head.appendChild(css);
          function box(){var o=document.getElementById('arUpd');if(!o){o=document.createElement('div');o.id='arUpd';document.body.appendChild(o)}return o}
          function esc(s){return String(s).replace(/[&<>]/g,function(c){return{'&':'&amp;','<':'&lt;','>':'&gt;'}[c]})}
          function btns(a,b){return '<div class="row">'+(b?'<button class="n" onclick="ArenaUpd.later()">'+b+'</button>':'')+'<button onclick="ArenaUpd.go()">'+a+'</button></div>'}
          window.__arenaUpd=function(m,a,b,c){
            if(m==='hide'){var o=document.getElementById('arUpd');if(o)o.remove();return}
            try{if(typeof state!=='undefined'&&state==='play'&&typeof pause==='function')pause()}catch(e){}
            var o=box();
            if(m==='ask'){o.innerHTML='<div class="bx"><h2>VERSÃO NOVA!</h2><div class="sub">'+esc(a)+' · você está na '+esc(b)+'</div>'+(c?'<div class="nt">'+esc(c)+'</div>':'')+'<div class="sub">Seu progresso continua salvo.</div>'+btns('ATUALIZAR','DEPOIS')+'</div>'}
            else if(m==='prog'){var f=o.querySelector('.fl');if(!f){o.innerHTML='<div class="bx"><h2>BAIXANDO…</h2><div class="tr"><div class="fl"></div></div><div class="sub pc"></div></div>';f=o.querySelector('.fl')}f.style.width=(+a||0)+'%';o.querySelector('.pc').textContent=(+a||0)+'%'+(b?' · '+b:'')}
            else if(m==='inst'){o.innerHTML='<div class="bx"><h2>INSTALANDO…</h2><div class="tr"><div class="fl" style="width:100%"></div></div><div class="sub">Confirme “Atualizar” na janela do Android.</div></div>'}
            else if(m==='perm'){o.innerHTML='<div class="bx"><h2>FALTA UMA PERMISSÃO</h2><div class="sub">Ative “Permitir desta fonte” e volte para o jogo. O download começa sozinho.</div>'+btns('OK')+'</div>';o.querySelector('button').setAttribute('onclick','window.__arenaUpd("hide")')}
            else if(m==='err'){o.innerHTML='<div class="bx"><h2>OPA!</h2><div class="sub">'+esc(a)+'</div>'+btns('TENTAR DE NOVO','FECHAR')+'</div>'}
          };
        })()}
        """;
}
