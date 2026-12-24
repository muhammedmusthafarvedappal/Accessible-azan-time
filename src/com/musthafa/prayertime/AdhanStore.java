package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class AdhanStore {

    public static int count(Context c) {
        return prefs(c).getInt("user_count", 0);
    }

    public static String key(int i) {
        return "user:" + i;
    }

    public static boolean isUserKey(String k) {
        return k != null && k.startsWith("user:");
    }

    public static int indexOf(String k) {
        try {
            return Integer.parseInt(k.substring(5));
        } catch (Exception e) {
            return -1;
        }
    }

    public static String name(Context c, int i) {
        return prefs(c).getString("user_name_" + i, "My adhan " + (i + 1));
    }

    public static String path(Context c, int i) {
        return prefs(c).getString("user_path_" + i, null);
    }

    public static String labelFor(Context c, String key) {
        if (isUserKey(key)) {
            int i = indexOf(key);
            if (i >= 0) return name(c, i);
            return "My adhan";
        }
        return AdhanCatalog.labelFor(key);
    }

    public static String add(Context c, Uri uri, String displayName) {
        InputStream in = null;
        FileOutputStream out = null;
        try {
            SharedPreferences p = prefs(c);
            int n = p.getInt("user_count", 0);
            File dir = new File(c.getFilesDir(), "adhans");
            if (!dir.exists()) dir.mkdirs();
            File target = new File(dir, "adhan_" + n + ".audio");
            in = c.getContentResolver().openInputStream(uri);
            if (in == null) return null;
            out = new FileOutputStream(target);
            byte[] buf = new byte[16384];
            int r;
            while ((r = in.read(buf)) > 0) out.write(buf, 0, r);
            out.close();
            out = null;
            in.close();
            in = null;
            String nm = displayName;
            if (nm == null || nm.length() == 0) nm = "My adhan " + (n + 1);
            if (nm.length() > 60) nm = nm.substring(0, 60);
            p.edit().putInt("user_count", n + 1)
                    .putString("user_path_" + n, target.getAbsolutePath())
                    .putString("user_name_" + n, nm).commit();
            return key(n);
        } catch (Exception e) {
            return null;
        } finally {
            try { if (out != null) out.close(); } catch (Exception e) { }
            try { if (in != null) in.close(); } catch (Exception e) { }
        }
    }

    public static String recordingName(Context c) {
        SharedPreferences p = prefs(c);
        int n = p.getInt("rec_count", 0) + 1;
        p.edit().putInt("rec_count", n).commit();
        return "My recording " + n;
    }

    public static String addFromFile(Context c, File file, String displayName) {
        try {
            SharedPreferences p = prefs(c);
            int n = p.getInt("user_count", 0);
            String nm = displayName;
            if (nm == null || nm.length() == 0) nm = "My adhan " + (n + 1);
            if (nm.length() > 60) nm = nm.substring(0, 60);
            p.edit().putInt("user_count", n + 1)
                    .putString("user_path_" + n, file.getAbsolutePath())
                    .putString("user_name_" + n, nm).commit();
            return key(n);
        } catch (Exception e) {
            return null;
        }
    }

    public static void remove(Context c, String key) {
        if (!isUserKey(key)) return;
        int i = indexOf(key);
        if (i < 0) return;
        SharedPreferences p = prefs(c);
        int n = p.getInt("user_count", 0);
        File dir = new File(c.getFilesDir(), "adhans");
        try {
            String path = p.getString("user_path_" + i, null);
            if (path != null) new File(path).delete();
        } catch (Exception e) {
        }
        SharedPreferences.Editor e = p.edit();
        for (int k = i; k < n - 1; k++) {
            e.putString("user_path_" + k, p.getString("user_path_" + (k + 1), null));
            e.putString("user_name_" + k, p.getString("user_name_" + (k + 1), null));
        }
        e.remove("user_path_" + (n - 1));
        e.remove("user_name_" + (n - 1));
        e.putInt("user_count", Math.max(0, n - 1));
        e.commit();
        for (int s = 0; s < 5; s++) {
            String cur = p.getString("soundkey_" + s, "mute");
            if (key.equals(cur)) {
                p.edit().putString("soundkey_" + s, "mute").commit();
            } else if (isUserKey(cur)) {
                int ci = indexOf(cur);
                if (ci > i) {
                    p.edit().putString("soundkey_" + s, key(ci - 1)).commit();
                }
            }
        }
    }

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
    }
}
