package com.musthafa.prayertime;

import java.text.Normalizer;
import java.util.Locale;

/**
 * How a typed place name is compared with the names a place actually has. Kept apart from the
 * asking, so the rule is in one place and can be tried on its own.
 *
 * A name is reduced to what matters for a comparison: lower case, no accents, no punctuation,
 * single spaces. Letters in any script are kept, so a Malayalam name is compared as Malayalam and
 * a place that carries that name matches exactly rather than by sound.
 */
public class PlaceMatch {

    /** An exact match in any script scores 1. A near miss has to be very near to count. */
    public static double nameScore(String q, String name) {
        if (q == null || name == null || q.length() == 0 || name.length() == 0) return 0;
        if (name.equals(q)) return 1.0;
        if (q.length() >= 3 && name.startsWith(q)) return 0.92;
        if (q.length() >= 4 && name.contains(q)) return 0.86;
        if (name.length() >= 4 && q.contains(name)) return 0.84;
        double sim = similarity(q, name);
        return sim >= 0.85 ? sim * 0.9 : 0;
    }

    /** The best of a set of names for the same place, in whatever scripts it has. */
    public static double bestOf(String q, String[] names) {
        double best = 0;
        if (names == null) return 0;
        for (String n : names) {
            double s = nameScore(q, norm(n));
            if (s > best) best = s;
        }
        return best;
    }

    /** The same check against each part of a display name, so "Ajmer, Rajasthan" still matches. */
    public static double displayScore(String q, String display) {
        if (display == null || display.length() == 0) return 0;
        double best = 0;
        for (String part : display.split(",")) {
            double s = nameScore(q, norm(part));
            if (s > best) best = s;
        }
        return best;
    }

    /** A settlement is what he means; a county or a state is a wider answer to the same name. */
    public static double settlementBonus(String type) {
        String t = type == null ? "" : type.toLowerCase(Locale.US);
        if (t.equals("city") || t.equals("town") || t.equals("village") || t.equals("hamlet")
                || t.equals("municipality") || t.equals("locality") || t.equals("suburb")
                || t.equals("neighbourhood") || t.equals("quarter") || t.equals("borough")) {
            return 0.05;
        }
        return 0;
    }

    /** The kinds of answer a prayer time screen can use. A shop or a restaurant is not a place. */
    public static boolean placeLike(String type) {
        String t = type == null ? "" : type.toLowerCase(Locale.US);
        return t.equals("city") || t.equals("town") || t.equals("village") || t.equals("hamlet")
                || t.equals("municipality") || t.equals("administrative") || t.equals("county")
                || t.equals("state") || t.equals("province") || t.equals("region")
                || t.equals("country") || t.equals("district") || t.equals("city_district")
                || t.equals("suburb") || t.equals("neighbourhood") || t.equals("quarter")
                || t.equals("borough") || t.equals("locality") || t.equals("island")
                || t.equals("isolated_dwelling") || t.equals("place");
    }

    /** "Ajmer, Rajasthan, India" rather than the whole comma run a geocoder sends back. */
    public static String shortName(String own, String display) {
        String name = own != null ? own : "";
        if (display == null || display.length() == 0) return name;
        String[] parts = display.split(",");
        if (parts.length >= 3) {
            String out = name.length() > 0 ? name : parts[0].trim();
            return out + ", " + parts[parts.length - 2].trim() + ", " + parts[parts.length - 1].trim();
        }
        return name.length() > 0 ? name : display;
    }

    /**
     * A name reduced to what matters for a comparison: lower case, no accents, no punctuation,
     * single spaces. Letters in any script are kept.
     */
    public static String norm(String s) {
        if (s == null) return "";
        String d = Normalizer.normalize(s, Normalizer.Form.NFD);
        StringBuilder b = new StringBuilder(d.length());
        boolean space = false;
        for (int i = 0; i < d.length(); i++) {
            char ch = d.charAt(i);
            if (Character.getType(ch) == Character.NON_SPACING_MARK) continue;
            if (Character.isLetterOrDigit(ch)) {
                b.append(Character.toLowerCase(ch));
                space = false;
            } else if (!space) {
                b.append(' ');
                space = true;
            }
        }
        return b.toString().trim();
    }

    /** 1.0 when the two are the same, falling to 0 as they differ. */
    public static double similarity(String a, String b) {
        int n = a.length(), m = b.length();
        if (n == 0 || m == 0) return 0;
        if (n > 80 || m > 80) return 0;
        int[] prev = new int[m + 1];
        int[] cur = new int[m + 1];
        for (int j = 0; j <= m; j++) prev[j] = j;
        for (int i = 1; i <= n; i++) {
            cur[0] = i;
            for (int j = 1; j <= m; j++) {
                int cost = a.charAt(i - 1) == b.charAt(j - 1) ? 0 : 1;
                cur[j] = Math.min(Math.min(cur[j - 1] + 1, prev[j] + 1), prev[j - 1] + cost);
            }
            int[] t = prev;
            prev = cur;
            cur = t;
        }
        int dist = prev[m];
        return 1.0 - ((double) dist / Math.max(n, m));
    }
}
