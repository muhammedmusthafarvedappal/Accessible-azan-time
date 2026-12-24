package com.musthafa.prayertime;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.media.MediaPlayer;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class AsmaActivity extends Activity {

    private MediaPlayer player;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        boolean malayalam = Lang.code(this).equals("ml");

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText(Lang.t(this, "asma"));
        title.setTextSize(22);
        root.addView(title);

        Button play = new Button(this);
        play.setText(Lang.t(this, "play"));
        play.setMinHeight(dp(56));
        play.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { playAudio(); }
        });
        root.addView(play);

        for (int i = 0; i < 99; i++) {
            LinearLayout block = new LinearLayout(this);
            block.setOrientation(LinearLayout.VERTICAL);
            block.setPadding(0, dp(14), 0, dp(14));

            TextView arabic = new TextView(this);
            arabic.setText(Asma.ARABIC[i]);
            arabic.setTextSize(26);
            arabic.setGravity(Gravity.START);
            block.addView(arabic);

            TextView line = new TextView(this);
            line.setText((i + 1) + ". " + Asma.TRANSLIT[i]);
            line.setTextSize(18);
            line.setPadding(0, dp(4), 0, 0);
            block.addView(line);

            TextView meaning = new TextView(this);
            meaning.setText(malayalam ? Asma.MEANING_ML[i] : Asma.MEANING_EN[i]);
            meaning.setTextSize(16);
            meaning.setPadding(0, dp(2), 0, 0);
            block.addView(meaning);

            block.setContentDescription(Asma.ARABIC[i] + ", " + Asma.TRANSLIT[i] + ", " + meaning.getText());
            root.addView(block);
        }

        setContentView(scroll);
    }

    private void playAudio() {
        try {
            if (player != null) {
                if (player.isPlaying()) {
                    player.pause();
                    return;
                }
                player.start();
                return;
            }
            player = MediaPlayer.create(this, R.raw.asma_audio);
            if (player != null) player.start();
        } catch (Exception e) {
        }
    }

    @Override
    public void onBackPressed() {
        stopAudio();
        super.onBackPressed();
    }

    @Override
    protected void onDestroy() {
        stopAudio();
        super.onDestroy();
    }

    private void stopAudio() {
        try {
            if (player != null) {
                if (player.isPlaying()) player.stop();
                player.release();
            }
        } catch (Exception e) {
        }
        player = null;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density);
    }
}
