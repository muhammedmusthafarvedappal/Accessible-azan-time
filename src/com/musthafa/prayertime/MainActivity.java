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

    private final Button[] timeButtons = new Button[6];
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
            if (prefs.getString("loc_lat", null) != null && !dayString().equals(prefs.getString("loc_day", ""))) {
                applyLocationTimes();
            }
            updateClock();
            updateNext();
            clockHandler.postDelayed(this, 30000);
        }
    };
    private int shownLang = -1;
    private boolean shownDark = false;
    private int shownScale = 1;
    private boolean testActive = false;
    private MediaRecorder recorder = null;
    private File recordFile = null;
    private SoundPicker soundPicker = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        prefs = getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        shownLang = Lang.index(this);
        shownDark = ThemeMode.isDark(this);
        shownScale = Ui.scaleIndex(this);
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
        Ui.polish(this);
        // Once, after the "Adhan: Played out loud / As a notification" row was removed: whatever it
        // held is carried into the per-prayer sound and the notification choice.
        PlaceUse.carryOldAdhanMode(this);
        refreshAll();
        refreshLocationButton();
        // The greeting is only for a fresh open of the app, never for coming back from a screen.
        if (!isPrayerScreen() && savedInstanceState == null) {
            showGreeting(root);
        }
        if (!isPrayerScreen()) {
            AlarmScheduler.scheduleAll(this);
            askForPermissions();
            if (prefs.getString("loc_lat", null) != null && !dayString().equals(prefs.getString("loc_day", ""))) {
                applyLocationTimes();
            }
            // Once, as the screen comes up: if automatic location is on, the network's idea of
            // where the phone is becomes the place, at most once a day.
            maybeCheckIp();
        }
    }

    /**
     * The Arabic greeting as the app comes up. It is a plain line at the top, read out once by
     * TalkBack, and it fades away on its own after a couple of seconds. It is not a button and it
     * never takes the focus, so the first control still has it, and it never blocks anything.
     */
    private void showGreeting(LinearLayout root) {
        final TextView banner = new TextView(this);
        banner.setText("\u0627\u0644\u0633\u0644\u0627\u0645 \u0639\u0644\u064a\u0643\u0645 \u0648\u0631\u062d\u0645\u0629 \u0627\u0644\u0644\u0647 \u0648\u0628\u0631\u0643\u0627\u062a\u0647");
        banner.setTextSize(22);
        banner.setGravity(Gravity.CENTER_HORIZONTAL);
        banner.setPadding(0, dp(4), 0, dp(16));
        if (Build.VERSION.SDK_INT >= 17) {
            banner.setTextDirection(TextView.TEXT_DIRECTION_RTL);
            banner.setTextLocale(new java.util.Locale("ar"));
        }
        banner.setFocusable(false);
        banner.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_NONE);
        banner.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        root.addView(banner, 0);

        clockHandler.postDelayed(new Runnable() {
            public void run() {
                if (Build.VERSION.SDK_INT >= 16) {
                    banner.announceForAccessibility(banner.getText().toString());
                }
            }
        }, 900);

        clockHandler.postDelayed(new Runnable() {
            public void run() {
                try {
                    banner.animate().alpha(0f).setDuration(400).withEndAction(new Runnable() {
                        public void run() {
                            android.view.ViewParent parent = banner.getParent();
                            if (parent instanceof android.view.ViewGroup) {
                                ((android.view.ViewGroup) parent).removeView(banner);
                            }
                        }
                    }).start();
                } catch (Exception e) {
                    android.view.ViewParent parent = banner.getParent();
                    if (parent instanceof android.view.ViewGroup) {
                        ((android.view.ViewGroup) parent).removeView(banner);
                    }
                }
            }
        }, 2600);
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
        settingsButton.setMinHeight(dp(56));
        settingsButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, SettingsActivity.class));
            }
        });
        Ui.icon(settingsButton, R.drawable.row_gear);
        root.addView(settingsButton);

        Button prayerTimes = new Button(this);
        prayerTimes.setText("Prayer Times");
        prayerTimes.setMinHeight(dp(56));
        prayerTimes.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, PrayerTimesActivity.class));
            }
        });
        Ui.icon(prayerTimes, R.drawable.row_clock);
        root.addView(prayerTimes);

        Button tasbih = new Button(this);
        tasbih.setText("Tasbih counter");
        tasbih.setMinHeight(dp(56));
        tasbih.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, TasbihActivity.class));
            }
        });
        Ui.icon(tasbih, R.drawable.row_beads);
        root.addView(tasbih);

        Button duas = new Button(this);
        duas.setText("Duas");
        duas.setMinHeight(dp(56));
        duas.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DuaListActivity.class));
            }
        });
        Ui.icon(duas, R.drawable.row_hands);
        root.addView(duas);

        Button dhikr = new Button(this);
        dhikr.setText("ml".equals(Lang.code(this)) ? "\u0d26\u0d3f\u0d15\u0d7c" : "Dhikr");
        dhikr.setMinHeight(dp(56));
        dhikr.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, DhikrListActivity.class));
            }
        });
        Ui.icon(dhikr, R.drawable.row_dhikr);
        root.addView(dhikr);

        Button asma = new Button(this);
        asma.setText(Lang.t(this, "asma"));
        asma.setMinHeight(dp(56));
        asma.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AsmaActivity.class));
            }
        });
        Ui.icon(asma, R.drawable.row_star);
        root.addView(asma);

        Button reminders = new Button(this);
        reminders.setText("Reminders");
        reminders.setMinHeight(dp(56));
        reminders.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, RemindersActivity.class));
            }
        });
        Ui.icon(reminders, R.drawable.row_bell);
        root.addView(reminders);

        Button live = new Button(this);
        live.setText("Makkah and Madinah Live");
        live.setMinHeight(dp(56));
        live.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, LiveActivity.class));
            }
        });
        Ui.icon(live, R.drawable.row_live);
        root.addView(live);

        Button quran = new Button(this);
        quran.setText("Quran");
        quran.setMinHeight(dp(56));
        quran.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, QuranChoiceActivity.class));
            }
        });
        Ui.icon(quran, R.drawable.row_book);
        root.addView(quran);

        Button tutorial = new Button(this);
        tutorial.setText("Tutorial");
        tutorial.setMinHeight(dp(56));
        tutorial.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, TutorialActivity.class));
            }
        });
        Ui.icon(tutorial, R.drawable.row_help);
        root.addView(tutorial);
    }

    /**
     * The five prayer rows, exactly as they were on the main screen, with the heading and a way
     * back. Tapping a prayer opens the same dialog it always did, so nothing about a prayer row
     * changed except where it lives.
     */
    private void buildPrayerTimesScreen(LinearLayout root) {
        // No heading of its own here: the window title already says Prayer Times, and TalkBack
        // reads it as the screen opens. A second one on the page was the same words twice.

        for (int i = 0; i < 6; i++) {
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
            int left = tomorrow ? bestMin + 1440 - nowMin : bestMin - nowMin;
            if (left < 0) left = 0;
            String until = leftText(left);
            headerNextShown = "Next: " + pname(best) + " at " + timeText(bestMin) + (tomorrow ? " tomorrow" : "")
                    + ", " + until;
            headerNextSpoken = "next " + pname(best) + " at " + timeText(bestMin) + (tomorrow ? " tomorrow" : "")
                    + ", " + until;
        } catch (Throwable t) {
            headerNextShown = "Next prayer time is not known yet.";
            headerNextSpoken = "next prayer time is not known yet";
        }
        renderHeader();
    }

    /**
     * How long is left, in words: hours and minutes, and minutes alone when it is under an hour.
     * Short, because it sits on the main screen and is read out every time he comes back to it.
     */
    private String leftText(int minutes) {
        if (minutes <= 0) return "in less than a minute";
        if (minutes == 1) return "in 1 minute";
        if (minutes < 60) return "in " + minutes + " minutes";
        int h = minutes / 60;
        int m = minutes % 60;
        String hours = h == 1 ? "1 hour" : h + " hours";
        if (m == 0) return "in " + hours;
        String mins = m == 1 ? "1 minute" : m + " minutes";
        return "in " + hours + " " + mins;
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
        // The line on the screen uses a bar to separate the clock from the next prayer. TalkBack
        // reads this instead, so it hears one sentence and never "vertical bar".
        headerLine.setContentDescription(desc);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Coming back to this screen is the moment the times must match the place: the place may
        // have been changed in Settings, by the tree, or by the network, and a new day means new
        // times anyway. So they are worked out again here, every time, and the alarms and the
        // reminders are scheduled again against the place that is set now.
        if (PlaceUse.applyToday(this)) refreshAll();
        updateClock();
        updateNext();
        clockHandler.removeCallbacks(clockTick);
        clockHandler.postDelayed(clockTick, 30000);
        // The language, the theme and the display size are all read as this screen comes back, so a
        // change made in Settings shows here at once instead of waiting for the next open.
        if (shownLang != Lang.index(this) || shownDark != ThemeMode.isDark(this)
                || shownScale != Ui.scaleIndex(this)) {
            recreate();
        }
    }

    /** The phone's own clock, in the format the phone is set to. */
    private void updateClock() {
        try {
            headerClock = TimeFmt.now(this);
        } catch (Throwable ignored) {
        }
        renderHeader();
    }


    @Override
    protected void onPause() {
        super.onPause();
        clockHandler.removeCallbacks(clockTick);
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
        builder.setItems(Lang.namesAlphabetical(), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                int code = Lang.ALPHA[which];
                prefs.edit().putString("lang_code", Lang.CODES[code]).putInt("lang_index", code).commit();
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

    /** The name of a row on the prayer times screen; the sixth row is sunrise. */
    private String pname(int i) {
        if (i == 5) {
            return "ml".equals(Lang.code(this)) ? "\u0d38\u0d42\u0d30\u0d4d\u0d2f\u0d4b\u0d26\u0d2f\u0d02" : "Sunrise";
        }
        return Lang.t(this, NAME_KEYS[i]);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (soundPicker != null && soundPicker.onRequestPermissionsResult(requestCode, permissions, grantResults)) return;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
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
    }

    private void startLocationPicker() {
        try {
            startActivityForResult(new Intent(this, LocationActivity.class), LOC_REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    private void savePlace(String name, double lat, double lon) {
        PlaceUse.save(this, name, lat, lon);
        refreshLocationButton();
        refreshAll();
    }

    private void applyLocationTimes() {
        if (PlaceUse.applyToday(this)) refreshAll();
    }

    private void maybeCheckIp() {
        PlaceUse.checkIp(this, new Runnable() {
            public void run() {
                refreshLocationButton();
                refreshAll();
                updateNext();
            }
        });
    }
    private int dp(int value) {
        return Ui.dp(this, value);
    }

    /** Sunrise when no place has been set yet: six in the morning, the same kind of default. */
    private static final int SUNRISE_DEFAULT = 6 * 60;

    private int minutesFor(int i) {
        if (i == 5) return prefs.getInt("minutes_5", SUNRISE_DEFAULT);
        return prefs.getInt("minutes_" + i, DEFAULTS[i]);
    }

    private String soundKeyFor(int i) {
        // Sunrise rings with a plain chime until he picks something else; the prayers stay silent
        // until he chooses, exactly as they always have.
        return prefs.getString("soundkey_" + i, i == 5 ? Sounds.SUNRISE_DEFAULT : "mute");
    }

    /** The one sound chooser in the app, opened for the sunrise alert. */
    private void openSunriseSoundPicker() {
        if (soundPicker == null) {
            soundPicker = new SoundPicker(this, new SoundPicker.OnChosen() {
                public void onChosen(String key) {
                    applySound(5, key);
                }
            });
        }
        soundPicker.show("Sound for sunrise");
    }

    private String timeText(int minutes) {
        return TimeFmt.of(this, minutes);
    }

    private void refreshAll() {
        for (int i = 0; i < 6; i++) {
            if (timeButtons[i] == null) continue;
            String t = timeText(minutesFor(i));
            String label = AdhanStore.labelFor(this, soundKeyFor(i));
            timeButtons[i].setText(pname(i) + ", " + t + ", " + Lang.t(this, "sound") + ": " + label);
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
        showTypeDialog(index, timeText(minutesFor(index)));
    }

    /** The same box, with a time already in it so he only has to correct it. */
    private void showTypeDialog(final int index, String prefill) {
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
        input.setText(prefill);
        input.setTextSize(20);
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
            intent.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, speechLocale());
            // Several readings come back, so a first try that cannot be read does not end it.
            intent.putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 5);
            intent.putExtra(RecognizerIntent.EXTRA_PROMPT, spokenPrompt());
            startActivityForResult(intent, SPEECH_REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, "Voice input is not available on this phone. Tap Type instead.", Toast.LENGTH_LONG).show();
        }
    }

    /** What the phone shows while it listens, in his language. */
    private String spokenPrompt() {
        if ("ml".equals(Lang.code(this))) {
            return "\u0d38\u0d2e\u0d2f\u0d02 \u0d2a\u0d31\u0d2f\u0d42, "
                    + "\u0d09\u0d26\u0d3e\u0d39\u0d30\u0d23\u0d24\u0d4d\u0d24\u0d3f\u0d28\u0d4d 5:21 AM";
        }
        return "Say the time, for example 5:21 AM";
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (soundPicker != null && soundPicker.onActivityResult(requestCode, resultCode, data)) return;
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
            int doneIndex = speechIndex;
            speechIndex = -1;
            if (doneIndex >= 0) {
                readSpokenTime(doneIndex, results);
            }
            return;
        }
        speechIndex = -1;
    }

    /**
     * What he said, read in order of the readings the phone gave back. A reading that is sure is
     * saved at once and said back, with no second press. A reading that is not sure of is never
     * saved: the time is left as it was and he is told what was heard and what is missing.
     */
    private void readSpokenTime(final int index, ArrayList<String> results) {
        String firstHeard = (results != null && !results.isEmpty() && results.get(0) != null)
                ? results.get(0).trim() : "";
        int sureMinutes = -1;
        String halfHeard = null;
        if (results != null) {
            for (int i = 0; i < results.size(); i++) {
                String r = results.get(i);
                if (r == null) continue;
                int v = SpokenTime.read(r);
                if (v >= 0) {
                    sureMinutes = v;
                    break;
                }
                if (v == SpokenTime.AMBIGUOUS && halfHeard == null) halfHeard = r.trim();
            }
        }

        if (sureMinutes >= 0) {
            storeTime(index, sureMinutes);
            return;
        }
        if (halfHeard != null) {
            // He gave an hour and a minute but nothing that says morning or evening. The minute he
            // said is kept exactly as he said it; the half of the day is taken as the one nearest
            // the time this prayer already has, which is the one he is almost always correcting
            // towards. It is said back with AM or PM, so he hears which one was taken.
            int minutes = SpokenTime.guess(halfHeard, minutesFor(index));
            if (minutes >= 0) {
                storeTime(index, minutes);
                return;
            }
        }
        String unchanged = pname(index) + " is unchanged at " + timeText(minutesFor(index)) + ".";
        if (firstHeard.length() == 0) {
            announce("Nothing came back from the phone. " + unchanged);
        } else {
            announce("I could not read a time from " + firstHeard + ". " + unchanged);
        }
    }

    /** The one place a time is stored from the voice, and it is said back as soon as it is. */
    private void storeTime(final int index, int minutes) {
        prefs.edit().putInt("minutes_" + index, minutes).putString("loc_day", PlaceUse.dayString()).commit();
        PlaceUse.markManual(this, index, minutes);
        refreshAll();
        AlarmScheduler.scheduleAll(this);
        if (dialog != null && dialog.isShowing()) dialog.dismiss();
        announce(pname(index) + " set to " + timeText(minutes) + ".");
    }

    /** Says it out loud through TalkBack as well as on the screen, so it is not missed. */
    private void announce(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
        try {
            if (Build.VERSION.SDK_INT >= 16) {
                getWindow().getDecorView().announceForAccessibility(text);
            }
        } catch (Throwable ignored) {
        }
    }

    private void saveTypedTime(int index, String text) {
        int parsed = parseTime(text);
        if (parsed < 0) {
            Toast.makeText(this, "I could not read that time. Try something like 5:00 AM or 17:30.", Toast.LENGTH_LONG).show();
            return;
        }
        prefs.edit().putInt("minutes_" + index, parsed).putString("loc_day", PlaceUse.dayString()).commit();
        PlaceUse.markManual(this, index, parsed);
        refreshAll();
        AlarmScheduler.scheduleAll(this);
        Toast.makeText(this, pname(index) + " " + timeText(parsed), Toast.LENGTH_SHORT).show();
    }

    /**
     * A reading of words, for the typed box too. It gives a time only when the whole thing was read
     * and morning or evening was said; anything less is -1, so a half-read utterance can never be
     * saved as a different time.
     */
    private int parseSpokenTime(String raw) {
        int v = SpokenTime.read(raw);
        return v >= 0 ? v : -1;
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
        if (index == 5) {
            // Sunrise opens the same chooser as everything else, with the same rows in the same
            // order. There is no short list in front of it any more.
            openSunriseSoundPicker();
            return;
        }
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

        // Every adhan in the list is named by its number only: Adhan 1, Adhan 2, and so on, in the
        // order the list runs. The chimes and beeps keep their own names.
        for (int k = 0; k < keys.length; k++) {
            box.addView(adhanRow(index, keys[k], AdhanCatalog.labelFor(keys[k])));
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
        // Read out as the heading of the row, so he hears which adhan he has landed on before the
        // buttons under it. The buttons carry the same name, so nothing here depends on remembering
        // the line above.
        if (Build.VERSION.SDK_INT >= 28) name.setAccessibilityHeading(true);
        LinearLayout.LayoutParams np = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        name.setLayoutParams(np);
        top.addView(name);

        if (AdhanStore.isUserKey(key)) {
            Button del = new Button(this);
            del.setText(previewField(6) + " " + label);
            del.setMinHeight(dp(48));
            del.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { confirmDelete(key); }
            });
            top.addView(del);
        }
        col.addView(top);

        LinearLayout bottom = new LinearLayout(this);
        bottom.setOrientation(LinearLayout.HORIZONTAL);

        final Button play = new Button(this);
        play.setText(previewField(0) + " " + label);
        play.setMinHeight(dp(52));
        play.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { togglePlay(key, play, label); }
        });
        LinearLayout.LayoutParams pp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        play.setLayoutParams(pp);
        bottom.addView(play);

        Button setDefault = new Button(this);
        setDefault.setText(previewField(2) + " " + label);
        setDefault.setMinHeight(dp(52));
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

    private void togglePlay(String key, Button button, String label) {
        boolean sameKey = key.equals(activeKey);
        boolean playing = false;
        try {
            playing = sameKey && player != null && player.isPlaying();
        } catch (Exception e) {
            playing = false;
        }
        if (playing) {
            try { player.pause(); } catch (Exception e) { }
            button.setText(previewField(0) + " " + label);
            return;
        }
        if (sameKey && player != null) {
            try { player.start(); } catch (Exception e) { }
            button.setText(previewField(1) + " " + label);
            return;
        }
        if (activePlayButton != null && activePlayButton != button) {
            activePlayButton.setText(previewField(0) + " " + AdhanStore.labelFor(this, activeKey));
        }
        activeKey = key;
        activePlayButton = button;
        button.setText(previewField(1) + " " + label);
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
        if (activePlayButton != null && activeKey != null) {
            activePlayButton.setText(previewField(0) + " " + AdhanStore.labelFor(this, activeKey));
        }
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

        final String soundName = AdhanCatalog.labelFor(key);
        final Button play = new Button(this);
        play.setText(previewField(1) + " " + soundName);
        play.setMinHeight(dp(64));
        box.addView(play);

        Button setDefault = new Button(this);
        setDefault.setText(previewField(2) + " " + soundName);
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
                    play.setText(previewField(0) + " " + soundName);
                } else if (player != null) {
                    player.start();
                    play.setText(previewField(1) + " " + soundName);
                } else {
                    startSample(AdhanCatalog.resFor(key));
                    play.setText(previewField(1) + " " + soundName);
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
        play.setText(previewField(1) + " " + soundName);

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
