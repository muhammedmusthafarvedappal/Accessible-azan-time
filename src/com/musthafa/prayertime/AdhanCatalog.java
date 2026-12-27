package com.musthafa.prayertime;

public class AdhanCatalog {

    public static final String[] KEYS = {
            "mute", "vibrate", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4",
            "sunni_1", "sunni_2", "sunni_3", "sunni_4", "sunni_5", "sunni_6", "sunni_7", "sunni_8", "sunni_9", "sunni_10", "sunni_11", "sunni_12",
            "makkah_fajr", "fajr_mansoor", "fajr_bahanan", "shia_1", "shia_2", "shia_3", "shia_4", "shia_5", "shia_6", "shia_7",
            "sunni_13", "fajr_madinah", "sunni_mossad"
    };


    public static final String[] FAJR_KEYS = {"makkah_fajr", "fajr_mansoor", "fajr_bahanan", "fajr_madinah", "sunni_9", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] FAJR_SUNNI_KEYS = {"makkah_fajr", "fajr_mansoor", "fajr_bahanan", "fajr_madinah", "sunni_9", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] FAJR_SHIA_KEYS = {"shia_1", "shia_2", "shia_3", "shia_4", "shia_5", "shia_6", "shia_7", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    public static final String[] SUNNI_KEYS = {"sunni_1", "sunni_2", "sunni_3", "sunni_4", "sunni_5", "sunni_6", "sunni_7", "sunni_8", "sunni_10", "sunni_11", "sunni_12", "sunni_13", "sunni_mossad", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};
    /** The Shia list: the same one for every prayer, Fajr included. */
    public static final String[] SHIA_KEYS = {"shia_1", "shia_2", "shia_3", "shia_4", "shia_5", "shia_6", "shia_7", "chime1", "chime2", "chime3", "chime4", "beep1", "beep2", "beep3", "beep4"};

    /**
     * The number an adhan is known by. Every list numbers its own adhans from 1 in the order he
     * hears them, and each adhan belongs to one list only, so a number means the same thing in the
     * list and everywhere else it is written.
     */
    public static int numberOf(String key) {
        if (key == null) return 0;
        int n = positionOf(FAJR_SUNNI_KEYS, key);
        if (n > 0) return n;
        n = positionOf(SUNNI_KEYS, key);
        if (n > 0) return n;
        return positionOf(SHIA_KEYS, key);
    }

    private static int positionOf(String[] keys, String key) {
        int n = 0;
        for (int i = 0; i < keys.length; i++) {
            String k = keys[i];
            boolean adhan = !k.startsWith("chime") && !k.startsWith("beep");
            if (adhan) n++;
            if (k.equals(key)) return adhan ? n : 0;
        }
        return 0;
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
        if (key.equals("shia_7")) return R.raw.azan_shia_7;
        if (key.equals("sunni_13")) return R.raw.azan_sunni_13;
        if (key.equals("fajr_madinah")) return R.raw.azan_sunni_madinah_fajr;
        if (key.equals("sunni_mossad")) return R.raw.azan_sunni_mossad;
        return 0;
    }

    public static String labelFor(String key) {
        if (key == null) return "Mute";
        int n = numberOf(key);
        if (n > 0) return "Adhan " + n;
        if (key.startsWith("chime")) return "Chime " + key.substring(5);
        if (key.startsWith("beep")) return "Beep " + key.substring(4);
        if (key.equals("vibrate")) return "Vibration";
        return "Mute";
    }
}
