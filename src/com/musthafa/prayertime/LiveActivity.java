package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** The two live channels, one row each: Makkah and Madinah. */
public class LiveActivity extends Activity {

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
        title.setText("Makkah and Madinah Live");
        title.setTextSize(24);
        title.setPadding(0, 0, 0, dp(12));
        root.addView(title);

        root.addView(row(LiveStreams.MAKKAH, "Makkah", "Qur'an TV live from Makkah"));
        root.addView(row(LiveStreams.MADINAH, "Madinah", "Sunnah TV live from Madinah"));

        Button close = new Button(this);
        close.setText("Close");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { finish(); }
        });
        root.addView(close);

        setContentView(scroll);
        Ui.polish(this);
    }

    private Button row(final String city, String label, String spoken) {
        Button b = new Button(this);
        b.setText(label);
        b.setMinHeight(dp(64));
        b.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                Intent i = new Intent(LiveActivity.this, LivePlayerActivity.class);
                i.putExtra("city", city);
                startActivity(i);
            }
        });
        return b;
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
