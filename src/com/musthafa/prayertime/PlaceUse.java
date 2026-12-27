package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Calendar;
import java.util.TimeZone;

/** One place for the chosen place: saving it, working out its times, and the daily IP check. */
public class PlaceUse {

    public static final String PREFS = "prayer_times";

    public static SharedPreferences prefs(Context c) {
        return c.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    public static String dayString() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH);
    }

    /** Saves the place and sets today's times from it. */
    public static boolean save(Context c, String name, double lat, double lon) {
        prefs(c).edit()
                .putString("loc_name", name == null ? "" : name)
                .putString("loc_lat", String.valueOf(lat))
                .putString("loc_lon", String.valueOf(lon))
                .commit();
        return applyToday(c);
    }

    /** Works out today's five times and sunrise for the saved place and sets the alarms. */
    /**
     * The "Adhan: Played out loud / As a notification" row is gone from Settings. Whatever it held is
     * carried into the rows that remain, once, the first time the app runs after the change: a
     * prayer set to "as a notification" becomes a prayer whose sound is silent, which shows the
     * notification and plays no adhan, and the notification-with-the-adhan choice stays on. A prayer
     * set to "played out loud" needs nothing, because that is what the remaining rows already do.
     */
    public static void carryOldAdhanMode(Context c) {
        SharedPreferences p = prefs(c);
        if (p.getBoolean("adhan_mode_carried", false)) return;
        String mode = p.getString("adhan_mode", null);
        SharedPreferences.Editor ed = p.edit();
        if ("notify".equals(mode)) {
            for (int i = 0; i < 5; i++) ed.putString("soundkey_" + i, "mute");
            ed.putBoolean("adhan_notify", true);
        }
        ed.remove("adhan_mode");
        ed.putBoolean("adhan_mode_carried", true);
        ed.commit();
    }

    /** The five times and sunrise the place gives for today, or null when no place is set. */
    public static int[] calculatedToday(Context c) {
        SharedPreferences p = prefs(c);
        String latS = p.getString("loc_lat", null);
        String lonS = p.getString("loc_lon", null);
        if (latS == null || lonS == null) return null;
        double lat, lon;
        try {
            lat = Double.parseDouble(latS);
            lon = Double.parseDouble(lonS);
        } catch (Exception e) {
            return null;
        }
        Calendar cal = Calendar.getInstance();
        double tz = TimeZone.getDefault().getOffset(cal.getTimeInMillis()) / 3600000.0;
        int[] t = PrayerCalc.forCalc(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH), lat, lon, tz, School.getCalc(c), School.getAsr(c));
        int[] all = new int[6];
        for (int i = 0; i < 5; i++) all[i] = t[i];
        all[5] = PrayerCalc.sunrise(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH), lat, lon, tz);
        return all;
    }

    /**
     * Remembers the time he set for this prayer as a difference from what the place gave that day,
     * not as a fixed clock time. That difference is then added to the calculated time every day, so
     * his correction holds and the time still moves the way the place's times move: set Fajr seven
     * minutes early today and it stays seven minutes early tomorrow, on a day that is a minute later.
     * It lasts until he sets that prayer again.
     */
    public static void markManual(Context c, int index, int minutes) {
        int[] calc = calculatedToday(c);
        if (calc == null || index < 0 || index > 4) return;
        int offset = minutes - calc[index];
        prefs(c).edit()
                .putInt("manual_offset_" + index, offset)
                .putString("manual_set_day_" + index, dayString())
                .commit();
    }

    /** True when he has set this prayer's time himself at some point. */
    public static boolean hasManual(Context c, int index) {
        return prefs(c).contains("manual_offset_" + index);
    }

    /**
     * Version 75 remembered only the day a time was set, and kept his clock time as it was. A time
     * set on that build is turned into a difference from the calculation here, once, so it carries
     * forward from now on like any other.
     */
    private static void migrateManualDay(SharedPreferences p, int[] calcToday) {
        String today = dayString();
        SharedPreferences.Editor ed = null;
        for (int i = 0; i < 5; i++) {
            if (!today.equals(p.getString("manual_day_" + i, ""))) continue;
            if (p.contains("manual_offset_" + i)) continue;
            int kept = p.getInt("minutes_" + i, -1);
            if (kept >= 0 && calcToday != null && i < calcToday.length) {
                if (ed == null) ed = p.edit();
                ed.putInt("manual_offset_" + i, kept - calcToday[i]);
                ed.putString("manual_set_day_" + i, today);
            }
        }
        if (ed != null) ed.commit();
    }

    public static boolean applyToday(Context c) {
        SharedPreferences p = prefs(c);
        String latS = p.getString("loc_lat", null);
        String lonS = p.getString("loc_lon", null);
        if (latS == null || lonS == null) return false;
        double lat, lon;
        try {
            lat = Double.parseDouble(latS);
            lon = Double.parseDouble(lonS);
        } catch (Exception e) {
            return false;
        }
        Calendar cal = Calendar.getInstance();
        double tz = TimeZone.getDefault().getOffset(cal.getTimeInMillis()) / 3600000.0;
        int[] t = PrayerCalc.forCalc(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH), lat, lon, tz, School.getCalc(c), School.getAsr(c));
        SharedPreferences.Editor ed = p.edit();
        // A prayer he set himself keeps his difference from the calculated time, so it carries
        // forward day after day and still moves with the place's own drift.
        migrateManualDay(p, t);
        for (int i = 0; i < 5; i++) {
            int value = t[i];
            if (p.contains("manual_offset_" + i)) {
                int off = p.getInt("manual_offset_" + i, 0);
                value = ((value + off) % 1440 + 1440) % 1440;
            }
            ed.putInt("minutes_" + i, value);
        }
        ed.putInt("minutes_5", PrayerCalc.sunrise(cal.get(Calendar.YEAR), cal.get(Calendar.MONTH) + 1,
                cal.get(Calendar.DAY_OF_MONTH), lat, lon, tz));
        ed.putString("loc_day", dayString());
        ed.commit();
        AlarmScheduler.scheduleAll(c);
        return true;
    }


    /**
     * Once a day, when automatic location is on, asks the network roughly where the phone is and
     * saves the nearest place. onDone, if given, runs on the UI thread after a place was saved.
     */
    public static void checkIp(final Context c, final Runnable onDone) {
        if (!prefs(c).getBoolean("auto_loc", true)) return;
        long last = prefs(c).getLong("last_ip", 0L);
        if (System.currentTimeMillis() - last < 86400000L) return;
        prefs(c).edit().putLong("last_ip", System.currentTimeMillis()).commit();
        new Thread(new Runnable() {
            public void run() {
                try {
                    URL u = new URL("https://ipapi.co/json/");
                    HttpURLConnection con = (HttpURLConnection) u.openConnection();
                    con.setConnectTimeout(8000);
                    con.setReadTimeout(8000);
                    BufferedReader r = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
                    StringBuilder b = new StringBuilder();
                    String line;
                    while ((line = r.readLine()) != null) b.append(line);
                    r.close();
                    JSONObject o = new JSONObject(b.toString());
                    double lat = o.getDouble("latitude");
                    double lon = o.getDouble("longitude");
                    Places.Item it = Places.nearest(c, lat, lon);
                    if (it == null) return;
                    save(c, it.full(), it.lat, it.lon);
                    if (onDone != null) {
                        new Handler(Looper.getMainLooper()).post(onDone);
                    }
                } catch (Exception e) {
                }
            }
        }).start();
    }
}
