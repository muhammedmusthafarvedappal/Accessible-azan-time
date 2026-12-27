package com.musthafa.prayertime;

import android.app.Activity;
import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.os.Build;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;

/** The diagnostic log, written to a file and offered by email. Lives in Settings now. */
public class AppLog {

    private static final String[] NAME_KEYS = {"fajr", "dhuhr", "asr", "maghrib", "isha"};
    private static final int[] DEFAULTS = {5 * 60, 12 * 60 + 30, 15 * 60 + 45, 18 * 60 + 20, 19 * 60 + 40};

    private static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
    }

    private static String timeText(int minutes, Context c) {
        return TimeFmt.of(c, minutes);
    }

    public static String build(Context c) {
        SharedPreferences p = prefs(c);
        StringBuilder b = new StringBuilder();
        b.append("Accessible Azan Time log\n");
        String version = UpdateChecker.installedVersion(c);
        b.append("version ").append(version.length() == 0 ? "0.1" : version).append("\n");
        b.append("android ").append(Build.VERSION.RELEASE).append(" (sdk ").append(Build.VERSION.SDK_INT).append(")\n");
        b.append("device ").append(Build.MANUFACTURER).append(" ").append(Build.MODEL).append("\n");
        b.append("language ").append(Lang.code(c)).append("\n");
        b.append("dark mode ").append(p.getBoolean("dark_mode", false)).append("\n");
        b.append("vibration length ").append(ThemeMode.vibrationLength(c)).append("\n");
        b.append("adhan volume ").append(ThemeMode.adhanVolume(c)).append(" percent\n");
        b.append("dua after adhan ").append(ThemeMode.duaShow(c)).append("\n");
        try {
            if (Build.VERSION.SDK_INT >= 31) {
                AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
                b.append("exact alarms allowed ").append(am != null && am.canScheduleExactAlarms()).append("\n");
            }
            if (Build.VERSION.SDK_INT >= 33) {
                b.append("notifications allowed ")
                        .append(c.checkSelfPermission("android.permission.POST_NOTIFICATIONS") == PackageManager.PERMISSION_GRANTED)
                        .append("\n");
            }
            AudioManager amg = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
            if (amg != null) {
                b.append("alarm volume ").append(amg.getStreamVolume(AudioManager.STREAM_ALARM))
                        .append(" of ").append(amg.getStreamMaxVolume(AudioManager.STREAM_ALARM)).append("\n");
                b.append("music volume ").append(amg.getStreamVolume(AudioManager.STREAM_MUSIC))
                        .append(" of ").append(amg.getStreamMaxVolume(AudioManager.STREAM_MUSIC)).append("\n");
                b.append("ringer mode ").append(amg.getRingerMode()).append("\n");
            }
        } catch (Exception e) {
            b.append("system info error ").append(e.toString()).append("\n");
        }
        for (int i = 0; i < 5; i++) {
            b.append(Lang.t(c, NAME_KEYS[i])).append(" ")
                    .append(timeText(p.getInt("minutes_" + i, DEFAULTS[i]), c)).append(" ")
                    .append(AdhanStore.labelFor(c, p.getString("soundkey_" + i, "mute"))).append("\n");
        }
        b.append("added adhans ").append(AdhanStore.count(c)).append("\n");
        b.append("flip stop ").append(p.getBoolean("flip_stop", true)).append("\n");
        String lastUpdate = p.getString("update_last", "");
        if (lastUpdate.length() > 0) {
            b.append("last update check: ").append(lastUpdate).append("\n");
        }
        return b.toString();
    }

    public static void saveAndSend(Activity a) {
        String log = build(a);
        try {
            File f = new File(a.getFilesDir(), "azan-log.txt");
            FileOutputStream out = new FileOutputStream(f);
            out.write(log.getBytes("UTF-8"));
            out.close();
        } catch (Exception ignored) {
        }
        try {
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("text/plain");
            i.putExtra(Intent.EXTRA_EMAIL, new String[]{"muhammedmuthu888@gmail.com"});
            i.putExtra(Intent.EXTRA_SUBJECT, "Accessible Azan Time log");
            i.putExtra(Intent.EXTRA_TEXT, log);
            a.startActivity(Intent.createChooser(i, Lang.t(a, "savelog")));
        } catch (Exception e) {
            Toast.makeText(a, log, Toast.LENGTH_LONG).show();
        }
    }
}
