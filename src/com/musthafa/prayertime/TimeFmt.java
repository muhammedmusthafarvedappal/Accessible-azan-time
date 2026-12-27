package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Calendar;

/**
 * Every time shown anywhere in the app goes through here, so the 12 hour or 24 hour setting in
 * Settings holds on the main screen, the prayer rows, the reminders and the notifications.
 */
public class TimeFmt {

    private static final String PREFS = "prayer_times";
    private static final String KEY = "time_format";

    public static boolean is24(Context c) {
        return "24".equals(c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getString(KEY, "12"));
    }

    public static void set24(Context c, boolean on) {
        c.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit().putString(KEY, on ? "24" : "12").commit();
    }

    /** "5:21 AM", or "05:21" when the 24 hour setting is on, for minutes after midnight. */
    public static String of(Context c, int minutes) {
        int m = minutes % (24 * 60);
        if (m < 0) m += 24 * 60;
        int h = m / 60;
        int min = m % 60;
        if (is24(c)) return pad(h) + ":" + pad(min);
        int h12 = h % 12;
        if (h12 == 0) h12 = 12;
        return h12 + ":" + pad(min) + " " + (h < 12 ? "AM" : "PM");
    }

    /** The same, for a moment given as milliseconds. */
    public static String ofMillis(Context c, long millis) {
        Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(millis);
        return of(c, cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE));
    }

    /** The phone's clock now, in the chosen format. */
    public static String now(Context c) {
        Calendar cal = Calendar.getInstance();
        return of(c, cal.get(Calendar.HOUR_OF_DAY) * 60 + cal.get(Calendar.MINUTE));
    }

    private static String pad(int v) {
        return v < 10 ? "0" + v : String.valueOf(v);
    }
}
