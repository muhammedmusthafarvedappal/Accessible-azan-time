package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * One dhikr: the name, the Arabic, the meaning in the app's language, then the benefits line,
 * in that order for TalkBack, the same shape as a dua.
 * The benefits are his own Malayalam words and already start with "ഗുണങ്ങൾ:", so they are shown
 * as written, in both languages.
 */
public class DhikrActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        int index = getIntent() != null ? getIntent().getIntExtra("dhikr_index", 0) : 0;
        if (index < 0 || index >= Dhikr.COUNT) index = 0;
        boolean malayalam = "ml".equals(Lang.code(this));

        // The counting is gone from these pages, so anything it left behind is cleared out.
        getSharedPreferences("dhikr_counts", Context.MODE_PRIVATE).edit().clear().commit();

        String name = getString(malayalam ? Dhikr.NAME_ML[index] : Dhikr.NAME_EN[index]);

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
        arabic.setText(Dhikr.ARABIC[index]);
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

        String code = Lang.code(this);
        String[] text = DhikrText.forCode(code);
        boolean usingEnglish = false;
        if (text == null) {
            text = DhikrText.forCode("en");
            usingEnglish = true;
        }

        TextView meaningText = new TextView(this);
        meaningText.setText(text[index]);
        meaningText.setTextSize(18);
        meaningText.setPadding(0, dp(6), 0, 0);
        root.addView(meaningText);

        // The meaning and the benefits are written in every language the app offers, so they follow
        // the display language with nothing left to explain on the screen.
        TextView benefit = new TextView(this);
        benefit.setText(text[5 + index]);
        benefit.setTextSize(18);
        benefit.setPadding(0, dp(20), 0, 0);
        root.addView(benefit);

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
