package com.musthafa.prayertime;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Downloads the new app file from GitHub, checks that it really is this app and really is newer,
 * and only then hands it over to be installed.
 *
 * Nothing half-downloaded is ever left behind: the bytes go to a .part file and only become the
 * update when the whole file has arrived and passed the check.
 */
public class UpdateDownload {

    private static final String TAG = "AzanUpdate";
    private static final String PART = "update.part";
    private static final String READY = "AccessibleAzanTime-update.apk";

    public interface Listener {
        /** Called on a background thread: the percent done, and the bytes so far. */
        void onProgress(int percent, long done, long total);

        /** Called on a background thread when the file is whole and is a newer build of this app. */
        void onReady(File apk, int versionCode);

        /** Called on a background thread when it did not work; the message is for him to hear. */
        void onFailed(String message);
    }

    /** Set when he presses Cancel, so the download stops and cleans up after itself. */
    public static volatile boolean cancelRequested = false;

    public static File folder(Context c) {
        File dir = new File(c.getFilesDir(), "updates");
        if (!dir.exists()) dir.mkdirs();
        return dir;
    }

    /** The downloaded app file, when one is waiting to be installed. */
    public static File ready(Context c) {
        File f = new File(folder(c), READY);
        return f.exists() ? f : null;
    }

    public static void clear(Context c) {
        File[] files = folder(c).listFiles();
        if (files == null) return;
        for (File f : files) {
            try {
                f.delete();
            } catch (Exception e) {
            }
        }
    }

    /** True when that file on disk is this app and a newer build than the one installed. */
    public static boolean isNewer(Context c, File apk) {
        if (apk == null || !apk.exists()) return false;
        try {
            PackageInfo info = c.getPackageManager().getPackageArchiveInfo(apk.getAbsolutePath(), 0);
            return info != null && c.getPackageName().equals(info.packageName)
                    && info.versionCode > installedVersionCode(c);
        } catch (Throwable t) {
            return false;
        }
    }

    public static int installedVersionCode(Context c) {
        try {
            return c.getPackageManager().getPackageInfo(c.getPackageName(), 0).versionCode;
        } catch (Throwable t) {
            return 0;
        }
    }

    /** Starts the download on its own thread and reports back through the listener. */
    public static void start(final Context context, final String url, final Listener listener) {
        cancelRequested = false;
        final Context c = context.getApplicationContext();
        new Thread(new Runnable() {
            public void run() {
                fetch(c, url, listener);
            }
        }, "update-download").start();
    }

    private static void fetch(Context c, String url, Listener listener) {
        File part = new File(folder(c), PART);
        File ready = new File(folder(c), READY);
        HttpURLConnection conn = null;
        InputStream in = null;
        FileOutputStream out = null;
        long done = 0;
        long total = -1;
        try {
            if (part.exists()) part.delete();
            URL u = new URL(url);
            conn = (HttpURLConnection) u.openConnection();
            conn.setConnectTimeout(15000);
            conn.setReadTimeout(30000);
            conn.setRequestMethod("GET");
            conn.setInstanceFollowRedirects(true);
            conn.setRequestProperty("User-Agent", "AccessibleAzanTime");
            conn.setRequestProperty("Accept", "application/octet-stream");
            int status = conn.getResponseCode();
            Log.d(TAG, "download: http " + status + " url=" + url);
            if (status != 200) {
                fail(part, listener, status == 404
                        ? "The download address was not found. Please try again later."
                        : "The download did not start. GitHub answered with " + status + ".");
                return;
            }
            total = conn.getContentLength();
            if (total <= 0) {
                fail(part, listener, "The download did not say how big the file is. Please try again later.");
                return;
            }
            in = conn.getInputStream();
            out = new FileOutputStream(part);
            byte[] buf = new byte[65536];
            int read;
            int lastPercent = -1;
            while ((read = in.read(buf)) > 0) {
                if (cancelRequested) {
                    fail(part, listener, "The download was stopped.");
                    return;
                }
                out.write(buf, 0, read);
                done += read;
                int percent = (int) (done * 100L / total);
                if (percent != lastPercent) {
                    lastPercent = percent;
                    listener.onProgress(percent, done, total);
                }
            }
            out.getFD().sync();
            out.close();
            out = null;
            in.close();
            in = null;
            conn.disconnect();
            conn = null;
        } catch (Throwable t) {
            Log.d(TAG, "download failed: " + t.getClass().getName() + ": " + t.getMessage());
            fail(part, listener, "The download did not finish: " + t.getClass().getSimpleName() + ".");
            return;
        } finally {
            try {
                if (out != null) out.close();
            } catch (Exception e) {
            }
            try {
                if (in != null) in.close();
            } catch (Exception e) {
            }
            if (conn != null) conn.disconnect();
        }

        if (total > 0 && done != total) {
            fail(part, listener, "The download stopped partway. Please try again.");
            return;
        }

        // It must be an app, it must be this app, and it must be newer than what is installed.
        PackageManager pm = c.getPackageManager();
        PackageInfo info = null;
        try {
            info = pm.getPackageArchiveInfo(part.getAbsolutePath(), 0);
        } catch (Throwable t) {
            info = null;
        }
        if (info == null) {
            fail(part, listener, "The file that arrived is not an app. Nothing was installed.");
            return;
        }
        if (!c.getPackageName().equals(info.packageName)) {
            fail(part, listener, "The file that arrived is a different app. Nothing was installed.");
            return;
        }
        int installed = installedVersionCode(c);
        if (info.versionCode <= installed) {
            fail(part, listener, "The file that arrived is not newer than the app you have, so it was not installed.");
            return;
        }
        try {
            if (ready.exists()) ready.delete();
            if (!part.renameTo(ready)) {
                fail(part, listener, "The update could not be saved. Please try again.");
                return;
            }
        } catch (Throwable t) {
            fail(part, listener, "The update could not be saved. Please try again.");
            return;
        }
        Log.d(TAG, "download complete: " + ready.getAbsolutePath() + " versionCode " + info.versionCode);
        listener.onReady(ready, info.versionCode);
    }

    private static void fail(File part, Listener listener, String message) {
        try {
            if (part != null && part.exists()) part.delete();
        } catch (Exception e) {
        }
        listener.onFailed(message);
    }
}
