package com.musthafa.prayertime;

import android.content.Context;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * The places of the world, offline, in the four steps he walks them: country, then state or
 * province, then district, then the place itself.
 *
 * The places come from GeoNames' cities15000 (CC BY 4.0): every city, town and place in the world
 * over fifteen thousand people, with its country, its state or province and its population. The
 * names of the countries and of the states come from the same place. The districts come from the
 * app's own list, because GeoNames has no district step; a country or state without districts shows
 * its places straight away, so the walk is never four steps for the sake of it.
 *
 * India comes first in the countries, everything else alphabetical. States are alphabetical. Places
 * are by population, biggest first, so the big ones come first and the small ones are still there.
 * The towns he uses every day - the Malappuram district towns and the rest of Kerala - are put at
 * the top of their own district, in the order the app already had them.
 */
public class CityTree {

    public static class Entry {
        public final String name;
        public final String country;   // country code
        public final String admin1;    // state or province code, may be empty
        public final double lat;
        public final double lon;
        public final int population;

        Entry(String name, String country, String admin1, double lat, double lon, int population) {
            this.name = name;
            this.country = country;
            this.admin1 = admin1;
            this.lat = lat;
            this.lon = lon;
            this.population = population;
        }

        public String label(String countryName, String stateName) {
            StringBuilder b = new StringBuilder(name);
            if (stateName != null && stateName.length() > 0
                    && !PlaceMatch.norm(stateName).equals(PlaceMatch.norm(name))) {
                b.append(", ").append(stateName);
            }
            if (countryName != null && countryName.length() > 0) b.append(", ").append(countryName);
            return b.toString();
        }
    }

    private static boolean loaded = false;
    private static final List<Entry> all = new ArrayList<Entry>();
    private static final Map<String, String> countryNames = new LinkedHashMap<String, String>();
    private static final Map<String, String> admin1Names = new LinkedHashMap<String, String>();

    public static synchronized void load(Context c) {
        if (loaded) return;
        loaded = true;
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(
                    c.getAssets().open("geonames_countries.txt"), "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                String[] f = line.split("\\|");
                if (f.length >= 2) countryNames.put(f[0], f[1]);
            }
            r.close();
        } catch (Exception e) { }
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(
                    c.getAssets().open("geonames_admin1.txt"), "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                String[] f = line.split("\\|");
                if (f.length >= 2) admin1Names.put(f[0], f[1]);
            }
            r.close();
        } catch (Exception e) { }
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(
                    c.getAssets().open("geonames_cities.txt"), "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) {
                String[] f = line.split("\\|");
                if (f.length < 6) continue;
                try {
                    all.add(new Entry(f[0], f[1], f[2], Double.parseDouble(f[3]),
                            Double.parseDouble(f[4]), Integer.parseInt(f[5])));
                } catch (Exception e) { }
            }
            r.close();
        } catch (Exception e) { }
    }

    public static String countryName(String code) {
        String n = countryNames.get(code);
        return n == null ? code : n;
    }

    public static String stateName(String country, String admin1) {
        if (admin1 == null || admin1.length() == 0) return "";
        String n = admin1Names.get(country + "." + admin1);
        return n == null ? admin1 : n;
    }

    /** Every country that has places in the list: India first, then alphabetical. */
    public static List<String> countries(Context c) {
        load(c);
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        for (Entry e : all) {
            Integer n = counts.get(e.country);
            counts.put(e.country, n == null ? 1 : n + 1);
        }
        List<String> codes = new ArrayList<String>(counts.keySet());
        Collections.sort(codes, new Comparator<String>() {
            public int compare(String a, String b) {
                if (a.equals("IN")) return -1;
                if (b.equals("IN")) return 1;
                return countryName(a).compareToIgnoreCase(countryName(b));
            }
        });
        return codes;
    }

    public static int countryCount(Context c, String code) {
        load(c);
        int n = 0;
        for (Entry e : all) if (e.country.equals(code)) n++;
        return n;
    }

    /** The states and provinces of a country, alphabetical, with how many places each holds. */
    public static List<String[]> states(Context c, String country) {
        load(c);
        Map<String, Integer> counts = new LinkedHashMap<String, Integer>();
        for (Entry e : all) {
            if (!e.country.equals(country)) continue;
            String key = e.admin1 == null ? "" : e.admin1;
            Integer n = counts.get(key);
            counts.put(key, n == null ? 1 : n + 1);
        }
        List<String> codes = new ArrayList<String>(counts.keySet());
        Collections.sort(codes, new Comparator<String>() {
            public int compare(String a, String b) {
                return stateName(country, a).compareToIgnoreCase(stateName(country, b));
            }
        });
        List<String[]> out = new ArrayList<String[]>();
        for (String code : codes) {
            out.add(new String[] {code, stateName(country, code), String.valueOf(counts.get(code))});
        }
        return out;
    }

    /** The places of one state, biggest first. */
    public static List<Entry> places(Context c, String country, String admin1) {
        load(c);
        List<Entry> out = new ArrayList<Entry>();
        for (Entry e : all) {
            if (!e.country.equals(country)) continue;
            String key = e.admin1 == null ? "" : e.admin1;
            if (!key.equals(admin1 == null ? "" : admin1)) continue;
            out.add(e);
        }
        Collections.sort(out, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) { return b.population - a.population; }
        });
        return out;
    }

    /**
     * The places of a state within a radius of a point, biggest first. GeoNames has no district
     * step, so a district is drawn as the places that sit around its own towns.
     */
    public static List<Entry> placesNear(Context c, String country, String admin1,
                                         double lat, double lon, double km) {
        load(c);
        List<Entry> out = new ArrayList<Entry>();
        for (Entry e : all) {
            if (!e.country.equals(country)) continue;
            String key = e.admin1 == null ? "" : e.admin1;
            if (!key.equals(admin1 == null ? "" : admin1)) continue;
            if (distanceKm(lat, lon, e.lat, e.lon) <= km) out.add(e);
        }
        Collections.sort(out, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) { return b.population - a.population; }
        });
        return out;
    }

    private static double distanceKm(double lat1, double lon1, double lat2, double lon2) {
        double dLat = (lat2 - lat1) * 111.0;
        double dLon = (lon2 - lon1) * 111.0 * Math.cos(Math.toRadians((lat1 + lat2) / 2));
        return Math.sqrt(dLat * dLat + dLon * dLon);
    }

    /** The state or province that holds a place of this name in this country, or "". */
    public static String stateOf(Context c, String name, String countryName) {
        load(c);
        String n = PlaceMatch.norm(name);
        for (Entry e : all) {
            if (!PlaceMatch.norm(e.name).equals(n)) continue;
            if (!countryName(e.country).equalsIgnoreCase(countryName)) continue;
            return stateName(e.country, e.admin1);
        }
        return "";
    }

    /** The biggest places of a state whose name starts with what he typed, biggest first. */
    public static List<Entry> search(Context c, String query, int limit) {
        load(c);
        String q = PlaceMatch.norm(query);
        List<Entry> out = new ArrayList<Entry>();
        if (q.length() < 2) return out;
        for (Entry e : all) {
            if (PlaceMatch.nameScore(q, PlaceMatch.norm(e.name)) >= 0.92) out.add(e);
        }
        Collections.sort(out, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) { return b.population - a.population; }
        });
        if (out.size() > limit) return new ArrayList<Entry>(out.subList(0, limit));
        return out;
    }

    /** The whole list, for the search that jumps straight to a place by name. */
    public static List<Entry> searchEverywhere(Context c, String query, int limit) {
        load(c);
        String q = PlaceMatch.norm(query);
        List<Entry> out = new ArrayList<Entry>();
        if (q.length() < 3) return out;
        for (Entry e : all) {
            double s = PlaceMatch.nameScore(q, PlaceMatch.norm(e.name));
            if (s >= 0.86) out.add(e);
        }
        Collections.sort(out, new Comparator<Entry>() {
            public int compare(Entry a, Entry b) {
                double sa = PlaceMatch.nameScore(q, PlaceMatch.norm(a.name));
                double sb = PlaceMatch.nameScore(q, PlaceMatch.norm(b.name));
                if (Math.abs(sa - sb) > 0.001) return sa > sb ? -1 : 1;
                return b.population - a.population;
            }
        });
        if (out.size() > limit) return new ArrayList<Entry>(out.subList(0, limit));
        return out;
    }
}
