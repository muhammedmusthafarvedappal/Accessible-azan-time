package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Context;

/**
 * One place that decides the light or dark theme, so every screen follows the same setting.
 * Call apply() at the very start of onCreate, before super.onCreate().
 */
public class ThemeMode {

    public static boolean isDark(Context c) {
        return c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getBoolean("dark_mode", false);
    }

    public static void setDark(Context c, boolean dark) {
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit().putBoolean("dark_mode", dark).commit();
    }

    public static void apply(Activity a) {
        a.setTheme(isDark(a) ? R.style.AppDark : R.style.AppLight);
    }

    // ---- vibration length: "long", "short" or "small" ----

    public static String vibrationLength(Context c) {
        String v = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getString("vib_len", "long");
        if (!"long".equals(v) && !"short".equals(v) && !"small".equals(v)) v = "long";
        return v;
    }

    public static void setVibrationLength(Context c, String v) {
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit().putString("vib_len", v).commit();
    }

    /** The words used on screen and read out: Long is the longest buzz, Short the shortest. */
    public static String vibrationLabel(Context c) {
        String v = vibrationLength(c);
        if ("short".equals(v)) return "Medium";
        if ("small".equals(v)) return "Short";
        return "Long";
    }

    public static long[] vibrationPattern(Context c) {
        String v = vibrationLength(c);
        if ("short".equals(v)) return new long[]{0, 600, 300, 600};
        if ("small".equals(v)) return new long[]{0, 250};
        return new long[]{0, 1200, 400, 1200, 400, 1200};
    }

    // ---- adhan volume, 0 to 100 ----

    public static int adhanVolume(Context c) {
        int v = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getInt("adhan_volume", 100);
        if (v < 0) v = 0;
        if (v > 100) v = 100;
        return v;
    }

    public static void setAdhanVolume(Context c, int v) {
        if (v < 0) v = 0;
        if (v > 100) v = 100;
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit().putInt("adhan_volume", v).commit();
    }

    // ---- dua after the adhan ----

    public static boolean duaShow(Context c) {
        return c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getBoolean("dua_show", false);
    }

    public static void setDuaShow(Context c, boolean show) {
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit().putBoolean("dua_show", show).commit();
    }

}
