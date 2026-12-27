package com.musthafa.prayertime;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

import android.content.SharedPreferences;

import java.util.Calendar;

public class AlarmScheduler {

    private static final String[] NAMES = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};
    private static final int[] DEFAULTS = {5 * 60, 12 * 60 + 30, 15 * 60 + 45, 18 * 60 + 20, 19 * 60 + 40};
    private static final int SUNRISE_DEFAULT = 6 * 60;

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
        for (int i = 0; i < 6; i++) {
            int minutes = context.getSharedPreferences("prayer_times", Context.MODE_PRIVATE)
                    .getInt("minutes_" + i, i == 5 ? SUNRISE_DEFAULT : DEFAULTS[i]);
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
        scheduleReminders(context);
        // The standing notification, if he turned it on, follows the same times.
        PersistentNotice.refresh(context);
    }

    /**
     * Sets the next alarm for every saved reminder, and cancels the ones with no day left.
     * Called after every save and delete, after every prayer time change, after each reminder
     * fires, and on boot, so a reminder keeps working with the app closed and after a restart.
     */
    public static void scheduleReminders(Context context) {
        AlarmManager am = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (am == null) return;
        int count = ReminderStore.count(context);
        long now = System.currentTimeMillis();
        for (int i = 0; i < count; i++) {
            ReminderStore.Reminder r = ReminderStore.get(context, i);
            Intent intent = new Intent(context, ReminderReceiver.class);
            intent.putExtra("reminder_index", i);
            PendingIntent pending = PendingIntent.getBroadcast(context, 500 + i, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            long when = nextTrigger(context, r, now);
            if (when <= 0) {
                try {
                    am.cancel(pending);
                } catch (Exception e) {
                }
                continue;
            }
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                    if (am.canScheduleExactAlarms()) {
                        am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pending);
                    } else {
                        am.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pending);
                    }
                } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, when, pending);
                } else {
                    am.setExact(AlarmManager.RTC_WAKEUP, when, pending);
                }
            } catch (Exception e) {
                // ignore a refused alarm
            }
        }
        // Clear anything left over from a reminder that has since been deleted.
        for (int i = count; i < count + 10; i++) {
            Intent intent = new Intent(context, ReminderReceiver.class);
            intent.putExtra("reminder_index", i);
            PendingIntent pending = PendingIntent.getBroadcast(context, 500 + i, intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            try {
                am.cancel(pending);
            } catch (Exception e) {
            }
            pending.cancel();
        }
    }

    /**
     * The next time this reminder should fire, or -1 when it has no day left.
     * It looks at today and the next seven days, so a reminder set for a day that has already
     * passed today still finds its next one.
     */
    public static long nextTrigger(Context context, ReminderStore.Reminder r, long now) {
        if (r == null) return -1;
        SharedPreferences prefs = context.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        int prayer = ReminderStore.clamp(r.prayer, 0, 4);
        int minutes = prefs.getInt("minutes_" + prayer, DEFAULTS[prayer]);
        // No last day: a reminder runs until he deletes it.
        int lastDay = Integer.MAX_VALUE;

        Calendar day = Calendar.getInstance();
        day.setTimeInMillis(now);
        day.set(Calendar.HOUR_OF_DAY, 0);
        day.set(Calendar.MINUTE, 0);
        day.set(Calendar.SECOND, 0);
        day.set(Calendar.MILLISECOND, 0);

        for (int k = 0; k < 8; k++) {
            int index = ReminderStore.dayIndex(day);
            int weekdayBit = 1 << (day.get(Calendar.DAY_OF_WEEK) - 1);
            boolean inWindow = index >= r.startDay && index < lastDay;
            boolean onDay = (r.days & weekdayBit) != 0;
            if (inWindow && onDay) {
                long when = day.getTimeInMillis() + minutes * 60000L + r.offset * 60000L;
                if (when > now + 1000L) return when;
            }
            day.add(Calendar.DAY_OF_YEAR, 1);
        }
        return -1;
    }
}
