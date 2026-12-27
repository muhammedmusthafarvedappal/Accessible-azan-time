package com.musthafa.prayertime;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.speech.RecognizerIntent;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;

/**
 * The Quran screen: a reciter or a language, a surah, and a player with the usual controls, a sleep timer
 * and a download. Every control is a real button with a spoken label, so TalkBack reaches all of it.
 */
public class QuranActivity extends Activity {

    private static final int SPEECH_REQUEST = 7101;

    private int reciter = 0;
    private int surah = 1;

    private TextView status;
    private Button reciterButton;
    private Button surahButton;
    /** True when the player should start as soon as the file is ready. False when it only loads. */
    private boolean playWhenReady = true;
    /** Which translation of the meaning is being played, or -1 for the recitation itself. */
    private int trans = -1;
    private Button playButton;
    private Button sleepButton;
    private Button downloadButton;
    private Button speedButton;
    private Button slowerButton;
    private Button fasterButton;

    /** The speeds the player offers, from half speed to twice as fast. */
    private static final float[] SPEEDS = {0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f};
    private static final String[] SPEED_LABELS = {
            "Half speed", "0.75 times", "Normal", "1.25 times", "1.5 times", "Twice as fast",
    };
    private float speed = 1.0f;

    private MediaPlayer player;
    private boolean prepared = false;
    private boolean playing = false;
    private boolean downloading = false;

    private Handler handler;
    private long sleepUntil = 0;
    private Runnable sleepStop;
    private Runnable sleepTick;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);
        handler = new Handler(Looper.getMainLooper());
        trans = getIntent().getIntExtra("translation", -1);
        if (trans < 0 || trans >= QuranData.transCount()) trans = -1;
        speed = getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getFloat("quran_speed", 1.0f);
        if (speedIndex() < 0) speed = 1.0f;

        // There is no ayah by ayah and no juz anywhere now, so an old choice of either is cleared.
        getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit()
                .putBoolean("quran_ayah_mode", false)
                .putBoolean("quran_trans_ayah", false)
                .remove("quran_juz")
                .commit();

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText(trans >= 0 ? "Quran, translation audio" : "Quran");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, dp(8));
        root.addView(title);

        reciterButton = new Button(this);
        reciterButton.setMinHeight(dp(56));
        reciterButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseReciter(); }
        });
        root.addView(reciterButton);

        surahButton = new Button(this);
        surahButton.setMinHeight(dp(56));
        surahButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseSurah(); }
        });
        root.addView(surahButton);

        status = new TextView(this);
        status.setTextSize(16);
        status.setPadding(0, dp(12), 0, dp(8));
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        root.addView(status);

        Button previous = new Button(this);
        previous.setText("Previous Surah");
        previous.setMinHeight(dp(56));
        previous.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { previousSurah(); }
        });
        root.addView(previous);


        Button rewind = new Button(this);
        rewind.setText("Rewind 10 seconds");
        rewind.setMinHeight(dp(56));
        rewind.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { seekBy(-10000); }
        });
        root.addView(rewind);

        playButton = new Button(this);
        playButton.setMinHeight(dp(64));
        playButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { togglePlay(); }
        });
        root.addView(playButton);

        // The recitation's volume, one button for each way. Both the surah playback and the ayah by
        // ayah playback play through this one player, so this one pair of buttons covers both.
        Button volumeUp = new Button(this);
        volumeUp.setText("Volume up");
        volumeUp.setMinHeight(dp(56));
        volumeUp.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { say(Volume.step(QuranActivity.this, 1), false); }
        });
        root.addView(volumeUp);

        Button volumeDown = new Button(this);
        volumeDown.setText("Volume down");
        volumeDown.setMinHeight(dp(56));
        volumeDown.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { say(Volume.step(QuranActivity.this, -1), false); }
        });
        root.addView(volumeDown);

        Button forward = new Button(this);
        forward.setText("Forward 10 seconds");
        forward.setMinHeight(dp(56));
        forward.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { seekBy(10000); }
        });
        root.addView(forward);


        Button next = new Button(this);
        next.setText("Next Surah");
        next.setMinHeight(dp(56));
        next.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { nextSurah(); }
        });
        root.addView(next);

        sleepButton = new Button(this);
        sleepButton.setMinHeight(dp(56));
        sleepButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { askSleepTimer(); }
        });
        root.addView(sleepButton);

        speedButton = new Button(this);
        speedButton.setMinHeight(dp(56));
        speedButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseSpeed(); }
        });
        root.addView(speedButton);

        slowerButton = new Button(this);
        slowerButton.setText("Slower");
        slowerButton.setMinHeight(dp(56));
        slowerButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { stepSpeed(-1); }
        });
        root.addView(slowerButton);

        fasterButton = new Button(this);
        fasterButton.setText("Faster");
        fasterButton.setMinHeight(dp(56));
        fasterButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { stepSpeed(1); }
        });
        root.addView(fasterButton);

        downloadButton = new Button(this);
        downloadButton.setText(trans >= 0 ? "Download this surah in this language" : "Download this surah");
        downloadButton.setMinHeight(dp(56));
        downloadButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { download(); }
        });
        root.addView(downloadButton);

        Button close = new Button(this);
        close.setText("Close");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                stopPlayer();
                finish();
            }
        });
        root.addView(close);

        sleepStop = new Runnable() {
            public void run() {
                stopPlayer();
                sleepUntil = 0;
                updateSleepButton();
                say("The recitation has stopped. Your sleep timer is finished.", true);
            }
        };
        sleepTick = new Runnable() {
            public void run() {
                if (sleepUntil <= 0) return;
                updateSleepButton();
                if (System.currentTimeMillis() < sleepUntil) {
                    handler.postDelayed(sleepTick, 30000);
                }
            }
        };

        setContentView(scroll);
        Ui.polish(this);
        Ui.primary(playButton);
        updateLabels();
        updatePlayButton();
        updateSleepButton();
        say(trans >= 0
                ? "Translation audio in " + QuranData.transName(trans) + ". Choose a surah, then press Play. Each surah plays as one whole file."
                : "Choose a reciter and a surah, then press Play.", false);
    }

    // ---- choosing ----

    private void chooseReciter() {
        if (trans >= 0) {
            chooseLanguage();
            return;
        }
        Picker.show(this, "Reciter", QuranData.reciterPickerLabels(), reciter, new Picker.OnPick() {
            public void picked(int index) {
                reciter = index;
                updateLabels();
                if (playing) startSurah();
            }
        });
    }

    /** The language the meaning is read out in, for translation audio. */
    private void chooseLanguage() {
        String[] items = new String[QuranData.transCount()];
        for (int i = 0; i < items.length; i++) items[i] = QuranData.transName(i);
        Picker.show(this, "Translation language", items, trans, new Picker.OnPick() {
            public void picked(int index) {
                trans = index;
                getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit()
                        .putInt("quran_trans_lang", trans).commit();
                updateLabels();
                if (playing) startSurah();
                say("Translation audio in " + QuranData.transName(trans) + ".", true);
            }
        });
    }

    private void chooseSurah() {
        String[] items = new String[114];
        for (int i = 0; i < 114; i++) {
            String label = QuranData.surahLabel(i + 1);
            if (!QuranData.hasSurah(reciter, i + 1)) {
                label = label + ", not recorded by " + QuranData.reciterLabel(reciter);
            }
            items[i] = label;
        }
        Picker.show(this, "Surah", items, surah - 1, new Picker.OnPick() {
            public void picked(int index) {
                surah = index + 1;
                updateLabels();
                startSurah(false);
            }
        });
    }

    private void updateLabels() {
        if (trans >= 0) {
            reciterButton.setText("Language: " + QuranData.transName(trans));
            surahButton.setText("Surah: " + QuranData.surahLabel(surah));
        } else {
            reciterButton.setText("Reciter: " + QuranData.reciterPickerLabel(reciter));
            surahButton.setText("Surah: " + QuranData.surahLabel(surah));
        }
        if (speedButton != null) speedButton.setText("Speed: " + SPEED_LABELS[speedIndex()].toLowerCase());
    }

    // ---- how fast it plays ----

    private int speedIndex() {
        for (int i = 0; i < SPEEDS.length; i++) {
            if (Math.abs(SPEEDS[i] - speed) < 0.01f) return i;
        }
        return -1;
    }

    /** True on a phone that can change the speed of the sound at all. */
    private boolean canChangeSpeed() {
        return android.os.Build.VERSION.SDK_INT >= 23;
    }

    /** The whole list, so he can set a slower speed before he presses Play. */
    private void chooseSpeed() {
        if (!canChangeSpeed()) {
            say("This phone cannot change the speed of the sound, so it stays at normal speed.", true);
            return;
        }
        Picker.show(this, "Playback speed", SPEED_LABELS, speedIndex(), new Picker.OnPick() {
            public void picked(int index) {
                setSpeed(SPEEDS[index]);
            }
        });
    }

    /** One step slower or faster, and it says where it landed. */
    private void stepSpeed(int direction) {
        if (!canChangeSpeed()) {
            say("This phone cannot change the speed of the sound, so it stays at normal speed.", true);
            return;
        }
        int i = speedIndex() + direction;
        if (i < 0 || i >= SPEEDS.length) {
            say(direction < 0 ? "That is the slowest speed." : "That is the fastest speed.", true);
            return;
        }
        setSpeed(SPEEDS[i]);
    }

    private void setSpeed(float value) {
        speed = value;
        getSharedPreferences("prayer_times", Context.MODE_PRIVATE).edit().putFloat("quran_speed", speed).commit();
        updateLabels();
        applySpeed();
        say("Speed: " + SPEED_LABELS[speedIndex()].toLowerCase() + ".", true);
    }

    /**
     * Hands the speed to the player. Only while it is playing: setting it on a player that is
     * paused can start it again on some phones, and the speed is put back the moment it starts.
     */
    private void applySpeed() {
        if (player == null || !prepared || !playing || !canChangeSpeed()) return;
        try {
            android.media.PlaybackParams params = new android.media.PlaybackParams();
            params.setSpeed(speed);
            player.setPlaybackParams(params);
        } catch (Exception e) {
            say("The speed could not be changed on this phone.", true);
        }
    }

    // ---- playing ----

    private void togglePlay() {
        if (playing && player != null) {
            try {
                player.pause();
            } catch (Exception ignored) {
            }
            playing = false;
            updatePlayButton();
            say("Paused.", false);
            return;
        }
        if (player != null && prepared) {
            try {
                player.start();
                playing = true;
                updatePlayButton();
                applySpeed();
                say("Playing " + QuranData.surahLabel(surah) + ".", false);
                return;
            } catch (Exception ignored) {
            }
        }
        startSurah();
    }

    private void startSurah() {
        startSurah(true);
    }

    private void startSurah(boolean play) {
        playWhenReady = play;
        stopPlayer();
        final int playingSurah = surah;
        final int playingReciter = reciter;
        final int playingTrans = trans;
        final String what = playingTrans >= 0
                ? QuranData.surahLabel(playingSurah) + ", " + QuranData.transName(playingTrans) + " translation"
                : QuranData.surahLabel(playingSurah) + ", " + QuranData.reciterLabel(playingReciter);
        if (playingTrans < 0 && !QuranData.hasSurah(playingReciter, playingSurah)) {
            prepared = false;
            playing = false;
            updatePlayButton();
            say(QuranData.reciterLabel(playingReciter) + " has not recorded " + QuranData.surahLabel(playingSurah)
                    + ". He has recorded " + QuranData.recordedList(playingReciter) + ".", true);
            return;
        }
        try {
            player = new MediaPlayer();
            player.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build());
            player.setDataSource(this, android.net.Uri.parse(playingTrans >= 0
                            ? QuranData.transSurahUrl(playingTrans, playingSurah)
                            : QuranData.surahUrl(playingReciter, playingSurah)),
                    playingTrans >= 0 ? new java.util.HashMap<String, String>() : QuranData.headers(playingReciter));
            player.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
                public void onPrepared(MediaPlayer mp) {
                    prepared = true;
                    if (!playWhenReady) {
                        playing = false;
                        updatePlayButton();
                        say("Loaded " + what + ". Press Play to start.", false);
                        return;
                    }
                    playing = true;
                    updatePlayButton();
                    try {
                        mp.start();
                    } catch (Exception e) {
                        failed();
                        return;
                    }
                    applySpeed();
                    say("Playing " + what + ".", false);
                }
            });
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                public void onCompletion(MediaPlayer mp) {
                    if (surah < 114) nextSurah();
                    else {
                        playing = false;
                        updatePlayButton();
                        say("That was the last surah.", false);
                    }
                }
            });
            player.setOnErrorListener(new MediaPlayer.OnErrorListener() {
                public boolean onError(MediaPlayer mp, int what, int extra) {
                    failed();
                    return true;
                }
            });
            player.prepareAsync();
            say("Loading " + QuranData.surahLabel(playingSurah) + ".", false);
        } catch (Exception e) {
            failed();
        }
    }

    private void failed() {
        prepared = false;
        playing = false;
        stopPlayer();
        updatePlayButton();
        say(trans >= 0
                ? "The translation did not start. Check the internet connection, then press Play again."
                : "The recitation did not start. Check the internet connection, then press Play again.", true);
    }

    private void previousSurah() {
        int found = 0;
        for (int s2 = surah - 1; s2 >= 1; s2--) {
            if (QuranData.hasSurah(reciter, s2)) {
                found = s2;
                break;
            }
        }
        if (found == 0) {
            say(trans >= 0 ? "This is the first surah." : "This is the first surah " + QuranData.reciterLabel(reciter) + " has.", false);
            return;
        }
        surah = found;
        updateLabels();
        startSurah();
    }

    private void nextSurah() {
        int found = QuranData.nextRecorded(reciter, surah + 1);
        if (found == 0) {
            say(trans >= 0 ? "That is the last surah." : "That is the last surah " + QuranData.reciterLabel(reciter) + " has.", false);
            playing = false;
            updatePlayButton();
            return;
        }
        surah = found;
        updateLabels();
        startSurah();
    }

    private void seekBy(int millis) {
        if (player == null || !prepared) {
            say("Start the recitation first.", false);
            return;
        }
        try {
            int to = player.getCurrentPosition() + millis;
            if (to < 0) to = 0;
            player.seekTo(to);
            say(millis < 0 ? "10 seconds back." : "10 seconds forward.", false);
        } catch (Exception ignored) {
        }
    }

    private void updatePlayButton() {
        if (playButton == null) return;
        playButton.setText(playing ? "Pause" : "Play");
    }

    private void stopPlayer() {
        prepared = false;
        playing = false;
        try {
            if (player != null) {
                if (player.isPlaying()) player.stop();
                player.release();
            }
        } catch (Exception ignored) {
        }
        player = null;
        updatePlayButton();
    }

    // ---- the sleep timer ----

    private void askSleepTimer() {
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(12));

        TextView label = new TextView(this);
        label.setText("How long should it play? For example 22 minutes, or 2 hours.");
        label.setTextSize(16);
        box.addView(label);

        final EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setHint("22 minutes");
        input.setMinHeight(dp(56));
        box.addView(input);

        Button voice = new Button(this);
        voice.setText("Say it instead");
        voice.setMinHeight(dp(56));
        voice.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startVoice(); }
        });
        box.addView(voice);

        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Sleep timer");
        b.setView(box);
        b.setPositiveButton("Save", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                applySleep(input.getText() == null ? "" : input.getText().toString());
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void startVoice() {
        try {
            Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            i.putExtra(RecognizerIntent.EXTRA_PROMPT, "How long should it play?");
            startActivityForResult(i, SPEECH_REQUEST);
        } catch (Exception e) {
            say("This phone cannot listen for speech. Type the time instead.", true);
        }
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == SPEECH_REQUEST && resultCode == RESULT_OK && data != null) {
            ArrayList<String> results = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (results != null && !results.isEmpty()) applySleep(results.get(0));
        }
    }

    private void applySleep(String text) {
        int seconds = Durations.seconds(text);
        if (seconds <= 0) {
            say("I could not understand that. Say it like 22 minutes, or 2 hours.", true);
            return;
        }
        cancelSleep();
        sleepUntil = System.currentTimeMillis() + seconds * 1000L;
        handler.postDelayed(sleepStop, seconds * 1000L);
        handler.postDelayed(sleepTick, 30000);
        updateSleepButton();
        say("Sleep timer set for " + Durations.describe(seconds) + ". The recitation will stop by itself.", true);
    }

    private void cancelSleep() {
        if (handler != null) {
            if (sleepStop != null) handler.removeCallbacks(sleepStop);
            if (sleepTick != null) handler.removeCallbacks(sleepTick);
        }
        sleepUntil = 0;
        updateSleepButton();
    }

    private void updateSleepButton() {
        if (sleepButton == null) return;
        if (sleepUntil <= 0) {
            sleepButton.setText("Sleep timer: off");
            return;
        }
        long left = sleepUntil - System.currentTimeMillis();
        if (left < 0) left = 0;
        int minutes = (int) Math.ceil(left / 60000.0);
        String text = "Sleep timer: " + (minutes <= 1 ? "less than a minute left" : minutes + " minutes left");
        sleepButton.setText(text);
    }

    // ---- downloading ----

    private void download() {
        if (downloading) {
            say("A download is already running.", true);
            return;
        }
        final int r = reciter;
        final int s = surah;
        final int lang = trans;
        if (lang < 0 && !QuranData.hasSurah(r, s)) {
            say(QuranData.reciterLabel(r) + " has not recorded " + QuranData.surahLabel(s)
                    + ", so there is nothing to download.", true);
            return;
        }
        final String url = lang >= 0 ? QuranData.transSurahUrl(lang, s) : QuranData.surahUrl(r, s);
        final String folder = lang >= 0
                ? "Quran/Translation " + safe(QuranData.transName(lang))
                : "Quran/" + safe(QuranData.reciterLabel(r));
        final String by = lang >= 0 ? "in " + QuranData.transName(lang) : "by " + QuranData.reciterLabel(r);
        downloading = true;
        downloadButton.setEnabled(false);
        say("Downloading " + QuranData.surahLabel(s) + " " + by + ".", true);

        new Thread(new Runnable() {
            public void run() {
                HttpURLConnection con = null;
                InputStream in = null;
                FileOutputStream out = null;
                String savedPath = null;
                try {
                    File base = getExternalFilesDir(Environment.DIRECTORY_MUSIC);
                    if (base == null) base = getExternalFilesDir(null);
                    File dir = new File(base, folder);
                    if (!dir.exists()) dir.mkdirs();
                    File file = new File(dir, fileName(s));
                    con = (HttpURLConnection) new URL(url).openConnection();
                    con.setConnectTimeout(15000);
                    con.setReadTimeout(30000);
                    con.setRequestProperty("User-Agent", "AccessibleAzanTime/0.1");
                    for (java.util.Map.Entry<String, String> h : (lang >= 0
                            ? new java.util.HashMap<String, String>()
                            : QuranData.headers(r)).entrySet()) {
                        con.setRequestProperty(h.getKey(), h.getValue());
                    }
                    int code = con.getResponseCode();
                    if (code != 200) throw new Exception("http " + code);
                    long total = con.getContentLength();
                    in = con.getInputStream();
                    out = new FileOutputStream(file);
                    byte[] buffer = new byte[16384];
                    long done = 0;
                    int lastPercent = -1;
                    int read;
                    while ((read = in.read(buffer)) > 0) {
                        out.write(buffer, 0, read);
                        done += read;
                        if (total > 0) {
                            int percent = (int) (done * 100 / total);
                            if (percent >= lastPercent + 10) {
                                lastPercent = percent;
                                announce("Downloading " + QuranData.surahLabel(s) + ", " + percent + " percent.");
                            }
                        }
                    }
                    out.flush();
                    savedPath = file.getAbsolutePath();
                } catch (Exception e) {
                    savedPath = null;
                } finally {
                    try { if (out != null) out.close(); } catch (Exception ignored) { }
                    try { if (in != null) in.close(); } catch (Exception ignored) { }
                    if (con != null) con.disconnect();
                }
                final String path = savedPath;
                runOnUiThread(new Runnable() {
                    public void run() {
                        downloading = false;
                        downloadButton.setEnabled(true);
                        if (path == null) {
                            say("The download did not finish. Check the internet connection and try again.", true);
                        } else {
                            say("Saved. " + QuranData.surahLabel(s) + " " + by + " is on the phone at " + path, true);
                        }
                    }
                });
            }
        }).start();
    }

    private void announce(final String message) {
        runOnUiThread(new Runnable() {
            public void run() {
                if (status != null) status.setText(message);
            }
        });
    }

    private String fileName(int s) {
        String name = QuranData.SURAHS[s - 1];
        return (s < 10 ? "00" : (s < 100 ? "0" : "")) + s + "-" + safe(name) + ".mp3";
    }

    private String safe(String name) {
        return name.replaceAll("[^A-Za-z0-9 -]", "").trim();
    }

    private void say(String message, boolean toast) {
        // The line is a polite live region, so it is read once when the words change.
        if (status != null) {
            status.setText(message);
        }
        if (toast) Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    @Override
    public void onBackPressed() {
        stopPlayer();
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        if (handler != null) handler.removeCallbacksAndMessages(null);
        if (isFinishing()) stopPlayer();
        super.onDestroy();
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
