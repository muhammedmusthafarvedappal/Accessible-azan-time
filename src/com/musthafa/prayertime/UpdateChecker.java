package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Log;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Looks up the newest release of this app on GitHub and compares it with the installed version.
 *
 * Nothing here throws, and nothing here blames the user's connection unless the system says there
 * is no network. Every attempt is written to the log with the URL, the network state, the HTTP
 * status and the exception, so a failure can be read rather than guessed at.
 */
public class UpdateChecker {

    public static final String REPO = "muhammedmusthafarvedappal/Accessible-azan-time";
    private static final String API = "https://api.github.com/repos/muhammedmusthafarvedappal/Accessible-azan-time/releases/latest";
    private static final String TAG = "AzanUpdate";

    public static final class Result {
        public final boolean ok;
        public final boolean newer;
        public final String version;
        /** The release page, for reading about it. */
        public final String url;
        /** The app file itself inside that release, ready to download. Empty when it has none. */
        public final String apkUrl;
        public final String message;

        Result(boolean ok, boolean newer, String version, String url, String message) {
            this(ok, newer, version, url, "", message);
        }

        Result(boolean ok, boolean newer, String version, String url, String apkUrl, String message) {
            this.ok = ok;
            this.newer = newer;
            this.version = version;
            this.url = url;
            this.apkUrl = apkUrl == null ? "" : apkUrl;
            this.message = message;
        }
    }

    public static String installedVersion(Context ctx) {
        try {
            PackageInfo info = ctx.getPackageManager().getPackageInfo(ctx.getPackageName(), 0);
            if (info.versionName != null && info.versionName.length() > 0) {
                return info.versionName;
            }
        } catch (Throwable ignored) {
        }
        return "";
    }

    /** True only when Android itself reports an active network that claims internet access. */
    public static boolean hasNetwork(Context c) {
        try {
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) {
                return true; // cannot tell, so do not blame the connection
            }
            if (Build.VERSION.SDK_INT >= 23) {
                Network n = cm.getActiveNetwork();
                if (n == null) {
                    return false;
                }
                NetworkCapabilities caps = cm.getNetworkCapabilities(n);
                return caps != null && caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET);
            }
            NetworkInfo info = cm.getActiveNetworkInfo();
            return info != null && info.isConnected();
        } catch (Throwable t) {
            return true;
        }
    }

    private static String networkState(Context c) {
        try {
            ConnectivityManager cm = (ConnectivityManager) c.getSystemService(Context.CONNECTIVITY_SERVICE);
            if (cm == null) return "unknown";
            if (Build.VERSION.SDK_INT >= 23) {
                Network n = cm.getActiveNetwork();
                if (n == null) return "no active network";
                NetworkCapabilities caps = cm.getNetworkCapabilities(n);
                if (caps == null) return "active network, capabilities unknown";
                StringBuilder sb = new StringBuilder("active network");
                if (caps.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) sb.append(" wifi");
                if (caps.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) sb.append(" cellular");
                if (caps.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) sb.append(" ethernet");
                sb.append(caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) ? ", internet" : ", no internet capability");
                sb.append(caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_VALIDATED) ? ", validated" : ", not validated");
                return sb.toString();
            }
            NetworkInfo info = cm.getActiveNetworkInfo();
            return info == null ? "no active network" : "active " + info.getTypeName();
        } catch (Throwable t) {
            return "unknown: " + t;
        }
    }

    /** Keeps the last attempt for the log, and writes it to logcat as well. */
    private static void record(Context c, String line) {
        Log.d(TAG, line);
        try {
            SharedPreferences p = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
            p.edit().putString("update_last", line).commit();
        } catch (Throwable ignored) {
        }
    }

    /** Runs the whole check. Call this on a background thread. */
    public static Result check(Context ctx) {
        String installed = installedVersion(ctx);
        String net = networkState(ctx);
        boolean online = hasNetwork(ctx);
        record(ctx, "update check start: url=" + API + " network=" + net + " installed=" + installed);

        if (!online) {
            record(ctx, "update check: no network, stopped before connecting");
            return new Result(false, false, "", "",
                    "Could not check for updates. This phone is not connected to the internet right now.");
        }

        HttpURLConnection conn = null;
        BufferedReader reader = null;
        int status = -1;
        try {
            URL url = new URL(API);
            conn = (HttpURLConnection) url.openConnection();
            conn.setConnectTimeout(8000);
            conn.setReadTimeout(8000);
            conn.setRequestMethod("GET");
            conn.setInstanceFollowRedirects(true);
            conn.setRequestProperty("Accept", "application/vnd.github+json");
            conn.setRequestProperty("User-Agent", "AccessibleAzanTime");
            status = conn.getResponseCode();
            record(ctx, "update check: http " + status + " network=" + net);
            if (status == 404) {
                return new Result(true, false, "", "", "There is no release to check against yet.");
            }
            if (status == 403) {
                String remaining = conn.getHeaderField("X-RateLimit-Remaining");
                record(ctx, "update check: 403, rate limit remaining=" + remaining);
                return new Result(false, false, "", "",
                        "GitHub is not answering the update check right now. It allows only a few checks in a short time, "
                                + "so please try again later.");
            }
            if (status != 200) {
                return new Result(false, false, "", "",
                        "GitHub answered the update check with " + status + ". Please try again later.");
            }
            reader = new BufferedReader(new InputStreamReader(conn.getInputStream(), "UTF-8"));
            StringBuilder sb = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            if (sb.length() == 0) {
                record(ctx, "update check: empty answer from GitHub");
                return new Result(false, false, "", "",
                        "GitHub sent an empty answer to the update check. Please try again later.");
            }
            JSONObject json = new JSONObject(sb.toString());
            String tag = json.optString("tag_name", "");
            String page = json.optString("html_url", "");
            String apk = apkAsset(json);
            if (tag.length() == 0 && json.optString("name", "").length() == 0) {
                record(ctx, "update check: no tag_name and no name in the answer");
                return new Result(false, false, "", "",
                        "The update check could not read a version from GitHub. Please try again later.");
            }
            // The version the release names, and its tag: take the higher of the two, so a release
            // titled 0.3 but tagged V0.2 still counts as 0.3.
            String tagVersion = cleanVersion(tag);
            String nameVersion = cleanVersion(json.optString("name", ""));
            String releaseVersion = tagVersion;
            if (nameVersion.length() > 0 && compare(nameVersion, tagVersion) > 0) {
                releaseVersion = nameVersion;
            }
            if (page.length() == 0) {
                page = "https://github.com/" + REPO + "/releases";
            }
            if (releaseVersion.length() == 0) {
                // The release names no readable version. Do not guess: offer the file and let the
                // download check the app's own versionCode before anything is installed.
                String shown = tag.length() > 0 ? tag : json.optString("name", "");
                record(ctx, "update check: version not readable, tag=" + tag + " name=" + shown + " apk=" + apk);
                if (apk.length() == 0) {
                    return new Result(true, true, shown, page, "",
                            "There is a release, but its version could not be read and it has no app file to download.");
                }
                return new Result(true, true, shown, page, apk,
                        "There is a release, but its version could not be read. The app will check the downloaded file before anything is installed.");
            }
            record(ctx, "update check: tag=" + tag + " name=" + json.optString("name", "")
                    + " version=" + releaseVersion + " apk=" + apk);
            if (compare(releaseVersion, installed) > 0) {
                if (apk.length() == 0) {
                    return new Result(true, true, releaseVersion, page, "",
                            "Version " + releaseVersion + " is available, but that release has no app file to download.");
                }
                return new Result(true, true, releaseVersion, page, apk,
                        "Version " + releaseVersion + " is available. You have " + installed + ".");
            }
            return new Result(true, false, "", "",
                    "You have the newest version, " + (installed.length() == 0 ? "0.2" : installed) + ".");
        } catch (java.net.UnknownHostException e) {
            record(ctx, "update check failed: UnknownHostException " + e.getMessage() + " network=" + net + " http=" + status);
            return new Result(false, false, "", "",
                    "Could not reach GitHub. The address could not be looked up, which is usually the network or a filter on it.");
        } catch (java.net.SocketTimeoutException e) {
            record(ctx, "update check failed: SocketTimeoutException " + e.getMessage() + " network=" + net);
            return new Result(false, false, "", "", "The update check took too long. Please try again later.");
        } catch (javax.net.ssl.SSLException e) {
            record(ctx, "update check failed: SSLException " + e);
            return new Result(false, false, "", "",
                    "Could not reach GitHub securely: " + e.getClass().getSimpleName() + ".");
        } catch (SecurityException e) {
            record(ctx, "update check failed: SecurityException " + e);
            return new Result(false, false, "", "",
                    "The app is not allowed to use the internet: " + e.getMessage() + ".");
        } catch (Throwable t) {
            record(ctx, "update check failed: " + t.getClass().getName() + ": " + t.getMessage()
                    + " network=" + net + " http=" + status);
            return new Result(false, false, "", "",
                    "Could not reach GitHub: " + t.getClass().getSimpleName()
                            + (t.getMessage() == null ? "" : ", " + t.getMessage()) + ".");
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (Exception ignored) {
            }
            if (conn != null) conn.disconnect();
        }
    }

    /**
     * The address of the app file inside a release: the first asset whose name ends in .apk.
     * Empty when the release carries no app file.
     */
    public static String apkAsset(JSONObject release) {
        try {
            org.json.JSONArray assets = release.optJSONArray("assets");
            if (assets == null) return "";
            String fallback = "";
            for (int i = 0; i < assets.length(); i++) {
                JSONObject a = assets.optJSONObject(i);
                if (a == null) continue;
                String name = a.optString("name", "");
                String type = a.optString("content_type", "");
                String url = a.optString("browser_download_url", "");
                if (url.length() == 0) continue;
                if (name.toLowerCase(java.util.Locale.US).endsWith(".apk")) {
                    return url;
                }
                if (fallback.length() == 0 && type.indexOf("android.package-archive") >= 0) {
                    fallback = url;
                }
            }
            return fallback;
        } catch (Throwable t) {
            return "";
        }
    }

    /**
     * The version out of a tag or a release name: a leading V or v is dropped and anything that is
     * not a digit or a dot is skipped, so "V0.2" and "v0.2" and "Release 0.2" all give "0.2".
     * Empty when the text holds no number at all.
     */
    public static String cleanVersion(String tag) {
        if (tag == null) return "";
        String s = tag.trim();
        while (s.length() > 0 && (s.charAt(0) == 'V' || s.charAt(0) == 'v')) {
            s = s.substring(1).trim();
        }
        int i = 0;
        while (i < s.length() && !Character.isDigit(s.charAt(i))) i++;
        s = s.substring(i);
        StringBuilder out = new StringBuilder();
        for (int k = 0; k < s.length(); k++) {
            char c = s.charAt(k);
            if (Character.isDigit(c) || c == '.') {
                out.append(c);
            } else {
                break;
            }
        }
        return out.toString();
    }

    /**
     * Compares two versions number by number, so 0.10 is newer than 0.9 and not older as a plain
     * string comparison would have it. A missing part counts as zero, so 0.2 and 0.2.0 are equal.
     */
    public static int compare(String a, String b) {
        String[] pa = (a == null || a.length() == 0 ? "0" : a).split("\\.");
        String[] pb = (b == null || b.length() == 0 ? "0" : b).split("\\.");
        int n = Math.max(pa.length, pb.length);
        for (int i = 0; i < n; i++) {
            int va = i < pa.length ? toInt(pa[i]) : 0;
            int vb = i < pb.length ? toInt(pb[i]) : 0;
            if (va > vb) return 1;
            if (va < vb) return -1;
        }
        return 0;
    }

    private static int toInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Throwable t) {
            return 0;
        }
    }
}
