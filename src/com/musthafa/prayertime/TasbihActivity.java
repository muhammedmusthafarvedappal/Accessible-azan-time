package com.musthafa.prayertime;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.media.AudioAttributes;
import android.media.SoundPool;
import android.os.Bundle;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;

/**
 * A tasbih counter: start, tap to count, hear each number, save the dhikr by name, and keep a list
 * of saved dhikrs. A saved dhikr can be opened again and carries on from the count it was saved at,
 * and it can be deleted. Everything is a real button with real text, so TalkBack reaches all of it.
 */
public class TasbihActivity extends Activity {

    private static final String PREFS = "prayer_times";
    private static final String KEY_SAVED = "tasbih_saved";

    private SharedPreferences prefs;
    private AlertDialog dialog;
    private TextView countLine;
    private TextView dhikrLine;
    private Button countButton;
    private int count = 0;
    private boolean started = false;
    private String dhikrName = "";
    /** The saved dhikr he opened, if any: saving again writes onto it instead of making a new one. */
    private String openName = null;
    private int openIndex = -1;

    private SoundPool pool;
    private int tickId = 0;
    private boolean tickReady = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        prefs = getSharedPreferences(PREFS, Context.MODE_PRIVATE);
        super.onCreate(savedInstanceState);
        setContentView(buildUi());
        Ui.polish(this);
        clearCount();
        prepareSound();
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }

    private View buildUi() {
        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView heading = new TextView(this);
        heading.setText("Tasbih counter");
        heading.setTextSize(24);
        root.addView(heading);

        dhikrLine = new TextView(this);
        dhikrLine.setText("No dhikr opened");
        dhikrLine.setTextSize(18);
        dhikrLine.setPadding(0, dp(8), 0, 0);
        root.addView(dhikrLine);

        countLine = new TextView(this);
        countLine.setText("0");
        countLine.setTextSize(56);
        countLine.setGravity(Gravity.CENTER);
        countLine.setPadding(0, dp(20), 0, dp(20));
        countLine.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        root.addView(countLine);

        countButton = new Button(this);
        countButton.setText("Start Tasbih");
        countButton.setTextSize(20);
        countButton.setMinHeight(dp(88));
        countButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { tap(); }
        });
        root.addView(countButton);

        Button reset = new Button(this);
        reset.setText("Reset");
        reset.setMinHeight(dp(56));
        reset.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { reset(); }
        });
        root.addView(reset);

        Button save = new Button(this);
        save.setText("Save");
        save.setMinHeight(dp(56));
        save.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { savePressed(); }
        });
        root.addView(save);

        Button saved = new Button(this);
        saved.setText("Saved Dhikrs");
        saved.setMinHeight(dp(56));
        saved.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { showSaved(); }
        });
        root.addView(saved);

        return scroll;
    }

    private void prepareSound() {
        try {
            pool = new SoundPool.Builder()
                    .setMaxStreams(6)
                    .setAudioAttributes(new AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_ASSISTANCE_ACCESSIBILITY)
                            .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                            .build())
                    .build();
            pool.setOnLoadCompleteListener(new SoundPool.OnLoadCompleteListener() {
                public void onLoadComplete(SoundPool soundPool, int sampleId, int status) {
                    tickReady = status == 0;
                }
            });
            tickId = pool.load(this, R.raw.tick, 1);
        } catch (Throwable ignored) {
        }
    }

    private void playTick() {
        try {
            if (pool == null || tickId == 0 || !tickReady) return;
            float v = ThemeMode.adhanVolume(this) / 100f;
            if (v <= 0f) return;
            pool.play(tickId, v, v, 1, 0, 1f);
        } catch (Throwable ignored) {
        }
    }

    private void tap() {
        if (!started) {
            started = true;
            count = 1;
        } else {
            count++;
        }
        showCount();
        playTick();
    }

    private void showCount() {
        String shown = String.valueOf(count);
        if (dhikrLine != null && dhikrName.length() > 0) {
            dhikrLine.setText(dhikrName + ", count " + count);
        }
        // The number lives in one place, the big line, which is a polite live region, so TalkBack
        // reads it once when it changes. The button says what it does and carries no number.
        countLine.setText(shown);
        countButton.setText(started ? "Tap to count" : "Start Tasbih");
    }

    private void reset() {
        clearCount();
        Toast.makeText(this, "Counter reset", Toast.LENGTH_SHORT).show();
    }

    /** Back to zero, ready for a new count, so an old number is never left showing. */
    private void clearCount() {
        started = false;
        count = 0;
        countLine.setText("0");
        countButton.setText("Start Tasbih");
        if (dhikrLine != null) {
            dhikrLine.setText(openName == null ? "No dhikr opened" : openName + ", count 0");
        }
    }

    /**
     * Save. When a saved dhikr is open, the count it has now is written onto that same dhikr and no
     * name is asked for, because it is the same dhikr. A name is asked for only when there is no
     * saved entry for what he is counting.
     */
    private void savePressed() {
        if (!started || count == 0) {
            Toast.makeText(this, "Start the tasbih first, then save it.", Toast.LENGTH_LONG).show();
            return;
        }
        if (openName != null && updateSaved(openName, openIndex, count)) {
            dhikrName = openName;
            showCount();
            announce("Saved " + openName + ", count " + count + ".");
            return;
        }
        askName();
    }

    /** Writes the count onto a saved dhikr that is already in the list. False when it is not there. */
    private boolean updateSaved(String name, int preferred, int value) {
        List<String[]> items = load();
        int at = -1;
        if (preferred >= 0 && preferred < items.size() && items.get(preferred)[0].equals(name)) {
            at = preferred;
        } else {
            for (int i = 0; i < items.size(); i++) {
                if (items.get(i)[0].equals(name)) { at = i; break; }
            }
        }
        if (at < 0) return false;
        items.set(at, new String[]{name, String.valueOf(value)});
        saveAll(items);
        openIndex = at;
        return true;
    }

    private void askName() {
        if (!started || count == 0) {
            Toast.makeText(this, "Start the tasbih first, then save it.", Toast.LENGTH_LONG).show();
            return;
        }
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(20), dp(12), dp(20), dp(12));

        TextView label = new TextView(this);
        label.setText("Name this dhikr");
        label.setTextSize(16);
        box.addView(label);

        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES);
        input.setHint("Name, or leave it empty");
        input.setMinHeight(dp(56));
        box.addView(input, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Save dhikr, count " + count);
        builder.setView(box);
        builder.setPositiveButton("Save", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                String name = input.getText() == null ? "" : input.getText().toString().trim();
                int saved = count;
                if (name.length() == 0) name = "Dhikr " + (load().size() + 1);
                store(name, saved);
                openName = name;
                openIndex = 0;
                dhikrName = name;
                showCount();
                announce("Saved " + name + ", count " + saved + ".");
            }
        });
        builder.setNegativeButton("Cancel", null);
        AlertDialog dialog = builder.create();
        dialog.setOnShowListener(new DialogInterface.OnShowListener() {
            public void onShow(DialogInterface d) {
                input.requestFocus();
                if (getWindow() != null) {
                    getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_ALWAYS_VISIBLE);
                }
            }
        });
        dialog.show();
        input.requestFocus();
    }

    // ---- saved dhikrs: name and count, one per line, newest first ----

    private List<String[]> load() {
        List<String[]> out = new ArrayList<>();
        String raw = prefs.getString(KEY_SAVED, "");
        if (raw == null || raw.length() == 0) return out;
        for (String line : raw.split("\n")) {
            if (line.length() == 0) continue;
            String[] parts = line.split("\t");
            if (parts.length >= 2) {
                out.add(new String[]{parts[0], parts[1]});
            }
        }
        return out;
    }

    private void saveAll(List<String[]> items) {
        StringBuilder sb = new StringBuilder();
        for (String[] item : items) {
            if (sb.length() > 0) sb.append('\n');
            sb.append(item[0].replace('\t', ' ').replace('\n', ' ')).append('\t').append(item[1]);
        }
        prefs.edit().putString(KEY_SAVED, sb.toString()).commit();
    }

    private void store(String name, int value) {
        List<String[]> items = load();
        items.add(0, new String[]{name, String.valueOf(value)});
        saveAll(items);
    }

    private void showSaved() {
        final List<String[]> items = load();
        ScrollView sc = new ScrollView(this);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(12), dp(12), dp(12), dp(12));

        if (items.isEmpty()) {
            TextView empty = new TextView(this);
            empty.setText("No dhikrs saved yet.");
            empty.setTextSize(16);
            box.addView(empty);
        }

        for (int i = 0; i < items.size(); i++) {
            final int index = i;
            final String name = items.get(i)[0];
            final String value = items.get(i)[1];

            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(0, dp(6), 0, dp(6));

            // The name and the count are on the button itself, so TalkBack says which dhikr it
            // opens, and pressing it carries on counting from the saved count.
            Button open = new Button(this);
            open.setText(name + ", count " + value);
            open.setTextSize(16);
            open.setMinHeight(dp(56));
            open.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { openSaved(index, name, value); }
            });
            LinearLayout.LayoutParams tp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            open.setLayoutParams(tp);
            row.addView(open);

            Button del = new Button(this);
            del.setText("Delete " + name + ", count " + value);
            del.setMinHeight(dp(56));
            del.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { confirmDelete(index, name, value); }
            });
            row.addView(del);

            box.addView(row);
        }

        if (!items.isEmpty()) {
            Button all = new Button(this);
            all.setText("Delete all");
            all.setMinHeight(dp(56));
            all.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { confirmDeleteAll(); }
            });
            box.addView(all);
        }

        sc.addView(box);

        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Saved Dhikrs");
        builder.setView(sc);
        builder.setPositiveButton("Close", null);
        dialog = builder.show();
    }

    /**
     * Opens a saved dhikr: its name goes on the screen and its saved count becomes the count he is
     * on, so the next tap carries on from there. The name and the count are announced as it opens.
     */
    private void openSaved(int index, String name, String value) {
        int saved = 0;
        try {
            saved = Integer.parseInt(value.trim());
        } catch (Exception e) {
            saved = 0;
        }
        if (saved < 0) saved = 0;
        dhikrName = name;
        openName = name;
        openIndex = index;
        dhikrLine.setText(name + ", count " + saved);
        count = saved;
        started = true;
        showCount();
        if (dialog != null && dialog.isShowing()) dialog.dismiss();
        announce("Opened " + name + ", count " + saved + ". Tap to count from " + (saved + 1) + ".");
    }

    private void announce(String text) {
        try {
            if (countLine != null) {
                countLine.announceForAccessibility(text);
            }
        } catch (Throwable ignored) {
        }
        Toast.makeText(this, text, Toast.LENGTH_LONG).show();
    }

    private void confirmDelete(final int index, final String name, final String value) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Delete dhikr");
        b.setMessage("Delete " + name + ", count " + value + "?");
        b.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                List<String[]> items = load();
                if (index >= 0 && index < items.size()) {
                    items.remove(index);
                    saveAll(items);
                    if (name.equals(openName)) {
                        openName = null;
                        openIndex = -1;
                        dhikrName = "";
                        if (dhikrLine != null) dhikrLine.setText("No dhikr opened");
                    }
                    Toast.makeText(TasbihActivity.this, "Deleted " + name, Toast.LENGTH_SHORT).show();
                }
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void confirmDeleteAll() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Delete all saved dhikrs");
        b.setMessage("Delete every saved dhikr? This cannot be undone.");
        b.setPositiveButton("Delete all", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                saveAll(new ArrayList<String[]>());
                openName = null;
                openIndex = -1;
                dhikrName = "";
                if (dhikrLine != null) dhikrLine.setText("No dhikr opened");
                Toast.makeText(TasbihActivity.this, "All saved dhikrs deleted", Toast.LENGTH_SHORT).show();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    @Override
    protected void onDestroy() {
        try {
            if (pool != null) {
                pool.release();
                pool = null;
            }
        } catch (Throwable ignored) {
        }
        super.onDestroy();
    }
}
