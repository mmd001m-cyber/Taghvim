package ir.moradi.taghvim;

import android.app.Activity;
import android.app.AlertDialog;
import android.icu.util.Calendar;
import android.icu.util.ULocale;
import android.os.Bundle;
import android.graphics.Typeface;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import java.util.List;
import java.util.Locale;

public final class MainActivity extends Activity {
    private final Calendar calendar = Calendar.getInstance(new ULocale("fa_IR@calendar=persian"));
    private EventDatabase database;
    private LinearLayout root, daysPanel;
    private TextView monthTitle, selectedLabel;
    private LinearLayout eventsPanel;
    private int selectedDay;
    private static final String[] MONTHS = {"فروردین","اردیبهشت","خرداد","تیر","مرداد","شهریور","مهر","آبان","آذر","دی","بهمن","اسفند"};
    private static final String[] WEEKDAYS = {"ش","ی","د","س","چ","پ","ج"};

    @Override protected void onCreate(Bundle state) {
        super.onCreate(state);
        database = new EventDatabase(this);
        selectedDay = calendar.get(Calendar.DAY_OF_MONTH);
        buildScreen();
        renderCalendar();
    }

    private int year() { return calendar.get(Calendar.YEAR); }
    private int month() { return calendar.get(Calendar.MONTH) + 1; }

    private String faDigits(String value) {
        StringBuilder out = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            out.append(c >= '0' && c <= '9' ? (char)(0x06F0 + c - '0') : c);
        }
        return out.toString();
    }

    private int dp(float value) { return (int)(value * getResources().getDisplayMetrics().density + 0.5f); }

    private TextView text(String value, int size, int color) {
        TextView v = new TextView(this);
        v.setText(value); v.setTextSize(size); v.setTextColor(color);
        v.setGravity(Gravity.CENTER); v.setPadding(dp(4), dp(8), dp(4), dp(8));
        return v;
    }

    private Button button(String value) {
        Button b = new Button(this); b.setText(value); b.setAllCaps(false);
        b.setTextColor(Color.rgb(48, 42, 60)); return b;
    }

    private void buildScreen() {
        root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(24), dp(16), dp(12));
        root.setBackgroundColor(Color.rgb(249,247,252));
        root.setLayoutDirection(View.LAYOUT_DIRECTION_RTL);

        TextView appTitle = text("تقویم من", 27, Color.rgb(45,39,55));
        appTitle.setTypeface(null, Typeface.BOLD);
        root.addView(appTitle, new LinearLayout.LayoutParams(-1, -2));

        LinearLayout navigation = new LinearLayout(this);
        navigation.setGravity(Gravity.CENTER);
        Button previous = button("ماه قبل");
        Button next = button("ماه بعد");
        monthTitle = text("", 19, Color.rgb(65,55,80));
        monthTitle.setTypeface(null, Typeface.BOLD);
        navigation.addView(previous, new LinearLayout.LayoutParams(0, -2, 1));
        navigation.addView(monthTitle, new LinearLayout.LayoutParams(0, -2, 2));
        navigation.addView(next, new LinearLayout.LayoutParams(0, -2, 1));
        previous.setOnClickListener(v -> changeMonth(-1));
        next.setOnClickListener(v -> changeMonth(1));
        root.addView(navigation);

        LinearLayout week = new LinearLayout(this);
        week.setOrientation(LinearLayout.HORIZONTAL);
        for (String day : WEEKDAYS) {
            TextView label = text(day, 13, Color.rgb(105,95,120));
            week.addView(label, new LinearLayout.LayoutParams(0, dp(42), 1));
        }
        root.addView(week, new LinearLayout.LayoutParams(-1, dp(42)));

        daysPanel = new LinearLayout(this); daysPanel.setOrientation(LinearLayout.VERTICAL);
        root.addView(daysPanel, new LinearLayout.LayoutParams(-1, -2));

        selectedLabel = text("", 16, Color.rgb(45,39,55));
        selectedLabel.setTypeface(null, Typeface.BOLD);
        root.addView(selectedLabel);

        ScrollView eventScroll = new ScrollView(this);
        eventsPanel = new LinearLayout(this);
        eventsPanel.setOrientation(LinearLayout.VERTICAL);
        eventScroll.addView(eventsPanel);
        root.addView(eventScroll, new LinearLayout.LayoutParams(-1, 0, 1));

        Button add = button("+ افزودن رویداد");
        add.setTextSize(17);
        add.setOnClickListener(v -> showAddDialog());
        root.addView(add, new LinearLayout.LayoutParams(-1, dp(54)));

        TextView about = text("سازنده: محمد مرادی", 12, Color.GRAY);
        root.addView(about);
        setContentView(root);
    }

    private void changeMonth(int amount) {
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.add(Calendar.MONTH, amount);
        selectedDay = 1;
        renderCalendar();
    }

    private void renderCalendar() {
        monthTitle.setText(faDigits(MONTHS[month()-1] + " " + year()));
        daysPanel.removeAllViews();
        int max = calendar.getActualMaximum(Calendar.DAY_OF_MONTH);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        int offset = calendar.get(Calendar.DAY_OF_WEEK) % 7;
        int cell = 0;
        for (int row = 0; row < 6; row++) {
            LinearLayout line = new LinearLayout(this);
            line.setOrientation(LinearLayout.HORIZONTAL);
            for (int col = 0; col < 7; col++) {
                int day = cell - offset + 1;
                TextView item;
                if (day >= 1 && day <= max) {
                    item = text(faDigits(String.format(Locale.US, "%d", day)), 15,
                            day == selectedDay ? Color.WHITE : Color.rgb(54,47,65));
                    item.setBackgroundColor(day == selectedDay ? Color.rgb(103,80,164) : Color.TRANSPARENT);
                    item.setOnClickListener(v -> { selectedDay = day; renderCalendar(); });
                } else {
                    item = text("", 14, Color.GRAY);
                }
                line.addView(item, new LinearLayout.LayoutParams(0, dp(43), 1));
                cell++;
            }
            daysPanel.addView(line);
            if (cell >= offset + max) break;
        }
        selectedLabel.setText(faDigits("رویدادهای " + selectedDay + " " + MONTHS[month()-1]));
        eventsPanel.removeAllViews();
        List<EventDatabase.EventItem> events = database.eventsForDay(year(), month(), selectedDay);
        if (events.isEmpty()) {
            eventsPanel.addView(text("برای این روز رویدادی ثبت نشده است.", 14, Color.rgb(100,92,110)));
        } else {
            for (EventDatabase.EventItem event : events) {
                TextView row = text("• " + event.title + "   ⋮", 15, Color.rgb(65,55,80));
                row.setGravity(Gravity.RIGHT | Gravity.CENTER_VERTICAL);
                row.setPadding(dp(12), dp(12), dp(12), dp(12));
                row.setBackgroundColor(Color.WHITE);
                row.setOnClickListener(v -> showEditDialog(event));
                eventsPanel.addView(row, new LinearLayout.LayoutParams(-1, -2));
            }
        }
    }

    private void showEditDialog(EventDatabase.EventItem event) {
        EditText input = new EditText(this);
        input.setSingleLine(true);
        input.setText(event.title);
        input.setTextDirection(View.TEXT_DIRECTION_RTL);
        new AlertDialog.Builder(this).setTitle("ویرایش رویداد")
                .setView(input)
                .setNeutralButton("حذف", (dialog, which) -> new AlertDialog.Builder(this)
                        .setMessage("این رویداد حذف شود؟")
                        .setNegativeButton("انصراف", null)
                        .setPositiveButton("حذف", (d, w) -> {
                            database.deleteEvent(event.id);
                            renderCalendar();
                        }).show())
                .setNegativeButton("انصراف", null)
                .setPositiveButton("ذخیره", (dialog, which) -> {
                    String title = input.getText().toString().trim();
                    if (!title.isEmpty()) {
                        database.updateEvent(event.id, title);
                        renderCalendar();
                    }
                }).show();
    }

    private void showAddDialog() {
        EditText input = new EditText(this);
        input.setSingleLine(true); input.setHint("عنوان رویداد");
        input.setTextDirection(View.TEXT_DIRECTION_RTL);
        new AlertDialog.Builder(this).setTitle("رویداد جدید")
                .setView(input)
                .setNegativeButton("انصراف", null)
                .setPositiveButton("ذخیره", (dialog, which) -> {
                    String title = input.getText().toString().trim();
                    if (!title.isEmpty()) {
                        database.addEvent(title, year(), month(), selectedDay, 0L);
                        renderCalendar();
                    }
                }).show();
    }

    @Override protected void onDestroy() {
        if (database != null) database.close();
        super.onDestroy();
    }
}
