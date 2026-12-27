package com.musthafa.prayertime;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ServiceInfo;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.PowerManager;

/**
 * Plays the beep of a reminder and leaves the reminder in the notification shade.
 * The beep is short, so this stops itself as soon as it has played.
 */
public class ReminderService extends Service {

    private static final String CHANNEL_ID = "reminders";
    private static final int NOTIFICATION_ID = 48;

    private MediaPlayer player;
    private PowerManager.WakeLock wakeLock;
    private Handler handler;

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        if (intent != null && "stop".equals(intent.getAction())) {
            stopEverything(true);
            return START_NOT_STICKY;
        }

        int index = intent != null ? intent.getIntExtra("reminder_index", -1) : -1;
        ReminderStore.Reminder r = ReminderStore.get(this, index);
        if (r == null) {
            stopEverything(true);
            return START_NOT_STICKY;
        }

        // Two reminders can land on the same minute: stop the earlier beep first.
        if (player != null) {
            try {
                if (player.isPlaying()) player.stop();
                player.release();
            } catch (Exception e) {
            }
            player = null;
        }

        Notification notification = buildNotification(r);
        if (Build.VERSION.SDK_INT >= 29) {
            startForeground(NOTIFICATION_ID, notification, ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK);
        } else {
            startForeground(NOTIFICATION_ID, notification);
        }

        acquireWakeLock();
        long limit = playSound(r.sound);

        // A sound is short, but never stay longer than the sound itself plus a little.
        handler = new Handler(Looper.getMainLooper());
        handler.postDelayed(new Runnable() {
            public void run() { stopEverything(false); }
        }, limit);

        return START_NOT_STICKY;
    }

    /**
     * Plays the reminder's sound: a beep, a chime, or a recording of his own. Returns how long the
     * service may stay up before it stops itself, so a long recording is not cut off early.
     */
    private long playSound(String key) {
        String safe = Sounds.safeKey(this, key);
        try {
            player = new MediaPlayer();
            player.setAudioAttributes(new AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_ALARM)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                    .build());
            if (AdhanStore.isUserKey(safe)) {
                String path = AdhanStore.path(this, AdhanStore.indexOf(safe));
                if (path == null) {
                    player.release();
                    player = null;
                    return playSound(Sounds.DEFAULT);
                }
                player.setDataSource(path);
                player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    public void onCompletion(MediaPlayer mp) { stopEverything(false); }
                });
                player.prepare();
            } else {
                int res = Sounds.resFor(safe);
                if (res == 0) {
                    player.release();
                    player = null;
                    stopEverything(false);
                    return 30000L;
                }
                android.content.res.AssetFileDescriptor fd = getResources().openRawResourceFd(res);
                if (fd == null) {
                    player.release();
                    player = null;
                    stopEverything(false);
                    return 30000L;
                }
                player.setDataSource(fd.getFileDescriptor(), fd.getStartOffset(), fd.getLength());
                fd.close();
                player.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
                    public void onCompletion(MediaPlayer mp) { stopEverything(false); }
                });
                player.prepare();
            }
            float v = ThemeMode.adhanVolume(this) / 100f;
            player.setVolume(v, v);
            player.start();
            int duration = 0;
            try {
                duration = player.getDuration();
            } catch (Exception e) {
            }
            long limit = duration > 0 ? duration + 5000L : 30000L;
            if (limit < 30000L) limit = 30000L;
            if (limit > 180000L) limit = 180000L;
            return limit;
        } catch (Exception e) {
            if (player != null) {
                try { player.release(); } catch (Exception x) { }
                player = null;
            }
            stopEverything(false);
            return 30000L;
        }
    }

    private Notification buildNotification(ReminderStore.Reminder r) {
        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Reminders", NotificationManager.IMPORTANCE_HIGH);
            channel.setDescription("Reminds you before or after a prayer");
            if (nm != null) nm.createNotificationChannel(channel);
        }

        Intent open = new Intent(this, RemindersActivity.class);
        PendingIntent openPending = PendingIntent.getActivity(this, 12, open,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Intent stopIntent = new Intent(this, ReminderService.class);
        stopIntent.setAction("stop");
        PendingIntent stopPending = PendingIntent.getService(this, 13, stopIntent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

        Notification.Builder builder;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            builder = new Notification.Builder(this, CHANNEL_ID);
        } else {
            builder = new Notification.Builder(this);
        }
        builder.setContentTitle(r.name)
                .setContentText(ReminderStore.capitalizeFirst(ReminderStore.whenText(r)) + ". Tap Stop to silence it.")
                .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setOngoing(false)
                .setAutoCancel(true)
                .setContentIntent(openPending);
        Notification.Action action = new Notification.Action.Builder(
                android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopPending).build();
        builder.addAction(action);
        return builder.build();
    }

    private void acquireWakeLock() {
        try {
            PowerManager pm = (PowerManager) getSystemService(Context.POWER_SERVICE);
            if (pm != null) {
                wakeLock = pm.newWakeLock(PowerManager.PARTIAL_WAKE_LOCK, "azan:reminder");
                wakeLock.setReferenceCounted(false);
                wakeLock.acquire(60000L);
            }
        } catch (Exception e) {
        }
    }

    /**
     * Stops playing. When the beep has simply finished, the notification stays in the shade so he
     * can look back and see which reminder it was; when he presses Stop, it is removed.
     */
    private void stopEverything(boolean removeNotification) {
        try {
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
                handler = null;
            }
            if (player != null) {
                if (player.isPlaying()) player.stop();
                player.release();
                player = null;
            }
        } catch (Exception e) {
        }
        try {
            if (wakeLock != null && wakeLock.isHeld()) wakeLock.release();
            wakeLock = null;
        } catch (Exception e) {
        }
        if (removeNotification) {
            stopForeground(true);
        } else if (Build.VERSION.SDK_INT >= 24) {
            stopForeground(Service.STOP_FOREGROUND_DETACH);
        } else {
            stopForeground(false);
        }
        stopSelf();
    }
}
