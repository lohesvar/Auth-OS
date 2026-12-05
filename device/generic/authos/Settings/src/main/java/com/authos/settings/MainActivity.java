package com.authos.settings;
import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
public class MainActivity extends Activity {
    private final int background = Color.rgb(15, 17, 22);
    private final int surface = Color.rgb(28, 31, 39);
    private final int textColor = Color.WHITE;
    private final int secondary = Color.rgb(160, 165, 178);
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = new ScrollView(this);
        scroll.setBackgroundColor(background);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(28, 60, 28, 32);
        TextView heading = new TextView(this);
        heading.setText("Auth OS");
        heading.setTextSize(34);
        heading.setTextColor(textColor);
        heading.setTypeface(null, Typeface.BOLD);
        TextView subtitle = new TextView(this);
        subtitle.setText("System Settings");
        subtitle.setTextSize(15);
        subtitle.setTextColor(secondary);
        subtitle.setPadding(0, 6, 0, 32);
        layout.addView(heading);
        layout.addView(subtitle);
        addSection(layout, "PERSONALISATION");
        addSetting(layout, "Display", "Appearance and screen preferences");
        addSetting(layout, "Sound", "Volume and notification settings");
        addSection(layout, "SECURITY");
        addSetting(layout, "Security & Privacy", "Manage your device protection");
        addSection(layout, "SYSTEM");
        addSetting(layout, "About Auth OS", "Version 0.1.0 ? Development");
        addSetting(layout, "System Information", "Device and software details");
        scroll.addView(layout);
        setContentView(scroll);
    }
    private void addSection(LinearLayout layout, String title) {
        TextView section = new TextView(this);
        section.setText(title);
        section.setTextSize(12);
        section.setTextColor(secondary);
        section.setTypeface(null, Typeface.BOLD);
        section.setPadding(4, 20, 4, 12);
        layout.addView(section);
    }
    private void addSetting(LinearLayout layout, String title, String description) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(20, 18, 20, 18);
        card.setBackgroundColor(surface);
        LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        );
        params.setMargins(0, 0, 0, 10);
        card.setLayoutParams(params);
        TextView name = new TextView(this);
        name.setText(title);
        name.setTextSize(17);
        name.setTextColor(textColor);
        TextView detail = new TextView(this);
        detail.setText(description);
        detail.setTextSize(13);
        detail.setTextColor(secondary);
        detail.setPadding(0, 6, 0, 0);
        card.addView(name);
        card.addView(detail);
        layout.addView(card);
    }
}
