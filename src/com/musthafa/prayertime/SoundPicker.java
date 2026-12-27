package com.musthafa.prayertime;

import android.Manifest;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.media.MediaPlayer;
import android.media.MediaRecorder;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.OpenableColumns;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.io.File;

/**
 * The one sound chooser in the app, used by the reminders and by the sunrise alert.
 *
 * It shows the plain beeps and chimes that come with the app, and anything he added from the
 * phone or recorded himself. Every sound can be played before it is chosen, the chosen one is
 * named on the row behind it, and a recording has a clear start, a clear stop, a playback, and
 * then Keep or Record again.
 *
 * The screen that owns it passes onActivityResult and onRequestPermissionsResult here.
 */
public class SoundPicker {

    /** The request code for picking a sound file from the phone. */
    public static final int PICK_FILE = 4101;
    /** The request code for the microphone. */
    public static final int ASK_MIC = 4102;

    public interface OnChosen {
        void onChosen(String key);
    }

    private static final int MAX_RECORD_SECONDS = 60;

    private final Activity activity;
    private final OnChosen callback;
    private final Handler handler = new Handler(Looper.getMainLooper());

    private AlertDialog dialog;
    private AlertDialog recordDialog;
    private TextView recordStatus;
    private Button recordToggle;
    private Button recordKeep;
    private Button recordAgain;
    private MediaRecorder recorder;
    private File recordFile;
    private String pendingKey;
    private Runnable stopAtLimit;

    private MediaPlayer preview;
    private String title;

    public SoundPicker(Activity activity, OnChosen callback) {
        this.activity = activity;
        this.callback = callback;
    }

    /** Opens the chooser. currentKey is only used to say which one is chosen now. */
    public void show(String title) {
        this.title = title;
        ScrollView sc = new ScrollView(activity);
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(8), dp(8), dp(8), dp(8));

        // No sound is a row in the same list, so silence is chosen the same way as a chime and
        // nothing has to be decided in a dialog before he gets here.
        Button none = new Button(activity);
        none.setText("No sound");
        none.setMinHeight(dp(56));
        none.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                if (callback != null) callback.onChosen(Sounds.NONE);
                close();
            }
        });
        box.addView(none);

        for (int i = 0; i < Sounds.BUILT_IN.length; i++) {
            String key = Sounds.BUILT_IN[i];
            box.addView(soundRow(key, Sounds.label(activity, key)));
        }

        int userCount = AdhanStore.count(activity);
        for (int i = 0; i < userCount; i++) {
            String key = AdhanStore.key(i);
            box.addView(soundRow(key, AdhanStore.labelFor(activity, key)));
        }

        TextView hint = new TextView(activity);
        hint.setText(userCount == 0
                ? "You can also add a sound from the phone, or record one yourself, with the buttons below."
                : "The sounds above your own are the ones that come with the app.");
        hint.setTextSize(15);
        hint.setPadding(0, dp(12), 0, 0);
        box.addView(hint);

        Button add = new Button(activity);
        add.setText("Add a sound from the phone");
        add.setMinHeight(dp(56));
        add.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { pickFile(); }
        });
        box.addView(add);

        Button rec = new Button(activity);
        rec.setText("Record sound");
        rec.setMinHeight(dp(56));
        rec.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { openRecorder(); }
        });
        box.addView(rec);

        sc.addView(box);

        AlertDialog.Builder b = new AlertDialog.Builder(activity);
        b.setTitle(title);
        b.setView(sc);
        b.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) { close(); }
        });
        dialog = b.show();
    }

    /** One sound: its name, a Play button to hear it first, and a Use button to pick it. */
    private View soundRow(final String key, String label) {
        LinearLayout col = new LinearLayout(activity);
        col.setOrientation(LinearLayout.VERTICAL);
        col.setPadding(0, dp(8), 0, dp(8));

        TextView name = new TextView(activity);
        name.setText(label);
        name.setTextSize(16);
        // The Play and Use buttons carry the name, so this line is not read a second time.
        name.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);
        col.addView(name);

        LinearLayout row = new LinearLayout(activity);
        row.setOrientation(LinearLayout.HORIZONTAL);

        Button play = new Button(activity);
        play.setText("Play " + label);
        play.setMinHeight(dp(52));
        play.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
        play.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { playPreview(key); }
        });
        row.addView(play);

        Button use = new Button(activity);
        use.setText("Use " + label);
        use.setMinHeight(dp(52));
        use.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1.2f));
        use.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                choose(key);
            }
        });
        row.addView(use);

        col.addView(row);
        return col;
    }

    private void choose(String key) {
        String label = Sounds.label(activity, key);
        close();
        if (callback != null) callback.onChosen(key);
        announce(label);
    }

    // ---- a file from the phone ----

    private void pickFile() {
        try {
            Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
            intent.setType("audio/*");
            intent.addCategory(Intent.CATEGORY_OPENABLE);
            activity.startActivityForResult(Intent.createChooser(intent, "Pick a sound"), PICK_FILE);
        } catch (Exception e) {
            Toast.makeText(activity, "This phone has no file picker to choose a sound from.", Toast.LENGTH_LONG).show();
        }
    }

    /** Called by the screen when the file picker comes back. Returns true when it was ours. */
    public boolean onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != PICK_FILE) return false;
        if (resultCode == Activity.RESULT_OK && data != null && data.getData() != null) {
            Uri uri = data.getData();
            String name = displayNameOf(uri);
            String key = AdhanStore.add(activity, uri, name);
            if (key != null) {
                close();
                if (callback != null) callback.onChosen(key);
                announce(Sounds.label(activity, key));
            } else {
                Toast.makeText(activity, "That file could not be added. Try another one.", Toast.LENGTH_LONG).show();
            }
        }
        return true;
    }

    private String displayNameOf(Uri uri) {
        Cursor c = null;
        try {
            c = activity.getContentResolver().query(uri, null, null, null, null);
            if (c != null && c.moveToFirst()) {
                int i = c.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                if (i >= 0) {
                    String n = c.getString(i);
                    if (n != null && n.length() > 0) return n;
                }
            }
        } catch (Exception e) {
        } finally {
            try { if (c != null) c.close(); } catch (Exception e) { }
        }
        return "My sound";
    }

    // ---- a recording of his own ----

    private void openRecorder() {
        LinearLayout box = new LinearLayout(activity);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(12));

        recordStatus = new TextView(activity);
        recordStatus.setText("Press Start recording, then speak. Press Stop recording when you are done.");
        recordStatus.setTextSize(16);
        if (Build.VERSION.SDK_INT >= 19) {
            recordStatus.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        }
        box.addView(recordStatus);

        recordToggle = new Button(activity);
        recordToggle.setText("Start recording");
        recordToggle.setMinHeight(dp(64));
        recordToggle.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { toggleRecording(); }
        });
        box.addView(recordToggle);

        recordKeep = new Button(activity);
        recordKeep.setText("Keep this sound");
        recordKeep.setMinHeight(dp(56));
        recordKeep.setEnabled(false);
        recordKeep.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { keepRecording(); }
        });
        box.addView(recordKeep);

        recordAgain = new Button(activity);
        recordAgain.setText("Record again");
        recordAgain.setMinHeight(dp(56));
        recordAgain.setEnabled(false);
        recordAgain.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                discardPending();
                startRecording();
            }
        });
        box.addView(recordAgain);

        AlertDialog.Builder b = new AlertDialog.Builder(activity);
        b.setTitle("Record a sound");
        b.setView(box);
        b.setNegativeButton("Close", null);
        recordDialog = b.show();
        recordDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            public void onDismiss(DialogInterface d) { closeRecorder(); }
        });
    }

    private void toggleRecording() {
        if (recorder != null) {
            stopRecording();
            return;
        }
        if (Build.VERSION.SDK_INT >= 23
                && activity.checkSelfPermission(Manifest.permission.RECORD_AUDIO) != PackageManager.PERMISSION_GRANTED) {
            // Asked here, the first time he presses Record, and nowhere else.
            activity.requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, ASK_MIC);
            return;
        }
        startRecording();
    }

    /** Called by the screen when the permission answer comes back. Returns true when it was ours. */
    public boolean onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (requestCode != ASK_MIC) return false;
        boolean granted = grantResults != null && grantResults.length > 0
                && grantResults[0] == PackageManager.PERMISSION_GRANTED;
        if (granted) {
            startRecording();
        } else {
            explainMicRefused();
        }
        return true;
    }

    /** Says plainly what happens without the microphone, and offers the way round it. */
    private void explainMicRefused() {
        AlertDialog.Builder b = new AlertDialog.Builder(activity);
        b.setTitle("Microphone not allowed");
        b.setMessage("The app needs the microphone to record a sound. Nothing is recorded until you press Start recording, "
                + "and nothing is sent anywhere. Without it you can still pick one of the sounds that come with the app, "
                + "or a file from the phone.");
        b.setPositiveButton("Ask again", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                if (Build.VERSION.SDK_INT >= 23) {
                    activity.requestPermissions(new String[]{Manifest.permission.RECORD_AUDIO}, ASK_MIC);
                }
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void startRecording() {
        discardPending();
        try {
            File dir = new File(activity.getFilesDir(), "adhans");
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
            if (recordToggle != null) {
                recordToggle.setText("Stop recording");
            }
            setStatus("Recording now. Press Stop recording when you are done.");
            if (recordKeep != null) recordKeep.setEnabled(false);
            if (recordAgain != null) recordAgain.setEnabled(false);
            stopAtLimit = new Runnable() {
                public void run() {
                    if (recorder != null) {
                        setStatus("That is the longest a sound can be. Stopping now.");
                        stopRecording();
                    }
                }
            };
            handler.postDelayed(stopAtLimit, MAX_RECORD_SECONDS * 1000L);
        } catch (Exception e) {
            if (recorder != null) {
                try { recorder.release(); } catch (Exception x) { }
                recorder = null;
            }
            setStatus("The recording could not start. Please try again.");
        }
    }

    private void stopRecording() {
        cancelLimit();
        boolean failed = false;
        try {
            if (recorder != null) recorder.stop();
        } catch (Exception e) {
            failed = true;
        }
        try {
            if (recorder != null) recorder.release();
        } catch (Exception e) {
        }
        recorder = null;
        if (recordToggle != null) {
            recordToggle.setText("Start recording");
        }
        if (failed || recordFile == null || !recordFile.exists() || recordFile.length() < 2000) {
            if (recordFile != null) {
                try { recordFile.delete(); } catch (Exception e) { }
            }
            recordFile = null;
            setStatus("That recording did not work. Press Start recording and try again.");
            return;
        }
        pendingKey = AdhanStore.addFromFile(activity, recordFile, AdhanStore.recordingName(activity));
        if (pendingKey == null) {
            try { recordFile.delete(); } catch (Exception e) { }
            recordFile = null;
            setStatus("That recording could not be saved. Please try again.");
            return;
        }
        setStatus("Recorded. Playing it back now.");
        if (recordKeep != null) recordKeep.setEnabled(true);
        if (recordAgain != null) recordAgain.setEnabled(true);
        playPreview(pendingKey);
    }

    private void keepRecording() {
        if (pendingKey == null) return;
        String key = pendingKey;
        pendingKey = null;
        closeRecorder();
        close();
        if (callback != null) callback.onChosen(key);
        announce(Sounds.label(activity, key));
    }

    private void discardPending() {
        if (pendingKey != null) {
            AdhanStore.remove(activity, pendingKey);
            pendingKey = null;
        }
    }

    private void closeRecorder() {
        cancelLimit();
        stopPreview();
        if (recorder != null) {
            try { recorder.stop(); } catch (Exception e) { }
            try { recorder.release(); } catch (Exception e) { }
            recorder = null;
            if (recordFile != null) {
                try { recordFile.delete(); } catch (Exception e) { }
            }
        }
        recordFile = null;
        discardPending();
        recordStatus = null;
        recordToggle = null;
        recordKeep = null;
        recordAgain = null;
        recordDialog = null;
    }

    private void cancelLimit() {
        if (stopAtLimit != null) {
            handler.removeCallbacks(stopAtLimit);
            stopAtLimit = null;
        }
    }

    private void setStatus(String text) {
        if (recordStatus != null) {
            recordStatus.setText(text);
        }
    }

    // ---- hearing it first ----

    /** Plays a sound at the adhan volume, so he knows which one it is before choosing it. */
    public void playPreview(String key) {
        try {
            stopPreview();
            if (AdhanStore.isUserKey(key)) {
                String path = AdhanStore.path(activity, AdhanStore.indexOf(key));
                if (path == null) return;
                preview = new MediaPlayer();
                preview.setDataSource(path);
                preview.prepare();
            } else {
                int res = Sounds.resFor(key);
                if (res == 0) return;
                preview = MediaPlayer.create(activity, res);
            }
            if (preview == null) return;
            float v = ThemeMode.adhanVolume(activity) / 100f;
            preview.setVolume(v, v);
            preview.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                public void onCompletion(MediaPlayer mp) { stopPreview(); }
            });
            preview.start();
        } catch (Exception e) {
            stopPreview();
        }
    }

    private void stopPreview() {
        try {
            if (preview != null) {
                if (preview.isPlaying()) preview.stop();
                preview.release();
            }
        } catch (Exception e) {
        }
        preview = null;
    }

    private void announce(String text) {
        Toast.makeText(activity, "Sound: " + text, Toast.LENGTH_SHORT).show();
    }

    /** Closes everything this picker opened. Call it from the screen's onDestroy. */
    public void close() {
        cancelLimit();
        stopPreview();
        if (recordDialog != null && recordDialog.isShowing()) recordDialog.dismiss();
        recordDialog = null;
        if (dialog != null && dialog.isShowing()) dialog.dismiss();
        dialog = null;
    }

    private int dp(int value) {
        return Ui.dp(activity, value);
    }
}
