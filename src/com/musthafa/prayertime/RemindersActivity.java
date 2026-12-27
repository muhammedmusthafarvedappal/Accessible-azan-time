package com.musthafa.prayertime;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import java.util.Calendar;

/**
 * Reminders: name, days, which prayer, before or after it, how long, and which sound,
 * then Save. Everything is a real button or a real dropdown, so it works with TalkBack alone.
 *
 * The sound can be one of the sounds that come with the app, played so he can hear it before
 * choosing, or a recording of his own made here with a clear start and stop and played back before
 * he keeps it. The choice is saved with the reminder, so it survives a restart.
 */
public class RemindersActivity extends Activity {

    private static final int[] MINUTE_CHOICES = {5, 10, 15, 20, 30, 45, 60};
    private static final int REQ_MIC = 3001;

    private EditText nameInput;
    private Button daysButton;
    private Button prayerButton;
    private Button whenButton;
    private Button howLongButton;
    private Button soundButton;
    private LinearLayout listBox;

    private int days = 0x7F;
    private int prayer = 0;
    private boolean before = true;
    private int minutes = 15;
    private String sound = Sounds.DEFAULT;

    private Handler handler;
    private SoundPicker soundPicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        handler = new Handler(Looper.getMainLooper());
        soundPicker = new SoundPicker(this, new SoundPicker.OnChosen() {
            public void onChosen(String key) {
                sound = key;
                showChoices();
            }
        });

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("Reminders");
        title.setTextSize(24);
        root.addView(title);

        TextView nameLabel = new TextView(this);
        nameLabel.setText("Reminder name");
        nameLabel.setTextSize(16);
        nameLabel.setPadding(0, dp(20), 0, 0);
        root.addView(nameLabel);

        nameInput = new EditText(this);
        nameInput.setHint("For example, wake up for Fajr");
        nameInput.setTextSize(18);
        nameInput.setMinHeight(dp(56));
        root.addView(nameInput);

        daysButton = new Button(this);
        daysButton.setMinHeight(dp(56));
        daysButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseDays(); }
        });
        root.addView(daysButton);

        prayerButton = new Button(this);
        prayerButton.setMinHeight(dp(56));
        prayerButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { choosePrayer(); }
        });
        root.addView(prayerButton);

        whenButton = new Button(this);
        whenButton.setMinHeight(dp(56));
        whenButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseWhen(); }
        });
        root.addView(whenButton);

        howLongButton = new Button(this);
        howLongButton.setMinHeight(dp(56));
        howLongButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseHowLong(); }
        });
        root.addView(howLongButton);


        soundButton = new Button(this);
        soundButton.setMinHeight(dp(56));
        soundButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseSound(); }
        });
        root.addView(soundButton);

        Button save = new Button(this);
        save.setText("Save reminder");
        save.setMinHeight(dp(64));
        save.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { saveReminder(); }
        });
        root.addView(save);

        TextView savedTitle = new TextView(this);
        savedTitle.setText("Saved reminders");
        savedTitle.setTextSize(20);
        savedTitle.setPadding(0, dp(28), 0, 0);
        root.addView(savedTitle);

        listBox = new LinearLayout(this);
        listBox.setOrientation(LinearLayout.VERTICAL);
        root.addView(listBox);

        setContentView(scroll);
        Ui.polish(this);
        showChoices();
        refreshList();
    }

    // ---- the seven choices ----

    private void showChoices() {
        daysButton.setText("Days: " + ReminderStore.daysText(days));
        prayerButton.setText("Prayer: " + ReminderStore.PRAYERS[prayer]);
        whenButton.setText("When: " + (before ? "before the adhan" : "after the adhan"));
        howLongButton.setText("How long: " + minutesText(minutes) + (before ? " before" : " after"));
        String soundName = Sounds.label(this, Sounds.safeKey(this, sound));
        soundButton.setText("Sound: " + soundName);
    }

    private String minutesText(int m) {
        return m == 1 ? "1 minute" : m + " minutes";
    }

    private void chooseDays() {
        final boolean[] checked = new boolean[7];
        for (int i = 0; i < 7; i++) checked[i] = (days & (1 << i)) != 0;
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Days of the week");
        b.setMultiChoiceItems(ReminderStore.DAY_NAMES, checked, new DialogInterface.OnMultiChoiceClickListener() {
            public void onClick(DialogInterface d, int which, boolean isChecked) {
                checked[which] = isChecked;
            }
        });
        b.setPositiveButton("Save", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                int mask = 0;
                for (int i = 0; i < 7; i++) if (checked[i]) mask |= (1 << i);
                days = mask;
                showChoices();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void choosePrayer() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Which prayer");
        b.setSingleChoiceItems(ReminderStore.PRAYERS, prayer, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                prayer = which;
                showChoices();
                d.dismiss();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void chooseWhen() {
        String[] items = {"Before the adhan", "After the adhan"};
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Before or after the adhan");
        b.setSingleChoiceItems(items, before ? 0 : 1, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                before = which == 0;
                showChoices();
                d.dismiss();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    private void chooseHowLong() {
        String[] items = new String[MINUTE_CHOICES.length];
        int selected = 2;
        for (int i = 0; i < MINUTE_CHOICES.length; i++) {
            items[i] = minutesText(MINUTE_CHOICES[i]);
            if (MINUTE_CHOICES[i] == minutes) selected = i;
        }
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("How long before or after the adhan");
        b.setSingleChoiceItems(items, selected, new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                minutes = MINUTE_CHOICES[which];
                showChoices();
                d.dismiss();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    // ---- the sound: the one chooser in the app, shared with the sunrise alert ----

    private void chooseSound() {
        soundPicker.show("Add sound");
    }

    // ---- saving and the saved list ----

    private void saveReminder() {
        if (days == 0) {
            Toast.makeText(this, "Choose at least one day first.", Toast.LENGTH_LONG).show();
            return;
        }
        String typed = nameInput.getText() != null ? nameInput.getText().toString().trim() : "";
        ReminderStore.Reminder r = new ReminderStore.Reminder();
        r.name = typed.length() > 0 ? typed : ("Reminder " + (ReminderStore.count(this) + 1));
        r.days = days;
        r.prayer = prayer;
        r.offset = before ? -minutes : minutes;
        r.sound = sound;
        r.startDay = ReminderStore.today();
        ReminderStore.add(this, r);
        AlarmScheduler.scheduleReminders(this);
        nameInput.setText("");
        refreshList();

        long when = AlarmScheduler.nextTrigger(this, r, System.currentTimeMillis());
        String tail = when > 0 ? " Next " + whenText(when) + "." : " It has no day left to run.";
        Toast.makeText(this, "Saved " + r.name + ". Sound: " + ReminderStore.soundLabel(this, r.sound) + "." + tail, Toast.LENGTH_LONG).show();
    }

    private void refreshList() {
        if (listBox == null) return;
        listBox.removeAllViews();
        int n = ReminderStore.count(this);
        if (n == 0) {
            TextView empty = new TextView(this);
            empty.setText("No reminders saved yet.");
            empty.setTextSize(16);
            empty.setPadding(0, dp(12), 0, 0);
            listBox.addView(empty);
            return;
        }
        for (int i = 0; i < n; i++) {
            final int index = i;
            final ReminderStore.Reminder r = ReminderStore.get(this, i);
            if (r == null) continue;

            LinearLayout block = new LinearLayout(this);
            block.setOrientation(LinearLayout.VERTICAL);
            block.setPadding(0, dp(16), 0, dp(8));

            TextView name = new TextView(this);
            name.setText(r.name);
            name.setTextSize(18);
            block.addView(name);

            long when = AlarmScheduler.nextTrigger(this, r, System.currentTimeMillis());
            TextView info = new TextView(this);
            info.setText(ReminderStore.describe(this, r) + ". " + (when > 0 ? "Next " + whenText(when) + "." : "Finished."));
            info.setTextSize(16);
            info.setPadding(0, dp(2), 0, 0);
            block.addView(info);

            Button del = new Button(this);
            del.setText("Delete " + r.name);
            del.setMinHeight(dp(56));
            del.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) { confirmDelete(index, r.name); }
            });
            block.addView(del);

            listBox.addView(block);
        }
    }

    private void confirmDelete(final int index, final String name) {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Delete reminder");
        b.setMessage("Delete " + name + "?");
        b.setPositiveButton("Delete", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface d, int which) {
                ReminderStore.remove(RemindersActivity.this, index);
                AlarmScheduler.scheduleReminders(RemindersActivity.this);
                refreshList();
                Toast.makeText(RemindersActivity.this, "Deleted " + name, Toast.LENGTH_SHORT).show();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    /** "today at 4:45 AM", "tomorrow at 4:45 AM", or "on Monday at 4:45 AM". */
    private String whenText(long millis) {
        Calendar then = Calendar.getInstance();
        then.setTimeInMillis(millis);
        Calendar now = Calendar.getInstance();
        String day;
        if (ReminderStore.dayIndex(then) == ReminderStore.dayIndex(now)) {
            day = "today";
        } else if (ReminderStore.dayIndex(then) == ReminderStore.dayIndex(now) + 1) {
            day = "tomorrow";
        } else {
            day = "on " + ReminderStore.DAY_NAMES[then.get(Calendar.DAY_OF_WEEK) - 1];
        }
        String time = TimeFmt.ofMillis(this, millis);
        return day + " at " + time;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, android.content.Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (soundPicker != null) soundPicker.onActivityResult(requestCode, resultCode, data);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        if (soundPicker != null && soundPicker.onRequestPermissionsResult(requestCode, permissions, grantResults)) return;
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
    }

    @Override
    protected void onDestroy() {
        if (soundPicker != null) soundPicker.close();
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            handler = null;
        }
        super.onDestroy();
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
