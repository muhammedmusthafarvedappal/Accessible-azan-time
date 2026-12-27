package com.musthafa.prayertime;

import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/**
 * The Tutorial: how to use the app, in the order he meets it. Each part is its own heading with a
 * short paragraph under it, so TalkBack walks him through it heading by heading.
 */
public class TutorialActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        boolean malayalam = "ml".equals(Lang.code(this));

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText(malayalam ? "ട്യൂട്ടോറിയൽ" : "Tutorial");
        title.setTextSize(24);
        root.addView(title);

        TextView intro = new TextView(this);
        intro.setText(malayalam
                ? "ആപ്പിലെ ഓരോ ഭാഗവും ഉപയോഗിക്കുന്ന വിധം, ക്രമത്തിൽ. ഓരോ തലക്കെട്ടും അതിന് കീഴിലുള്ള വിവരണവും വെവ്വേറെ വായിക്കാം."
                : "How to use the app, every part of it, in order. Each heading and the paragraph under it is read on its own.");
        intro.setTextSize(16);
        intro.setPadding(0, dp(8), 0, 0);
        root.addView(intro);

        String[][] sections = Tutorial.sections(malayalam);
        for (int i = 0; i < sections.length; i++) {
            TextView heading = new TextView(this);
            heading.setText((i + 1) + ". " + sections[i][0]);
            heading.setTextSize(20);
            heading.setPadding(0, dp(24), 0, 0);
            root.addView(heading);

            TextView body = new TextView(this);
            body.setText(sections[i][1]);
            body.setTextSize(16);
            body.setPadding(0, dp(6), 0, 0);
            root.addView(body);
        }

        Button close = new Button(this);
        close.setText(malayalam ? "അടയ്ക്കുക" : "Close");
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
