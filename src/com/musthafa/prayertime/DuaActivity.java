package com.musthafa.prayertime;

import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * One dua: its name, the Arabic, and the meaning in the app's language.
 * Opened from the dua list, and by the adhan when the dua after the adhan is switched on.
 * There is no audio for the duas.
 */
public class DuaActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        int index = getIntent() != null ? getIntent().getIntExtra("dua_index", Dua.AFTER_ADHAN) : Dua.AFTER_ADHAN;
        if (index < 0 || index >= Dua.COUNT) index = Dua.AFTER_ADHAN;
        boolean malayalam = "ml".equals(Lang.code(this));

        String name = getString(malayalam ? Dua.NAME_ML[index] : Dua.NAME_EN[index]);
        String meaning = getString(malayalam ? Dua.MEANING_ML[index] : Dua.MEANING_EN[index]);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText(name);
        title.setTextSize(24);
        root.addView(title);

        TextView arabic = new TextView(this);
        arabic.setText(Dua.ARABIC[index]);
        arabic.setTextSize(26);
        arabic.setPadding(0, dp(20), 0, 0);
        arabic.setGravity(Gravity.END);
        if (android.os.Build.VERSION.SDK_INT >= 17) {
            arabic.setTextDirection(TextView.TEXT_DIRECTION_RTL);
            arabic.setTextLocale(new java.util.Locale("ar"));
        }
        root.addView(arabic);

        TextView meaningTitle = new TextView(this);
        meaningTitle.setText("Meaning");
        meaningTitle.setTextSize(16);
        meaningTitle.setPadding(0, dp(24), 0, 0);
        root.addView(meaningTitle);

        TextView meaningText = new TextView(this);
        meaningText.setText(meaning);
        meaningText.setTextSize(18);
        meaningText.setPadding(0, dp(6), 0, 0);
        root.addView(meaningText);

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

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
