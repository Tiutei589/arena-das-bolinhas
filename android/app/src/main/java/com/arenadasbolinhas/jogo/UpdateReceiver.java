package com.arenadasbolinhas.jogo;

import android.app.DownloadManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/** Avisa na barra de status quando o download da versão nova termina, mesmo com o jogo fechado. */
public class UpdateReceiver extends BroadcastReceiver {

    static final String ACTION_TAP = "com.arenadasbolinhas.jogo.UPDATE_TAP";
    private static final String CHANNEL = "atualizacao";

    @Override
    public void onReceive(Context c, Intent i) {
        if (Intent.ACTION_MY_PACKAGE_REPLACED.equals(i.getAction())) {
            UpdateStore.forget(c);
            return;
        }
        if (!DownloadManager.ACTION_DOWNLOAD_COMPLETE.equals(i.getAction())) return;
        long id = i.getLongExtra(DownloadManager.EXTRA_DOWNLOAD_ID, -2);
        if (id != UpdateStore.downloadId(c) || UpdateStore.ready(c) == null) return;
        notifyReady(c);
        UpdateStore.installSilently(c);
    }

    @SuppressWarnings("deprecation")
    private void notifyReady(Context c) {
        NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        Notification.Builder b;
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel(CHANNEL, "Atualizações do jogo",
                    NotificationManager.IMPORTANCE_HIGH));
            b = new Notification.Builder(c, CHANNEL);
        } else {
            b = new Notification.Builder(c);
        }
        Intent open = new Intent(c, MainActivity.class).setAction(ACTION_TAP)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_SINGLE_TOP);
        int fl = PendingIntent.FLAG_UPDATE_CURRENT;
        if (Build.VERSION.SDK_INT >= 23) fl |= PendingIntent.FLAG_IMMUTABLE;
        b.setSmallIcon(android.R.drawable.stat_sys_download_done)
                .setContentTitle("Atualização pronta!")
                .setContentText("Toque para instalar a versão nova do Arena das Bolinhas.")
                .setContentIntent(PendingIntent.getActivity(c, 9, open, fl))
                .setAutoCancel(true);
        try { nm.notify(UpdateStore.NOTE_ID, b.build()); } catch (SecurityException ignored) { }
    }
}
