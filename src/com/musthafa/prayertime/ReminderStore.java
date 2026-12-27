package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Calendar;

/**
 * The saved reminders: name, days, prayer, how far before or after, and the sound. A reminder runs
 * until it is deleted, so there is no length of its own.
 *
 * The sound is a key from Sounds: a built-in beep or chime, or a sound of his own. It is kept
 * with the reminder, so it survives a restart and moves with the reminder when one is deleted.
 */
public class ReminderStore {

    public static final String FILE = "reminders";

    /** The prayer times used when none has been saved yet, the same defaults the app uses. */
    public static final int[] DEFAULTS = {5 * 60, 12 * 60 + 30, 15 * 60 + 45, 18 * 60 + 20, 19 * 60 + 40};

    public static final String[] PRAYERS = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};
    public static final String[] DAY_NAMES = {"Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday"};

    /** The beeps only, kept for the older code that still names them. */
    public static final String[] BEEPS = {"beep1", "beep2", "beep3", "beep4"};

    public static class Reminder {
        public String name = "";
        /** Bit 0 is Sunday through bit 6 is Saturday. */
        public int days = 0x7F;
        public int prayer = 0;
        /** Minutes from the adhan: negative is before it, positive after it. */
        public int offset = -15;
        /** A built-in beep or chime, or one of his own sounds from AdhanStore. */
        public String sound = Sounds.DEFAULT;
        /** The day it was made, as a local day number. */
        public int startDay = 0;
    }

    private static SharedPreferences p(Context c) {
        return c.getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    /** A local day number: whole days since 1970 in the phone's own time zone. */
    public static int dayIndex(Calendar cal) {
        long ms = cal.getTimeInMillis();
        return (int) ((ms + cal.getTimeZone().getOffset(ms)) / 86400000L);
    }

    public static int today() {
        return dayIndex(Calendar.getInstance());
    }

    public static int count(Context c) {
        int n = p(c).getInt("count", 0);
        return n < 0 ? 0 : n;
    }

    public static Reminder get(Context c, int i) {
        if (i < 0 || i >= count(c)) return null;
        SharedPreferences s = p(c);
        Reminder r = new Reminder();
        r.name = s.getString("name_" + i, "");
        if (r.name == null || r.name.length() == 0) r.name = "Reminder " + (i + 1);
        r.days = s.getInt("days_" + i, 0x7F) & 0x7F;
        r.prayer = clamp(s.getInt("prayer_" + i, 0), 0, 4);
        r.offset = clamp(s.getInt("offset_" + i, -15), -24 * 60, 24 * 60);
        // "sound_" is the new name; "beep_" is what older reminders were saved with.
        String sound = s.getString("sound_" + i, null);
        if (sound == null) sound = s.getString("beep_" + i, Sounds.DEFAULT);
        r.sound = Sounds.safeKey(c, sound);
        r.startDay = s.getInt("start_" + i, today());
        return r;
    }

    public static int add(Context c, Reminder r) {
        int n = count(c);
        SharedPreferences.Editor e = p(c).edit();
        e.putString("name_" + n, r.name);
        e.putInt("days_" + n, r.days & 0x7F);
        e.putInt("prayer_" + n, clamp(r.prayer, 0, 4));
        e.putInt("offset_" + n, r.offset);
        e.putString("sound_" + n, Sounds.safeKey(c, r.sound));
        e.putInt("start_" + n, r.startDay);
        e.putInt("count", n + 1);
        e.commit();
        return n;
    }

    /** Removes one reminder and closes the gap, so the rest keep their order. */
    public static void remove(Context c, int index) {
        int n = count(c);
        if (index < 0 || index >= n) return;
        Reminder doomed = get(c, index);
        SharedPreferences.Editor e = p(c).edit();
        for (int i = index; i < n - 1; i++) {
            Reminder next = get(c, i + 1);
            if (next == null) continue;
            e.putString("name_" + i, next.name);
            e.putInt("days_" + i, next.days);
            e.putInt("prayer_" + i, next.prayer);
            e.putInt("offset_" + i, next.offset);
            e.putString("sound_" + i, next.sound);
            e.remove("beep_" + i);
            e.putInt("start_" + i, next.startDay);
        }
        int last = n - 1;
        e.remove("name_" + last);
        e.remove("days_" + last);
        e.remove("prayer_" + last);
        e.remove("offset_" + last);
        e.remove("sound_" + last);
        e.remove("beep_" + last);
        e.remove("start_" + last);
        e.putInt("count", n - 1);
        e.commit();
        // A sound he added or recorded belongs to its reminder, so it goes with it.
        if (doomed != null && AdhanStore.isUserKey(doomed.sound)) {
            AdhanStore.remove(c, doomed.sound);
        }
    }

    public static boolean isBeep(String key) {
        if (key == null) return false;
        for (String b : BEEPS) {
            if (b.equals(key)) return true;
        }
        return false;
    }

    public static String soundLabel(Context c, String key) {
        return Sounds.label(c, Sounds.safeKey(c, key));
    }

    public static String beepLabel(String key) {
        return AdhanCatalog.labelFor(isBeep(key) ? key : "beep1");
    }

    /** "every day", "weekdays", or the day names that are switched on. */
    public static String daysText(int days) {
        int mask = days & 0x7F;
        if (mask == 0x7F) return "every day";
        if (mask == 0x3E) return "Monday to Friday";
        if (mask == 0x41) return "Saturday and Sunday";
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < 7; i++) {
            if ((mask & (1 << i)) == 0) continue;
            if (b.length() > 0) b.append(", ");
            b.append(DAY_NAMES[i]);
        }
        return b.length() == 0 ? "no days" : b.toString();
    }

    /** "15 minutes before Fajr", "at Maghrib", "10 minutes after Isha". */
    public static String whenText(Reminder r) {
        String prayer = PRAYERS[clamp(r.prayer, 0, 4)];
        if (r.offset == 0) return "at " + prayer;
        int m = Math.abs(r.offset);
        String amount = m == 1 ? "1 minute" : m + " minutes";
        return r.offset < 0 ? amount + " before " + prayer : amount + " after " + prayer;
    }

    public static String describe(Context c, Reminder r) {
        return capitalizeFirst(daysText(r.days)) + ", " + whenText(r) + ", until you delete it"
                + ", sound: " + soundLabel(c, r.sound);
    }

    public static String capitalizeFirst(String s) {
        if (s == null || s.length() == 0) return s;
        return s.substring(0, 1).toUpperCase() + s.substring(1);
    }

    public static int clamp(int v, int lo, int hi) {
        if (v < lo) return lo;
        if (v > hi) return hi;
        return v;
    }
}
