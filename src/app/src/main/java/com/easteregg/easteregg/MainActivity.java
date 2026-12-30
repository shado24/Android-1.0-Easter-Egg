package com.easteregg.easteregg;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {
    private int taps = 0;
    private Toast toast;

    public void onCreate(Bundle state) {
        super.onCreate(state);
        showEgg();
    }

    private void showAbout() {
        taps = 0;
        LinearLayout page = page();
        page.addView(text("About phone", 14, Color.BLACK, 0xFFA4C639));
        TextView version = text("Firmware version\n1.0", 20, Color.WHITE, Color.BLACK);
        version.setClickable(true);
        version.setFocusable(true);
        version.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) {
                taps++;
                if (taps >= 7) showEgg();
                else if (taps > 2) say((7 - taps) + " more taps");
            }
        });
        page.addView(version);
        setContentView(page);
    }

    private void showEgg() {
        if (toast != null) toast.cancel();
        LinearLayout page = page();
        TextView title = text("ALL NEW", 48, Color.LTGRAY, Color.BLACK);
        title.setGravity(Gravity.CENTER);
        title.setShadowLayer(8, 0, 0, Color.WHITE);
        page.addView(title);

        ImageView bot = new ImageView(this);
        bot.setImageResource(R.drawable.bot);
        bot.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { finish(); }
        });
        page.addView(bot, new LinearLayout.LayoutParams(LinearLayout.LayoutParams.FILL_PARENT, 0, 1));

        TextView footer = text("version 1.0", 18, Color.LTGRAY, Color.BLACK);
        footer.setGravity(Gravity.CENTER);
        page.addView(footer);
        setContentView(page);
    }

    private LinearLayout page() {
        LinearLayout page = new LinearLayout(this);
        page.setOrientation(LinearLayout.VERTICAL);
        page.setBackgroundColor(Color.BLACK);
        return page;
    }

    private TextView text(String s, int size, int color, int background) {
        TextView t = new TextView(this);
        t.setText(s);
        t.setTextSize(size);
        t.setTextColor(color);
        t.setBackgroundColor(background);
        t.setPadding(12, 10, 12, 10);
        return t;
    }

    private void say(String message) {
        if (toast != null) toast.cancel();
        toast = Toast.makeText(this, message, Toast.LENGTH_SHORT);
        toast.show();
    }
}
