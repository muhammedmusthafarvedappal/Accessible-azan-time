package com.musthafa.prayertime;

public class PrayerCalc {

    public static int[] times(int year, int month, int day, double lat, double lon, double tzHours) {
        double jd = julian(year, month, day) - lon / (15.0 * 24.0);
        double[] sp = sunPosition(jd);
        double decl = sp[0], eqt = sp[1];
        double dhuhr = 12.0 + tzHours - lon / 15.0 - eqt / 60.0;
        double fajr = dhuhr - tAngle(18.0, decl, lat);
        double maghrib = dhuhr + tAngle(0.833, decl, lat);
        double isha = dhuhr + tAngle(18.0, decl, lat);
        double asr = dhuhr + asrAngle(1.0, decl, lat);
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

    private static double julian(int y, int m, int d) {
        if (m <= 2) { y -= 1; m += 12; }
        double a = Math.floor(y / 100.0);
        double b = 2 - a + Math.floor(a / 4.0);
        return Math.floor(365.25 * (y + 4716)) + Math.floor(30.6001 * (m + 1)) + d + b - 1524.5;
    }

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
        return new double[]{decl, eqt};
    }

    private static double tAngle(double angle, double decl, double lat) {
        double c = (-Math.sin(dtr(angle)) - Math.sin(dtr(decl)) * Math.sin(dtr(lat))) / (Math.cos(dtr(decl)) * Math.cos(dtr(lat)));
        if (c > 1) c = 1;
        if (c < -1) c = -1;
        return dts(Math.acos(c)) / 15.0;
    }

    private static double asrAngle(double factor, double decl, double lat) {
        double a = Math.atan(1.0 / (factor + Math.tan(dtr(Math.abs(lat - decl)))));
        double c = (Math.sin(a) - Math.sin(dtr(decl)) * Math.sin(dtr(lat))) / (Math.cos(dtr(decl)) * Math.cos(dtr(lat)));
        if (c > 1) c = 1;
        if (c < -1) c = -1;
        return dts(Math.acos(c)) / 15.0;
    }

    private static double fixAngle(double a) { a = a - 360.0 * Math.floor(a / 360.0); return a; }
    private static double fixHour(double a) { a = a - 24.0 * Math.floor(a / 24.0); return a; }
}
