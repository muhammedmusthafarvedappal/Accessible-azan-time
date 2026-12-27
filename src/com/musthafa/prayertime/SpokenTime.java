package com.musthafa.prayertime;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Reads a time out of what he said: Malayalam or English words, Malayalam or English digits, and
 * the Malayalam day-parts that say which half of the day it is.
 *
 * read() gives one of three answers:
 *   a number of minutes after midnight, when it is sure;
 *   AMBIGUOUS, when it read an hour and a minute but nothing said morning or evening;
 *   NONE, when it could not read a time at all.
 * Nothing is ever saved on an AMBIGUOUS reading: the screen asks instead.
 *
 * What it understands
 *   Hours and minutes as words: ഒന്ന്, രണ്ട്, മൂന്ന്, നാല്, അഞ്ച്, ആറ്, ഏഴ്, എട്ട്, ഒമ്പത്,
 *   പത്ത്, പതിനൊന്ന്, പന്ത്രണ്ട്, ഇരുപത്, മുപ്പത്, നാൽപ്പത്, അമ്പത്, and the compounds
 *   ഇരുപത്തിയഞ്ച്, മുപ്പത്തിരണ്ട്, നാൽപ്പത്തഞ്ച്, അമ്പത്തിയൊന്ന് and the rest, written as one
 *   word or as two (മുപ്പത്തി രണ്ട്).
 *   Malayalam digits ൦ to ൯ and English digits, with or without a colon.
 *   The day-parts: രാവിലെ, പുലർച്ചെ, കാലത്ത് (morning), ഉച്ചയ്ക്ക്, ഉച്ച കഴിഞ്ഞ് (noon and
 *   after), വൈകുന്നേരം, വൈകിട്ട് (evening), രാത്രി (night), അർദ്ധരാത്രി (midnight), and the
 *   English am, pm, morning, afternoon, evening, night, midnight.
 *   മണി and മണിക്ക് (o'clock) are ignored, so "രാവിലെ അഞ്ച് മണി" is five in the morning.
 */
public class SpokenTime {

    /** It read an hour and a minute but nothing said morning or evening, so it will not guess. */
    public static final int AMBIGUOUS = -2;
    /** It could not read a time at all. */
    public static final int NONE = -1;

    private static final int NONE_DAY = 0;
    private static final int AM = 1;
    private static final int PM = 2;
    private static final int NIGHT = 3;
    private static final int MIDNIGHT = 4;

    private static final HashMap<String, Integer> WORDS = new HashMap<String, Integer>();

    static {
        // English
        put(0, "zero", "oh", "o");
        put(1, "one");
        put(2, "two");
        put(3, "three");
        put(4, "four");
        put(5, "five");
        put(6, "six");
        put(7, "seven");
        put(8, "eight");
        put(9, "nine");
        put(10, "ten");
        put(11, "eleven");
        put(12, "twelve");
        put(13, "thirteen");
        put(14, "fourteen");
        put(15, "fifteen");
        put(16, "sixteen");
        put(17, "seventeen");
        put(18, "eighteen");
        put(19, "nineteen");
        put(20, "twenty");
        put(30, "thirty");
        put(40, "forty");
        put(50, "fifty");

        // Malayalam, the forms he would actually say, with the little endings that come with them
        put(1, "ഒന്ന്", "ഒന്നു", "ഒരു", "ഒന്നാം");
        put(2, "രണ്ട്", "രണ്ടു", "രണ്ടാം");
        put(3, "മൂന്ന്", "മൂന്നു", "മൂന്നാം");
        put(4, "നാല്", "നാലു", "നാലാം");
        put(5, "അഞ്ച്", "അഞ്ചു", "അഞ്ചാം");
        put(6, "ആറ്", "ആറു", "ആറാം");
        put(7, "ഏഴ്", "ഏഴു", "ഏഴാം");
        put(8, "എട്ട്", "എട്ടു", "എട്ടാം");
        put(9, "ഒമ്പത്", "ഒമ്പതു", "ഒൻപത്", "ഒൻപതു");
        put(10, "പത്ത്", "പത്തു", "പത്താം");
        put(11, "പതിനൊന്ന്", "പതിനൊന്നു");
        put(12, "പന്ത്രണ്ട്", "പന്ത്രണ്ടു");
        put(13, "പതിമൂന്ന്", "പതിമൂന്നു");
        put(14, "പതിനാല്", "പതിനാലു");
        put(15, "പതിനഞ്ച്", "പതിനഞ്ചു");
        put(16, "പതിനാറ്", "പതിനാറു");
        put(17, "പതിനേഴ്", "പതിനേഴു");
        put(18, "പതിനെട്ട്", "പതിനെട്ടു");
        put(19, "പത്തൊമ്പത്", "പത്തൊൻപത്", "പത്തൊമ്പതു");
        put(20, "ഇരുപത്", "ഇരുപതു", "ഇരുപത്ത്", "ഇരുപത്തി", "ഇരുപതി");
        put(30, "മുപ്പത്", "മുപ്പതു", "മുപ്പത്ത്", "മുപ്പത്തി", "മുപ്പതി");
        put(40, "നാൽപ്പത്", "നാൽപത്", "നാല്പത്", "നാല്പ്പത്", "നാൽപ്പത്തി", "നാൽപത്തി", "നാല്പത്തി", "നാല്പ്പത്തി");
        put(50, "അമ്പത്", "അമ്പതു", "അമ്പത്തി", "അമ്പതി");
        put(60, "അറുപത്", "അറുപതു");
    }

    private static void put(int value, String... words) {
        for (String w : words) WORDS.put(w, value);
    }

    /**
     * The tens as they are written at the front of a compound, longest first so മുപ്പത്തി is tried
     * before മുപ്പത്ത.
     */
    private static final String[][] TENS_PREFIX = {
            {"ഇരുപത്തി", "20"}, {"ഇരുപത്ത", "20"}, {"ഇരുപതി", "20"}, {"ഇരുപത", "20"},
            {"മുപ്പത്തി", "30"}, {"മുപ്പത്ത", "30"}, {"മുപ്പതി", "30"}, {"മുപ്പത", "30"},
            {"നാൽപ്പത്തി", "40"}, {"നാൽപ്പത്ത", "40"}, {"നാൽപത്തി", "40"}, {"നാൽപത്ത", "40"},
            {"നാല്പത്തി", "40"}, {"നാല്പത്ത", "40"}, {"നാല്പ്പത്തി", "40"}, {"നാല്പ്പത്ത", "40"},
            {"അമ്പത്തി", "50"}, {"അമ്പത്ത", "50"}, {"അമ്പതി", "50"}, {"അമ്പത", "50"}
    };

    /**
     * The unit at the end of a compound, in the shape it takes there. മുപ്പത്തിയഞ്ച് loses the
     * first letter of അഞ്ച്, and മുപ്പത്തഞ്ച് loses it and the യ as well, so both shapes are here.
     */
    private static final HashMap<String, Integer> UNITS = new HashMap<String, Integer>();

    static {
        unit(1, "ഒന്ന്", "ൊന്ന്", "ഒന്നു", "ൊന്നു");
        unit(2, "രണ്ട്", "രണ്ടു");
        unit(3, "മൂന്ന്", "മൂന്നു");
        unit(4, "നാല്", "നാലു");
        unit(5, "അഞ്ച്", "ഞ്ച്", "അഞ്ചു", "ഞ്ചു");
        unit(6, "ആറ്", "റ്", "ആറു", "റു");
        unit(7, "ഏഴ്", "ഴ്", "ഏഴു", "ഴു");
        unit(8, "എട്ട്", "ട്ട്", "എട്ടു", "ട്ടു");
        unit(9, "ഒമ്പത്", "ൊമ്പത്", "ഒൻപത്", "ൊൻപത്", "ഒമ്പതു", "ൊമ്പതു");
    }

    private static void unit(int value, String... words) {
        for (String w : words) UNITS.put(w, value);
    }

    private static final String[] AM_WORDS = {
            "രാവിലെ", "രാവിലത്തെ", "പുലർച്ചെ", "പുലര്‍ച്ചെ", "പുലർച്ച", "കാലത്ത്", "കാലെ",
            "am", "a.m", "morning", "early"
    };

    private static final String[] PM_WORDS = {
            "ഉച്ച കഴിഞ്ഞ്", "ഉച്ചകഴിഞ്ഞ്", "ഉച്ചയ്ക്ക്", "ഉച്ചയ്ക്കു", "ഉച്ചയോടെ",
            "വൈകുന്നേരം", "വൈകിട്ട്", "വൈകുന്നേരത്തെ",
            "pm", "p.m", "afternoon", "evening"
    };

    private static final String[] NIGHT_WORDS = {"രാത്രി", "രാത്രിയിൽ", "night"};
    private static final String[] MIDNIGHT_WORDS = {"അർദ്ധരാത്രി", "അര്‍ദ്ധരാത്രി", "midnight"};

    private static final String[] NOISE = {
            "മണി", "മണിക്ക്", "മണിക്കൂർ", "സമയം", "ഓ", "ക്ലോക്ക്",
            "o'clock", "oclock", "sharp", "hours", "hour", "at", "the", "is", "it", "its"
    };

    private static final String ML_DIGITS = "൦൧൨൩൪൫൬൭൮൯";

    private static final class Parts {
        int hour = -1;
        int minute = 0;
        int daypart = NONE_DAY;
        boolean explicit24 = false;
        boolean minuteGiven = false;
    }

    /** The whole reading, or NONE, or AMBIGUOUS. */
    public static int read(String raw) {
        Parts p = parse(raw);
        if (p == null) return NONE;
        if (p.daypart == NONE_DAY && !p.explicit24) return AMBIGUOUS;
        return p.hour * 60 + p.minute;
    }

    /**
     * The best reading it can make, for filling the box so he can correct it. When nothing says
     * morning or evening, the half of the day nearest to nearMinutes is taken, so a Fajr time
     * guessed at five comes out in the morning and an Isha time guessed at seven in the evening.
     */
    public static int guess(String raw, int nearMinutes) {
        Parts p = parse(raw);
        if (p == null) return -1;
        if (p.daypart != NONE_DAY || p.explicit24) return p.hour * 60 + p.minute;
        int hour = p.hour;
        if (hour == 0) hour = 12;
        if (hour > 12) return hour * 60 + p.minute;
        int am = hour * 60 + p.minute;
        int pm = (hour + 12) * 60 + p.minute;
        return distance(am, nearMinutes) <= distance(pm, nearMinutes) ? am : pm;
    }

    private static int distance(int a, int b) {
        int d = Math.abs(a - b);
        return d > 720 ? 1440 - d : d;
    }

    private static Parts parse(String raw) {
        if (raw == null) return null;
        String s = raw.trim().toLowerCase();
        if (s.length() == 0) return null;
        s = s.replace('\u200c', ' ').replace('\u200d', ' ');

        Parts p = new Parts();

        // Which half of the day, before the noise is taken out, because some of these are phrases.
        for (String w : MIDNIGHT_WORDS) {
            if (s.contains(w)) { p.daypart = MIDNIGHT; break; }
        }
        if (p.daypart == NONE_DAY) {
            for (String w : NIGHT_WORDS) {
                if (s.contains(w)) { p.daypart = NIGHT; break; }
            }
        }
        if (p.daypart == NONE_DAY) {
            for (String w : PM_WORDS) {
                if (s.contains(w)) { p.daypart = PM; break; }
            }
        }
        if (p.daypart == NONE_DAY) {
            for (String w : AM_WORDS) {
                if (s.contains(w)) { p.daypart = AM; break; }
            }
        }

        // Malayalam digits become English ones, and the separators between an hour and a minute
        // become spaces so both come out as plain numbers.
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            int d = ML_DIGITS.indexOf(c);
            if (d >= 0) b.append((char) ('0' + d));
            else if (c == ':' || c == '.' || c == ',' || c == '-') b.append(' ');
            else b.append(c);
        }
        s = b.toString();
        s = s.replace("a m", "am").replace("p m", "pm");
        for (String w : NOISE) s = s.replace(w, " ");
        for (String w : AM_WORDS) s = s.replace(w, " ");
        for (String w : PM_WORDS) s = s.replace(w, " ");
        for (String w : NIGHT_WORDS) s = s.replace(w, " ");
        for (String w : MIDNIGHT_WORDS) s = s.replace(w, " ");
        s = s.replace("am", " ").replace("pm", " ");

        ArrayList<Integer> numbers = new ArrayList<Integer>();
        int pendingTens = -1;
        for (String w : s.trim().split("\\s+")) {
            if (w.length() == 0) continue;
            if (w.matches("\\d+")) {
                int v = -1;
                try { v = Integer.parseInt(w); } catch (Exception e) { v = -1; }
                if (v < 0) continue;
                if (pendingTens > 0 && v > 0 && v < 10) {
                    numbers.add(pendingTens + v);
                    pendingTens = -1;
                    continue;
                }
                if (pendingTens > 0) { numbers.add(pendingTens); pendingTens = -1; }
                numbers.add(v);
                continue;
            }
            int v = wordValue(w);
            if (v < 0) continue;
            if (v >= 20 && v % 10 == 0 && v <= 50) {
                pendingTens = v;
                continue;
            }
            if (pendingTens > 0 && v > 0 && v < 10) {
                numbers.add(pendingTens + v);
                pendingTens = -1;
                continue;
            }
            if (pendingTens > 0) { numbers.add(pendingTens); pendingTens = -1; }
            numbers.add(v);
        }
        if (pendingTens > 0) numbers.add(pendingTens);

        // അർദ്ധരാത്രി on its own is midnight.
        if (numbers.isEmpty()) {
            if (p.daypart == MIDNIGHT) { p.hour = 0; p.minute = 0; return p; }
            return null;
        }

        if (numbers.size() == 1) {
            int n = numbers.get(0);
            if (n >= 100 && n <= 2359 && n % 100 < 60) {
                p.hour = n / 100;
                p.minute = n % 100;
                p.minuteGiven = true;
                p.explicit24 = true;
                return finish(p);
            }
            if (n < 0 || n > 23) return null;
            p.hour = n;
            if (n >= 13 || n == 0) p.explicit24 = true;
            return finish(p);
        }

        if (numbers.size() == 2) {
            int h = numbers.get(0);
            int m = numbers.get(1);
            if (h < 0 || h > 23 || m < 0 || m > 59) return null;
            p.hour = h;
            p.minute = m;
            p.minuteGiven = true;
            if (h >= 13 || h == 0) p.explicit24 = true;
            return finish(p);
        }

        // Three numbers: "five oh five" is five past five.
        if (numbers.size() == 3 && numbers.get(1) == 0) {
            int h = numbers.get(0);
            int m = numbers.get(2);
            if (h < 0 || h > 23 || m < 0 || m > 59) return null;
            p.hour = h;
            p.minute = m;
            p.minuteGiven = true;
            if (h >= 13 || h == 0) p.explicit24 = true;
            return finish(p);
        }

        return null;
    }

    private static Parts finish(Parts p) {
        if (p.hour < 0 || p.hour > 23 || p.minute < 0 || p.minute > 59) return null;
        if (p.daypart == AM) {
            if (p.hour == 12) p.hour = 0;
            else if (p.hour > 12) return null;
        } else if (p.daypart == PM) {
            if (p.hour < 12) p.hour += 12;
        } else if (p.daypart == NIGHT) {
            if (p.hour == 12) p.hour = 0;
            else if (p.hour >= 5 && p.hour < 12) p.hour += 12;
            // one to four at night are already the small hours of the morning
        } else if (p.daypart == MIDNIGHT) {
            if (p.hour == 12) p.hour = 0;
            else if (p.hour > 0 && p.hour < 12) return null;
        }
        if (p.hour < 0 || p.hour > 23) return null;
        return p;
    }

    private static int wordValue(String w) {
        Integer direct = WORDS.get(w);
        if (direct != null) return direct.intValue();
        // ഇരുപത്തിയഞ്ച് and the like: a ten and a unit written as one word.
        for (int i = 0; i < TENS_PREFIX.length; i++) {
            String prefix = TENS_PREFIX[i][0];
            if (!w.startsWith(prefix) || w.length() <= prefix.length()) continue;
            String rest = w.substring(prefix.length());
            if (rest.startsWith("യ")) rest = rest.substring(1);
            Integer unit = UNITS.get(rest);
            if (unit == null) unit = WORDS.get(rest);
            if (unit != null && unit.intValue() > 0 && unit.intValue() < 10) {
                return Integer.parseInt(TENS_PREFIX[i][1]) + unit.intValue();
            }
        }
        return -1;
    }
}
