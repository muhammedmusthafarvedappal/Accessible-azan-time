package com.musthafa.prayertime;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.content.pm.ServiceInfo;
import android.content.res.AssetFileDescriptor;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;
import android.os.Vibrator;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import java.util.HashMap;

public class AdhanService extends Service implements SensorEventListener {

    private static final String CHANNEL_ID = "adhan_playback";
    private static final int NOTIFICATION_ID = 42;
    private static final String[] NAMES = {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha"};

    private MediaPlayer player;
    private PowerManager.WakeLock wakeLock;
    private SensorManager sensors;
    private Sensor accelerometer;
    private long startedAt;
    private boolean flipStop = false;
    private long faceDownSince = 0;
    private TextToSpeech speech;
    private Handler handler;
    private boolean adhanStarted = false;
    private String pendingKey;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && "stop".equals(intent.getAction())) {
            stopEverything();
            return START_NOT_STICKY;
        }

        int index = intent != null ? intent.getIntExtra("prayer_index", 0) : 0;
        String key = intent != null ? intent.getStringExtra("sound_key") : "mute";
        if (key == null) key = "mute";
        // Index 5 is sunrise, which has its own alert and is not one of the five prayers.
        boolean sunrise = index == 5;
        String prayer = sunrise ? "Sunrise" : NAMES[Math.max(0, Math.min(4, index))];

        int noticeMinutes = getSharedPreferences("prayer_times", Context.MODE_PRIVATE)
                .getInt("minutes_" + index, index == 5 ? 6 * 60 : new int[]{300, 750, 945, 1100, 1180}[Math.max(0, Math.min(4, index))]);
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(NOTIFICATION_ID, buildNotification(prayer, sunrise, noticeMinutes), ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
        } else {
            startForeground(NOTIFICATION_ID, buildNotification(prayer, sunrise, noticeMinutes));
        }
        acquireWakeLock();
        startedAt = System.currentTimeMillis();

        SharedPreferences prefs = getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        flipStop = prefs.getBoolean("flip_stop", true);

        if (key.equals("mute")) {
            // Silent: no adhan, no vibration. The notification is posted by the receiver.
            stopEverything();
            return START_NOT_STICKY;
        } else if (key.equals("vibrate")) {
            vibrate();
        } else {
            // A real adhan plays, and buzzes too if he ticked that in Settings.
            if (prefs.getBoolean("adhan_vibrate", false)) vibrate();
            announceAndPlay(index, prayer, key);
        }

        if (flipStop) {
            startSensor();
        }
        return START_NOT_STICKY;
    }

    private static final String CHANNEL_QUIET = "adhan_no_notification";

    private Notification buildNotification(String prayer, boolean sunrise, int minutes) {
        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            boolean quietNotice = !getSharedPreferences("prayer_times", Context.MODE_PRIVATE)
                    .getBoolean("adhan_notify", true);
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Adhan",
                    quietNotice ? NotificationManager.IMPORTANCE_LOW : NotificationManager.IMPORTANCE_HIGH);
            channel.setDescription("Plays the adhan at prayer time");
            if (nm != null) nm.createNotificationChannel(channel);
        }

        Intent stopIntent = new Intent(this, AdhanService.class);
        stopIntent.setAction("stop");
        PendingIntent stopPending = PendingIntent.getService(this, 7, stopIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Intent openIntent = new Intent(this, MainActivity.class);
        PendingIntent openPending = PendingIntent.getActivity(this, 8, openIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        boolean quietNotice = !getSharedPreferences("prayer_times", Context.MODE_PRIVATE)
                .getBoolean("adhan_notify", true);
        String channelId = quietNotice ? CHANNEL_QUIET : CHANNEL_ID;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O && quietNotice) {
            NotificationChannel quiet = new NotificationChannel(CHANNEL_QUIET, "Adhan, no notification",
                    NotificationManager.IMPORTANCE_LOW);
            quiet.setDescription("Keeps the adhan running without a notification that pops up");
            if (nm != null) nm.createNotificationChannel(quiet);
        }
        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder = new Notification.Builder(this, channelId);
        } else {
            builder = new Notification.Builder(this);
        }
        String time = timeText(minutes);
        builder.setContentTitle((sunrise ? "Sunrise" : prayer) + ", " + time)
                .setContentText("The adhan is playing. Tap Stop to silence it.")
                .setSmallIcon(android.R.drawable.ic_lock_silent_mode_off)
                .setOngoing(true)
                .setContentIntent(openPending);
        Intent stopAction = new Intent(this, AdhanService.class);
        stopAction.setAction("stop");
        PendingIntent stopActionPending = PendingIntent.getService(this, 9, stopAction,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
        Notification.Action action = new Notification.Action.Builder(
                android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopActionPending).build();
        builder.addAction(action);
        return builder.build();
    }

    /**
     * Says which prayer it is, out loud and in a notification, and only then starts the adhan.
     * The adhan never waits more than about a second and a half, even if speech never starts.
     */
    private void announceAndPlay(int index, String prayer, String key) {
        pendingKey = key;
        adhanStarted = false;
        SharedPreferences prefs = getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        int minutes = prefs.getInt("minutes_" + index,
                index == 5 ? 6 * 60 : new int[]{300, 750, 945, 1100, 1180}[Math.max(0, Math.min(4, index))]);
        // The notification that names the prayer is his choice: with the adhan or without it. The
        // service still runs in the foreground, which Android requires, but on a quiet channel and
        // with nothing that pops up when he asked for no notification.
        boolean withNotification = prefs.getBoolean("adhan_notify", true);
        if (withNotification) notifyPrayer(prayer, timeText(minutes));
        try {
            handler = new Handler(Looper.getMainLooper());
            handler.postDelayed(new Runnable() {
                public void run() { startAdhan(); }
            }, 1600);
        } catch (Throwable ignored) {
        }
        try {
            speech = new TextToSpeech(this, new TextToSpeech.OnInitListener() {
                public void onInit(int status) {
                    if (status != TextToSpeech.SUCCESS) {
                        startAdhan();
                        return;
                    }
                    try {
                        speech.setLanguage(Lang.speechLocale(AdhanService.this));
                        speech.setOnUtteranceProgressListener(new UtteranceProgressListener() {
                            public void onStart(String id) {
                            }

                            public void onDone(String id) {
                                startAdhan();
                            }

                            public void onError(String id) {
                                startAdhan();
                            }
                        });
                        HashMap<String, String> params = new HashMap<>();
                        params.put(TextToSpeech.Engine.KEY_PARAM_UTTERANCE_ID, "prayer");
                        speech.speak(prayer, TextToSpeech.QUEUE_FLUSH, params);
                    } catch (Throwable t) {
                        startAdhan();
                    }
                }
            });
        } catch (Throwable t) {
            startAdhan();
        }
    }

    /** Starts the adhan once, whoever asks first. */
    private void startAdhan() {
        synchronized (this) {
            if (adhanStarted) return;
            adhanStarted = true;
        }
        try {
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                handler = null;
            }
        } catch (Throwable ignored) {
        }
        if (pendingKey != null) {
            playKey(pendingKey);
        }
    }

    /** A notification naming the prayer, left in the shade so he can check which one played. */
    private void notifyPrayer(String prayer, String time) {
        try {
            NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            String channelId = "prayer_names";
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel(channelId, "Which prayer",
                        NotificationManager.IMPORTANCE_DEFAULT);
                if (nm != null) nm.createNotificationChannel(channel);
            }
            Intent openIntent = new Intent(this, MainActivity.class);
            PendingIntent openPending = PendingIntent.getActivity(this, 12, openIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            Notification.Builder b;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                b = new Notification.Builder(this, channelId);
            } else {
                b = new Notification.Builder(this);
            }
            b.setContentTitle(prayer)
                    .setContentText(prayer + " at " + time)
                    .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                    .setAutoCancel(true)
                    .setContentIntent(openPending);
            if (nm != null) nm.notify(45, b.build());
        } catch (Throwable ignored) {
        }
    }

    private String timeText(int minutes) {
        return TimeFmt.of(this, minutes);
    }

    private void playKey(String key) {
        try {
            if (AdhanStore.isUserKey(key)) {
                int i = AdhanStore.indexOf(key);
                String path = AdhanStore.path(this, i);
                if (path == null) {
                    stopEverything();
                    return;
                }
                player = new MediaPlayer();
                player.setAudioAttributes(new AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_ALARM)
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .build());
                player.setDataSource(path);
                player.prepare();
                player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    public void onCompletion(MediaPlayer mp) { onAdhanFinished(); }
                });
                applyVolume();
                player.start();
                return;
            }
        } catch (Exception e) {
            stopEverything();
            return;
        }
        play(AdhanCatalog.resFor(key));
    }

    private void acquireWakeLock() {
        try {
            PowerManager pm = (PowerManager) getSystemService(Context.POWER_SERVICE);
            if (pm != null) {
                wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "azan:playback");
                wakeLock.setReferenceCounted(false);
                wakeLock.acquire(15 * 60 * 1000L);
            }
        } catch (Exception e) {
        }
    }

    private void play(int resId) {
        if (resId == 0) {
            stopEverything();
            return;
        }
        try {
            player = new MediaPlayer();
            player.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .build());
            AssetFileDescriptor fd = getResources().openRawResourceFd(resId);
            if (fd == null) {
                stopEverything();
                return;
            }
            player.setDataSource(fd.getFileDescriptor(), fd.getStartOffset(), fd.getLength());
            fd.close();
            player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                public void onCompletion(MediaPlayer mp) { onAdhanFinished(); }
            });
            player.prepare();
            applyVolume();
            player.start();
        } catch (Exception e) {
            try {
                if (player != null) { player.release(); player = null; }
                player = MediaPlayer.create(this, resId);
                if (player == null) {
                    stopEverything();
                    return;
                }
                player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    public void onCompletion(MediaPlayer mp) { onAdhanFinished(); }
                });
                applyVolume();
                player.start();
            } catch (Exception e2) {
                stopEverything();
            }
        }
    }

    /** The adhan volume the user set in Settings, 0 to 100 percent. */
    private void applyVolume() {
        try {
            if (player == null) return;
            float v = ThemeMode.adhanVolume(this) / 100f;
            player.setVolume(v, v);
        } catch (Throwable ignored) {
        }
    }

    /** Called when the adhan finishes: offer the dua if it is switched on, then stop. */
    private void onAdhanFinished() {
        try {
            if (ThemeMode.duaShow(this)) {
                showDua();
            }
        } catch (Throwable ignored) {
        }
        stopEverything();
    }

    private void showDua() {
        try {
            Intent i = new Intent(this, DuaActivity.class);
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(i);
        } catch (Throwable ignored) {
        }
        try {
            NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
            Intent open = new Intent(this, DuaActivity.class);
            PendingIntent pending = PendingIntent.getActivity(this, 11, open,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
            Notification.Builder b;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel("dua", "Dua after the adhan",
                        NotificationManager.IMPORTANCE_HIGH);
                if (nm != null) nm.createNotificationChannel(channel);
                b = new Notification.Builder(this, "dua");
            } else {
                b = new Notification.Builder(this);
            }
            b.setContentTitle("Dua after the adhan")
                    .setContentText("Tap to read the dua.")
                    .setSmallIcon(android.R.drawable.ic_lock_silent_mode_off)
                    .setAutoCancel(true)
                    .setContentIntent(pending);
            if (nm != null) nm.notify(43, b.build());
        } catch (Throwable ignored) {
        }
    }

    private void vibrate() {
        try {
            Vibrator v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
            if (v != null && v.hasVibrator()) {
                v.vibrate(ThemeMode.vibrationPattern(this), -1);
            }
        } catch (Exception e) {
            // ignore
        }
        stopEverything();
    }

    private void startSensor() {
        try {
            sensors = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
            if (sensors != null) {
                accelerometer = sensors.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
                if (accelerometer != null) {
                    sensors.registerListener(this, accelerometer, SensorManager.SENSOR_DELAY_NORMAL);
                }
            }
        } catch (Exception e) {
            // sensor not available, the Stop button still works
        }
    }

    @Override
    public void onSensorChanged(SensorEvent event) {
        if (!flipStop || event.values == null || event.values.length < 3) return;
        float z = event.values[2];
        if (z < -8.0f) {
            if (faceDownSince == 0) {
                faceDownSince = System.currentTimeMillis();
            } else if (System.currentTimeMillis() - faceDownSince > 400) {
                stopEverything();
                return;
            }
        } else {
            faceDownSince = 0;
        }
        if (System.currentTimeMillis() - startedAt > 8 * 60 * 1000) {
            stopEverything();
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {
    }

    private void stopEverything() {
        try {
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                handler = null;
            }
            if (speech != null) {
                speech.stop();
                speech.shutdown();
                speech = null;
            }
        } catch (Throwable ignored) {
        }
        try {
            if (sensors != null) {
                sensors.unregisterListener(this);
                sensors = null;
            }
            if (player != null) {
                if (player.isPlaying()) player.stop();
                player.release();
                player = null;
            }
        } catch (Exception e) {
            // ignore
        }
        try {
            if (wakeLock != null && wakeLock.isHeld()) wakeLock.release();
            wakeLock = null;
        } catch (Exception e) {
        }
        stopForeground(true);
        stopSelf();
    }

    @Override
    public void onDestroy() {
        try {
            if (sensors != null) sensors.unregisterListener(this);
            if (player != null) {
                player.release();
                player = null;
            }
        } catch (Exception e) {
            // ignore
        }
        super.onDestroy();
    }
}
