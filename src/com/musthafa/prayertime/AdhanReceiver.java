package com.musthafa.prayertime;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Build;

public class AdhanReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context context, Intent intent) {
        int index = intent.getIntExtra("prayer_index", 0);
        SharedPreferences prefs = context.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        String key = prefs.getString("soundkey_" + index, "mute");
        if (!key.equals("mute")) {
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
        }
        AlarmScheduler.scheduleAll(context);
    }
}
