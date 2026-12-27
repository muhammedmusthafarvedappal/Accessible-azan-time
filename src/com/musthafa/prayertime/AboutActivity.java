package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

/**
 * About, written out: what the app is, what it does, what it carries, privacy, the licence and the
 * audio, in plain English and Malayalam. The Tutorial button is the first thing on the page.
 *
 * Every heading and every paragraph is its own view, so TalkBack reads it a piece at a time and
 * never dumps a wall of text in one go.
 */
public class AboutActivity extends Activity {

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

        TextView name = new TextView(this);
        name.setText("Accessible Azan Time");
        name.setTextSize(24);
        root.addView(name);

        TextView subtitle = new TextView(this);
        subtitle.setText(malayalam ? "നിങ്ങളുടെ നമസ്കാര സഹായി" : "The Accessible Prayer Companion");
        subtitle.setTextSize(17);
        subtitle.setPadding(0, dp(4), 0, 0);
        root.addView(subtitle);

        Button tutorial = new Button(this);
        tutorial.setText(malayalam ? "ട്യൂട്ടോറിയൽ" : "Tutorial");
        tutorial.setMinHeight(dp(64));
        tutorial.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                startActivity(new Intent(AboutActivity.this, TutorialActivity.class));
            }
        });
        root.addView(tutorial);

        // The long pages each have their own screen, so this list stays short and every row says
        // plainly what it opens. The app's own information comes first, then the agreement and the
        // policy pages after it. Every name follows the app's language.
        final String code = Lang.code(this);
        String[] keys = new String[]{AboutText.ABOUT, AboutText.PERMISSIONS, AboutText.CREDITS,
                AboutText.PRIVACY, AboutText.TERMS};
        for (int i = 0; i < keys.length; i++) {
            final String which = keys[i];
            Button row = new Button(this);
            row.setText(AboutText.title(which, code));
            row.setMinHeight(dp(56));
            row.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    Intent intent = new Intent(AboutActivity.this, AboutTextActivity.class);
                    intent.putExtra(AboutTextActivity.WHICH, which);
                    startActivity(intent);
                }
            });
            root.addView(row);
        }

        TextView devHeading = new TextView(this);
        devHeading.setText(malayalam ? "ഡെവലപ്പർ" : "Developer");
        devHeading.setTextSize(19);
        devHeading.setPadding(0, dp(24), 0, 0);
        root.addView(devHeading);

        TextView dev = new TextView(this);
        dev.setText("Muhammed_musthafarvedappal");
        dev.setTextSize(16);
        dev.setPadding(0, dp(6), 0, 0);
        root.addView(dev);

        Button email = new Button(this);
        email.setText("Send an email feedback");
        email.setMinHeight(dp(56));
        email.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { openEmail(); }
        });
        root.addView(email);

        Button github = new Button(this);
        github.setText("My GitHub page");
        github.setMinHeight(dp(56));
        github.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { openLink("https://github.com/muhammedmusthafarvedappal"); }
        });
        root.addView(github);

        Button telegram = new Button(this);
        telegram.setText(malayalam ? "\u0d1f\u0d46\u0d32\u0d3f\u0d17\u0d4d\u0d30\u0d3e\u0d02 \u0d2c\u0d28\u0d4d\u0d27\u0d2a\u0d4d\u0d2a\u0d46\u0d1f\u0d41\u0d15" : "Contact on Telegram");
        telegram.setMinHeight(dp(56));
        telegram.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { openTelegram(); }
        });
        root.addView(telegram);

        TextView version = new TextView(this);
        String shownVersion = UpdateChecker.installedVersion(this);
        version.setText((malayalam ? "പതിപ്പ്" : "Version") + ": " + (shownVersion.length() == 0 ? "0.2" : shownVersion));
        version.setTextSize(15);
        version.setPadding(0, dp(16), 0, 0);
        root.addView(version);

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

    private void openEmail() {
        try {
            Intent i = new Intent(Intent.ACTION_SENDTO);
            i.setData(Uri.parse("mailto:muhammedmuthu888@gmail.com"));
            i.putExtra(Intent.EXTRA_SUBJECT, "Accessible Azan Time");
            startActivity(i);
        } catch (Exception e) {
            Toast.makeText(this, "muhammedmuthu888@gmail.com", Toast.LENGTH_LONG).show();
        }
    }

    /**
     * Opens his Telegram chat. The Telegram app is asked first, then the same address in a browser,
     * and if neither can be opened he is told plainly rather than left with nothing happening.
     */
    private void openTelegram() {
        String name = "Muhammed_musthafarvedappal";
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("tg://resolve?domain=" + name)));
            return;
        } catch (Exception e) {
            // no Telegram app to take it
        }
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("https://t.me/" + name)));
            return;
        } catch (Exception e) {
            // no browser either
        }
        Toast.makeText(this, "Neither Telegram nor a browser could be opened on this phone. The address is t.me/"
                + name, Toast.LENGTH_LONG).show();
    }

    private void openLink(String url) {
        try {
            startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url)));
        } catch (Exception e) {
            Toast.makeText(this, url, Toast.LENGTH_LONG).show();
        }
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
