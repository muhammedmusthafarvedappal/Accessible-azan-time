package com.musthafa.prayertime;

import android.app.Activity;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.VideoView;

/**
 * The live player for one city. A Play button that becomes Stop, a button that fills the screen
 * with the picture and comes back out again, and a Close button; leaving the screen stops the
 * stream so nothing keeps playing behind him.
 */
public class LivePlayerActivity extends Activity {

    private String city = LiveStreams.MAKKAH;
    private TextView title;
    private TextView status;
    private VideoView video;
    private FrameLayout videoBox;
    private Button playButton;
    private Button volumeUpButton;
    private Button volumeDownButton;
    private Button fullButton;
    private Button closeButton;
    private Button exitFullButton;
    private boolean playing = false;
    private boolean fullScreen = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);
        city = getIntent() != null ? getIntent().getStringExtra("city") : LiveStreams.MAKKAH;
        if (city == null) city = LiveStreams.MAKKAH;

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(24));

        title = new TextView(this);
        title.setText(LiveStreams.channelName(city) + ", live from " + LiveStreams.cityName(city));
        title.setTextSize(22);
        title.setPadding(0, 0, 0, dp(8));
        root.addView(title);

        status = new TextView(this);
        status.setTextSize(16);
        status.setPadding(0, 0, 0, dp(10));
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        root.addView(status);

        videoBox = new FrameLayout(this);
        video = new VideoView(this);
        // The picture is the one thing here with no words of its own. It is named rather than left
        // to be announced as an unlabelled control.
        video.setContentDescription("Live picture from " + LiveStreams.cityName(city));
        videoBox.addView(video, new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.MATCH_PARENT, FrameLayout.LayoutParams.MATCH_PARENT));
        exitFullButton = new Button(this);
        exitFullButton.setText("Exit full screen");
        exitFullButton.setMinHeight(dp(56));
        exitFullButton.setVisibility(View.GONE);
        FrameLayout.LayoutParams exitParams = new FrameLayout.LayoutParams(
                FrameLayout.LayoutParams.WRAP_CONTENT, FrameLayout.LayoutParams.WRAP_CONTENT);
        exitParams.gravity = Gravity.BOTTOM | Gravity.CENTER_HORIZONTAL;
        exitParams.bottomMargin = dp(24);
        videoBox.addView(exitFullButton, exitParams);
        exitFullButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { setFullScreen(false); }
        });
        LinearLayout.LayoutParams boxParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, dp(220));
        boxParams.topMargin = dp(8);
        boxParams.bottomMargin = dp(12);
        root.addView(videoBox, boxParams);

        playButton = new Button(this);
        playButton.setText("Play");
        playButton.setMinHeight(dp(64));
        playButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { togglePlay(); }
        });
        root.addView(playButton);

        // The stream's own volume, one button for each way, each a real button with its own name.
        // A press moves the phone's media volume one step and the status line says the new level.
        volumeUpButton = new Button(this);
        volumeUpButton.setText("Volume up");
        volumeUpButton.setMinHeight(dp(56));
        volumeUpButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { say(Volume.step(LivePlayerActivity.this, 1), false); }
        });
        root.addView(volumeUpButton);

        volumeDownButton = new Button(this);
        volumeDownButton.setText("Volume down");
        volumeDownButton.setMinHeight(dp(56));
        volumeDownButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { say(Volume.step(LivePlayerActivity.this, -1), false); }
        });
        root.addView(volumeDownButton);

        fullButton = new Button(this);
        fullButton.setText("Enter full screen");
        fullButton.setMinHeight(dp(56));
        fullButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { setFullScreen(true); }
        });
        root.addView(fullButton);

        closeButton = new Button(this);
        closeButton.setText("Close");
        closeButton.setMinHeight(dp(56));
        closeButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                stopQuietly();
                finish();
            }
        });
        root.addView(closeButton);

        setContentView(root);
        Ui.polish(this);
        Ui.primary(playButton);
        say("Press Play to watch " + LiveStreams.channelName(city) + " live from " + LiveStreams.cityName(city) + ".", false);
    }

    private void togglePlay() {
        if (playing) {
            stopQuietly();
            say("Stopped.", true);
            return;
        }
        startLookup();
    }

    /** Finds a stream that answers right now, then plays it. */
    private void startLookup() {
        playing = false;
        playButton.setText("Looking ...");
        playButton.setEnabled(false);
        say("Looking for the live stream.", true);
        new Thread(new Runnable() {
            public void run() {
                final String url = LiveStreams.resolve(city);
                runOnUiThread(new Runnable() {
                    public void run() {
                        playButton.setEnabled(true);
                        if (url == null) {
                            failed();
                            return;
                        }
                        startStream(url);
                    }
                });
            }
        }).start();
    }

    private void startStream(String url) {
        try {
            video.setVideoURI(Uri.parse(url));
        } catch (Exception e) {
            failed();
            return;
        }
        video.setOnPreparedListener(new MediaPlayer.OnPreparedListener() {
            public void onPrepared(MediaPlayer mp) {
                playing = true;
                playButton.setText("Stop");
                say("Playing " + LiveStreams.channelName(city) + " live from " + LiveStreams.cityName(city) + ".", true);
                try {
                    video.start();
                } catch (Exception e) {
                    failed();
                }
            }
        });
        video.setOnErrorListener(new MediaPlayer.OnErrorListener() {
            public boolean onError(MediaPlayer mp, int what, int extra) {
                failed();
                return true;
            }
        });
        video.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
            public void onCompletion(MediaPlayer mp) {
                failed();
            }
        });
        video.requestFocus();
    }

    private void failed() {
        playing = false;
        try {
            video.stopPlayback();
        } catch (Exception ignored) {
        }
        playButton.setText("Try again");
        say("The stream did not start. Check the internet connection, then press Try again.", true);
    }

    /** Stops the sound and puts the button back to Play, without announcing anything. */
    private void stopQuietly() {
        playing = false;
        try {
            video.stopPlayback();
        } catch (Exception ignored) {
        }
        playButton.setText("Play");
    }

    private void say(String message, boolean toast) {
        // The line is a polite live region, so it is read once when the words change.
        if (status != null) {
            status.setText(message);
        }
        if (toast) Toast.makeText(this, message, Toast.LENGTH_LONG).show();
    }

    private void setFullScreen(boolean on) {
        fullScreen = on;
        int hidden = on ? View.GONE : View.VISIBLE;
        title.setVisibility(hidden);
        status.setVisibility(hidden);
        playButton.setVisibility(hidden);
        volumeUpButton.setVisibility(hidden);
        volumeDownButton.setVisibility(hidden);
        fullButton.setVisibility(hidden);
        closeButton.setVisibility(hidden);
        exitFullButton.setVisibility(on ? View.VISIBLE : View.GONE);
        LinearLayout.LayoutParams lp = (LinearLayout.LayoutParams) videoBox.getLayoutParams();
        if (on) {
            lp.height = LinearLayout.LayoutParams.MATCH_PARENT;
            lp.weight = 1f;
        } else {
            lp.height = dp(220);
            lp.weight = 0f;
        }
        videoBox.setLayoutParams(lp);
        if (on) {
            exitFullButton.requestFocus();
            say("Full screen. The Exit full screen button is at the bottom.", false);
        } else {
            fullButton.requestFocus();
            say("Back to the buttons.", false);
        }
    }

    @Override
    public void onBackPressed() {
        if (fullScreen) {
            setFullScreen(false);
            return;
        }
        stopQuietly();
        super.onBackPressed();
    }

    @Override
    protected void onStop() {
        stopQuietly();
        super.onStop();
    }

    @Override
    protected void onDestroy() {
        stopQuietly();
        super.onDestroy();
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
