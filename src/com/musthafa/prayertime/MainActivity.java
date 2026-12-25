package com.musthafa.prayertime;

import android.Manifest;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Vibrator;
import android.provider.Settings;
import android.speech.RecognizerIntent;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.TimeZone;

import org.json.JSONObject;

public class MainActivity extends Activity {

    private static final String[] NAME_KEYS = {"fajr", "dhuhr", "asr", "maghrib", "isha"};
    private static final int[] DEFAULTS = {5 * 60, 12 * 60 + 30, 15 * 60 + 45, 18 * 60 + 20, 19 * 60 + 40};
    private static final int SPEECH_REQUEST = 1001;
    private static final int LOC_REQUEST = 9001;
    private Button locationButton;
    private CheckBox autoLocBox;
    private static final int PICK_AUDIO = 1002;

    private final Button[] timeButtons = new Button[5];
    private SharedPreferences prefs;
    private MediaPlayer player;
    private EditText activeInput;
    private AlertDialog dialog;
    private int activeIndex = -1;
    private int speechIndex = -1;
    private int activePickIndex = 0;
    private String activeKey = null;
    private Button activePlayButton = null;
    private Button testButton = null;
    private TextView headerLine;
    private String headerClock = "";
    private String headerNextShown = "";
    private String headerNextSpoken = "";
    private final Handler clockHandler = new Handler(Looper.getMainLooper());
    private final Runnable clockTick = new Runnable() {
        public void run() {
            updateClock();
            updateNext();
            clockHandler.postDelayed(this, 30000);
        }
    };
    private int shownLang = -1;
    private boolean shownDark = false;
    private boolean testActive = false;
    private MediaRecorder recorder = null;
    private File recordFile = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        prefs = getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        shownLang = Lang.index(this);
        shownDark = ThemeMode.isDark(this);
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        if (isPrayerScreen()) {
            buildPrayerTimesScreen(root);
        } else {
            buildMainScreen(root);
        }

        setContentView(scroll);
        refreshAll();
        refreshLocationButton();
        if (!isPrayerScreen()) {
            AlarmScheduler.scheduleAll(this);
            askForPermissions();
            if (prefs.getString("loc_lat", null) != null && !dayString().equals(prefs.getString("loc_day", ""))) {
                applyLocationTimes();
            }
            maybeCheckIp();
        }
    }

    /** True on the prayer times screen, which reuses everything this screen already does. */
    protected boolean isPrayerScreen() {
        return false;
    }

    /** The main screen: the clock line, then one row for everything he can open. */
    private void buildMainScreen(LinearLayout root) {
        headerLine = new TextView(this);
        headerLine.setTextSize(18);
        headerLine.setPadding(0, 0, 0, dp(12));
        headerLine.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_NONE);
        root.addView(headerLine);

        updateClock();
        updateNext();

        Button settingsButton = new Button(this);
        settingsButton.setText("Settings");
        settingsButton.setContentDescription("Settings. Language, theme and about this app.");
        settingsButton.setMinHeight(dp(56));
        settingsButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, SettingsActivity.class));
            }
        });
        root.addView(settingsButton);

        locationButton = new Button(this);
        locationButton.setTextSize(18);
        locationButton.setMinHeight(dp(56));
        locationButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startLocationPicker(); }
        });
        root.addView(locationButton);

        autoLocBox = new CheckBox(this);
        autoLocBox.setText(Loc.t(this, "autoloc"));
        autoLocBox.setTextSize(16);
        autoLocBox.setChecked(prefs.getBoolean("auto_loc", true));
        autoLocBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(CompoundButton b, boolean checked) {
                prefs.edit().putBoolean("auto_loc", checked).commit();
                if (checked) maybeCheckIp();
            }
        });
        root.addView(autoLocBox);

        Button prayerTimes = new Button(this);
        prayerTimes.setText("Prayer Times");
        prayerTimes.setContentDescription("Prayer Times. Opens the five prayer times and the sound of each one.");
        prayerTimes.setMinHeight(dp(56));
        prayerTimes.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, PrayerTimesActivity.class));
            }
        });
        root.addView(prayerTimes);

        Button tasbih = new Button(this);
        tasbih.setText("Tasbih counter");
        tasbih.setContentDescription("Tasbih counter. Opens a counter for dhikr.");
        tasbih.setMinHeight(dp(56));
        tasbih.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, TasbihActivity.class));
            }
        });
        root.addView(tasbih);

        Button duas = new Button(this);
        duas.setText("Duas");
        duas.setContentDescription("Duas. Opens the list of duas.");
        duas.setMinHeight(dp(56));
        duas.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DuaListActivity.class));
            }
        });
        root.addView(duas);

        Button asma = new Button(this);
        asma.setText(Lang.t(this, "asma"));
        asma.setMinHeight(dp(56));
        asma.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AsmaActivity.class));
            }
        });
        root.addView(asma);

        Button reminders = new Button(this);
        reminders.setText("Reminders");
        reminders.setContentDescription("Reminders. Opens the reminders you set before or after a prayer.");
        reminders.setMinHeight(dp(56));
        reminders.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RemindersActivity.class));
            }
        });
        root.addView(reminders);
    }

    /**
     * The five prayer rows, exactly as they were on the main screen, with the heading and a way
     * back. Tapping a prayer opens the same dialog it always did, so nothing about a prayer row
     * changed except where it lives.
     */
    private void buildPrayerTimesScreen(LinearLayout root) {
        TextView title = new TextView(this);
        title.setText("Prayer Times");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, dp(12));
        root.addView(title);

        for (int i = 0; i < 5; i++) {
            final int index = i;

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, dp(8), 0, dp(8));

            Button timeButton = new Button(this);
            timeButton.setTextSize(19);
            timeButton.setMinHeight(dp(68));
            timeButton.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { showPrayerDialog(index); }
            });
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            timeButton.setLayoutParams(tp);
            row.addView(timeButton);

            timeButtons[i] = timeButton;
            root.addView(row);
        }

        Button close = new Button(this);
        close.setText("Close");
        close.setContentDescription("Close prayer times and go back to the main screen");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { finish(); }
        });
        root.addView(close);
    }

    /** The next prayer still to come today, or tomorrow's Fajr once Isha has passed. */
    private void updateNext() {
        try {
            java.util.Calendar now = java.util.Calendar.getInstance();
            int nowMin = now.get(java.util.Calendar.HOUR_OF_DAY) * 60 + now.get(java.util.Calendar.MINUTE);
            int best = -1;
            int bestMin = Integer.MAX_VALUE;
            for (int i = 0; i < 5; i++) {
                int m = minutesFor(i);
                if (m > nowMin && m < bestMin) {
                    bestMin = m;
                    best = i;
                }
            }
            boolean tomorrow = false;
            if (best < 0) {
                best = 0;
                bestMin = minutesFor(0);
                tomorrow = true;
            }
            headerNextShown = "Next: " + pname(best) + " at " + timeText(bestMin) + (tomorrow ? " tomorrow" : "");
            headerNextSpoken = "next " + pname(best) + " at " + timeText(bestMin) + (tomorrow ? " tomorrow" : "");
        } catch (Throwable t) {
            headerNextShown = "Next prayer time is not known yet.";
            headerNextSpoken = "next prayer time is not known yet";
        }
        renderHeader();
    }

    /** The clock and the next prayer written as one text, spoken as one sentence. */
    private void renderHeader() {
        if (headerLine == null) return;
        String clock = headerClock == null ? "" : headerClock;
        String shown = headerNextShown == null ? "" : headerNextShown;
        String spoken = headerNextSpoken == null ? "" : headerNextSpoken;
        String text;
        String desc;
        if (clock.length() == 0 && shown.length() == 0) {
            return;
        } else if (clock.length() == 0) {
            text = shown;
            desc = spoken;
        } else if (shown.length() == 0) {
            text = clock;
            desc = "Current time, " + clock;
        } else {
            text = clock + " | " + shown;
            desc = clock + ", " + spoken;
        }
        headerLine.setText(text);
        headerLine.setContentDescription(desc);
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateClock();
        updateNext();
        clockHandler.removeCallbacks(clockTick);
        clockHandler.postDelayed(clockTick, 30000);
        if (shownLang != Lang.index(this) || shownDark != ThemeMode.isDark(this)) {
            recreate();
        }
    }

    /** The phone's own clock, in the format the phone is set to. */
    private void updateClock() {
        try {
            headerClock = android.text.format.DateFormat.getTimeFormat(this).format(new java.util.Date());
        } catch (Throwable ignored) {
        }
        renderHeader();
    }


    @Override
    protected void onPause() {
        super.onPause();
        clockHandler.removeCallbacks(clockTick);
    }

    private String aboutField(int i) {
        int idx = Lang.index(this);
        if (idx < 0 || idx >= AboutText.T.length) idx = 0;
        if (i < 0 || i >= AboutText.T[idx].length) return "";
        return AboutText.T[idx][i];
    }

    private void showAbout() {
        ScrollView sc = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(12));

        TextView name = new TextView(this);
        name.setText("Accessible Azan Time");
        name.setTextSize(20);
        box.addView(name);

        for (int i = 0; i < 4; i++) {
            TextView t = new TextView(this);
            t.setText(aboutField(i));
            t.setTextSize(16);
            t.setPadding(0, dp(12), 0, 0);
            box.addView(t);
        }

        TextView dev = new TextView(this);
        dev.setText(aboutField(4) + ": Muhammed_musthafarvedappal");
        dev.setTextSize(16);
        dev.setPadding(0, dp(16), 0, 0);
        box.addView(dev);

        Button email = new Button(this);
        email.setText(aboutField(5) + ": muhammedmuthu888@gmail.com");
        email.setMinHeight(dp(56));
        email.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { openEmail(); }
        });
        box.addView(email);

        Button github = new Button(this);
        github.setText(aboutField(6) + ": github.com/muhammedmusthafarvedappal");
        github.setMinHeight(dp(56));
        github.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { openLink("https://github.com/muhammedmusthafarvedappal"); }
        });
        box.addView(github);

        TextView sys = new TextView(this);
        sys.setText("Android 5.0 - Android 17");
        sys.setTextSize(14);
        sys.setPadding(0, dp(12), 0, 0);
        box.addView(sys);

        TextView ver = new TextView(this);
        String shownVersion = UpdateChecker.installedVersion(this);
        ver.setText(aboutField(7) + ": " + (shownVersion.length() == 0 ? "0.1" : shownVersion));
        ver.setTextSize(14);
        ver.setPadding(0, dp(12), 0, 0);
        box.addView(ver);

        sc.addView(box);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setView(sc);
        builder.setPositiveButton(Lang.t(this, "cancel"), null);
        builder.show();
    }

    private void openEmail() {
        try {
            Intent i = new Intent(Intent.ACTION_SENDTO);
            i.setData(Uri.parse("mailto:muhammedmuthu888@gmail.com"));
            i.putExtra(Intent.EXTRA_SUBJECT, "Accessible Azan Time");
            startActivity(i);
        } catch (Exception e) {
            Toast.makeText(this, "muhammedmuthu888@gmail.com", Toast.LENGTH_LONG).show();
        }
    }

    private void openLink(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            Toast.makeText(this, url, Toast.LENGTH_LONG).show();
        }
    }

    private void showLanguageDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(Lang.t(this, "language"));
        builder.setItems(Lang.NAMES, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                prefs.edit().putInt("lang_index", which).commit();
                recreate();
            }
        });
        builder.show();
    }

    private String speechLocale() {
        String c = Lang.code(this);
        if (c.equals("ml")) return "ml-IN";
        if (c.equals("hi")) return "hi-IN";
        if (c.equals("ta")) return "ta-IN";
        if (c.equals("te")) return "te-IN";
        if (c.equals("kn")) return "kn-IN";
        if (c.equals("bn")) return "bn-IN";
        if (c.equals("mr")) return "mr-IN";
        if (c.equals("gu")) return "gu-IN";
        if (c.equals("pa")) return "pa-IN";
        if (c.equals("ur")) return "ur-IN";
        if (c.equals("ar")) return "ar-SA";
        if (c.equals("fa")) return "fa-IR";
        if (c.equals("tr")) return "tr-TR";
        if (c.equals("id")) return "id-ID";
        if (c.equals("fr")) return "fr-FR";
        if (c.equals("es")) return "es-ES";
        if (c.equals("pt")) return "pt-PT";
        if (c.equals("ru")) return "ru-RU";
        return "en-IN";
    }

    private void askForPermissions() {
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                if (checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                    requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 2001);
                }
            }
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                AlarmManager am = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
                if (am != null && !am.canScheduleExactAlarms()) {
                    Intent intent = new Intent(Settings.ACTION_REQUEST_SCHEDULE_EXACT_ALARM);
                    intent.setData(Uri.parse("package:" + getPackageName()));
                    startActivity(intent);
                }
            }
        } catch (Exception e) {
            // the user can still set times without these
        }
    }

    private String pname(int i) {
        return Lang.t(this, NAME_KEYS[i]);
    }

    @Override
    public void onBackPressed() {
        boolean playing = false;
        try {
            playing = player != null && player.isPlaying();
        } catch (Exception e) {
            playing = false;
        }
        if (player != null || playing) {
            try {
                if (player != null) {
                    if (player.isPlaying()) player.stop();
                    player.release();
                }
            } catch (Exception e) {
            }
            player = null;
            resetPlayLabels();
            return;
        }
        super.onBackPressed();
    }

    private String dayString() {
        Calendar c = Calendar.getInstance();
        return c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH);
    }

    private void refreshLocationButton() {
        if (locationButton == null) return;
        String name = prefs.getString("loc_name", "");
        String text = name.length() == 0 ? Loc.t(this, "chooseloc") : Loc.t(this, "loctitle") + ": " + name;
        locationButton.setText(text);
        locationButton.setContentDescription(text);
    }

    private void startLocationPicker() {
        try {
            startActivityForResult(new Intent(this, LocationActivity.class), LOC_REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    private void savePlace(String name, double lat, double lon) {
        prefs.edit()
                .putString("loc_name", name)
                .putString("loc_lat", String.valueOf(lat))
                .putString("loc_lon", String.valueOf(lon))
                .commit();
        refreshLocationButton();
        applyLocationTimes();
    }

    private void applyLocationTimes() {
        String latS = prefs.getString("loc_lat", null);
        String lonS = prefs.getString("loc_lon", null);
        if (latS == null || lonS == null) return;
        double lat, lon;
        try {
            lat = Double.parseDouble(latS);
            lon = Double.parseDouble(lonS);
        } catch (Exception e) {
            return;
        }
        Calendar c = Calendar.getInstance();
        double tz = TimeZone.getDefault().getOffset(c.getTimeInMillis()) / 3600000.0;
        int[] t = PrayerCalc.times(c.get(Calendar.YEAR), c.get(Calendar.MONTH) + 1, c.get(Calendar.DAY_OF_MONTH), lat, lon, tz);
        SharedPreferences.Editor ed = prefs.edit();
        for (int i = 0; i < 5; i++) ed.putInt("minutes_" + i, t[i]);
        ed.putString("loc_day", dayString());
        ed.commit();
        refreshAll();
        AlarmScheduler.scheduleAll(this);
    }
    private void maybeCheckIp() {
        if (!prefs.getBoolean("auto_loc", true)) return;
        long last = prefs.getLong("last_ip", 0L);
        if (System.currentTimeMillis() - last < 86400000L) return;
        prefs.edit().putLong("last_ip", System.currentTimeMillis()).commit();
        new Thread(new Runnable() {
            public void run() {
                try {
                    URL u = new URL("https://ipapi.co/json/");
                    HttpURLConnection con = (HttpURLConnection) u.openConnection();
                    con.setConnectTimeout(8000);
                    con.setReadTimeout(8000);
                    BufferedReader r = new BufferedReader(new InputStreamReader(con.getInputStream(), "UTF-8"));
                    StringBuilder b = new StringBuilder();
                    String line;
                    while ((line = r.readLine()) != null) b.append(line);
                    r.close();
                    JSONObject o = new JSONObject(b.toString());
                    double lat = o.getDouble("latitude");
                    double lon = o.getDouble("longitude");
                    Places.Item it = Places.nearest(MainActivity.this, lat, lon);
                    if (it == null) return;
                    final Places.Item found = it;
                    runOnUiThread(new Runnable() {
                        public void run() {
                            savePlace(found.full(), found.lat, found.lon);
                        }
                    });
                } catch (Exception e) {
                }
            }
        }).start();
    }
    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }

    private int minutesFor(int i) {
        return prefs.getInt("minutes_" + i, DEFAULTS[i]);
    }

    private String soundKeyFor(int i) {
        return prefs.getString("soundkey_" + i, "mute");
    }

    private String timeText(int minutes) {
        int h = minutes / 60;
        int m = minutes % 60;
        String suffix = h < 12 ? "AM" : "PM";
        int h12 = h % 12;
        if (h12 == 0) h12 = 12;
        String mm = m < 10 ? "0" + m : String.valueOf(m);
        return h12 + ":" + mm + " " + suffix;
    }

    private void refreshAll() {
        for (int i = 0; i < 5; i++) {
            if (timeButtons[i] == null) continue;
            String t = timeText(minutesFor(i));
            timeButtons[i].setText(pname(i) + ", " + t);
            timeButtons[i].setContentDescription(pname(i) + ", " + t);
            String label = AdhanStore.labelFor(this, soundKeyFor(i));
            timeButtons[i].setContentDescription(pname(i) + ", " + t + ", " + Lang.t(this, "sound") + ": " + label);
        }
    }

    private void showPrayerDialog(final int index) {
        String label = AdhanStore.labelFor(this, soundKeyFor(index));
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(pname(index) + ", " + timeText(minutesFor(index)));
        builder.setItems(new String[]{Lang.t(this, "changetime"), Lang.t(this, "sound") + ": " + label}, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                if (which == 0) {
                    showTimeDialog(index);
                } else {
                    showSoundDialog(index);
                }
            }
        });
        builder.setNegativeButton(Lang.t(this, "cancel"), null);
        builder.show();
    }

    private void showTimeDialog(final int index) {
        activeIndex = index;

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(4));

        TextView label = new TextView(this);
        label.setText(pname(index) + " - " + timeText(minutesFor(index)));
        label.setTextSize(16);
        box.addView(label);

        Button speak = new Button(this);
        speak.setText(Lang.t(this, "saytime"));
        speak.setMinHeight(dp(64));
        speak.setContentDescription(pname(index) + " " + Lang.t(this, "saytime"));
        speak.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { listenForTime(); }
        });
        box.addView(speak);

        Button type = new Button(this);
        type.setText(Lang.t(this, "typeinstead"));
        type.setMinHeight(dp(56));
        type.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { showTypeDialog(index); }
        });
        box.addView(type);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(pname(index) + " " + timeText(minutesFor(index)));
        builder.setView(box);
        builder.setNegativeButton(Lang.t(this, "cancel"), null);
        dialog = builder.show();
        dialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            public void onDismiss(DialogInterface d) { activeInput = null; }
        });
    }

    private void showTypeDialog(final int index) {
        activeIndex = index;

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(4));

        TextView label = new TextView(this);
        label.setText(pname(index) + " - " + Lang.t(this, "typeinstead"));
        label.setTextSize(16);
        box.addView(label);

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setText(timeText(minutesFor(index)));
        input.setTextSize(20);
        input.setContentDescription(pname(index));
        box.addView(input);
        activeInput = input;

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(pname(index));
        builder.setView(box);
        builder.setPositiveButton(Lang.t(this, "save"), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) { saveTypedTime(index, input.getText().toString()); }
        });
        builder.setNegativeButton(Lang.t(this, "cancel"), null);
        dialog = builder.show();
    }

    private void listenForTime() {
        speechIndex = activeIndex;
        try {
            Intent intent = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE, speechLocale());
            intent.putExtra(RecognizerIntent.EXTRA_PROMPT, "Say the time, for example five thirty two PM");
            startActivityForResult(intent, SPEECH_REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, "Voice input is not available on this phone. Tap Type instead.", Toast.LENGTH_LONG).show();
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == LOC_REQUEST && resultCode == RESULT_OK && data != null) {
            String nm = data.getStringExtra("name");
            savePlace(nm == null ? "" : nm, data.getDoubleExtra("lat", 0), data.getDoubleExtra("lon", 0));
            return;
        }
        if (requestCode == PICK_AUDIO && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri uri = data.getData();
            String nm = displayNameOf(uri);
            String key = AdhanStore.add(this, uri, nm);
            if (key != null) {
                applySound(activePickIndex, key);
                Toast.makeText(this, AdhanStore.labelFor(this, key), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Could not add that file.", Toast.LENGTH_LONG).show();
            }
            return;
        }
        if (requestCode == SPEECH_REQUEST && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) {
                String spoken = results.get(0);
                int parsed = parseTime(spoken);
                if (parsed >= 0 && speechIndex >= 0) {
                    int doneIndex = speechIndex;
                    prefs.edit().putInt("minutes_" + doneIndex, parsed).commit();
                    refreshAll();
                    AlarmScheduler.scheduleAll(this);
                    Toast.makeText(this, pname(doneIndex) + " " + timeText(parsed), Toast.LENGTH_SHORT).show();
                    if (dialog != null && dialog.isShowing()) dialog.dismiss();
                    showPrayerDialog(doneIndex);
                } else {
                    Toast.makeText(this, "I heard " + spoken + " but could not read a time. Try again, or tap Type instead.", Toast.LENGTH_LONG).show();
                }
            }
        }
        speechIndex = -1;
    }

    private void saveTypedTime(int index, String text) {
        int parsed = parseTime(text);
        if (parsed < 0) {
            Toast.makeText(this, "I could not read that time. Try something like 5:00 AM or 17:30.", Toast.LENGTH_LONG).show();
            return;
        }
        prefs.edit().putInt("minutes_" + index, parsed).commit();
        refreshAll();
        AlarmScheduler.scheduleAll(this);
        Toast.makeText(this, pname(index) + " " + timeText(parsed), Toast.LENGTH_SHORT).show();
    }

    private int parseSpokenTime(String raw) {
        String t = raw.toLowerCase().replace("-", " ").replace(",", " ").replace(".", " ");
        t = t.replace("a m", "am").replace("p m", "pm");
        boolean pm = t.contains("pm");
        boolean am = t.contains("am");
        t = t.replace("pm", " ").replace("am", " ").replace("o'clock", " ").replace("oclock", " ");
        t = t.replace("sharp", " ").replace("hours", " ").replace("hour", " ");

        String[] words = t.trim().split("\\s+");
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        int pendingTens = -1;
        for (String w : words) {
            if (w.isEmpty()) continue;
            if (w.matches("\\d+")) {
                numbers.add(Integer.parseInt(w));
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
            if (pendingTens > 0) {
                numbers.add(pendingTens);
                pendingTens = -1;
            }
            numbers.add(v);
        }
        if (pendingTens > 0) numbers.add(pendingTens);
        if (numbers.isEmpty() || numbers.size() > 2) return -1;

        int hour = numbers.get(0);
        int minute = numbers.size() > 1 ? numbers.get(1) : 0;
        if (pm && hour < 12) hour += 12;
        if (am && hour == 12) hour = 0;
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) return -1;
        return hour * 60 + minute;
    }

    private int wordValue(String w) {
        if (w.equals("zero") || w.equals("oh") || w.equals("o")) return 0;
        if (w.equals("one")) return 1;
        if (w.equals("two")) return 2;
        if (w.equals("three")) return 3;
        if (w.equals("four")) return 4;
        if (w.equals("five")) return 5;
        if (w.equals("six")) return 6;
        if (w.equals("seven")) return 7;
        if (w.equals("eight")) return 8;
        if (w.equals("nine")) return 9;
        if (w.equals("ten")) return 10;
        if (w.equals("eleven")) return 11;
        if (w.equals("twelve")) return 12;
        if (w.equals("thirteen")) return 13;
        if (w.equals("fourteen")) return 14;
        if (w.equals("fifteen")) return 15;
        if (w.equals("sixteen")) return 16;
        if (w.equals("seventeen")) return 17;
        if (w.equals("eighteen")) return 18;
        if (w.equals("nineteen")) return 19;
        if (w.equals("twenty")) return 20;
        if (w.equals("thirty")) return 30;
        if (w.equals("forty")) return 40;
        if (w.equals("fifty")) return 50;
        return -1;
    }

    private int parseTime(String raw) {
        if (raw == null) return -1;
        int fromWords = parseSpokenTime(raw);
        if (fromWords >= 0) return fromWords;
        String t = raw.trim().toLowerCase();
        t = t.replace("a.m.", "am").replace("p.m.", "pm");
        t = t.replace("o'clock", "");
        t = t.replace(".", ":").replace(" ", "");

        boolean pm = t.contains("pm");
        boolean am = t.contains("am");
        t = t.replace("pm", "").replace("am", "");
        if (t.isEmpty()) return -1;

        int hour = -1;
        int minute = 0;
        if (t.contains(":")) {
            String[] parts = t.split(":");
            if (parts.length != 2) return -1;
            try {
                hour = Integer.parseInt(parts[0]);
                minute = Integer.parseInt(parts[1]);
            } catch (NumberFormatException e) {
                return -1;
            }
        } else {
            try {
                if (t.length() <= 2) {
                    hour = Integer.parseInt(t);
                } else if (t.length() == 3) {
                    hour = Integer.parseInt(t.substring(0, 1));
                    minute = Integer.parseInt(t.substring(1));
                } else if (t.length() == 4) {
                    hour = Integer.parseInt(t.substring(0, 2));
                    minute = Integer.parseInt(t.substring(2));
                } else {
                    return -1;
                }
            } catch (NumberFormatException e) {
                return -1;
            }
        }

        if (pm && hour < 12) hour += 12;
        if (am && hour == 12) hour = 0;
        if (hour < 0 || hour > 23 || minute < 0 || minute > 59) return -1;
        return hour * 60 + minute;
    }

    private void showSoundDialog(final int index) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(pname(index) + " - " + Lang.t(this, "sound"));
        builder.setItems(new String[]{Lang.t(this, "mute"), Lang.t(this, "vibrate"), Lang.t(this, "adhan")}, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                if (which == 0) {
                    applySound(index, "mute");
                } else if (which == 1) {
                    applySound(index, "vibrate");
                } else {
                    // Every prayer asks Sunni or Shia first, Fajr included.
                    showGroupDialog(index);
                }
            }
        });
        builder.show();
    }

    private void showGroupDialog(final int index) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(Lang.t(this, "style"));
        builder.setItems(new String[]{Lang.t(this, "sunni"), Lang.t(this, "shia")}, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                if (which == 0) {
                    // Sunni: its own Fajr list, and the general list for the other prayers.
                    String[] keys = index == 0 ? AdhanCatalog.FAJR_SUNNI_KEYS : AdhanCatalog.SUNNI_KEYS;
                    String title = index == 0
                            ? Lang.t(MainActivity.this, "fajradhan") + ", " + Lang.t(MainActivity.this, "sunni")
                            : Lang.t(MainActivity.this, "sunniadhan");
                    showKeyList(index, keys, title);
                } else {
                    // Shia: one list for every prayer, Fajr included, because the Shia adhan for
                    // Fajr is the same adhan.
                    showKeyList(index, AdhanCatalog.SHIA_KEYS, Lang.t(MainActivity.this, "shiaadhan"));
                }
            }
        });
        builder.show();
    }

    private void showKeyList(final int index, final String[] keys, String title) {
        ScrollView sc = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(8), dp(8), dp(8), dp(8));

        int counter = 0;
        for (int k = 0; k < keys.length; k++) {
            String label;
            if (AdhanCatalog.isNumbered(keys[k])) {
                counter++;
                label = AdhanCatalog.isNamed(keys[k]) ? AdhanCatalog.labelFor(keys[k]) : String.valueOf(counter);
            } else {
                label = AdhanCatalog.labelFor(keys[k]);
            }
            box.addView(adhanRow(index, keys[k], label));
        }
        int n = AdhanStore.count(this);
        for (int u = 0; u < n; u++) {
            box.addView(adhanRow(index, AdhanStore.key(u), AdhanStore.labelFor(this, AdhanStore.key(u))));
        }

        Button add = new Button(this);
        add.setText(previewField(3));
        add.setMinHeight(dp(56));
        add.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { pickAudio(index); }
        });
        box.addView(add);

        final Button rec = new Button(this);
        rec.setText(previewField(4));
        rec.setMinHeight(dp(56));
        rec.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { toggleRecord(index, rec); }
        });
        box.addView(rec);

        sc.addView(box);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(title);
        builder.setView(sc);
        builder.setNegativeButton(Lang.t(this, "cancel"), null);
        dialog = builder.show();
    }

    private View adhanRow(final int index, final String key, String label) {
        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(0, dp(8), 0, dp(8));

        LinearLayout top = new LinearLayout(this);
        top.setOrientation(LinearLayout.HORIZONTAL);

        TextView name = new TextView(this);
        name.setText(label);
        name.setTextSize(16);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        name.setLayoutParams(np);
        top.addView(name);

        if (AdhanStore.isUserKey(key)) {
            Button del = new Button(this);
            del.setText(previewField(6));
            del.setMinHeight(dp(48));
            del.setContentDescription(label + " " + previewField(6));
            del.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { confirmDelete(key); }
            });
            top.addView(del);
        }
        col.addView(top);

        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.HORIZONTAL);

        final Button play = new Button(this);
        play.setText(previewField(0));
        play.setMinHeight(dp(52));
        play.setContentDescription(label + " " + previewField(0));
        play.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { togglePlay(key, play); }
        });
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        play.setLayoutParams(pp);
        bottom.addView(play);

        Button setDefault = new Button(this);
        setDefault.setText(previewField(2));
        setDefault.setMinHeight(dp(52));
        setDefault.setContentDescription(label + " " + previewField(2));
        setDefault.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                applySound(index, key);
                if (dialog != null && dialog.isShowing()) dialog.dismiss();
                showGroupDialog(index);
            }
        });
        LinearLayout.LayoutParams sp2 = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.2f);
        sp2.leftMargin = dp(6);
        setDefault.setLayoutParams(sp2);
        bottom.addView(setDefault);

        col.addView(bottom);
        return col;
    }

    private void confirmDelete(final String key) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(AdhanStore.labelFor(this, key));
        b.setMessage(previewField(6) + "?");
        b.setPositiveButton(previewField(6), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                AdhanStore.remove(MainActivity.this, key);
                if (dialog != null && dialog.isShowing()) dialog.dismiss();
                Toast.makeText(MainActivity.this, previewField(6), Toast.LENGTH_SHORT).show();
            }
        });
        b.setNegativeButton(Lang.t(this, "cancel"), null);
        b.show();
    }

    private void toggleRecord(final int index, final Button b) {
        if (recorder != null) {
            stopRecording(index, b);
            return;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, 2002);
                Toast.makeText(this, previewField(4), Toast.LENGTH_LONG).show();
                return;
            }
        }
        try {
            File dir = new File(getFilesDir(), "adhans");
            if (!dir.exists()) dir.mkdirs();
            recordFile = new File(dir, "rec_" + System.currentTimeMillis() + ".m4a");
            recorder = new MediaRecorder();
            recorder.setAudioSource(MediaRecorder.AudioSource.MIC);
            recorder.setOutputFormat(MediaRecorder.OutputFormat.MPEG_4);
            recorder.setAudioEncoder(MediaRecorder.AudioEncoder.AAC);
            recorder.setAudioEncodingBitRate(64000);
            recorder.setAudioSamplingRate(44100);
            recorder.setOutputFile(recordFile.getAbsolutePath());
            recorder.prepare();
            recorder.start();
            b.setText(previewField(5));
        } catch (Exception e) {
            if (recorder != null) {
                try { recorder.release(); } catch (Exception x) { }
                recorder = null;
            }
            Toast.makeText(this, "Could not record.", Toast.LENGTH_LONG).show();
        }
    }

    private void stopRecording(int index, Button b) {
        try {
            if (recorder != null) {
                recorder.stop();
                recorder.release();
                recorder = null;
            }
        } catch (Exception e) {
            try { if (recorder != null) recorder.release(); } catch (Exception x) { }
            recorder = null;
            Toast.makeText(this, "Could not record.", Toast.LENGTH_LONG).show();
            return;
        }
        b.setText(previewField(4));
        String key = null;
        if (recordFile != null && recordFile.exists() && recordFile.length() > 2000) {
            key = AdhanStore.addFromFile(this, recordFile, AdhanStore.recordingName(this));
        }
        if (key != null) {
            applySound(index, key);
            if (dialog != null && dialog.isShowing()) dialog.dismiss();
            Toast.makeText(this, AdhanStore.labelFor(this, key), Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Could not record.", Toast.LENGTH_LONG).show();
        }
    }

    private void togglePlay(String key, Button button) {
        boolean sameKey = key.equals(activeKey);
        boolean playing = false;
        try {
            playing = sameKey && player != null && player.isPlaying();
        } catch (Exception e) {
            playing = false;
        }
        if (playing) {
            try { player.pause(); } catch (Exception e) { }
            button.setText(previewField(0));
            return;
        }
        if (sameKey && player != null) {
            try { player.start(); } catch (Exception e) { }
            button.setText(previewField(1));
            return;
        }
        if (activePlayButton != null && activePlayButton != button) {
            activePlayButton.setText(previewField(0));
        }
        activeKey = key;
        activePlayButton = button;
        button.setText(previewField(1));
        startKey(key);
    }

    private void startKey(String key) {
        try {
            if (player != null) {
                player.release();
                player = null;
            }
            if (AdhanStore.isUserKey(key)) {
                int i = AdhanStore.indexOf(key);
                String path = AdhanStore.path(this, i);
                if (path == null) return;
                player = new MediaPlayer();
                player.setDataSource(path);
                player.prepare();
                applyPreviewVolume();
                player.start();
            } else {
                int res = AdhanCatalog.resFor(key);
                if (res == 0) return;
                player = MediaPlayer.create(this, res);
                if (player != null) {
                    applyPreviewVolume();
                    player.start();
                }
            }
            if (player != null) {
                player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    public void onCompletion(MediaPlayer mp) { resetPlayLabels(); }
                });
            }
        } catch (Exception e) {
            Toast.makeText(this, "Could not play the sound.", Toast.LENGTH_SHORT).show();
        }
    }

    private void resetPlayLabels() {
        testActive = false;
        if (testButton != null) testButton.setText(Lang.t(this, "test"));
        if (activePlayButton != null) activePlayButton.setText(previewField(0));
        activePlayButton = null;
        activeKey = null;
    }

    private void pickAudio(final int index) {
        activePickIndex = index;
        try {
            Intent i = new Intent(Intent.ACTION_GET_CONTENT);
            i.setType("audio/*");
            i.addCategory(Intent.CATEGORY_OPENABLE);
            startActivityForResult(Intent.createChooser(i, previewField(3)), PICK_AUDIO);
        } catch (Exception e) {
            Toast.makeText(this, "No file picker on this phone.", Toast.LENGTH_LONG).show();
        }
    }

    private String displayNameOf(Uri uri) {
        try {
            android.database.Cursor c = getContentResolver().query(uri, null, null, null, null);
            if (c != null) {
                int idx = c.getColumnIndex(android.provider.OpenableColumns.DISPLAY_NAME);
                if (c.moveToFirst() && idx >= 0) {
                    String n = c.getString(idx);
                    c.close();
                    return n;
                }
                c.close();
            }
        } catch (Exception e) {
        }
        return null;
    }

    private String previewField(int i) {
        int idx = Lang.index(this);
        if (idx < 0 || idx >= PreviewText.T.length) idx = 0;
        if (i < 0 || i >= PreviewText.T[idx].length) return "";
        return PreviewText.T[idx][i];
    }

    private void startSample(int resId) {
        try {
            if (player != null) {
                player.release();
                player = null;
            }
            player = MediaPlayer.create(this, resId);
            if (player != null) {
                applyPreviewVolume();
                player.start();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Could not play the sound.", Toast.LENGTH_SHORT).show();
        }
    }

    private void stopSample() {
        try {
            if (player != null) {
                if (player.isPlaying()) player.pause();
                player.seekTo(0);
            }
        } catch (Exception e) {
        }
    }

    private void showPreviewDialog(final int index, final String key) {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(4));

        final Button play = new Button(this);
        play.setText(previewField(1));
        play.setMinHeight(dp(64));
        box.addView(play);

        Button setDefault = new Button(this);
        setDefault.setText(previewField(2));
        setDefault.setMinHeight(dp(64));
        box.addView(setDefault);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(AdhanCatalog.labelFor(key));
        builder.setView(box);
        builder.setNegativeButton(Lang.t(this, "cancel"), null);
        final AlertDialog d = builder.show();

        play.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                boolean playing = false;
                try {
                    playing = player != null && player.isPlaying();
                } catch (Exception e) {
                    playing = false;
                }
                if (playing) {
                    player.pause();
                    play.setText(previewField(0));
                } else if (player != null) {
                    player.start();
                    play.setText(previewField(1));
                } else {
                    startSample(AdhanCatalog.resFor(key));
                    play.setText(previewField(1));
                }
            }
        });

        setDefault.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                applySound(index, key);
                d.dismiss();
            }
        });

        startSample(AdhanCatalog.resFor(key));
        play.setText(previewField(1));

        d.setOnDismissListener(new DialogInterface.OnDismissListener() {
            public void onDismiss(DialogInterface x) {
                if (player != null) {
                    try { player.release(); } catch (Exception e) { }
                    player = null;
                }
            }
        });
    }

    private void applySound(int index, String key) {
        prefs.edit().putString("soundkey_" + index, key).commit();
        refreshAll();
        AlarmScheduler.scheduleAll(this);
        if (key.equals("vibrate")) {
            vibrate();
        }
        Toast.makeText(this, pname(index) + " - " + AdhanStore.labelFor(this, key), Toast.LENGTH_SHORT).show();
    }

    private void toggleTest() {
        boolean playing = false;
        try {
            playing = player != null && player.isPlaying();
        } catch (Exception e) {
            playing = false;
        }
        if (playing) {
            try { player.pause(); } catch (Exception e) { }
            if (testButton != null) testButton.setText(previewField(0));
            return;
        }
        if (player != null && testActive) {
            try { player.start(); } catch (Exception e) { }
            if (testButton != null) testButton.setText(previewField(1));
            return;
        }
        String key = soundKeyFor(0);
        if (key.equals("mute")) key = "makkah_fajr";
        if (key.equals("vibrate")) {
            vibrate();
            return;
        }
        if (activePlayButton != null) {
            activePlayButton.setText(previewField(0));
            activePlayButton = null;
            activeKey = null;
        }
        startKey(key);
        testActive = true;
        if (testButton != null) testButton.setText(previewField(1));
    }

    private void testAdhan() {
        String key = soundKeyFor(0);
        if (key.equals("mute")) {
            key = "sunni_1";
        }
        if (key.equals("vibrate")) {
            vibrate();
            return;
        }
        startKey(key);
    }

    private void vibrate() {
        Vibrator v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        if (v != null && v.hasVibrator()) {
            v.vibrate(ThemeMode.vibrationPattern(this), -1);
        }
    }

    private void playSample(int resId) {
        try {
            if (player != null) {
                player.release();
            }
            player = MediaPlayer.create(this, resId);
            if (player != null) {
                applyPreviewVolume();
                player.start();
            }
        } catch (Exception e) {
            Toast.makeText(this, "Could not play the sound.", Toast.LENGTH_SHORT).show();
        }
    }

    /** The adhan volume from Settings, applied to the previews in this screen as well. */
    private void applyPreviewVolume() {
        try {
            if (player == null) return;
            float v = ThemeMode.adhanVolume(this) / 100f;
            player.setVolume(v, v);
        } catch (Throwable ignored) {
        }
    }

    @Override
    protected void onDestroy() {
        if (player != null) {
            player.release();
            player = null;
        }
        super.onDestroy();
    }
}
