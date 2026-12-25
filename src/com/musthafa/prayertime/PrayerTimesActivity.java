package com.musthafa.prayertime;

/**
 * The five prayer rows, moved off the main screen into their own screen.
 * Everything a row does, it does here through the same code it used before.
 */
public class PrayerTimesActivity extends MainActivity {

    @Override
    protected boolean isPrayerScreen() {
        return true;
    }
}
