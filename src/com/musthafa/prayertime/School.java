package com.musthafa.prayertime;

import android.content.Context;

/**
 * The two settings that decide how the five times are worked out, kept apart the way prayer time
 * apps and PrayTimes.org keep them apart.
 *
 * Asr method is only ever two. Standard is the majority position, Shafi, Maliki, Hanbali and
 * Ja'fari, with Asr at a shadow of one. Hanafi is a shadow of two.
 *
 * Calculation method is the convention for the twilight angles. The default is the Egyptian
 * General Authority of Survey, 19.5 degrees for Fajr and 17.5 for Isha with Maghrib at sunset,
 * which is what this app has always used, so nobody's times move unless they choose something.
 *
 * Sources: the calculation methods table at praytimes.org, which gives the angles below, and the
 * AlAdhan calculation methods page, which lists the same methods under the same names. The app's
 * own numbers were checked against the AlAdhan API for Makkah on 26 December 2026.
 */
public class School {

    // ---- Asr, which is only ever one of two ----

    public static final String ASR_STANDARD = "standard";
    public static final String ASR_HANAFI = "hanafi";

    public static final String[] ASR_KEYS = {ASR_STANDARD, ASR_HANAFI};
    public static final String[] ASR_LABELS = {"Standard (Shafi, Maliki, Hanbali)", "Hanafi"};

    // ---- the calculation methods, and the angles each one sets ----

    public static final String CALC_EGYPT = "egypt";
    public static final String CALC_MWL = "mwl";
    public static final String CALC_ISNA = "isna";
    public static final String CALC_MAKKAH = "makkah";
    public static final String CALC_KARACHI = "karachi";
    public static final String CALC_TEHRAN = "tehran";
    public static final String CALC_JAFARI = "jafari";

    public static final String[] CALC_KEYS = {
            CALC_EGYPT, CALC_MWL, CALC_ISNA, CALC_MAKKAH, CALC_KARACHI, CALC_TEHRAN, CALC_JAFARI,
    };

    public static final String[] CALC_LABELS = {
            "Egyptian General Authority of Survey",
            "Muslim World League",
            "Islamic Society of North America",
            "Umm al-Qura, Makkah",
            "University of Islamic Sciences, Karachi",
            "Institute of Geophysics, University of Tehran",
            "Shia Ithna-Ashari (Jafari)",
    };

    /**
     * Fajr angle, Isha angle, Maghrib angle, and Isha in minutes after Maghrib. A zero in the last
     * one means the Isha angle is used instead, which is every method except Umm al-Qura.
     */
    private static final double[][] CALC_PARAMS = {
            {19.5, 17.5, 0.833, 0},     // Egypt, what this app has always used
            {18.0, 17.0, 0.833, 0},     // Muslim World League
            {15.0, 15.0, 0.833, 0},     // ISNA
            {18.5, 0.0, 0.833, 90},     // Umm al-Qura: Isha 90 minutes after Maghrib
            {18.0, 18.0, 0.833, 0},     // Karachi
            {17.7, 14.0, 4.5, 0},       // Tehran
            {16.0, 14.0, 4.0, 0},       // Shia Ithna-Ashari, Leva Institute, Qum
    };

    /** Fajr angle, Isha angle, Maghrib angle, Isha minutes after Maghrib. */
    public static double[] params(String calc) {
        int i = calcIndex(calc);
        return CALC_PARAMS[i];
    }

    public static int calcIndex(String calc) {
        for (int i = 0; i < CALC_KEYS.length; i++) {
            if (CALC_KEYS[i].equals(calc)) return i;
        }
        return 0;
    }

    public static int asrIndex(String asr) {
        return ASR_HANAFI.equals(asr) ? 1 : 0;
    }

    // ---- what is stored ----

    public static String getAsr(Context c) {
        migrate(c);
        String v = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getString("asr_method", ASR_STANDARD);
        return ASR_HANAFI.equals(v) ? ASR_HANAFI : ASR_STANDARD;
    }

    public static String getCalc(Context c) {
        migrate(c);
        String v = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getString("calc_method", CALC_EGYPT);
        return CALC_KEYS[calcIndex(v)];
    }

    public static void setAsr(Context c, String v) {
        if (!ASR_HANAFI.equals(v)) v = ASR_STANDARD;
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit().putString("asr_method", v).commit();
    }

    public static void setCalc(Context c, String v) {
        c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit()
                .putString("calc_method", CALC_KEYS[calcIndex(v)]).commit();
    }

    /**
     * An older version stored one choice of "school". It is turned into the pair it really meant,
     * once, so an old choice keeps the times it used to give.
     */
    private static void migrate(Context c) {
        android.content.SharedPreferences p = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        String old = p.getString("school", null);
        if (old == null) return;
        String asr = ASR_STANDARD;
        String calc = CALC_EGYPT;
        if ("hanafi".equals(old)) {
            asr = ASR_HANAFI;
        } else if ("shia".equals(old)) {
            calc = CALC_JAFARI;
        }
        p.edit().putString("asr_method", asr).putString("calc_method", calc).remove("school").commit();
    }

    public static String asrLabel(Context c) {
        return ASR_LABELS[asrIndex(getAsr(c))];
    }

    public static String calcLabel(Context c) {
        return CALC_LABELS[calcIndex(getCalc(c))];
    }

    /** What the Asr choice changes, in words for the reading out after it is chosen. */
    public static String describeAsr(String key) {
        if (ASR_HANAFI.equals(key)) {
            return "Asr when a thing's shadow is twice its own length";
        }
        return "Asr when a thing's shadow is its own length";
    }

    /** What the calculation choice changes, in words. */
    public static String describeCalc(String key) {
        double[] p = params(key);
        if (p[3] > 0) {
            return "Fajr at " + p[0] + " degrees, Isha " + (int) p[3] + " minutes after Maghrib";
        }
        return "Fajr at " + p[0] + " degrees, Isha at " + p[1] + " degrees, Maghrib "
                + (p[2] >= 1.0 ? "about " + p[2] + " degrees after sunset" : "at sunset");
    }
}
