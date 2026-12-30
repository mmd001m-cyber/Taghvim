package ir.moradi.taghvim;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public final class ReminderScheduler {
    static final String EXTRA_EVENT_ID = "event_id";
    static final String EXTRA_TITLE = "event_title";
    private ReminderScheduler() {}

    static void schedule(Context context, long id, String title, long at) {
        cancel(context, id);
        if (at <= System.currentTimeMillis()) return;
        AlarmManager alarms = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (alarms == null) return;
        PendingIntent pending = pendingIntent(context, id, title);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            alarms.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, at, pending);
        } else {
            alarms.set(AlarmManager.RTC_WAKEUP, at, pending);
        }
    }

    static void cancel(Context context, long id) {
        AlarmManager alarms = (AlarmManager) context.getSystemService(Context.ALARM_SERVICE);
        if (alarms != null) {
            PendingIntent pending = PendingIntent.getBroadcast(context, requestCode(id),
                    new Intent(context, ReminderReceiver.class),
                    PendingIntent.FLAG_NO_CREATE | PendingIntent.FLAG_IMMUTABLE);
            if (pending != null) {
                alarms.cancel(pending);
                pending.cancel();
            }
        }
        context.getSystemService(Context.NOTIFICATION_SERVICE);
        android.app.NotificationManager nm = (android.app.NotificationManager)
                context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm != null) nm.cancel(requestCode(id));
    }

    private static PendingIntent pendingIntent(Context context, long id, String title) {
        Intent intent = new Intent(context, ReminderReceiver.class);
        intent.putExtra(EXTRA_EVENT_ID, id);
        intent.putExtra(EXTRA_TITLE, title);
        return PendingIntent.getBroadcast(context, requestCode(id), intent,
                PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
    }

    private static int requestCode(long id) { return (int) (id & 0x7fffffff); }

    static void restore(Context context) {
        EventDatabase db = new EventDatabase(context);
        try {
            for (EventDatabase.EventItem event : db.allEventsWithReminders()) {
                schedule(context, event.id, event.title, event.reminderAt);
            }
        } finally {
            db.close();
        }
    }
}
