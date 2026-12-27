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
 * One long page from the About list: what the app does, the privacy policy, the user agreement, or
 * the permissions. Each paragraph is its own line, so TalkBack reads the page a piece at a time and
 * never dumps a wall of text in one go.
 */
public class AboutTextActivity extends Activity {

    public static final String WHICH = "which";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        String which = getIntent() == null ? AboutText.ABOUT : getIntent().getStringExtra(WHICH);
        if (which == null) which = AboutText.ABOUT;
        final String code = Lang.code(this);
        boolean malayalam = "ml".equals(code);

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText(AboutText.title(which, code));
        title.setTextSize(24);
        root.addView(title);

        // Credits and sources is the long text the About page already carried, kept as it was.
        String[] paragraphs = AboutText.CREDITS.equals(which)
                ? AboutFull.paragraphs(malayalam)
                : AboutText.paragraphs(which, code);
        for (int i = 0; i < paragraphs.length; i++) {
            String p = paragraphs[i];
            TextView line = new TextView(this);
            if (p.startsWith("# ")) {
                line.setText(p.substring(2));
                line.setTextSize(20);
                line.setPadding(0, dp(22), 0, 0);
            } else {
                line.setText(p);
                line.setTextSize(16);
                line.setPadding(0, dp(8), 0, 0);
            }
            root.addView(line);
        }

        Button close = new Button(this);
        close.setText(malayalam ? "അടയ്ക്കുക" : "Close");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { finish(); }
        });
        LinearLayout.LayoutParams cp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        cp.topMargin = dp(28);
        close.setLayoutParams(cp);
        root.addView(close);

        setContentView(scroll);
        Ui.polish(this);
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
