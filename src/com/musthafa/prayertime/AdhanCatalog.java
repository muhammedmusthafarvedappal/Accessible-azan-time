package com.musthafa.prayertime;

public class AdhanCatalog {

    public static final String[] KEYS = {
            "mute", "vibrate", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4",
            "sunni_1", "sunni_2", "sunni_3", "sunni_4", "sunni_5", "sunni_6", "sunni_7", "sunni_8", "sunni_9", "sunni_10", "sunni_11", "sunni_12",
            "makkah_fajr", "fajr_mansoor", "fajr_bahanan", "shia_1", "shia_2", "shia_3", "shia_4", "shia_5", "shia_6"
    };

    public static final String[] LABELS = {
            "Mute", "Vibration", "Chime 1", "Chime 2", "Chime 3", "Chime 4", "Beep 1", "Beep 2", "Beep 3", "Beep 4",
            "Adhan 1", "Adhan 2", "Adhan 3", "Adhan 4", "Adhan 5", "Sobhi", "Kurtishi", "Al Haram", "Hagia Sophia", "Adhan 9", "Adhan 10", "Adhan 11",
            "Makkah Fajr", "Fajr - Mansoor Az-Zahrani", "Fajr - Salim Bahanan", "Shia Adhan 1", "Shia Adhan 2 - Karbala", "Shia Adhan 3 - Moazenzadeh", "Shia Adhan 4", "Shia Adhan 5", "Shia Adhan 6"
    };

    public static final String[] FAJR_KEYS = {"makkah_fajr", "fajr_mansoor", "fajr_bahanan", "sunni_9", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] FAJR_SUNNI_KEYS = {"makkah_fajr", "fajr_mansoor", "fajr_bahanan", "sunni_9", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] FAJR_SHIA_KEYS = {"shia_1", "shia_2", "shia_3", "shia_4", "shia_5", "shia_6", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] SUNNI_KEYS = {"sunni_1", "sunni_2", "sunni_3", "sunni_4", "sunni_5", "sunni_6", "sunni_7", "sunni_8", "sunni_10", "sunni_11", "sunni_12", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] SHIA_KEYS = {"shia_1", "shia_2", "shia_3", "shia_4", "shia_5", "shia_6", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};

    public static boolean isNumbered(String key) {
        if (key == null) return false;
        if (key.startsWith("chime")) return false;
        if (key.startsWith("beep")) return false;
        if (key.startsWith("user:")) return false;
        return true;
    }

    public static int resFor(String key) {
        if (key == null) return 0;
        if (key.equals("chime1")) return R.raw.chime1;
        if (key.equals("chime2")) return R.raw.chime2;
        if (key.equals("chime3")) return R.raw.chime3;
        if (key.equals("chime4")) return R.raw.chime4;
        if (key.equals("beep1")) return R.raw.beep1;
        if (key.equals("beep2")) return R.raw.beep2;
        if (key.equals("beep3")) return R.raw.beep3;
        if (key.equals("beep4")) return R.raw.beep4;
        if (key.equals("sunni_1")) return R.raw.azan_sunni_1;
        if (key.equals("sunni_2")) return R.raw.azan_sunni_2;
        if (key.equals("sunni_3")) return R.raw.azan_sunni_3;
        if (key.equals("sunni_4")) return R.raw.azan_sunni_4;
        if (key.equals("sunni_5")) return R.raw.azan_sunni_5;
        if (key.equals("sunni_6")) return R.raw.azan_sunni_6;
        if (key.equals("sunni_7")) return R.raw.azan_sunni_7;
        if (key.equals("sunni_8")) return R.raw.azan_sunni_8;
        if (key.equals("sunni_9")) return R.raw.azan_sunni_9;
        if (key.equals("sunni_10")) return R.raw.azan_sunni_10;
        if (key.equals("sunni_11")) return R.raw.azan_sunni_11;
        if (key.equals("sunni_12")) return R.raw.azan_sunni_12;
        if (key.equals("makkah_fajr")) return R.raw.azan_sunni_makkah_fajr;
        if (key.equals("fajr_mansoor")) return R.raw.fajr_mansoor;
        if (key.equals("fajr_bahanan")) return R.raw.fajr_bahanan;
        if (key.equals("shia_1")) return R.raw.azan_shia_1;
        if (key.equals("shia_2")) return R.raw.azan_shia_2;
        if (key.equals("shia_3")) return R.raw.azan_shia_3;
        if (key.equals("shia_4")) return R.raw.azan_shia_4;
        if (key.equals("shia_5")) return R.raw.azan_shia_5;
        if (key.equals("shia_6")) return R.raw.azan_shia_6;
        return 0;
    }

    public static String labelFor(String key) {
        if (key == null) return "Mute";
        for (int i = 0; i < KEYS.length; i++) {
            if (KEYS[i].equals(key)) return LABELS[i];
        }
        return "Mute";
    }
}
