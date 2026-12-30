package ir.moradi.taghvim;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public final class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().getDecorView().setLayoutDirection(android.view.View.LAYOUT_DIRECTION_RTL);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(24, 48, 24, 24);
        root.setBackgroundColor(0xFFF7F5FA);

        TextView title = new TextView(this);
        title.setText("تقویم من");
        title.setTextSize(28);
        title.setTextColor(0xFF24212B);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT));

        TextView subtitle = new TextView(this);
        subtitle.setText("تقویم فارسی شما؛ ساده، آفلاین و شخصی");
        subtitle.setTextSize(16);
        subtitle.setTextColor(0xFF625D6B);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        subtitleParams.topMargin = 16;
        root.addView(subtitle, subtitleParams);

        TextView status = new TextView(this);
        status.setText("نسخه آغازین پروژه\nزیرساخت برنامه در حال توسعه است.");
        status.setTextSize(14);
        status.setTextColor(0xFF625D6B);
        status.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        statusParams.topMargin = 40;
        root.addView(status, statusParams);

        setContentView(root);
    }
}
