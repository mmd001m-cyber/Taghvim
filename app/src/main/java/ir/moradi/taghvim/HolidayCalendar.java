package ir.moradi.taghvim;

import android.content.Context;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Bundled, source-attributed official Iranian holiday data. */
public final class HolidayCalendar {
    private final Map<String,List<String>> titles=new HashMap<>();
    private final Map<String,Boolean> holidays=new HashMap<>();

    public HolidayCalendar(Context context) {
        load(context,"holidays-1404.json");
        load(context,"holidays-1405.json");
        load(context,"holidays-1406.json");
    }
    private void load(Context context,String file) {
        try(InputStream in=context.getAssets().open(file);
            ByteArrayOutputStream out=new ByteArrayOutputStream()) {
            byte[] buffer=new byte[4096]; int n;
            while((n=in.read(buffer))!=-1) out.write(buffer,0,n);
            JSONObject root=new JSONObject(new String(out.toByteArray(),StandardCharsets.UTF_8));
            JSONArray items=root.getJSONArray("items");
            for(int i=0;i<items.length();i++) {
                JSONObject item=items.getJSONObject(i);
                String date=item.getString("date");
                String title=item.getJSONObject("title").getString("fa");
                titles.computeIfAbsent(date,k->new ArrayList<>()).add(title);
                if(item.optBoolean("isHoliday",false)) holidays.put(date,true);
            }
        } catch(Exception ignored) {
            // Missing or malformed optional data must never prevent calendar startup.
        }
    }
    private String key(int year,int month,int day) {
        return String.format(java.util.Locale.US,"%04d-%02d-%02d",year,month,day);
    }
    public List<String> titles(int year,int month,int day) {
        List<String> found=titles.get(key(year,month,day));
        return found==null?new ArrayList<>():new ArrayList<>(found);
    }
    public boolean isHoliday(int year,int month,int day) {
        return holidays.containsKey(key(year,month,day));
    }
}