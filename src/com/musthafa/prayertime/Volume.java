package com.musthafa.prayertime;

import android.content.Context;
import android.media.AudioManager;

/**
 * The phone's own media volume, the one the players play into. The two buttons in the players
 * call step() and speak back the level they landed on, so the new level is always said out loud.
 */
public class Volume {

    /** Moves the media volume one step up (+1) or down (-1), and says where it landed. */
    public static String step(Context c, int direction) {
        AudioManager am = (AudioManager) c.getSystemService(Context.AUDIO_SERVICE);
        if (am == null) return "The volume could not be changed.";
        int max = am.getStreamMaxVolume(AudioManager.STREAM_MUSIC);
        int now = am.getStreamVolume(AudioManager.STREAM_MUSIC);
        int next = now + direction;
        if (next < 0) next = 0;
        if (next > max) next = max;
        if (next != now) {
            try {
                am.setStreamVolume(AudioManager.STREAM_MUSIC, next, 0);
            } catch (Exception e) {
                return "The volume could not be changed.";
            }
        }
        return level(next, max);
    }

    /** The level said as a sentence: "Volume 8 of 15.", and what the two ends mean. */
    public static String level(int now, int max) {
        if (max <= 0) return "The volume could not be read.";
        if (now <= 0) return "Volume 0 of " + max + ", silent.";
        if (now >= max) return "Volume " + max + " of " + max + ", the loudest.";
        return "Volume " + now + " of " + max + ".";
    }
}
