package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.AudioManager;
import android.os.Build;
import android.telephony.TelephonyManager;

/**
 * The two quiet options: keep the adhan quiet during a call, and keep it quiet while something is
 * already playing. Both are off until he ticks them.
 *
 * The state is read at the moment the adhan would start, never when it was scheduled, so a call
 * that begins just before the adhan is caught, and a call that has just ended is not.
 */
public class AdhanQuiet {

    private static SharedPreferences p(Context c) {
        return c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
    }

    public static boolean callBlockOn(Context c) {
        return p(c).getBoolean("quiet_call", false);
    }

    public static void setCallBlock(Context c, boolean on) {
        p(c).edit().putBoolean("quiet_call", on).commit();
    }

    public static boolean mediaBlockOn(Context c) {
        return p(c).getBoolean("quiet_media", false);
    }

    public static void setMediaBlock(Context c, boolean on) {
        p(c).edit().putBoolean("quiet_media", on).commit();
    }

    /**
     * True while a call is happening or a call is coming in. The audio mode needs no permission
     * and covers ordinary calls and the phone's own call app; the call state is added when the
     * phone state permission has been given.
     */
    public static boolean inCall(Context c) {
        try {
            AudioManager am = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
            if (am != null) {
                int mode = am.getMode();
                if (mode == AudioManager.MODE_IN_CALL
                        || mode == AudioManager.MODE_IN_COMMUNICATION
                        || mode == AudioManager.MODE_RINGTONE) {
                    return true;
                }
            }
        } catch (Throwable ignored) {
        }
        try {
            if (Build.VERSION.SDK_INT < 23
                    || c.checkSelfPermission("android.permission.READ_PHONE_STATE")
                            == android.content.pm.PackageManager.PERMISSION_GRANTED) {
                TelephonyManager tm = (TelephonyManager) c.getSystemService(Context.TELEPHONY_SERVICE);
                if (tm != null) {
                    int state = tm.getCallState();
                    if (state == TelephonyManager.CALL_STATE_RINGING || state == TelephonyManager.CALL_STATE_OFFHOOK) {
                        return true;
                    }
                }
            }
        } catch (Throwable ignored) {
        }
        return false;
    }

    /** True only while audio is actually coming out: a paused track does not count. */
    public static boolean mediaPlaying(Context c) {
        try {
            AudioManager am = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
            return am != null && am.isMusicActive();
        } catch (Throwable t) {
            return false;
        }
    }

    /** True when the adhan should stay quiet and the prayer should come as a notification. */
    public static boolean shouldStayQuiet(Context c) {
        if (callBlockOn(c) && inCall(c)) return true;
        return mediaBlockOn(c) && mediaPlaying(c);
    }
}
