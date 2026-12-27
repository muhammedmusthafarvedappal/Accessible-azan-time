package com.musthafa.prayertime;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

public class AdhanReceiver extends BroadcastReceiver {

    private static final String[] NAMES = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};

    @Override
    public void onReceive(Context context, Intent intent) {
        if (intent != null && "stop_notice".equals(intent.getAction())) {
            AdhanNotify.cancel(context);
            return;
        }
        int index = intent.getIntExtra("prayer_index", 0);
        SharedPreferences prefs = context.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        String key = prefs.getString("soundkey_" + index, index == 5 ? Sounds.SUNRISE_DEFAULT : "mute");
        boolean quiet = !key.equals("mute") && AdhanQuiet.shouldStayQuiet(context);
        // Three answers, and each one really does what it says. Silent still tells him the time has
        // come, with a notification and no sound; the adhan plays and shows the same notification;
        // vibration does only that. A call or other audio playing, and the "as a notification"
        // setting, still keep the adhan quiet.
        boolean notifyOnly = key.equals("mute") || quiet;
        if (notifyOnly) {
            int safe = Math.max(0, Math.min(4, index));
            int minutes = prefs.getInt("minutes_" + index, index == 5 ? 6 * 60
                    : new int[]{300, 750, 945, 1100, 1180}[safe]);
            AdhanNotify.show(context, index, index == 5 ? "Sunrise" : NAMES[safe], minutes);
            AlarmScheduler.scheduleAll(context);
            return;
        }
        Intent service = new Intent(context, AdhanService.class);
        service.putExtra("prayer_index", index);
        service.putExtra("sound_key", key);
        try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                context.startForegroundService(service);
            } else {
                context.startService(service);
            }
        } catch (Exception e) {
            // the system refused to start the sound
        }
        AlarmScheduler.scheduleAll(context);
    }
}
