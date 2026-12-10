package com.arenadasbolinhas.jogo;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/**
 * Abre o jogo (assets/index.html) em tela cheia.
 * O save fica no localStorage do WebView, guardado no celular.
 */
public class MainActivity extends Activity {

    private WebView web;
    private Updater updater;
    private SaveFile saveFile;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        web = new WebView(this);
        web.setBackgroundColor(0xFF2A1206);
        web.setOverScrollMode(View.OVER_SCROLL_NEVER);
        setContentView(web);

        WebSettings s = web.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);          // localStorage = save do jogo
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setTextZoom(100);                    // fonte do celular grande não quebra a tela
        s.setUseWideViewPort(true);
        s.setLoadWithOverviewMode(true);

        web.setWebChromeClient(new WebChromeClient());
        web.setWebViewClient(new WebViewClient());
        // save em arquivo (sobrevive a desinstalar o app): o jogo chama window.ArenaNative
        saveFile = new SaveFile(this, web);
        web.addJavascriptInterface(saveFile, "ArenaNative");
        // modo deitado: o jogo pede para girar a tela só durante a partida
        web.addJavascriptInterface(new ScreenBridge(this), "ArenaScreen");

        // atualização dentro do jogo (precisa ser criado antes de carregar a página)
        updater = new Updater(this, web);
        if (state != null) web.restoreState(state);
        else web.loadUrl("file:///android_asset/index.html");
        hideBars();
        if (state == null && UpdateReceiver.ACTION_TAP.equals(getIntent().getAction())) updater.fromNotification();
    }

    /** esconde barra de status e de navegação (tela cheia de verdade) */
    @SuppressWarnings("deprecation")
    private void hideBars() {
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN);
    }

    @Override
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        if (hasFocus) hideBars();
    }

    // minimizar: o jogo pausa e salva sozinho (evento visibilitychange)
    @Override
    protected void onPause() {
        if (updater != null) updater.noteState();
        web.onPause();
        super.onPause();
    }

    // fechou ou minimizou pelo menu: se já baixou a versão nova, instala sozinho
    @Override
    protected void onStop() {
        super.onStop();
        UpdateStore.foreground = false;
        if (updater != null && saveFile != null && !saveFile.pickerOpen) updater.onLeave();
    }

    @Override
    protected void onResume() {
        super.onResume();
        web.onResume();
        hideBars();
        UpdateStore.foreground = true;
        updater.onBack();
        updater.check();          // versão nova no GitHub?
    }

    /** resposta do instalador quando a atualização é confirmada ou cancelada */
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent != null && Updater.ACTION_INSTALL.equals(intent.getAction()) && updater != null)
            updater.onInstallResult(intent);
        else if (intent != null && UpdateReceiver.ACTION_TAP.equals(intent.getAction()) && updater != null)
            updater.fromNotification();
    }

    @Override
    protected void onSaveInstanceState(Bundle out) {
        super.onSaveInstanceState(out);
        web.saveState(out);
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        if (saveFile == null || !saveFile.onResult(req, res, data)) super.onActivityResult(req, res, data);
    }

    /** botão voltar: na partida, pausa; fora dela, fecha o app */
    @Override
    @SuppressWarnings("deprecation")
    public void onBackPressed() {
        web.evaluateJavascript(
                "(function(){try{if(typeof state!=='undefined'&&state==='play'){pause();return 1}}catch(e){}return 0})()",
                v -> {
                    if (!"1".equals(v)) MainActivity.super.onBackPressed();
                });
    }

    @Override
    protected void onDestroy() {
        if (web != null) web.destroy();
        super.onDestroy();
    }

    /** o jogo (JavaScript) chama ArenaScreen.land(true/false) para deitar ou levantar a tela */
    public static class ScreenBridge {
        private final Activity act;

        ScreenBridge(Activity a) {
            act = a;
        }

        @JavascriptInterface
        public void land(final boolean on) {
            act.runOnUiThread(new Runnable() {
                @Override
                public void run() {
                    act.setRequestedOrientation(on
                            ? ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                            : ActivityInfo.SCREEN_ORIENTATION_PORTRAIT);
                }
            });
        }
    }
}
