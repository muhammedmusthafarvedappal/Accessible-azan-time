package com.musthafa.prayertime;

import android.content.Context;

/**
 * The sounds a reminder or the sunrise alert can ring with, in one place for the whole app:
 * the plain beeps and chimes that come with it, plus anything he added from the phone or
 * recorded himself. A file he added or recorded is kept by AdhanStore under "user:" and a
 * number, so it survives a restart.
 */
public class Sounds {

    /** The plain sounds that come with the app, in the order he hears them. */
    public static final String[] BUILT_IN = {"beep1", "beep2", "beep3", "beep4", "chime1", "chime2", "chime3", "chime4"};

    /** What a reminder rings with when he never chooses anything. */
    public static final String DEFAULT = "beep1";

    /** What the sunrise alert rings with until he picks something else. */
    public static final String SUNRISE_DEFAULT = "chime1";

    /** No sound at all. */
    public static final String NONE = "mute";

    public static boolean isBuiltIn(String key) {
        if (key == null) return false;
        for (String k : BUILT_IN) {
            if (k.equals(key)) return true;
        }
        return false;
    }

    /** True when the key is one this app can actually ring with right now. */
    public static boolean isValid(Context c, String key) {
        if (key == null) return false;
        if (isBuiltIn(key)) return true;
        if (AdhanStore.isUserKey(key)) {
            String path = AdhanStore.path(c, AdhanStore.indexOf(key));
            return path != null && new java.io.File(path).exists();
        }
        return false;
    }

    /** The key to use: his choice when it still works, otherwise the default beep. */
    public static String safeKey(Context c, String key) {
        return isValid(c, key) ? key : DEFAULT;
    }

    /** The name to show and to speak: "Beep 1", "Chime 2", or the name he gave his own sound. */
    public static String label(Context c, String key) {
        if (AdhanStore.isUserKey(key)) return AdhanStore.labelFor(c, key);
        return AdhanCatalog.labelFor(key);
    }

    public static int resFor(String key) {
        if (AdhanStore.isUserKey(key)) return 0;
        return AdhanCatalog.resFor(key);
    }
}
