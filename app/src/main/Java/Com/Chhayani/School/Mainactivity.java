package com.chhayani.school;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(24, 24, 24, 24);
        layout.setBackgroundColor(Color.WHITE);

        TextView title = new TextView(this);
        title.setText("ছয়ানী মডেল স্কুল");
        title.setTextSize(28);
        title.setTextColor(Color.rgb(0, 100, 60));
        title.setGravity(Gravity.CENTER);

        TextView address = new TextView(this);
        address.setText("ছয়ানী, বেগমগঞ্জ, নোয়াখালী");
        address.setTextSize(17);
        address.setTextColor(Color.BLACK);
        address.setGravity(Gravity.CENTER);

        layout.addView(title);
        layout.addView(address);
        setContentView(layout);
    }
}
