package com.musthafa.prayertime;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import java.util.Calendar;

public class AlarmScheduler {

    private static final String[] NAMES = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};
    private static final int[] DEFAULTS = {5 * 60, 12 * 60 + 30, 15 * 60 + 45, 18 * 60 + 20, 19 * 60 + 40};

    public static void scheduleTest(Context context) {
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        Intent intent = new Intent(context, AdhanReceiver.class);
        intent.putExtra("prayer_index", 0);
        PendingIntent pending = PendingIntent.getBroadcast(context, 900, intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        long when = System.currentTimeMillis() + 60 * 1000L;
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && !am.canScheduleExactAlarms()) {
                am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pending);
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pending);
            } else {
                am.setExact(AlarmManager.RTC_WAKEUP, when, pending);
            }
        } catch (Exception e) {
        }
    }

    public static void scheduleAll(Context context) {
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        for (int i = 0; i < 5; i++) {
            int minutes = context.getSharedPreferences("prayer_times", Context.MODE_PRIVATE)
                    .getInt("minutes_" + i, DEFAULTS[i]);
            Calendar when = Calendar.getInstance();
            when.set(Calendar.HOUR_OF_DAY, minutes / 60);
            when.set(Calendar.MINUTE, minutes % 60);
            when.set(Calendar.SECOND, 0);
            when.set(Calendar.MILLISECOND, 0);
            if (when.getTimeInMillis() <= System.currentTimeMillis()) {
                when.add(Calendar.DAY_OF_YEAR, 1);
            }

            Intent intent = new Intent(context, AdhanReceiver.class);
            intent.putExtra("prayer_index", i);
            PendingIntent pending = PendingIntent.getBroadcast(context, 100 + i, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (am.canScheduleExactAlarms()) {
                        am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when.getTimeInMillis(), pending);
                    } else {
                        am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when.getTimeInMillis(), pending);
                    }
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when.getTimeInMillis(), pending);
                } else {
                    am.setExact(AlarmManager.RTC_WAKEUP, when.getTimeInMillis(), pending);
                }
            } catch (Exception e) {
                // ignore a refused alarm
            }
        }
    }
}
