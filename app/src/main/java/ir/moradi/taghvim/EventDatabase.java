package ir.moradi.taghvim;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.ArrayList;
import java.util.List;

public final class EventDatabase extends SQLiteOpenHelper {
    private static final String DB_NAME = "taghvim.db";
    private static final int DB_VERSION = 1;

    public EventDatabase(Context context) { super(context, DB_NAME, null, DB_VERSION); }

    @Override public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE events (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, jy INTEGER NOT NULL, jm INTEGER NOT NULL, jd INTEGER NOT NULL, created_at INTEGER NOT NULL)");
        db.execSQL("CREATE INDEX events_date_idx ON events(jy, jm, jd)");
    }

    @Override public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Database migrations will be added here; never discard user events.
    }

    public long addEvent(String title, int year, int month, int day) {
        ContentValues values = new ContentValues();
        values.put("title", title.trim());
        values.put("jy", year); values.put("jm", month); values.put("jd", day);
        values.put("created_at", System.currentTimeMillis());
        return getWritableDatabase().insert("events", null, values);
    }

    public int updateEvent(long id, String title) {
        ContentValues values = new ContentValues();
        values.put("title", title.trim());
        return getWritableDatabase().update("events", values, "id=?",
                new String[]{String.valueOf(id)});
    }

    public int deleteEvent(long id) {
        return getWritableDatabase().delete("events", "id=?",
                new String[]{String.valueOf(id)});
    }

    public List<String> eventsForDay(int year, int month, int day) {
        List<String> result = new ArrayList<>();
        try (Cursor c = getReadableDatabase().query("events", new String[]{"title"},
                "jy=? AND jm=? AND jd=?", new String[]{String.valueOf(year), String.valueOf(month), String.valueOf(day)},
                null, null, "created_at ASC")) {
            while (c.moveToNext()) result.add(c.getString(0));
        }
        return result;
    }
}
