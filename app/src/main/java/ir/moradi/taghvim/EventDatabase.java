package ir.moradi.taghvim;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public final class EventDatabase extends SQLiteOpenHelper {
    public static final class EventItem {
        public final long id;
        public final String title;
        public final long reminderAt;
        EventItem(long id, String title, long reminderAt) { this.id = id; this.title = title; this.reminderAt = reminderAt; }
    }
    private static final String DB_NAME = "taghvim.db";
    private static final int DB_VERSION = 2;

    public EventDatabase(Context context) { super(context, DB_NAME, null, DB_VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE events (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, jy INTEGER NOT NULL, jm INTEGER NOT NULL, jd INTEGER NOT NULL, created_at INTEGER NOT NULL, reminder_at INTEGER NOT NULL DEFAULT 0)");
        db.execSQL("CREATE INDEX events_date_idx ON events(jy, jm, jd)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 2) db.execSQL("ALTER TABLE events ADD COLUMN reminder_at INTEGER NOT NULL DEFAULT 0");
    }

    public long addEvent(String title, int year, int month, int day, long reminderAt) {
        ContentValues values = new ContentValues();
        values.put("title", title.trim());
        values.put("jy", year); values.put("jm", month); values.put("jd", day);
        values.put("created_at", System.currentTimeMillis());
        values.put("reminder_at", reminderAt);
        return getWritableDatabase().insert("events", null, values);
    }

    public int updateEvent(long id, String title, long reminderAt) {
        ContentValues values = new ContentValues();
        values.put("title", title.trim());
        values.put("reminder_at", reminderAt);
        return getWritableDatabase().update("events", values, "id=?",
                new String[]{String.valueOf(id)});
    }

    public int deleteEvent(long id) {
        return getWritableDatabase().delete("events", "id=?",
                new String[]{String.valueOf(id)});
    }


    public List<EventItem> allEventsWithReminders() {
        List<EventItem> result = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("events",
                new String[]{"id", "title", "reminder_at"}, "reminder_at>?",
                new String[]{"0"}, null, null, "reminder_at ASC")) {
            while (c.moveToNext()) result.add(new EventItem(c.getLong(0), c.getString(1), c.getLong(2)));
        }
        return result;
    }

    public List<EventItem> eventsForDay(int year, int month, int day) {
        List<EventItem> result = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("events", new String[]{"id", "title", "reminder_at"},
                "jy=? AND jm=? AND jd=?", new String[]{String.valueOf(year), String.valueOf(month), String.valueOf(day)},
                null, null, "created_at ASC")) {
            while (c.moveToNext()) result.add(new EventItem(c.getLong(0), c.getString(1), c.getLong(2)));
        }
        return result;
    }
}
