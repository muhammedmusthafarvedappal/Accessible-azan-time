package com.musthafa.prayertime;

import android.content.Context;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class Places {

    public static class Item {
        public String name;
        public double lat, lon;
        public String country, state, district;
        public Item(String name, double lat, double lon) { this.name = name; this.lat = lat; this.lon = lon; }
        public String full() {
            StringBuilder b = new StringBuilder(name);
            if (district != null && district.length() > 0) b.append(", ").append(district);
            if (state != null && state.length() > 0) b.append(", ").append(state);
            if (country != null && country.length() > 0) b.append(", ").append(country);
            return b.toString();
        }
    }

    private static JSONArray countries = null;

    public static synchronized void load(Context c) {
        if (countries != null) return;
        try {
            BufferedReader r = new BufferedReader(new InputStreamReader(c.getAssets().open("locations.json"), "UTF-8"));
            StringBuilder b = new StringBuilder();
            String line;
            while ((line = r.readLine()) != null) b.append(line);
            r.close();
            countries = new JSONObject(b.toString()).getJSONArray("c");
        } catch (Exception e) {
            countries = new JSONArray();
        }
    }

    public static List<String> countryNames(Context c) {
        load(c);
        List<String> out = new ArrayList<String>();
        for (int i = 0; i < countries.length(); i++) {
            try { out.add(countries.getJSONObject(i).getString("n")); } catch (Exception e) {}
        }
        return out;
    }

    public static List<String> stateNames(Context c, String country) {
        load(c);
        List<String> out = new ArrayList<String>();
        JSONObject co = findCountry(country);
        if (co == null) return out;
        JSONArray ss = co.optJSONArray("s");
        for (int i = 0; ss != null && i < ss.length(); i++) {
            try { out.add(ss.getJSONObject(i).getString("n")); } catch (Exception e) {}
        }
        return out;
    }

    public static List<String> districtNames(Context c, String country, String state) {
        load(c);
        List<String> out = new ArrayList<String>();
        JSONObject st = findState(country, state);
        if (st == null) return out;
        JSONArray ds = st.optJSONArray("d");
        for (int i = 0; ds != null && i < ds.length(); i++) {
            try { out.add(ds.getJSONObject(i).getString("n")); } catch (Exception e) {}
        }
        return out;
    }

    public static List<Item> places(Context c, String country, String state, String district) {
        load(c);
        List<Item> out = new ArrayList<Item>();
        JSONObject st = findState(country, state);
        if (st == null) return out;
        JSONArray arr = null;
        if (district != null) {
            JSONArray ds = st.optJSONArray("d");
            for (int i = 0; ds != null && i < ds.length(); i++) {
                try {
                    JSONObject d = ds.getJSONObject(i);
                    if (d.getString("n").equals(district)) {
                        arr = d.optJSONArray("p");
                        Item head = new Item(d.getString("n"), d.getDouble("lat"), d.getDouble("lon"));
                        head.country = country; head.state = state;
                        out.add(head);
                        break;
                    }
                } catch (Exception e) {}
            }
        } else {
            arr = st.optJSONArray("p");
        }
        for (int i = 0; arr != null && i < arr.length(); i++) {
            try {
                JSONArray p = arr.getJSONArray(i);
                Item it = new Item(p.getString(0), p.getDouble(1), p.getDouble(2));
                it.country = country; it.state = state; it.district = district;
                out.add(it);
            } catch (Exception e) {}
        }
        return out;
    }

    public static List<Item> searchAll(Context c, String q, int limit) {
        load(c);
        List<Item> out = new ArrayList<Item>();
        String s = q == null ? "" : q.trim().toLowerCase();
        if (s.length() < 2) return out;
        for (int i = 0; i < countries.length() && out.size() < limit; i++) {
            try {
                JSONObject co = countries.getJSONObject(i);
                String cn = co.getString("n");
                JSONArray ss = co.optJSONArray("s");
                for (int j = 0; ss != null && j < ss.length() && out.size() < limit; j++) {
                    JSONObject st = ss.getJSONObject(j);
                    String sn = st.getString("n");
                    JSONArray ds = st.optJSONArray("d");
                    if (ds != null) {
                        for (int k = 0; k < ds.length() && out.size() < limit; k++) {
                            JSONObject d = ds.getJSONObject(k);
                            String dn = d.getString("n");
                            JSONArray ps = d.optJSONArray("p");
                            for (int m = 0; ps != null && m < ps.length() && out.size() < limit; m++) {
                                JSONArray p = ps.getJSONArray(m);
                                if (p.getString(0).toLowerCase().contains(s)) {
                                    Item it = new Item(p.getString(0), p.getDouble(1), p.getDouble(2));
                                    it.country = cn; it.state = sn; it.district = dn;
                                    out.add(it);
                                }
                            }
                        }
                    } else {
                        JSONArray ps = st.optJSONArray("p");
                        for (int m = 0; ps != null && m < ps.length() && out.size() < limit; m++) {
                            JSONArray p = ps.getJSONArray(m);
                            if (p.getString(0).toLowerCase().contains(s)) {
                                Item it = new Item(p.getString(0), p.getDouble(1), p.getDouble(2));
                                it.country = cn; it.state = sn;
                                out.add(it);
                            }
                        }
                    }
                }
            } catch (Exception e) {}
        }
        return out;
    }

    public static Item nearest(Context c, double lat, double lon) {
        load(c);
        Item best = null;
        double bd = Double.MAX_VALUE;
        for (int i = 0; i < countries.length(); i++) {
            try {
                JSONObject co = countries.getJSONObject(i);
                String cn = co.getString("n");
                JSONArray ss = co.optJSONArray("s");
                for (int j = 0; ss != null && j < ss.length(); j++) {
                    JSONObject st = ss.getJSONObject(j);
                    String sn = st.getString("n");
                    JSONArray ds = st.optJSONArray("d");
                    if (ds != null) {
                        for (int k = 0; k < ds.length(); k++) {
                            JSONObject d = ds.getJSONObject(k);
                            JSONArray ps = d.optJSONArray("p");
                            for (int m = 0; ps != null && m < ps.length(); m++) {
                                JSONArray p = ps.getJSONArray(m);
                                double dd = dist(lat, lon, p.getDouble(1), p.getDouble(2));
                                if (dd < bd) {
                                    bd = dd;
                                    best = new Item(p.getString(0), p.getDouble(1), p.getDouble(2));
                                    best.country = cn; best.state = sn; best.district = d.getString("n");
                                }
                            }
                        }
                    } else {
                        JSONArray ps = st.optJSONArray("p");
                        for (int m = 0; ps != null && m < ps.length(); m++) {
                            JSONArray p = ps.getJSONArray(m);
                            double dd = dist(lat, lon, p.getDouble(1), p.getDouble(2));
                            if (dd < bd) {
                                bd = dd;
                                best = new Item(p.getString(0), p.getDouble(1), p.getDouble(2));
                                best.country = cn; best.state = sn;
                            }
                        }
                    }
                }
            } catch (Exception e) {}
        }
        return best;
    }

    private static double dist(double a, double b, double c, double d) {
        double dLat = Math.toRadians(c - a), dLon = Math.toRadians(d - b);
        double x = Math.sin(dLat / 2) * Math.sin(dLat / 2) + Math.cos(Math.toRadians(a)) * Math.cos(Math.toRadians(c)) * Math.sin(dLon / 2) * Math.sin(dLon / 2);
        return 2 * Math.atan2(Math.sqrt(x), Math.sqrt(1 - x));
    }

    private static JSONObject findCountry(String name) {
        for (int i = 0; i < countries.length(); i++) {
            try { JSONObject o = countries.getJSONObject(i); if (o.getString("n").equals(name)) return o; } catch (Exception e) {}
        }
        return null;
    }

    private static JSONObject findState(String country, String state) {
        JSONObject co = findCountry(country);
        if (co == null) return null;
        JSONArray ss = co.optJSONArray("s");
        for (int i = 0; ss != null && i < ss.length(); i++) {
            try { JSONObject o = ss.getJSONObject(i); if (o.getString("n").equals(state)) return o; } catch (Exception e) {}
        }
        return null;
    }
}
