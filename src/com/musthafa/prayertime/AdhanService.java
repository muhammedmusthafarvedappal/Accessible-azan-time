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
import android.os.IBinder;
import android.os.PowerManager;
import android.os.Vibrator;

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
        String prayer = NAMES[Math.max(0, Math.min(4, index))];

        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(NOTIFICATION_ID, buildNotification(prayer), ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
        } else {
            startForeground(NOTIFICATION_ID, buildNotification(prayer));
        }
        acquireWakeLock();
        startedAt = System.currentTimeMillis();

        SharedPreferences prefs = getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        flipStop = prefs.getBoolean("flip_stop", true);

        if (key.equals("vibrate")) {
            vibrate();
        } else {
            playKey(key);
        }

        if (flipStop) {
            startSensor();
        }
        return START_NOT_STICKY;
    }

    private Notification buildNotification(String prayer) {
        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Adhan", NotificationManager.IMPORTANCE_HIGH);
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

        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder = new Notification.Builder(this, CHANNEL_ID);
        } else {
            builder = new Notification.Builder(this);
        }
        builder.setContentTitle(prayer + " adhan")
                .setContentText("Tap Stop, or turn the phone face down to stop it.")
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
                    public void onCompletion(MediaPlayer mp) { stopEverything(); }
                });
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
                public void onCompletion(MediaPlayer mp) { stopEverything(); }
            });
            player.prepare();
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
                    public void onCompletion(MediaPlayer mp) { stopEverything(); }
                });
                player.start();
            } catch (Exception e2) {
                stopEverything();
            }
        }
    }

    private void vibrate() {
        try {
            Vibrator v = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
            if (v != null && v.hasVibrator()) {
                long[] pattern = {0, 800, 500, 800, 500, 800};
                v.vibrate(pattern, -1);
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
