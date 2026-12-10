package com.arenadasbolinhas.jogo;

import android.app.DownloadManager;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageInstaller;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/** O que a atualização precisa lembrar mesmo com o jogo fechado. */
final class UpdateStore {

    static final int NOTE_ID = 7300;
    static volatile boolean foreground = false;

    private UpdateStore() { }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("update", Context.MODE_PRIVATE);
    }

    private static File file(Context c, int build) {
        return new File(c.getExternalFilesDir(null), "arena-" + build + ".apk");
    }

    private static DownloadManager manager(Context c) {
        return (DownloadManager) c.getSystemService(Context.DOWNLOAD_SERVICE);
    }

    static long downloadId(Context c) {
        return prefs(c).getLong("id", -1);
    }

    static void setSafe(Context c, boolean safe) {
        prefs(c).edit().putBoolean("safe", safe).apply();
    }

    /** começa o download, a não ser que essa versão já esteja baixando ou baixada */
    static synchronized void download(Context c, String url, int build) {
        if (prefs(c).getInt("build", 0) == build && (ready(c) != null || progress(c) != null)) return;
        forget(c);
        DownloadManager.Request r = new DownloadManager.Request(Uri.parse(url))
                .setTitle("Arena das Bolinhas 1.0." + build)
                .setDescription("Baixando atualização")
                .setMimeType("application/vnd.android.package-archive")
                .setNotificationVisibility(DownloadManager.Request.VISIBILITY_VISIBLE)
                .setDestinationInExternalFilesDir(c, null, file(c, build).getName());
        long id = manager(c).enqueue(r);
        prefs(c).edit().putLong("id", id).putInt("build", build).apply();
    }

    /** {status, baixado, total} ou null se o download não existe */
    private static long[] query(Context c) {
        long id = downloadId(c);
        if (id < 0) return null;
        try (Cursor q = manager(c).query(new DownloadManager.Query().setFilterById(id))) {
            if (q == null || !q.moveToFirst()) return null;
            return new long[]{
                    q.getInt(q.getColumnIndexOrThrow(DownloadManager.COLUMN_STATUS)),
                    q.getLong(q.getColumnIndexOrThrow(DownloadManager.COLUMN_BYTES_DOWNLOADED_SO_FAR)),
                    q.getLong(q.getColumnIndexOrThrow(DownloadManager.COLUMN_TOTAL_SIZE_BYTES))};
        } catch (Exception e) {
            return null;
        }
    }

    /** {baixado, total}, ou null se falhou */
    static long[] progress(Context c) {
        long[] q = query(c);
        if (q == null || q[0] == DownloadManager.STATUS_FAILED) return null;
        return new long[]{Math.max(0, q[1]), q[2]};
    }

    /** o APK já baixado e mais novo que o instalado, ou null */
    static File ready(Context c) {
        int build = prefs(c).getInt("build", 0);
        if (build <= BuildConfig.VERSION_CODE) return null;
        long[] q = query(c);
        if (q == null || q[0] != DownloadManager.STATUS_SUCCESSFUL) return null;
        File f = file(c, build);
        return f.exists() ? f : null;
    }

    static void forget(Context c) {
        long id = downloadId(c);
        if (id >= 0) {
            try { manager(c).remove(id); } catch (Exception ignored) { }
        }
        prefs(c).edit().remove("id").remove("build").apply();
        ((NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE)).cancel(NOTE_ID);
    }

    static void cleanIfInstalled(Context c) {
        int build = prefs(c).getInt("build", 0);
        if (build > 0 && build <= BuildConfig.VERSION_CODE) forget(c);
    }

    static void commit(Context c, File f, PendingIntent done) throws Exception {
        PackageInstaller pi = c.getPackageManager().getPackageInstaller();
        for (PackageInstaller.SessionInfo old : pi.getMySessions()) {
            try { pi.abandonSession(old.getSessionId()); } catch (Exception ignored) { }
        }
        PackageInstaller.SessionParams p =
                new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);
        p.setAppPackageName(c.getPackageName());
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
            s.commit(done.getIntentSender());
        }
    }

    /**
     * Android 12+: instala sem perguntar, só com o jogo fora da tela e sem partida em andamento.
     * Se o Android quiser confirmação, nada aparece e a notificação continua lá.
     */
    static void installSilently(Context c) {
        if (Build.VERSION.SDK_INT < 31 || foreground || !prefs(c).getBoolean("safe", false)) return;
        if (!c.getPackageManager().canRequestPackageInstalls()) return;
        final File f = ready(c);
        if (f == null) return;
        new Thread(() -> {
            try {
                Intent cb = new Intent(c.getPackageName() + ".INSTALL_SILENT").setPackage(c.getPackageName());
                commit(c, f, PendingIntent.getBroadcast(c, 8, cb,
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_MUTABLE));
            } catch (Exception ignored) {
                // fica para a próxima vez
            }
        }).start();
    }
}
