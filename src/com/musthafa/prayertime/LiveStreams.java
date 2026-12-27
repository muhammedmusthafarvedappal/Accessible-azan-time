package com.musthafa.prayertime;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * The live streams of the Saudi Broadcasting Authority's two channels: the Qur'an channel, which
 * carries Makkah, and the Sunnah channel, which carries Madinah.
 *
 * Nothing is pinned to one address. Each city has a short list of the addresses the broadcaster
 * publishes for it, and every time the player opens it asks each one in turn for its playlist and
 * plays the first that answers. When a channel moves or a server retires an address, the list
 * still finds a working one, and a dead address only costs a few seconds.
 */
public class LiveStreams {

    public static final String MAKKAH = "makkah";
    public static final String MADINAH = "madinah";

    /** The addresses for the Qur'an channel, which shows Makkah. */
    private static final String[] MAKKAH_URLS = {
            "https://cdn-globecast.akamaized.net/live/eds/saudi_quran/hls_roku/index.m3u8",
            "http://m.live.net.sa:1935/live/quran/playlist.m3u8",
            "http://m.live.net.sa:1935/live/quran/gmswf.m3u8"
    };

    /** The addresses for the Sunnah channel, which shows Madinah. */
    private static final String[] MADINAH_URLS = {
            "https://cdn-globecast.akamaized.net/live/eds/saudi_sunnah/hls_roku/index.m3u8",
            "http://m.live.net.sa:1935/live/sunnah/playlist.m3u8",
            "http://m.live.net.sa:1935/live/sunnah/gmswf.m3u8"
    };

    public static String cityName(String city) {
        return MADINAH.equals(city) ? "Madinah" : "Makkah";
    }

    public static String channelName(String city) {
        return MADINAH.equals(city) ? "Sunnah TV" : "Qur'an TV";
    }

    /** The first address that answers with a playlist right now, or null if none does. */
    public static String resolve(String city) {
        String[] list = MADINAH.equals(city) ? MADINAH_URLS : MAKKAH_URLS;
        for (int i = 0; i < list.length; i++) {
            if (answers(list[i])) return list[i];
        }
        return null;
    }

    /** True when the address answers now with a live playlist, which is what the player needs. */
    private static boolean answers(String url) {
        HttpURLConnection con = null;
        try {
            con = (HttpURLConnection) new URL(url).openConnection();
            con.setConnectTimeout(6000);
            con.setReadTimeout(6000);
            con.setInstanceFollowRedirects(true);
            con.setRequestProperty("User-Agent", "AccessibleAzanTime/0.1");
            if (con.getResponseCode() != 200) return false;
            BufferedReader r = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
            String first = r.readLine();
            r.close();
            return first != null && first.trim().startsWith("#EXTM3U");
        } catch (Exception e) {
            return false;
        } finally {
            if (con != null) {
                try {
                    con.disconnect();
                } catch (Exception ignored) {
                }
            }
        }
    }
}
