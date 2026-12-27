package com.musthafa.prayertime;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

/**
 * The standing notification he can switch on in Settings: the next prayer's time and the last
 * prayer's details, kept in the shade so he can check without opening the app.
 *
 * It is off until he ticks the box. While it is on it is refreshed whenever the times are worked out
 * again - a new place, a new day, or a prayer just gone - and it is taken away the moment he unticks
 * it, not at the next prayer.
 */
public class PersistentNotice {

    private static final String CHANNEL = "standing_notice";
    private static final int ID = 77;
    private static final String[] NAMES = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
    }

    public static boolean on(Context c) {
        return prefs(c).getBoolean("persist_notify", false);
    }

    public static void setOn(Context c, boolean on) {
        prefs(c).edit().putBoolean("persist_notify", on).commit();
        if (on) show(c); else hide(c);
    }

    /** What it says, word for word, so the same words can be spoken when he ticks the box. */
    public static String title(Context c) {
        int now = nowMinutes();
        for (int i = 0; i < 5; i++) {
            int m = prefs(c).getInt("minutes_" + i, new int[]{300, 750, 945, 1100, 1180}[i]);
            if (m > now) return "Next prayer: " + NAMES[i] + " at " + TimeFmt.of(c, m);
        }
        int fajr = prefs(c).getInt("minutes_0", 300);
        return "Next prayer: Fajr tomorrow at " + TimeFmt.of(c, fajr);
    }

    public static String text(Context c) {
        int now = nowMinutes();
        for (int i = 4; i >= 0; i--) {
            int m = prefs(c).getInt("minutes_" + i, new int[]{300, 750, 945, 1100, 1180}[i]);
            if (m <= now) return "Last prayer: " + NAMES[i] + " at " + TimeFmt.of(c, m);
        }
        int isha = prefs(c).getInt("minutes_4", 1180);
        return "Last prayer: Isha yesterday at " + TimeFmt.of(c, isha);
    }

    private static int nowMinutes() {
        java.util.Calendar cal = java.util.Calendar.getInstance();
        return cal.get(java.util.Calendar.HOUR_OF_DAY) * 60 + cal.get(java.util.Calendar.MINUTE);
    }

    public static void refresh(Context c) {
        if (on(c)) show(c);
    }

    public static void show(Context c) {
        try {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm == null) return;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel ch = new NotificationChannel(CHANNEL, "Next prayer",
                        NotificationManager.IMPORTANCE_LOW);
                ch.setDescription("The next prayer's time and the last prayer, kept in the shade");
                ch.setSound(null, null);
                ch.enableVibration(false);
                nm.createNotificationChannel(ch);
            }
            Intent open = new Intent(c, MainActivity.class);
            PendingIntent pending = PendingIntent.getActivity(c, 71, open,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            Notification.Builder b;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                b = new Notification.Builder(c, CHANNEL);
            } else {
                b = new Notification.Builder(c);
            }
            b.setContentTitle(title(c))
                    .setContentText(text(c))
                    .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                    .setOngoing(true)
                    .setOnlyAlertOnce(true)
                    .setContentIntent(pending);
            nm.notify(ID, b.build());
        } catch (Throwable ignored) {
        }
    }

    public static void hide(Context c) {
        try {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm != null) nm.cancel(ID);
        } catch (Throwable ignored) {
        }
    }
}
