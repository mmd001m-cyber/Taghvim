package ir.moradi.taghvim;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.ArrayList;
import java.util.List;

public final class EventDatabase extends SQLiteOpenHelper {
    public static final class EventItem {
        public final long id;
        public final String title;
        public final long reminderAt;
        public final int year, month, day;
        EventItem(long id,String title,long reminderAt,int year,int month,int day){
            this.id=id;this.title=title;this.reminderAt=reminderAt;this.year=year;this.month=month;this.day=day;
        }
    }
    private static final String DB_NAME="taghvim.db";
    private static final int DB_VERSION=3;
    public EventDatabase(Context context){super(context,DB_NAME,null,DB_VERSION);}
    @Override public void onCreate(SQLiteDatabase db){
        db.execSQL("CREATE TABLE events (id INTEGER PRIMARY KEY AUTOINCREMENT, title TEXT NOT NULL, jy INTEGER NOT NULL, jm INTEGER NOT NULL, jd INTEGER NOT NULL, created_at INTEGER NOT NULL, reminder_at INTEGER NOT NULL DEFAULT 0)");
        db.execSQL("CREATE INDEX events_date_idx ON events(jy,jm,jd)");
        db.execSQL("CREATE TABLE daily_notes (jy INTEGER NOT NULL, jm INTEGER NOT NULL, jd INTEGER NOT NULL, body TEXT NOT NULL, updated_at INTEGER NOT NULL, PRIMARY KEY(jy,jm,jd))");
    }
    @Override public void onUpgrade(SQLiteDatabase db,int oldVersion,int newVersion){
        if(oldVersion<2)db.execSQL("ALTER TABLE events ADD COLUMN reminder_at INTEGER NOT NULL DEFAULT 0");
        if(oldVersion<3)db.execSQL("CREATE TABLE IF NOT EXISTS daily_notes (jy INTEGER NOT NULL, jm INTEGER NOT NULL, jd INTEGER NOT NULL, body TEXT NOT NULL, updated_at INTEGER NOT NULL, PRIMARY KEY(jy,jm,jd))");
    }
    private EventItem read(Cursor c){return new EventItem(c.getLong(0),c.getString(1),c.getLong(2),c.getInt(3),c.getInt(4),c.getInt(5));}
    private static boolean isValidJalaliDate(int year,int month,int day) {
        if(year<1200 || year>1600 || month<1 || month>12 || day<1) return false;
        try {
            Calendar check=Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));
            check.setLenient(false);
            check.clear();
            check.set(Calendar.YEAR,year);
            check.set(Calendar.MONTH,month-1);
            check.set(Calendar.DAY_OF_MONTH,day);
            check.getTimeInMillis();
            return true;
        } catch(IllegalArgumentException ex) {
            return false;
        }
    }
    private String[] columns={"id","title","reminder_at","jy","jm","jd"};
    public long addEvent(String title,int year,int month,int day,long reminderAt){
        ContentValues v=new ContentValues();v.put("title",title.trim());v.put("jy",year);v.put("jm",month);v.put("jd",day);
        v.put("created_at",System.currentTimeMillis());v.put("reminder_at",reminderAt);
        return getWritableDatabase().insert("events",null,v);
    }
    public int updateEvent(long id,String title,long reminderAt){
        ContentValues v=new ContentValues();v.put("title",title.trim());v.put("reminder_at",reminderAt);
        return getWritableDatabase().update("events",v,"id=?",new String[]{String.valueOf(id)});
    }
    public int deleteEvent(long id){return getWritableDatabase().delete("events","id=?",new String[]{String.valueOf(id)});}
    public String noteForDay(int year,int month,int day){
        try(Cursor c=getReadableDatabase().query("daily_notes",new String[]{"body"},"jy=? AND jm=? AND jd=?",
                new String[]{String.valueOf(year),String.valueOf(month),String.valueOf(day)},null,null,null)){
            return c.moveToFirst()?c.getString(0):"";
        }
    }
    public void saveNote(int year,int month,int day,String body){
        SQLiteDatabase db=getWritableDatabase();
        String value=body==null?"":body.trim();
        if(value.isEmpty()){
            db.delete("daily_notes","jy=? AND jm=? AND jd=?",
                    new String[]{String.valueOf(year),String.valueOf(month),String.valueOf(day)});
            return;
        }
        ContentValues v=new ContentValues();v.put("jy",year);v.put("jm",month);v.put("jd",day);
        v.put("body",value);v.put("updated_at",System.currentTimeMillis());
        db.insertWithOnConflict("daily_notes",null,v,SQLiteDatabase.CONFLICT_REPLACE);
    }
    public boolean hasNote(int year,int month,int day){return !noteForDay(year,month,day).isEmpty();}
    public List<EventItem> allEventsWithReminders(){
        List<EventItem> out=new ArrayList<>();
        try(Cursor c=getReadableDatabase().query("events",columns,"reminder_at>?",new String[]{"0"},null,null,"reminder_at ASC")){
            while(c.moveToNext())out.add(read(c));
        }return out;
    }
    public List<EventItem> eventsForDay(int year,int month,int day){
        List<EventItem> out=new ArrayList<>();
        try(Cursor c=getReadableDatabase().query("events",columns,"jy=? AND jm=? AND jd=?",
                new String[]{String.valueOf(year),String.valueOf(month),String.valueOf(day)},null,null,"created_at ASC")){
            while(c.moveToNext())out.add(read(c));
        }return out;
    }
    public List<EventItem> searchEvents(String query){
        List<EventItem> out=new ArrayList<>();
        String q="%"+query.trim()+"%";
        try(Cursor c=getReadableDatabase().query("events",columns,"title LIKE ?",new String[]{q},null,null,"jy,jm,jd,created_at")){
            while(c.moveToNext())out.add(read(c));
        }return out;
    }
    public String exportJson() throws Exception {
        JSONArray array=new JSONArray();
        try(Cursor c=getReadableDatabase().query("events",columns,null,null,null,null,"jy,jm,jd,created_at")){
            while(c.moveToNext()){
                JSONObject o=new JSONObject();o.put("title",c.getString(1));o.put("reminderAt",c.getLong(2));
                o.put("year",c.getInt(3));o.put("month",c.getInt(4));o.put("day",c.getInt(5));array.put(o);
            }
        }
        JSONArray notes=new JSONArray();
        try(Cursor c=getReadableDatabase().query("daily_notes",new String[]{"jy","jm","jd","body"},null,null,null,null,"jy,jm,jd")){
            while(c.moveToNext()){JSONObject n=new JSONObject();n.put("year",c.getInt(0));n.put("month",c.getInt(1));n.put("day",c.getInt(2));n.put("body",c.getString(3));notes.put(n);}
        }
        JSONObject root=new JSONObject();root.put("format","taghvim-backup");root.put("version",2);root.put("events",array);root.put("notes",notes);
        return root.toString(2);
    }
    public int importJson(String json) throws Exception {
        JSONObject root=new JSONObject(json);
        if(!"taghvim-backup".equals(root.optString("format"))||(root.optInt("version")!=1&&root.optInt("version")!=2))throw new IllegalArgumentException("فرمت فایل پشتیبان معتبر نیست");
        JSONArray events=root.getJSONArray("events");SQLiteDatabase db=getWritableDatabase();int count=0;
        db.beginTransaction();
        try{
            for(int i=0;i<events.length();i++){
                JSONObject o=events.getJSONObject(i);String title=o.getString("title").trim();
                int y=o.getInt("year"),m=o.getInt("month"),d=o.getInt("day");long reminder=o.optLong("reminderAt",0);
                if(title.isEmpty()||!isValidJalaliDate(y,m,d)||reminder<0)continue;
                ContentValues v=new ContentValues();v.put("title",title);v.put("jy",y);v.put("jm",m);v.put("jd",d);
                v.put("created_at",System.currentTimeMillis());v.put("reminder_at",reminder);
                if(db.insert("events",null,v)>0)count++;
            }
            JSONArray notes=root.optJSONArray("notes");
            if(notes!=null){
                for(int i=0;i<notes.length();i++){
                    JSONObject n=notes.getJSONObject(i);int y=n.getInt("year"),m=n.getInt("month"),d=n.getInt("day");
                    String body=n.optString("body","").trim();
                    if(!body.isEmpty()&&isValidJalaliDate(y,m,d)){ContentValues v=new ContentValues();v.put("jy",y);v.put("jm",m);v.put("jd",d);v.put("body",body);v.put("updated_at",System.currentTimeMillis());db.insertWithOnConflict("daily_notes",null,v,SQLiteDatabase.CONFLICT_REPLACE);count++;}
                }
            }
            db.setTransactionSuccessful();
        }finally{db.endTransaction();}
        return count;
    }
}
