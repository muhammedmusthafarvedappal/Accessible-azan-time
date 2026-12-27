package com.musthafa.prayertime;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

/**
 * The prayer time as a notification, with no sound at all, for when he has chosen that way of
 * hearing it. It carries the prayer's name and its time, and a Stop button that dismisses it.
 */
public class AdhanNotify {

    private static final String CHANNEL_ID = "adhan_notice";
    private static final int NOTIFICATION_ID = 43;

    public static void show(Context c, int index, String prayer, int minutes) {
        try {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm == null) return;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel(CHANNEL_ID, "Prayer time",
                        NotificationManager.IMPORTANCE_HIGH);
                channel.setDescription("Tells you a prayer time has come, without playing the adhan");
                // No sound and no vibration: this is the quiet way of hearing it.
                channel.setSound(null, null);
                channel.enableVibration(false);
                nm.createNotificationChannel(channel);
            }

            Intent openIntent = new Intent(c, MainActivity.class);
            PendingIntent openPending = PendingIntent.getActivity(c, 31, openIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            Intent stopIntent = new Intent(c, AdhanReceiver.class);
            stopIntent.setAction("stop_notice");
            PendingIntent stopPending = PendingIntent.getBroadcast(c, 32, stopIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);

            String time = TimeFmt.of(c, minutes);
            Notification.Builder b;
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                b = new Notification.Builder(c, CHANNEL_ID);
            } else {
                b = new Notification.Builder(c);
            }
            b.setContentTitle(prayer + ", " + time)
                    .setContentText("The time for " + prayer + " is here. Tap Stop to dismiss this.")
                    .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                    .setAutoCancel(true)
                    .setContentIntent(openPending);
            Notification.Action stop = new Notification.Action.Builder(
                    android.R.drawable.ic_menu_close_clear_cancel, "Stop", stopPending).build();
            b.addAction(stop);
            nm.notify(NOTIFICATION_ID, b.build());
        } catch (Throwable ignored) {
        }
    }

    public static void cancel(Context c) {
        try {
            NotificationManager nm = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
            if (nm != null) nm.cancel(NOTIFICATION_ID);
        } catch (Throwable ignored) {
        }
    }
}
