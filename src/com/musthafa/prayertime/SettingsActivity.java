package com.musthafa.prayertime;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;

/**
 * Settings: language, theme and about. One row each, plain single column, nothing nested deeper.
 */
public class SettingsActivity extends Activity {

    private SharedPreferences prefs;
    private Button updateButton;
    private Button notifyButton;
    private CheckBox vibrateWithAdhan;
    private CheckBox persistBox;
    private CheckBox callQuietBox;
    private CheckBox mediaQuietBox;
    private boolean settingCallQuiet = false;
    private boolean askingForCallQuiet = false;
    private static final int REQ_PHONE_STATE = 7101;
    private String updateUrl;
    private String updateApkUrl;
    private String updateVersion;
    private AlertDialog downloadDialog;
    private TextView downloadStatus;
    private File downloadedApk;
    private boolean awaitingInstallPermission;
    private static final int LOC_REQUEST = 9001;
    private Button locationButton;
    private TextView volumeLabel;
    private SeekBar volumeBar;
    private Button volumeDown;
    private Button volumeUp;

    /** Which section is open, or null for the list of sections. */
    private String section;
    private static final String SEC_PRAYER = "prayer";
    private static final String SEC_PLACE = "place";
    private static final String SEC_ADHAN = "adhan";
    private static final String SEC_DISPLAY = "display";
    private static final String SEC_ABOUT = "about";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        prefs = getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        super.onCreate(savedInstanceState);
        setContentView(buildUi());
        Ui.polish(this);
        refreshLocationButton();

        // An update downloaded earlier is still there after a restart; keep it if it is newer.
        downloadedApk = UpdateDownload.ready(this);
        if (downloadedApk != null && updateButton != null) {
            if (UpdateDownload.isNewer(this, downloadedApk)) {
                updateButton.setText("Install update");
            } else {
                UpdateDownload.clear(this);
                downloadedApk = null;
            }
        }
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }

    /** Standard or Hanafi: the Asr changes the moment it is chosen, and nothing else does. */
    private void chooseAsr() {
        int selected = School.asrIndex(School.getAsr(this));
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Asr method");
        b.setSingleChoiceItems(School.ASR_LABELS, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                School.setAsr(SettingsActivity.this, School.ASR_KEYS[which]);
                d.dismiss();
                PlaceUse.applyToday(SettingsActivity.this);
                AlarmScheduler.scheduleAll(SettingsActivity.this);
                Toast.makeText(SettingsActivity.this,
                        "Asr method: " + School.ASR_LABELS[which] + ". "
                                + School.describeAsr(School.ASR_KEYS[which]) + ".",
                        Toast.LENGTH_LONG).show();
                recreate();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    /** The twilight convention: Fajr, Isha and Maghrib change the moment it is chosen. */
    private void chooseCalc() {
        int selected = School.calcIndex(School.getCalc(this));
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Calculation method");
        b.setSingleChoiceItems(School.CALC_LABELS, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                School.setCalc(SettingsActivity.this, School.CALC_KEYS[which]);
                d.dismiss();
                PlaceUse.applyToday(SettingsActivity.this);
                AlarmScheduler.scheduleAll(SettingsActivity.this);
                Toast.makeText(SettingsActivity.this,
                        "Calculation method: " + School.CALC_LABELS[which] + ". "
                                + School.describeCalc(School.CALC_KEYS[which]) + ".",
                        Toast.LENGTH_LONG).show();
                recreate();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    /** 12 hour or 24 hour, for every time the app shows. */
    private void chooseTimeFormat() {
        final String[] labels = {"12 hour", "24 hour"};
        int selected = TimeFmt.is24(this) ? 1 : 0;
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Time format");
        b.setSingleChoiceItems(labels, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                TimeFmt.set24(SettingsActivity.this, which == 1);
                d.dismiss();
                Toast.makeText(SettingsActivity.this, labels[which], Toast.LENGTH_SHORT).show();
                recreate();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    /** Light or Dark: a list to pick from, not a button that flips. */
    private void chooseTheme() {
        final String[] labels = {Lang.t(this, "light"), Lang.t(this, "dark")};
        int selected = ThemeMode.isDark(this) ? 1 : 0;
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(Lang.t(this, "theme"));
        b.setSingleChoiceItems(labels, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                ThemeMode.setDark(SettingsActivity.this, which == 1);
                d.dismiss();
                Toast.makeText(SettingsActivity.this, labels[which], Toast.LENGTH_SHORT).show();
                recreate();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    /** Long, Medium or Short: a list to pick from, not a button that cycles. */
    private void pickLocation() {
        try {
            startActivityForResult(new Intent(this, LocationActivity.class), LOC_REQUEST);
        } catch (Exception e) {
            Toast.makeText(this, e.toString(), Toast.LENGTH_LONG).show();
        }
    }

    private void refreshLocationButton() {
        if (locationButton == null) return;
        String name = prefs.getString("loc_name", "");
        String text = name.length() == 0 ? Loc.t(this, "chooseloc") : Loc.t(this, "loctitle") + ": " + name;
        locationButton.setText(text);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == LOC_REQUEST && resultCode == RESULT_OK && data != null) {
            String nm = data.getStringExtra("name");
            PlaceUse.save(this, nm == null ? "" : nm, data.getDoubleExtra("lat", 0), data.getDoubleExtra("lon", 0));
            refreshLocationButton();
            Toast.makeText(this, "Times set for " + (nm == null ? "the new place" : nm), Toast.LENGTH_LONG).show();
        }
    }

    /** "0 percent, silent", "100 percent, full volume", or the plain number in between. */
    private String volumeText(int v) {
        if (v <= 0) return "0 percent, silent";
        if (v >= 100) return "100 percent, full volume";
        return v + " percent";
    }

    /** Puts the current volume into the label, the slider and the two buttons. */
    private void showVolume(int v) {
        if (volumeLabel != null) volumeLabel.setText("Adhan volume: " + volumeText(v));
        if (volumeBar != null) {
            volumeBar.setContentDescription("Adhan volume, " + volumeText(v)
                    + ". Swipe up or down to change it, or use the two volume buttons below.");
        }
        if (volumeDown != null) {
            volumeDown.setText("Volume down");
        }
        if (volumeUp != null) {
            volumeUp.setText("Volume up");
        }
    }

    /** One button press moves the volume by ten, and stops at 0 and at 100. */
    private void stepVolume(int delta) {
        int base = volumeBar != null ? volumeBar.getProgress() : ThemeMode.adhanVolume(this);
        int v = base + delta;
        if (v < 0) v = 0;
        if (v > 100) v = 100;
        ThemeMode.setAdhanVolume(this, v);
        if (volumeBar != null && volumeBar.getProgress() != v) volumeBar.setProgress(v);
        showVolume(v);
        Toast.makeText(this, volumeText(v), Toast.LENGTH_SHORT).show();
    }

    private View buildUi() {
        section = getIntent() != null ? getIntent().getStringExtra("section") : null;

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        // The first screen is the list of sections, and the window itself is already named
        // "Settings", so no heading repeats it. Inside a section the heading names the section.
        if (section != null) {
            TextView title = new TextView(this);
            title.setText(sectionTitle(section));
            title.setTextSize(24);
            root.addView(title);
        }

        if (section == null) {
            root.addView(sectionRow(SEC_PRAYER, "Prayer times"));
            root.addView(sectionRow(SEC_PLACE, "Place and location"));
            root.addView(sectionRow(SEC_ADHAN, "Adhan and sound"));
            root.addView(sectionRow(SEC_DISPLAY, "Language and display"));
            root.addView(sectionRow(SEC_ABOUT, "About and updates"));
        } else if (SEC_PRAYER.equals(section)) {
            addPrayerTimes(root);
        } else if (SEC_PLACE.equals(section)) {
            addPlace(root);
        } else if (SEC_ADHAN.equals(section)) {
            addAdhan(root);
        } else if (SEC_DISPLAY.equals(section)) {
            addDisplay(root);
        } else {
            addAbout(root);
        }

        // One way out, at the bottom, the same on the list and inside a section: it closes the
        // section and the list behind it and lands on the main screen. There used to be two buttons
        // here, "Back to settings" and "Close", doing the same thing.
        Button close = new Button(this);
        close.setText("Close");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (section != null) {
                    startActivity(new Intent(SettingsActivity.this, MainActivity.class)
                            .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP));
                }
                finish();
            }
        });
        root.addView(close);

        return scroll;
    }

    /** "Settings" on the list, the section's own name inside a section. */
    private String sectionTitle(String key) {
        if (SEC_PRAYER.equals(key)) return "Prayer times";
        if (SEC_PLACE.equals(key)) return "Place and location";
        if (SEC_ADHAN.equals(key)) return "Adhan and sound";
        if (SEC_DISPLAY.equals(key)) return "Language and display";
        if (SEC_ABOUT.equals(key)) return "About and updates";
        return "Settings";
    }

    /** One section on the first screen: its name, said once, and nothing else. */
    private Button sectionRow(final String key, String name) {
        Button b = new Button(this);
        b.setText(name);
        if (SEC_PRAYER.equals(key)) Ui.icon(b, R.drawable.row_clock);
        else if (SEC_PLACE.equals(key)) Ui.icon(b, R.drawable.row_pin);
        else if (SEC_ADHAN.equals(key)) Ui.icon(b, R.drawable.row_speaker);
        else if (SEC_DISPLAY.equals(key)) Ui.icon(b, R.drawable.row_globe);
        else if (SEC_ABOUT.equals(key)) Ui.icon(b, R.drawable.row_info);
        b.setMinHeight(dp(64));
        b.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, SettingsActivity.class).putExtra("section", key));
            }
        });
        return b;
    }

    // ---- prayer times ----

    private void addPrayerTimes(LinearLayout root) {
        Button asr = new Button(this);
        asr.setText("Asr method: " + School.asrLabel(this));
        asr.setMinHeight(dp(56));
        asr.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseAsr(); }
        });
        root.addView(asr);

        Button calc = new Button(this);
        calc.setText("Calculation method: " + School.calcLabel(this) + ". Changes Fajr, Isha and Maghrib.");
        calc.setMinHeight(dp(56));
        calc.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseCalc(); }
        });
        root.addView(calc);

        Button timeFormat = new Button(this);
        String formatText = "Time format: " + (TimeFmt.is24(this) ? "24 hour" : "12 hour");
        timeFormat.setText(formatText);
        timeFormat.setMinHeight(dp(56));
        timeFormat.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseTimeFormat(); }
        });
        root.addView(timeFormat);
    }

    // ---- place and location ----

    private void addPlace(LinearLayout root) {
        locationButton = new Button(this);
        locationButton.setTextSize(18);
        locationButton.setMinHeight(dp(56));
        locationButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { pickLocation(); }
        });
        root.addView(locationButton);

        CheckBox autoLoc = new CheckBox(this);
        autoLoc.setText(Loc.t(this, "autoloc"));
        autoLoc.setTextSize(16);
        autoLoc.setMinHeight(dp(56));
        autoLoc.setChecked(prefs.getBoolean("auto_loc", true));
        autoLoc.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                prefs.edit().putBoolean("auto_loc", checked).commit();
                if (checked) PlaceUse.checkIp(SettingsActivity.this, null);
            }
        });
        root.addView(autoLoc);


    }

    // ---- adhan and sound ----

    private void addAdhan(LinearLayout root) {
        // One choice here, not two: whether a notification also shows when the adhan plays. Whether
        // the adhan plays at all is the per-prayer mute, vibration or adhan, where it always was.
        notifyButton = new Button(this);
        notifyButton.setMinHeight(dp(56));
        notifyButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseAdhanNotify(); }
        });
        root.addView(notifyButton);
        refreshAdhanNotify();

        // A standing notification with the next prayer's time and the last prayer. Off until he
        // ticks it, and it appears or goes the moment he does.
        persistBox = new CheckBox(this);
        persistBox.setText("Persistent notification: the next prayer's time and the last prayer, kept in the shade");
        persistBox.setTextSize(16);
        persistBox.setMinHeight(dp(56));
        persistBox.setChecked(PersistentNotice.on(this));
        persistBox.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                PersistentNotice.setOn(SettingsActivity.this, checked);
                Toast.makeText(SettingsActivity.this, checked
                        ? PersistentNotice.title(SettingsActivity.this) + ". " + PersistentNotice.text(SettingsActivity.this)
                        : "The standing notification is gone.", Toast.LENGTH_LONG).show();
            }
        });
        root.addView(persistBox);

        // The length of any vibration the app makes: the "Vibration only" answer in the prayer time
        // choice, and the vibration that can go with the adhan (the tick box below).
        Button vibration = new Button(this);
        vibration.setText("Vibration length: " + ThemeMode.vibrationLabel(this));
        vibration.setMinHeight(dp(56));
        vibration.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseVibration(); }
        });
        root.addView(vibration);

        // Vibration with the adhan is its own thing: "Vibration only" means no adhan at all, so
        // vibrating while the adhan plays needs a control of its own.
        vibrateWithAdhan = new CheckBox(this);
        vibrateWithAdhan.setText("Vibrate while the adhan plays");
        vibrateWithAdhan.setTextSize(16);
        vibrateWithAdhan.setMinHeight(dp(56));
        vibrateWithAdhan.setChecked(prefs.getBoolean("adhan_vibrate", false));
        vibrateWithAdhan.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                prefs.edit().putBoolean("adhan_vibrate", checked).commit();
                Toast.makeText(SettingsActivity.this, checked
                        ? "The phone will also vibrate while the adhan plays."
                        : "The phone will not vibrate while the adhan plays.", Toast.LENGTH_LONG).show();
            }
        });
        root.addView(vibrateWithAdhan);

        volumeLabel = new TextView(this);
        volumeLabel.setTextSize(16);
        volumeLabel.setPadding(0, dp(20), 0, 0);
        root.addView(volumeLabel);

        volumeBar = new SeekBar(this);
        volumeBar.setMax(100);
        volumeBar.setMinimumHeight(dp(56));
        // The saved value goes into the slider before the listener is attached, so restoring it
        // can never be taken for a change and written back over the value being restored.
        volumeBar.setProgress(ThemeMode.adhanVolume(this));
        volumeBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            public void onProgressChanged(SeekBar bar, int value, boolean fromUser) {
                showVolume(value);
                // Save every change the person makes, not only the end of a finger drag. A screen
                // reader changes a slider with swipe up and down, which never ends a drag, so
                // saving only there meant the new value was never written.
                if (fromUser) ThemeMode.setAdhanVolume(SettingsActivity.this, value);
            }

            public void onStartTrackingTouch(SeekBar bar) {
            }

            public void onStopTrackingTouch(SeekBar bar) {
                ThemeMode.setAdhanVolume(SettingsActivity.this, bar.getProgress());
            }
        });
        root.addView(volumeBar);

        volumeDown = new Button(this);
        volumeDown.setMinHeight(dp(56));
        volumeDown.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { stepVolume(-10); }
        });
        root.addView(volumeDown);

        volumeUp = new Button(this);
        volumeUp.setMinHeight(dp(56));
        volumeUp.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { stepVolume(10); }
        });
        root.addView(volumeUp);

        showVolume(ThemeMode.adhanVolume(this));

        CheckBox duaShow = new CheckBox(this);
        duaShow.setText("Show the dua after the adhan");
        duaShow.setTextSize(16);
        duaShow.setMinHeight(dp(56));
        duaShow.setPadding(0, dp(20), 0, 0);
        duaShow.setChecked(ThemeMode.duaShow(this));
        duaShow.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                ThemeMode.setDuaShow(SettingsActivity.this, checked);
            }
        });
        root.addView(duaShow);

        CheckBox flip = new CheckBox(this);
        flip.setText(Lang.t(this, "flip"));
        flip.setTextSize(16);
        flip.setMinHeight(dp(56));
        flip.setPadding(0, dp(20), 0, 0);
        flip.setChecked(prefs.getBoolean("flip_stop", true));
        flip.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                prefs.edit().putBoolean("flip_stop", checked).commit();
            }
        });
        root.addView(flip);

        callQuietBox = new CheckBox(this);
        callQuietBox.setText("Do not play the adhan during a call. Show it as a notification instead.");
        callQuietBox.setTextSize(16);
        callQuietBox.setMinHeight(dp(56));
        callQuietBox.setPadding(0, dp(20), 0, 0);
        callQuietBox.setChecked(AdhanQuiet.callBlockOn(this));
        callQuietBox.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                if (settingCallQuiet) return;
                if (checked && android.os.Build.VERSION.SDK_INT >= 23
                        && checkSelfPermission(Manifest.permission.READ_PHONE_STATE)
                                != android.content.pm.PackageManager.PERMISSION_GRANTED) {
                    // Asked for the first time he ticks it, and nowhere else.
                    askingForCallQuiet = true;
                    requestPermissions(new String[]{Manifest.permission.READ_PHONE_STATE}, REQ_PHONE_STATE);
                    return;
                }
                AdhanQuiet.setCallBlock(SettingsActivity.this, checked);
                announceQuiet(checked
                        ? "During a call the adhan will stay quiet and the prayer will come as a notification."
                        : "The adhan will play during a call again.");
            }
        });
        root.addView(callQuietBox);

        mediaQuietBox = new CheckBox(this);
        mediaQuietBox.setText("Do not play the adhan while something else is playing. Show it as a notification instead.");
        mediaQuietBox.setTextSize(16);
        mediaQuietBox.setMinHeight(dp(56));
        mediaQuietBox.setPadding(0, dp(20), 0, 0);
        mediaQuietBox.setChecked(AdhanQuiet.mediaBlockOn(this));
        mediaQuietBox.setOnCheckedChangeListener(new android.widget.CompoundButton.OnCheckedChangeListener() {
            public void onCheckedChanged(android.widget.CompoundButton b, boolean checked) {
                AdhanQuiet.setMediaBlock(SettingsActivity.this, checked);
                announceQuiet(checked
                        ? "While something else is playing the adhan will stay quiet and the prayer will come as a notification."
                        : "The adhan will play while something else is playing again.");
            }
        });
        root.addView(mediaQuietBox);
    }

    // ---- language and display ----

    private void addDisplay(LinearLayout root) {
        Button language = new Button(this);
        String langText = Lang.t(this, "language") + ": " + Lang.name(this, Lang.index(this));
        language.setText(langText);
        language.setMinHeight(dp(56));
        language.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseLanguage(); }
        });
        Ui.icon(language, R.drawable.row_globe);
        root.addView(language);

        Button theme = new Button(this);
        boolean dark = ThemeMode.isDark(this);
        String themeText = Lang.t(this, "theme") + ": " + (dark ? Lang.t(this, "dark") : Lang.t(this, "light"));
        theme.setText(themeText);
        theme.setMinHeight(dp(56));
        theme.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseTheme(); }
        });
        Ui.icon(theme, R.drawable.row_moon);
        root.addView(theme);

        // The display size: one row that says what it is set to, and a radio-style list to change
        // it. It scales the text and the spacing of every screen, and the choice is kept.
        Button size = new Button(this);
        size.setText(Lang.displaySize(this, 0) + ": " + Lang.displaySize(this, Ui.scaleIndex(this) + 1));
        size.setMinHeight(dp(56));
        size.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseDisplaySize(); }
        });
        Ui.icon(size, R.drawable.row_textsize);
        root.addView(size);
    }

    /** Small, Medium or Large, one choice with a radio mark against the one in use. */
    private void chooseDisplaySize() {
        final String[] items = {
                Lang.displaySize(this, 1),
                Lang.displaySize(this, 2),
                Lang.displaySize(this, 3)
        };
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle(Lang.displaySize(this, 0));
        b.setSingleChoiceItems(items, Ui.scaleIndex(this), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                Ui.setScaleIndex(SettingsActivity.this, which);
                d.dismiss();
                recreate();
            }
        });
        b.setNegativeButton(Lang.t(SettingsActivity.this, "cancel"), null);
        b.show();
    }

    // ---- about and updates ----

    private void addAbout(LinearLayout root) {
        updateButton = new Button(this);
        updateButton.setText("Check for update");
        updateButton.setMinHeight(dp(56));
        updateButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (downloadedApk != null && downloadedApk.exists()) {
                    installApk();
                } else if (updateApkUrl != null && updateApkUrl.length() > 0) {
                    showUpdateDialog();
                } else if (updateUrl != null) {
                    openLink(updateUrl);
                } else {
                    checkForUpdate();
                }
            }
        });
        root.addView(updateButton);

        Button saveLog = new Button(this);
        saveLog.setText(Lang.t(this, "savelog"));
        saveLog.setMinHeight(dp(56));
        saveLog.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { AppLog.saveAndSend(SettingsActivity.this); }
        });
        root.addView(saveLog);

        Button about = new Button(this);
        about.setText(Lang.t(this, "about"));
        about.setMinHeight(dp(56));
        about.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(SettingsActivity.this, AboutActivity.class));
            }
        });
        root.addView(about);
    }

    /** Says the change out loud once, as a toast, which TalkBack reads by itself. */
    private void announceQuiet(String text) {
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode != REQ_PHONE_STATE) {
            super.onRequestPermissionsResult(requestCode, permissions, grantResults);
            return;
        }
        askingForCallQuiet = false;
        boolean granted = grantResults != null && grantResults.length > 0
                && grantResults[0] == android.content.pm.PackageManager.PERMISSION_GRANTED;
        settingCallQuiet = true;
        if (granted) {
            callQuietBox.setChecked(true);
            AdhanQuiet.setCallBlock(this, true);
            settingCallQuiet = false;
            announceQuiet("During a call the adhan will stay quiet and the prayer will come as a notification.");
            return;
        }
        callQuietBox.setChecked(false);
        settingCallQuiet = false;
        AdhanQuiet.setCallBlock(this, false);
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Phone state not allowed");
        b.setMessage("Without this permission the app cannot tell when you are on a call, so this stays off and the adhan "
                + "will play during calls as it always has. Nothing else is affected. You can turn it on later from this row.");
        b.setPositiveButton("Ask again", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                if (android.os.Build.VERSION.SDK_INT >= 23) {
                    askingForCallQuiet = true;
                    requestPermissions(new String[]{Manifest.permission.READ_PHONE_STATE}, REQ_PHONE_STATE);
                }
            }
        });
        b.setNegativeButton("Close", null);
        b.show();
    }

    // ---- how the adhan comes ----

    private void chooseVibration() {
        final String[] keys = {"long", "short", "small"};
        final String[] labels = {"Long", "Medium", "Short"};
        String current = ThemeMode.vibrationLength(this);
        int selected = 0;
        for (int i = 0; i < keys.length; i++) {
            if (keys[i].equals(current)) selected = i;
        }
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Vibration length");
        b.setSingleChoiceItems(labels, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                ThemeMode.setVibrationLength(SettingsActivity.this, keys[which]);
                d.dismiss();
                Toast.makeText(SettingsActivity.this, labels[which], Toast.LENGTH_SHORT).show();
                recreate();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void refreshAdhanNotify() {
        if (notifyButton == null) return;
        boolean with = prefs.getBoolean("adhan_notify", true);
        notifyButton.setText("Notification with the adhan: " + (with ? "with a notification" : "without a notification"));
    }

    private void chooseAdhanNotify() {
        final String[] items = {"Adhan with a notification", "Adhan without a notification"};
        int selected = prefs.getBoolean("adhan_notify", true) ? 0 : 1;
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Notification with the adhan");
        b.setSingleChoiceItems(items, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                prefs.edit().putBoolean("adhan_notify", which == 0).commit();
                refreshAdhanNotify();
                d.dismiss();
                Toast.makeText(SettingsActivity.this, which == 0
                        ? "When the adhan plays, a notification will show as well."
                        : "When the adhan plays, no notification will show.", Toast.LENGTH_LONG).show();
            }
        });
        b.setNegativeButton(Lang.t(this, "cancel"), null);
        b.show();
    }

    // ---- the update itself: download it, then let Android install it ----

    /** "New update available, download app", and nothing happens until he says so. */
    private void showUpdateDialog() {
        String readable = UpdateChecker.cleanVersion(updateVersion);
        String message = readable.length() == 0
                ? "A new release is available. You have " + UpdateChecker.installedVersion(this) + ". Download app?"
                : "Version " + readable + " is available. You have " + UpdateChecker.installedVersion(this) + ". Download app?";
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("New update available");
        b.setMessage(message);
        b.setPositiveButton("Download app", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) { startDownload(); }
        });
        b.setNegativeButton("Later", null);
        b.show();
    }

    private void startDownload() {
        if (updateApkUrl == null || updateApkUrl.length() == 0) {
            Toast.makeText(this, "That release has no app file to download.", Toast.LENGTH_LONG).show();
            return;
        }
        downloadStatus = new TextView(this);
        downloadStatus.setTextSize(18);
        downloadStatus.setPadding(dp(20), dp(20), dp(20), dp(20));
        downloadStatus.setText("Starting the download.");
        if (android.os.Build.VERSION.SDK_INT >= 19) {
            downloadStatus.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        }

        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Downloading the update");
        b.setView(downloadStatus);
        b.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) { cancelDownload(); }
        });
        b.setCancelable(false);
        downloadDialog = b.show();
        announce("Downloading the update now.");

        UpdateDownload.start(this, updateApkUrl, new UpdateDownload.Listener() {
            public void onProgress(final int percent, long done, long total) {
                runOnUiThread(new Runnable() {
                    public void run() {
                        if (downloadStatus == null) return;
                        downloadStatus.setText("Downloading, " + percent + " percent.");
                    }
                });
            }

            public void onReady(final File apk, final int versionCode) {
                runOnUiThread(new Runnable() {
                    public void run() {
                        downloadedApk = apk;
                        closeDownloadDialog();
                        updateButton.setText("Install update");
                        announce("Downloaded. Opening Android's installer.");
                        installApk();
                    }
                });
            }

            public void onFailed(final String message) {
                runOnUiThread(new Runnable() {
                    public void run() {
                        closeDownloadDialog();
                        String shownAgain = UpdateChecker.cleanVersion(updateVersion);
                        updateButton.setText(shownAgain.length() == 0 ? "Download update" : "Download version " + shownAgain);
                        Toast.makeText(SettingsActivity.this, message, Toast.LENGTH_LONG).show();
                        announce(message);
                    }
                });
            }
        });
    }

    private void cancelDownload() {
        UpdateDownload.cancelRequested = true;
        closeDownloadDialog();
        Toast.makeText(this, "Download stopped.", Toast.LENGTH_SHORT).show();
    }

    private void closeDownloadDialog() {
        if (downloadDialog != null && downloadDialog.isShowing()) downloadDialog.dismiss();
        downloadDialog = null;
        downloadStatus = null;
    }

    /**
     * Hands the file to Android's own installer. On Android 8 and newer this needs the phone's
     * permission to install apps from this app, so it asks for that first and comes back to it.
     */
    private void installApk() {
        if (downloadedApk == null || !downloadedApk.exists()) {
            Toast.makeText(this, "The update file is gone. Check for update again.", Toast.LENGTH_LONG).show();
            return;
        }
        if (android.os.Build.VERSION.SDK_INT >= 26) {
            boolean allowed;
            try {
                allowed = getPackageManager().canRequestPackageInstalls();
            } catch (Throwable t) {
                allowed = true;
            }
            if (!allowed) {
                AlertDialog.Builder b = new AlertDialog.Builder(this);
                b.setTitle("Allow installs from this app");
                b.setMessage("Android will not install the update until you allow this app to install apps. "
                        + "On the next screen, turn on Allow from this source, then come back here and press Install update.");
                b.setPositiveButton("Open settings", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface d, int which) {
                        awaitingInstallPermission = true;
                        openInstallSettings();
                    }
                });
                b.setNegativeButton("Cancel", null);
                b.show();
                return;
            }
        }
        launchInstaller();
    }

    private void openInstallSettings() {
        try {
            Intent i = new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES);
            i.setData(Uri.parse("package:" + getPackageName()));
            startActivity(i);
        } catch (Exception e) {
            try {
                startActivity(new Intent(android.provider.Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES));
            } catch (Exception x) {
                Toast.makeText(this, "The phone's settings could not be opened. Open Settings, then Apps, then this app, and allow installs.",
                        Toast.LENGTH_LONG).show();
            }
        }
    }

    private void launchInstaller() {
        try {
            Uri uri = ApkFileProvider.uriFor(downloadedApk);
            Intent i = new Intent(Intent.ACTION_VIEW);
            i.setDataAndType(uri, "application/vnd.android.package-archive");
            i.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
            announce("Android's installer is open. Follow the steps on the screen to finish the update.");
        } catch (Exception e) {
            Toast.makeText(this, "The installer could not be opened: " + e.getClass().getSimpleName(), Toast.LENGTH_LONG).show();
        }
    }

    /** Coming back from the permission screen: carry on with the install he already asked for. */
    @Override
    protected void onResume() {
        super.onResume();
        if (awaitingInstallPermission) {
            awaitingInstallPermission = false;
            boolean allowed;
            try {
                allowed = android.os.Build.VERSION.SDK_INT < 26 || getPackageManager().canRequestPackageInstalls();
            } catch (Throwable t) {
                allowed = true;
            }
            if (allowed && downloadedApk != null && downloadedApk.exists()) {
                installApk();
            }
        }
    }

    private void announce(String text) {
        View root = getWindow() != null ? getWindow().getDecorView() : null;
        if (root != null && android.os.Build.VERSION.SDK_INT >= 16) {
            root.announceForAccessibility(text);
        }
    }

    /** Asks GitHub for the newest release on a background thread; the screen stays usable. */
    private void checkForUpdate() {
        updateButton.setEnabled(false);
        updateButton.setText("Checking for update");
        Toast.makeText(this, "Checking for update", Toast.LENGTH_SHORT).show();
        new Thread(new Runnable() {
            public void run() {
                final UpdateChecker.Result result = UpdateChecker.check(SettingsActivity.this);
                runOnUiThread(new Runnable() {
                    public void run() {
                        if (isFinishing()) return;
                        updateButton.setEnabled(true);
                        if (result.newer && result.apkUrl != null && result.apkUrl.length() > 0) {
                            updateUrl = result.url;
                            updateApkUrl = result.apkUrl;
                            updateVersion = result.version;
                            String shown = UpdateChecker.cleanVersion(result.version);
                            updateButton.setText(shown.length() == 0 ? "Download update" : "Download version " + shown);
                            showUpdateDialog();
                        } else if (result.newer && result.url != null && result.url.length() > 0) {
                            updateUrl = result.url;
                            updateApkUrl = "";
                            updateVersion = result.version;
                            updateButton.setText("Open version " + result.version + " in the browser");
                        } else {
                            updateButton.setText("Check for update");
                        }
                        Toast.makeText(SettingsActivity.this, result.message, Toast.LENGTH_LONG).show();
                        announce(result.message);
                    }
                });
            }
        }, "update-check").start();
    }

    private void chooseLanguage() {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle(Lang.t(this, "language"));
        // A to Z by the name of each language, the same order everywhere the app lists languages.
        builder.setItems(Lang.namesAlphabetical(), new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                int code = Lang.ALPHA[which];
                prefs.edit().putString("lang_code", Lang.CODES[code]).putInt("lang_index", code).commit();
                recreate();
            }
        });
        builder.show();
    }

    private void openLink(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            Toast.makeText(this, url, Toast.LENGTH_LONG).show();
        }
    }
}
