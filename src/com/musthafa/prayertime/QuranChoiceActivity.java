package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * The two ways to hear the Quran: the recitation itself, in Arabic, or a translation of the
 * meaning read out loud in another language. Two choices, one on each row, and the rest of the
 * screen is the same player either way.
 */
public class QuranChoiceActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText("Quran");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, dp(8));
        root.addView(title);

        TextView note = new TextView(this);
        note.setText("Quran audio is the recitation in Arabic. Translation audio is the meaning read out loud in another language.");
        note.setTextSize(16);
        note.setPadding(0, 0, 0, dp(12));
        root.addView(note);

        Button quran = new Button(this);
        quran.setText("Quran audio");
        quran.setMinHeight(dp(64));
        quran.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(QuranChoiceActivity.this, QuranActivity.class));
            }
        });
        root.addView(quran);

        Button translation = new Button(this);
        translation.setText("Translation audio");
        translation.setMinHeight(dp(64));
        translation.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                int lang = getSharedPreferences("prayer_times", Context.MODE_PRIVATE).getInt("quran_trans_lang", 2);
                if (lang < 0 || lang >= QuranData.transCount()) lang = 2;
                if (lang >= QuranData.transCount()) lang = 0;
                startActivity(new Intent(QuranChoiceActivity.this, QuranActivity.class).putExtra("translation", lang));
            }
        });
        root.addView(translation);

        Button read = new Button(this);
        read.setText("Read the Quran");
        read.setMinHeight(dp(64));
        read.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(QuranChoiceActivity.this, QuranReaderActivity.class));
            }
        });
        root.addView(read);

        Button readMeaning = new Button(this);
        readMeaning.setText("Read the Quran with meaning");
        readMeaning.setMinHeight(dp(64));
        readMeaning.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(QuranChoiceActivity.this, QuranReaderActivity.class)
                        .putExtra("meaning", true));
            }
        });
        root.addView(readMeaning);

        Button close = new Button(this);
        close.setText("Close");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                finish();
            }
        });
        root.addView(close);

        setContentView(scroll);
        Ui.polish(this);
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
