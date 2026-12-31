package ir.moradi.taghvim;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.TimePickerDialog;
import android.Manifest;
import android.content.pm.PackageManager;
import android.content.Intent;
import android.net.Uri;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import android.os.Build;
import android.os.Bundle;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import android.graphics.Typeface;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;
import java.util.Locale;

public final class MainActivity extends Activity {
    private final Calendar calendar = Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));
    private EventDatabase database;
    private HolidayCalendar holidayCalendar;
    private LinearLayout root, daysPanel, eventsPanel, notesPanel;
    private TextView monthTitle, selectedLabel, todayLabel;
    private int selectedDay;
    private int viewMode=0;
    private LinearLayout viewControls, weekdayHeader;
    private int INK, MUTED, PURPLE, SURFACE, BG, CARD_ALT, HOLIDAY_BG, HOLIDAY_TEXT;
    private boolean darkMode;
    private void applyPalette(){
        INK=darkMode?Color.rgb(238,238,245):Color.rgb(31,35,48);
        MUTED=darkMode?Color.rgb(170,174,188):Color.rgb(105,111,126);
        PURPLE=darkMode?Color.rgb(190,166,255):Color.rgb(103,80,164);
        SURFACE=darkMode?Color.rgb(38,39,47):Color.WHITE;
        BG=darkMode?Color.rgb(24,25,31):Color.rgb(247,247,251);
        CARD_ALT=darkMode?Color.rgb(43,42,52):Color.rgb(248,246,252);
        HOLIDAY_BG=darkMode?Color.rgb(75,42,48):Color.rgb(255,239,240);
        HOLIDAY_TEXT=darkMode?Color.rgb(255,170,180):Color.rgb(180,55,65);
    }
    private static final String[] MONTHS={"فروردین","اردیبهشت","خرداد","تیر","مرداد","شهریور","مهر","آبان","آذر","دی","بهمن","اسفند"};
    private static final int REQUEST_BACKUP_EXPORT=7101, REQUEST_BACKUP_IMPORT=7102;
    private static final String[] WEEKDAYS={"ش","ی","د","س","چ","پ","ج"};

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        darkMode=getPreferences(MODE_PRIVATE).getBoolean("dark_mode",false);
        applyPalette();
        database=new EventDatabase(this);
        holidayCalendar=new HolidayCalendar(this);
        if(Build.VERSION.SDK_INT>=33 && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)!=PackageManager.PERMISSION_GRANTED)
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS},401);
        selectedDay=calendar.get(Calendar.DAY_OF_MONTH);
        buildScreen();
        renderCalendar();
    }
    private int year(){return calendar.get(Calendar.YEAR);}
    private int month(){return calendar.get(Calendar.MONTH)+1;}
    private String faDigits(String s){
        StringBuilder b=new StringBuilder();
        for(int i=0;i<s.length();i++){char c=s.charAt(i);b.append(c>='0'&&c<='9'?(char)(0x06F0+c-'0'):c);}
        return b.toString();
    }
    private int dp(float v){return (int)(v*getResources().getDisplayMetrics().density+0.5f);}
    private GradientDrawable shape(int color,int radius){
        GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(radius));return d;
    }
    private TextView label(String value,int size,int color,boolean bold){
        TextView t=new TextView(this);t.setText(value);t.setTextSize(size);t.setTextColor(color);
        t.setGravity(Gravity.CENTER);t.setPadding(dp(5),dp(7),dp(5),dp(7));
        if(bold)t.setTypeface(null,Typeface.BOLD);return t;
    }
    private Button action(String value,boolean primary){
        Button b=new Button(this);b.setText(value);b.setAllCaps(false);b.setTextSize(14);
        b.setTextColor(primary?Color.WHITE:PURPLE);
        b.setBackground(shape(primary?PURPLE:Color.rgb(239,234,248),28));
        b.setPadding(dp(12),0,dp(12),0);return b;
    }
    private void buildScreen(){
        root=new LinearLayout(this);root.setOrientation(LinearLayout.VERTICAL);root.setBackgroundColor(BG);
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        // Google Calendar-inspired app bar: compact navigation, month heading and actions.
        LinearLayout toolbar=new LinearLayout(this);toolbar.setGravity(Gravity.CENTER_VERTICAL);
        toolbar.setPadding(dp(12),dp(8),dp(12),dp(8));
        Button menu=action("☰",false);menu.setMinWidth(dp(44));
        menu.setOnClickListener(v->showNavigationMenu());
        toolbar.addView(menu,new LinearLayout.LayoutParams(dp(44),dp(44)));
        LinearLayout heading=new LinearLayout(this);heading.setOrientation(LinearLayout.VERTICAL);
        monthTitle=label("",20,INK,true);monthTitle.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        TextView subtitle=label("تقویم",11,MUTED,false);subtitle.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        heading.addView(monthTitle);heading.addView(subtitle);
        LinearLayout.LayoutParams hparams=new LinearLayout.LayoutParams(0,-2,1);hparams.rightMargin=dp(10);
        toolbar.addView(heading,hparams);
        Button today=action("امروز",false);today.setOnClickListener(v->{
            Calendar now=Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));
            calendar.setTimeInMillis(now.getTimeInMillis());selectedDay=calendar.get(Calendar.DAY_OF_MONTH);renderCalendar();
        });
        toolbar.addView(today,new LinearLayout.LayoutParams(-2,dp(40)));
        Button search=action("⌕",false);search.setMinWidth(dp(42));search.setOnClickListener(v->showSearchDialog());
        toolbar.addView(search,new LinearLayout.LayoutParams(dp(42),dp(40)));
        Button theme=action(darkMode?"☀":"☾",false);theme.setMinWidth(dp(42));
        theme.setOnClickListener(v->{darkMode=!darkMode;getPreferences(MODE_PRIVATE).edit().putBoolean("dark_mode",darkMode).apply();recreate();});
        toolbar.addView(theme,new LinearLayout.LayoutParams(dp(42),dp(40)));
        root.addView(toolbar);

        LinearLayout controls=new LinearLayout(this);controls.setGravity(Gravity.CENTER_VERTICAL);
        controls.setPadding(dp(12),0,dp(12),dp(8));
        Button prev=action("‹",false),next=action("›",false);
        prev.setTextSize(24);next.setTextSize(24);
        prev.setOnClickListener(v->changeMonth(-1));next.setOnClickListener(v->changeMonth(1));
        controls.addView(prev,new LinearLayout.LayoutParams(dp(42),dp(40)));
        controls.addView(next,new LinearLayout.LayoutParams(dp(42),dp(40)));
        controls.addView(new View(this),new LinearLayout.LayoutParams(0,1,1));
        viewControls=new LinearLayout(this);viewControls.setGravity(Gravity.CENTER);
        String[] names={"ماه","هفته","روز","سال"};
        for(int i=0;i<names.length;i++){
            final int mode=i;Button b=action(names[i],false);
            b.setOnClickListener(v->{viewMode=mode;renderCalendar();});
            viewControls.addView(b,new LinearLayout.LayoutParams(-2,dp(38)));
        }
        controls.addView(viewControls);
        root.addView(controls);

        ScrollView page=new ScrollView(this);page.setFillViewport(true);
        LinearLayout content=new LinearLayout(this);content.setOrientation(LinearLayout.VERTICAL);
        content.setPadding(dp(8),dp(4),dp(8),dp(84));content.setClipToPadding(false);
        LinearLayout monthCard=new LinearLayout(this);monthCard.setOrientation(LinearLayout.VERTICAL);
        monthCard.setPadding(dp(4),dp(4),dp(4),dp(8));monthCard.setBackground(shape(SURFACE,16));
        LinearLayout week=new LinearLayout(this);week.setOrientation(LinearLayout.HORIZONTAL);
        for(String day:WEEKDAYS)week.addView(label(day,12,MUTED,true),new LinearLayout.LayoutParams(0,dp(36),1));
        weekdayHeader=week;monthCard.addView(week);
        daysPanel=new LinearLayout(this);daysPanel.setOrientation(LinearLayout.VERTICAL);monthCard.addView(daysPanel);
        content.addView(monthCard,new LinearLayout.LayoutParams(-1,-2));

        LinearLayout agendaHeader=new LinearLayout(this);agendaHeader.setGravity(Gravity.CENTER_VERTICAL);
        selectedLabel=label("",16,INK,true);selectedLabel.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        agendaHeader.addView(selectedLabel,new LinearLayout.LayoutParams(0,dp(54),1));
        content.addView(agendaHeader);
        eventsPanel=new LinearLayout(this);eventsPanel.setOrientation(LinearLayout.VERTICAL);
        content.addView(eventsPanel,new LinearLayout.LayoutParams(-1,-2));

        LinearLayout noteCard=new LinearLayout(this);noteCard.setOrientation(LinearLayout.VERTICAL);
        noteCard.setPadding(dp(14),dp(10),dp(14),dp(10));noteCard.setBackground(shape(SURFACE,16));
        LinearLayout noteHeader=new LinearLayout(this);noteHeader.setGravity(Gravity.CENTER_VERTICAL);
        TextView noteTitle=label("یادداشت این روز",15,INK,true);noteTitle.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        noteHeader.addView(noteTitle,new LinearLayout.LayoutParams(0,dp(42),1));
        Button editNote=action("ویرایش یادداشت",false);editNote.setOnClickListener(v->showDailyNoteDialog());
        noteHeader.addView(editNote,new LinearLayout.LayoutParams(-2,dp(38)));
        noteCard.addView(noteHeader);
        notesPanel=new LinearLayout(this);notesPanel.setOrientation(LinearLayout.VERTICAL);
        noteCard.addView(notesPanel);
        LinearLayout.LayoutParams noteParams=new LinearLayout.LayoutParams(-1,-2);noteParams.topMargin=dp(10);
        content.addView(noteCard,noteParams);

        LinearLayout tools=new LinearLayout(this);tools.setGravity(Gravity.CENTER);
        Button backup=action("پشتیبان‌گیری",false),restore=action("بازیابی",false);
        backup.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.setType("application/json");i.putExtra(Intent.EXTRA_TITLE,"taghvim-backup.json");startActivityForResult(i,REQUEST_BACKUP_EXPORT);});
        restore.setOnClickListener(v->{Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("application/json");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,REQUEST_BACKUP_IMPORT);});
        tools.addView(backup,new LinearLayout.LayoutParams(0,dp(42),1));tools.addView(restore,new LinearLayout.LayoutParams(0,dp(42),1));
        content.addView(tools);
        page.addView(content);root.addView(page,new LinearLayout.LayoutParams(-1,0,1));

        // Floating action button, matching the familiar calendar create action.
        Button fab=action("＋  ایجاد",true);fab.setTextSize(16);
        fab.setElevation(dp(8));fab.setOnClickListener(v->showAddDialog());
        LinearLayout fabRow=new LinearLayout(this);fabRow.setGravity(Gravity.LEFT|Gravity.CENTER_VERTICAL);
        fabRow.setPadding(dp(18),0,dp(18),dp(12));fabRow.addView(fab,new LinearLayout.LayoutParams(-2,dp(52)));
        root.addView(fabRow);
        setContentView(root);
    }

    private void showNavigationMenu(){
        String[] items={"نمای ماه","نمای هفته","نمای روز","نمای سال","جستجوی رویداد","پشتیبان‌گیری","بازیابی","حالت روشن/تاریک"};
        new AlertDialog.Builder(this).setTitle("تقویم").setItems(items,(d,which)->{
            if(which<4){viewMode=which;renderCalendar();}
            else if(which==4)showSearchDialog();
            else if(which==5){Intent i=new Intent(Intent.ACTION_CREATE_DOCUMENT);i.setType("application/json");i.putExtra(Intent.EXTRA_TITLE,"taghvim-backup.json");startActivityForResult(i,REQUEST_BACKUP_EXPORT);}
            else if(which==6){Intent i=new Intent(Intent.ACTION_OPEN_DOCUMENT);i.setType("application/json");i.addCategory(Intent.CATEGORY_OPENABLE);startActivityForResult(i,REQUEST_BACKUP_IMPORT);}
            else {darkMode=!darkMode;getPreferences(MODE_PRIVATE).edit().putBoolean("dark_mode",darkMode).apply();recreate();}
        }).show();
    }
    private void changeMonth(int delta){
        if(viewMode==3){
            calendar.add(Calendar.YEAR,delta);
            selectedDay=Math.min(selectedDay,calendar.getActualMaximum(Calendar.DAY_OF_MONTH));
        }else if(viewMode==2){
            calendar.set(Calendar.DAY_OF_MONTH,selectedDay);
            calendar.add(Calendar.DAY_OF_MONTH,delta);
            selectedDay=calendar.get(Calendar.DAY_OF_MONTH);
        }else if(viewMode==1){
            calendar.set(Calendar.DAY_OF_MONTH,selectedDay);
            calendar.add(Calendar.DAY_OF_MONTH,delta*7);
            selectedDay=calendar.get(Calendar.DAY_OF_MONTH);
        }else{
            calendar.set(Calendar.DAY_OF_MONTH,1);calendar.add(Calendar.MONTH,delta);
            selectedDay=1;
        }
        renderCalendar();
    }
    private void renderCalendar(){
        monthTitle.setText(faDigits(MONTHS[month()-1]+" "+year()));
        daysPanel.removeAllViews();
        int max=calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        calendar.set(Calendar.DAY_OF_MONTH,1);
        weekdayHeader.setVisibility(viewMode==2||viewMode==3?View.GONE:View.VISIBLE);
        for(int i=0;i<viewControls.getChildCount();i++){
            Button b=(Button)viewControls.getChildAt(i);
            b.setBackground(shape(i==viewMode?PURPLE:Color.rgb(239,234,248),24));
            b.setTextColor(i==viewMode?Color.WHITE:PURPLE);
        }
        if(viewMode==3){
            for(int startMonth=0;startMonth<12;startMonth+=3){
                LinearLayout row=new LinearLayout(this);
                for(int m=startMonth+1;m<=Math.min(startMonth+3,12);m++){
                    final int targetMonth=m;
                    Button b=action(MONTHS[m-1],false);
                    b.setOnClickListener(v->{calendar.set(Calendar.MONTH,targetMonth-1);selectedDay=1;viewMode=0;renderCalendar();});
                    row.addView(b,new LinearLayout.LayoutParams(0,dp(54),1));
                }
                daysPanel.addView(row);
            }
        }else if(viewMode==1){
            // Build the week from real calendar dates so weeks crossing month/year
            // boundaries remain complete and selectable.
            Calendar weekDate=(Calendar)calendar.clone();
            weekDate.set(Calendar.DAY_OF_MONTH,selectedDay);
            weekDate.add(Calendar.DAY_OF_MONTH,-(weekDate.get(Calendar.DAY_OF_WEEK)%7));
            LinearLayout row=new LinearLayout(this);
            for(int i=0;i<7;i++){
                int day=weekDate.get(Calendar.DAY_OF_MONTH);
                int cellMonth=weekDate.get(Calendar.MONTH);
                int cellYear=weekDate.get(Calendar.YEAR);
                boolean selected=cellMonth==calendar.get(Calendar.MONTH)&&cellYear==calendar.get(Calendar.YEAR)&&day==selectedDay;
                TextView date=label(faDigits(String.valueOf(day)),16,selected?Color.WHITE:INK,selected);
                date.setBackground(shape(selected?PURPLE:Color.TRANSPARENT,24));
                if(cellMonth!=calendar.get(Calendar.MONTH)) date.setTextColor(MUTED);
                final long selectedMillis=weekDate.getTimeInMillis();
                date.setOnClickListener(v->{
                    calendar.setTimeInMillis(selectedMillis);
                    selectedDay=calendar.get(Calendar.DAY_OF_MONTH);
                    renderCalendar();
                });
                row.addView(date,new LinearLayout.LayoutParams(0,dp(64),1));
                weekDate.add(Calendar.DAY_OF_MONTH,1);
            }
            daysPanel.addView(row);
        }else{
            int offset=0;
            if(viewMode==2){
                calendar.set(Calendar.DAY_OF_MONTH,selectedDay);
                TextView date=label(faDigits(String.valueOf(selectedDay)),28,PURPLE,true);
                daysPanel.addView(date,new LinearLayout.LayoutParams(-1,dp(96)));
            }else{
                calendar.set(Calendar.DAY_OF_MONTH,1);
                offset=calendar.get(Calendar.DAY_OF_WEEK)%7;
                int count=offset+max;
                for(int base=0;base<count;base+=7){
                    LinearLayout row=new LinearLayout(this);
                    for(int col=0;col<7;col++){
                        int day=base+col-offset+1;
                        TextView date;
                        if(day>=1&&day<=max){
                            final int chosen=day;boolean selected=day==selectedDay;
                            date=label(faDigits(String.valueOf(day)),15,selected?Color.WHITE:INK,selected);
                            date.setBackground(shape(selected?PURPLE:Color.TRANSPARENT,24));
                            date.setOnClickListener(v->{selectedDay=chosen;renderCalendar();});
                        }else date=label("",14,MUTED,false);
                        row.addView(date,new LinearLayout.LayoutParams(0,dp(44),1));
                    }
                    daysPanel.addView(row);
                }
            }
        }
        String modeLabel=new String[]{"ماه","هفته","روز","سال"}[viewMode];
        selectedLabel.setText(faDigits(selectedDay+" "+MONTHS[month()-1])+"  •  نمای "+modeLabel);
        eventsPanel.removeAllViews();
        List<String> holidayNames=holidayCalendar.titles(year(),month(),selectedDay);
        for(String holiday:holidayNames){
            TextView holidayRow=label("تعطیل رسمی  •  "+holiday,13,HOLIDAY_TEXT,true);
            holidayRow.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
            holidayRow.setBackground(shape(HOLIDAY_BG,12));
            LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.bottomMargin=dp(7);
            eventsPanel.addView(holidayRow,hp);
        }
        List<EventDatabase.EventItem> events=database.eventsForDay(year(),month(),selectedDay);
        if(events.isEmpty()){
            LinearLayout empty=new LinearLayout(this);empty.setOrientation(LinearLayout.VERTICAL);
            empty.setGravity(Gravity.CENTER);empty.setPadding(dp(12),dp(18),dp(12),dp(18));
            TextView icon=label("＋",30,PURPLE,true);
            TextView msg=label("هنوز رویدادی برای این روز نداری",14,MUTED,false);
            TextView hint=label("برای برنامه‌ریزی، رویداد جدید را اضافه کن.",12,MUTED,false);
            empty.addView(icon);empty.addView(msg);empty.addView(hint);
            Button create=action("افزودن رویداد",true);create.setOnClickListener(v->showAddDialog());
            LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-2,dp(42));p.topMargin=dp(8);empty.addView(create,p);
            eventsPanel.addView(empty);
        }else{
            for(EventDatabase.EventItem event:events){
                LinearLayout item=new LinearLayout(this);item.setGravity(Gravity.CENTER_VERTICAL);
                item.setPadding(dp(8),dp(6),dp(8),dp(6));item.setBackground(shape(CARD_ALT,14));
                View stripe=new View(this);stripe.setBackground(shape(PURPLE,4));
                item.addView(stripe,new LinearLayout.LayoutParams(dp(4),dp(42)));
                LinearLayout details=new LinearLayout(this);details.setOrientation(LinearLayout.VERTICAL);
                TextView name=label(event.title,15,INK,true);name.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
                TextView meta=label(event.reminderAt>0?"یادآور تنظیم شده":"رویداد",11,MUTED,false);meta.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
                details.addView(name);details.addView(meta);
                LinearLayout.LayoutParams detailParams=new LinearLayout.LayoutParams(0,-2,1);detailParams.rightMargin=dp(10);
                item.addView(details,detailParams);
                TextView edit=label("⋮",22,MUTED,true);item.addView(edit,new LinearLayout.LayoutParams(dp(32),dp(42)));
                item.setOnClickListener(v->showEditDialog(event));
                LinearLayout.LayoutParams ip=new LinearLayout.LayoutParams(-1,-2);ip.bottomMargin=dp(8);eventsPanel.addView(item,ip);
            }
        }
        renderDailyNote();
    }

    private void renderDailyNote(){
        if(notesPanel==null)return;
        notesPanel.removeAllViews();
        String note=database.noteForDay(year(),month(),selectedDay);
        TextView body=label(note.isEmpty()?"برای این روز هنوز یادداشتی ثبت نشده است.":note,14,note.isEmpty()?MUTED:INK,false);
        body.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
        body.setMinHeight(dp(48));
        body.setTextIsSelectable(true);
        notesPanel.addView(body,new LinearLayout.LayoutParams(-1,-2));
    }

    private void showDailyNoteDialog(){
        EditText input=new EditText(this);
        input.setGravity(Gravity.TOP|Gravity.RIGHT);
        input.setMinLines(4);input.setMaxLines(10);input.setTextDirection(View.TEXT_DIRECTION_RTL);
        input.setHint("یادداشت‌ها و کارهای این روز را بنویس...");
        input.setText(database.noteForDay(year(),month(),selectedDay));
        LinearLayout form=new LinearLayout(this);form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(dp(16),dp(8),dp(16),dp(4));form.addView(input,new LinearLayout.LayoutParams(-1,-2));
        new AlertDialog.Builder(this).setTitle("یادداشت روز")
            .setView(form).setNegativeButton("انصراف",null)
            .setNeutralButton("پاک کردن",(d,w)->{database.saveNote(year(),month(),selectedDay,"");renderDailyNote();})
            .setPositiveButton("ذخیره",(d,w)->{database.saveNote(year(),month(),selectedDay,input.getText().toString());renderDailyNote();})
            .show();
    }

    private void showSearchDialog(){
        EditText query=new EditText(this);query.setSingleLine(true);query.setHint("عنوان رویداد را جستجو کن");
        new AlertDialog.Builder(this).setTitle("جستجوی رویداد").setView(query)
            .setNegativeButton("بستن",null).setPositiveButton("جستجو",(d,w)->{
                String q=query.getText().toString().trim();if(q.isEmpty())return;
                List<EventDatabase.EventItem> found=database.searchEvents(q);
                LinearLayout list=new LinearLayout(this);list.setOrientation(LinearLayout.VERTICAL);
                if(found.isEmpty())list.addView(label("نتیجه‌ای پیدا نشد",14,MUTED,false));
                for(EventDatabase.EventItem e:found){
                    TextView row=label(e.title+"  •  "+e.day+"/"+e.month+"/"+e.year,14,INK,false);
                    row.setGravity(Gravity.RIGHT|Gravity.CENTER_VERTICAL);
                    row.setOnClickListener(v->{calendar.set(Calendar.YEAR,e.year);calendar.set(Calendar.MONTH,e.month-1);calendar.set(Calendar.DAY_OF_MONTH,1);selectedDay=e.day;renderCalendar();});
                    list.addView(row);
                }
                ScrollView scroll=new ScrollView(this);scroll.addView(list);
                new AlertDialog.Builder(this).setTitle("نتایج جستجو").setView(scroll).setPositiveButton("بستن",null).show();
            }).show();
    }
    @Override protected void onActivityResult(int requestCode,int resultCode,Intent data){
        super.onActivityResult(requestCode,resultCode,data);
        if(resultCode!=RESULT_OK||data==null||data.getData()==null)return;
        Uri uri=data.getData();
        try{
            if(requestCode==REQUEST_BACKUP_EXPORT){
                try(OutputStream out=getContentResolver().openOutputStream(uri)){
                    if(out==null)throw new java.io.IOException("فایل قابل نوشتن نیست");
                    out.write(database.exportJson().getBytes(StandardCharsets.UTF_8));out.flush();
                }
                new AlertDialog.Builder(this).setMessage("پشتیبان تقویم ذخیره شد.").setPositiveButton("تأیید",null).show();
            }else if(requestCode==REQUEST_BACKUP_IMPORT){
                StringBuilder json=new StringBuilder();
                try(InputStream in=getContentResolver().openInputStream(uri)){
                    if(in==null)throw new java.io.IOException("فایل قابل خواندن نیست");
                    byte[] buffer=new byte[4096];int n;while((n=in.read(buffer))!=-1)json.append(new String(buffer,0,n,StandardCharsets.UTF_8));
                }
                int count=database.importJson(json.toString());
                ReminderScheduler.restore(this);renderCalendar();
                new AlertDialog.Builder(this).setMessage(faDigits(count+" رویداد بازیابی شد.")).setPositiveButton("تأیید",null).show();
            }
        }catch(Exception ex){
            new AlertDialog.Builder(this).setTitle("خطا").setMessage("عملیات انجام نشد: "+ex.getMessage()).setPositiveButton("باشه",null).show();
        }
    }

    private void showEditDialog(EventDatabase.EventItem event){
        EditText input=new EditText(this);input.setSingleLine(true);input.setText(event.title);input.setTextDirection(View.TEXT_DIRECTION_RTL);
        CheckBox reminder=new CheckBox(this);reminder.setText("یادآوری برای این رویداد");reminder.setChecked(event.reminderAt>0);
        final int[] h={event.reminderAt>0?getHour(event.reminderAt):9},m={event.reminderAt>0?getMinute(event.reminderAt):0};
        Button time=action("انتخاب ساعت یادآوری",false);
        time.setOnClickListener(v->new TimePickerDialog(this,(view,hh,mm)->{h[0]=hh;m[0]=mm;time.setText(faDigits(String.format(Locale.US,"%02d:%02d",hh,mm)));},h[0],m[0],true).show());
        LinearLayout form=new LinearLayout(this);form.setOrientation(LinearLayout.VERTICAL);form.setPadding(dp(18),dp(6),dp(18),dp(6));
        form.addView(input);form.addView(reminder);form.addView(time);
        new AlertDialog.Builder(this).setTitle("ویرایش رویداد").setView(form)
            .setNeutralButton("حذف",(d,w)->new AlertDialog.Builder(this).setMessage("این رویداد حذف شود؟")
                .setNegativeButton("انصراف",null).setPositiveButton("حذف",(dd,ww)->{database.deleteEvent(event.id);ReminderScheduler.cancel(this,event.id);renderCalendar();}).show())
            .setNegativeButton("انصراف",null).setPositiveButton("ذخیره",(d,w)->{
                String title=input.getText().toString().trim();if(!title.isEmpty()){
                    long at=reminder.isChecked()?reminderTimestamp(h[0],m[0]):0L;
                    database.updateEvent(event.id,title,at);
                    if(at>0)ReminderScheduler.schedule(this,event.id,title,at);else ReminderScheduler.cancel(this,event.id);
                    renderCalendar();
                }
            }).show();
    }
    private void showAddDialog(){
        EditText input=new EditText(this);input.setSingleLine(true);input.setHint("عنوان رویداد");input.setTextDirection(View.TEXT_DIRECTION_RTL);
        CheckBox reminder=new CheckBox(this);reminder.setText("یادآوری برای این رویداد");
        final int[] h={9},m={0};Button time=action("ساعت یادآوری: ۰۹:۰۰",false);
        time.setOnClickListener(v->new TimePickerDialog(this,(view,hh,mm)->{h[0]=hh;m[0]=mm;time.setText("ساعت یادآوری: "+faDigits(String.format(Locale.US,"%02d:%02d",hh,mm)));},h[0],m[0],true).show());
        LinearLayout form=new LinearLayout(this);form.setOrientation(LinearLayout.VERTICAL);form.setPadding(dp(18),dp(6),dp(18),dp(6));
        form.addView(input);form.addView(reminder);form.addView(time);
        new AlertDialog.Builder(this).setTitle("افزودن رویداد").setView(form).setNegativeButton("انصراف",null)
            .setPositiveButton("ذخیره",(d,w)->{
                String title=input.getText().toString().trim();if(!title.isEmpty()){
                    long at=reminder.isChecked()?reminderTimestamp(h[0],m[0]):0L;
                    long id=database.addEvent(title,year(),month(),selectedDay,at);
                    if(id>0&&at>0)ReminderScheduler.schedule(this,id,title,at);
                    renderCalendar();
                }
            }).show();
    }
    private long reminderTimestamp(int hour,int minute){
        Calendar due=Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));
        due.set(Calendar.YEAR,year());due.set(Calendar.MONTH,month()-1);due.set(Calendar.DAY_OF_MONTH,selectedDay);
        due.set(Calendar.HOUR_OF_DAY,hour);due.set(Calendar.MINUTE,minute);due.set(Calendar.SECOND,0);due.set(Calendar.MILLISECOND,0);
        return due.getTimeInMillis();
    }
    private int getHour(long ts){Calendar c=Calendar.getInstance();c.setTimeInMillis(ts);return c.get(Calendar.HOUR_OF_DAY);}
    private int getMinute(long ts){Calendar c=Calendar.getInstance();c.setTimeInMillis(ts);return c.get(Calendar.MINUTE);}
    @Override protected void onDestroy(){if(database!=null)database.close();super.onDestroy();}
}