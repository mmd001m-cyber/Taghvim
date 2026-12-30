package ir.moradi.taghvim;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public final class ReminderReceiver extends BroadcastReceiver {
    static final String CHANNEL_ID = "taghvim_reminders";

    @Override public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(intent.getAction())) {
            ReminderScheduler.restore(context);
            return;
        }
        long eventId = intent.getLongExtra(ReminderScheduler.EXTRA_EVENT_ID, -1L);
        String title = intent.getStringExtra(ReminderScheduler.EXTRA_TITLE);
        if (eventId < 0 || title == null) return;

        NotificationManager manager = (NotificationManager)
                context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (manager == null) return;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(CHANNEL_ID,
                    "یادآورهای تقویم", NotificationManager.IMPORTANCE_DEFAULT);
            channel.setDescription("یادآوری رویدادهای ثبت‌شده در تقویم من");
            manager.createNotificationChannel(channel);
        }
        android.app.Notification.Builder builder = Build.VERSION.SDK_INT >= 26
                ? new android.app.Notification.Builder(context, CHANNEL_ID)
                : new android.app.Notification.Builder(context);
        builder.setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
                .setContentTitle("یادآوری تقویم من")
                .setContentText(title)
                .setAutoCancel(true);
        manager.notify((int) (eventId & 0x7fffffff), builder.build());
    }
}
