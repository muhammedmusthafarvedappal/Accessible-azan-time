package com.musthafa.prayertime;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Reads a sleep timer the way he would say or type it: "22 minutes", "2 hours", "90". */
public class Durations {

    private static final Pattern PART = Pattern.compile("(\\d+)\\s*(hours?|hrs?|h|minutes?|mins?|m|seconds?|secs?|s)?");

    /** Seconds, or -1 when it cannot be understood or is out of range. */
    public static int seconds(String raw) {
        if (raw == null) return -1;
        String s = normalise(raw);
        if (s.trim().length() == 0) return -1;
        if (s.matches(".*\\d[.,]\\d.*")) return -1;      // "1.5 hours" is not understood
        Matcher m = PART.matcher(s);
        int total = 0;
        boolean any = false;
        while (m.find()) {
            int n;
            try {
                n = Integer.parseInt(m.group(1));
            } catch (Exception e) {
                continue;
            }
            String unit = m.group(2) == null ? "" : m.group(2);
            if (unit.startsWith("h")) total += n * 3600;
            else if (unit.startsWith("s")) total += n;
            else total += n * 60;
            any = true;
        }
        if (!any) return -1;
        if (total < 10) return -1;
        if (total > 12 * 3600) return -1;
        return total;
    }

    /** "22 minutes", "2 hours", "1 hour and 30 minutes". */
    public static String describe(int seconds) {
        int h = seconds / 3600;
        int m = (seconds % 3600) / 60;
        if (h > 0 && m > 0) return h + (h == 1 ? " hour" : " hours") + " and " + m + (m == 1 ? " minute" : " minutes");
        if (h > 0) return h + (h == 1 ? " hour" : " hours");
        if (m > 0) return m + (m == 1 ? " minute" : " minutes");
        int sec = seconds % 60;
        return sec + (sec == 1 ? " second" : " seconds");
    }

    private static String normalise(String raw) {
        StringBuilder b = new StringBuilder();
        String t = raw.toLowerCase();
        for (int i = 0; i < t.length(); i++) {
            char c = t.charAt(i);
            if (c >= '\u0D66' && c <= '\u0D6F') {
                b.append((char) ('0' + (c - '\u0D66')));
            } else if (c == '\n' || c == '\t') {
                b.append(' ');
            } else {
                b.append(c);
            }
        }
        return b.toString();
    }
}
