package com.musthafa.prayertime;

/**
 * Prayer times for one place and one day, worked out from the sun's position for that day:
 * its declination and the equation of time, then the hour angle at which the sun reaches each
 * prayer's altitude. Consecutive days therefore differ by a minute or so, as real times do.
 *
 * The conventions, all in one place:
 *   Fajr     19.5 degrees below the horizon (dawn twilight)
 *   Isha     17.5 degrees below the horizon (dusk twilight)
 *   Asr      standard shadow factor 1, the length of an object plus its shadow
 *   Maghrib  sunset at 0.833 degrees, the sun's disc plus refraction
 *   Dhuhr    solar noon plus 2 minutes of safety
 */
public class PrayerCalc {

    public static final double FAJR_ANGLE = 19.5;
    public static final double ISHA_ANGLE = 17.5;
    public static final double ASR_FACTOR = 1.0;
    public static final double HANAFI_ASR_FACTOR = 2.0;
    public static final double SUNSET_ANGLE = 0.833;
    public static final double JAFARI_FAJR_ANGLE = 16.0;
    public static final double JAFARI_MAGHRIB_ANGLE = 4.0;
    public static final double JAFARI_ISHA_ANGLE = 14.0;
    public static final int DHUHR_MARGIN_MINUTES = 2;

    /** Fajr, Dhuhr, Asr, Maghrib, Isha, as minutes after midnight, for a school of thought. */
    public static int[] forCalc(int year, int month, int day, double lat, double lon, double tzHours,
                                String calc, String asr) {
        double[] p = School.params(calc);
        double asrFactor = School.ASR_HANAFI.equals(asr) ? HANAFI_ASR_FACTOR : ASR_FACTOR;
        return times(year, month, day, lat, lon, tzHours, asrFactor, p[0], p[2], p[1], p[3]);
    }

    /**
     * Sunrise for the same place and day, as minutes after midnight. It is the same sun and the
     * same horizon as sunset, mirrored around solar noon, and it carries no Dhuhr safety margin.
     */
    public static int sunrise(int year, int month, int day, double lat, double lon, double tzHours) {
        double jd = julian(year, month, day) - lon / (15.0 * 24.0);
        double[] sp = sunPosition(jd);
        double decl = sp[0];
        double eqt = sp[1];
        double noon = 12.0 + tzHours - lon / 15.0 - eqt;
        return round(noon - tAngle(SUNSET_ANGLE, decl, lat));
    }

    /** Fajr, Dhuhr, Asr, Maghrib, Isha, as minutes after midnight. */
    public static int[] times(int year, int month, int day, double lat, double lon, double tzHours) {
        return times(year, month, day, lat, lon, tzHours, ASR_FACTOR, SUNSET_ANGLE, ISHA_ANGLE);
    }

    /** The same, with the Asr shadow and the Maghrib and Isha twilight given explicitly. */
    public static int[] times(int year, int month, int day, double lat, double lon, double tzHours,
                              double asrFactor, double maghribAngle, double ishaAngle) {
        return times(year, month, day, lat, lon, tzHours, asrFactor, FAJR_ANGLE, maghribAngle, ishaAngle);
    }

    /** The same again, with the Fajr angle given too, for a school that does not use 19.5 degrees. */
    public static int[] times(int year, int month, int day, double lat, double lon, double tzHours,
                              double asrFactor, double fajrAngle, double maghribAngle, double ishaAngle) {
        return times(year, month, day, lat, lon, tzHours, asrFactor, fajrAngle, maghribAngle, ishaAngle, 0);
    }

    /**
     * The same again, with Isha either at an angle or a number of minutes after Maghrib, which is
     * how Umm al-Qura gives it. A zero in the minutes means the angle is used.
     */
    public static int[] times(int year, int month, int day, double lat, double lon, double tzHours,
                              double asrFactor, double fajrAngle, double maghribAngle, double ishaAngle,
                              double ishaMinutes) {
        double jd = julian(year, month, day) - lon / (15.0 * 24.0);
        double[] sp = sunPosition(jd);
        double decl = sp[0];
        double eqt = sp[1];                 // hours
        double dhuhr = 12.0 + tzHours - lon / 15.0 - eqt + DHUHR_MARGIN_MINUTES / 60.0;
        double fajr = dhuhr - tAngle(fajrAngle, decl, lat);
        double maghrib = dhuhr + tAngle(maghribAngle, decl, lat);
        double isha = ishaMinutes > 0 ? maghrib + ishaMinutes / 60.0 : dhuhr + tAngle(ishaAngle, decl, lat);
        double asr = dhuhr + asrAngle(asrFactor, decl, lat);
        return new int[]{ round(fajr), round(dhuhr), round(asr), round(maghrib), round(isha) };
    }

    private static int round(double h) {
        int m = (int) Math.round(h * 60.0);
        while (m < 0) m += 24 * 60;
        while (m >= 24 * 60) m -= 24 * 60;
        return m;
    }

    private static double dtr(double d) { return d * Math.PI / 180.0; }
    private static double dts(double r) { return r * 180.0 / Math.PI; }

    /** Julian day at the start of the given date. */
    private static double julian(int y, int m, int d) {
        if (m <= 2) { y -= 1; m += 12; }
        double a = Math.floor(y / 100.0);
        double b = 2 - a + Math.floor(a / 4.0);
        return Math.floor(365.25 * (y + 4716)) + Math.floor(30.6001 * (m + 1)) + d + b - 1524.5;
    }

    /** The sun's declination in degrees and the equation of time in hours, for a Julian day. */
    private static double[] sunPosition(double jd) {
        double d = jd - 2451545.0;
        double g = fixAngle(357.529 + 0.98560028 * d);
        double q = fixAngle(280.459 + 0.98564736 * d);
        double l = fixAngle(q + 1.915 * Math.sin(dtr(g)) + 0.020 * Math.sin(dtr(2 * g)));
        double e = 23.439 - 0.00000036 * d;
        double decl = dts(Math.asin(Math.sin(dtr(e)) * Math.sin(dtr(l))));
        double ra = dts(Math.atan2(Math.cos(dtr(e)) * Math.sin(dtr(l)), Math.cos(dtr(l)))) / 15.0;
        ra = fixHour(ra);
        double eqt = q / 15.0 - ra;
        if (eqt > 12.0) eqt -= 24.0;
        if (eqt < -12.0) eqt += 24.0;
        return new double[]{decl, eqt};
    }

    /** Hours from solar noon to the sun's given altitude below the horizon. */
    private static double tAngle(double angle, double decl, double lat) {
        double c = (-Math.sin(dtr(angle)) - Math.sin(dtr(decl)) * Math.sin(dtr(lat)))
                / (Math.cos(dtr(decl)) * Math.cos(dtr(lat)));
        if (c > 1) c = 1;
        if (c < -1) c = -1;
        return dts(Math.acos(c)) / 15.0;
    }

    /** Hours from solar noon to the afternoon shadow reaching the given factor. */
    private static double asrAngle(double factor, double decl, double lat) {
        double a = Math.atan(1.0 / (factor + Math.tan(dtr(Math.abs(lat - decl)))));
        double c = (Math.sin(a) - Math.sin(dtr(decl)) * Math.sin(dtr(lat)))
                / (Math.cos(dtr(decl)) * Math.cos(dtr(lat)));
        if (c > 1) c = 1;
        if (c < -1) c = -1;
        return dts(Math.acos(c)) / 15.0;
    }

    private static double fixAngle(double a) { a = a - 360.0 * Math.floor(a / 360.0); return a; }
    private static double fixHour(double a) { a = a - 24.0 * Math.floor(a / 24.0); return a; }
}
