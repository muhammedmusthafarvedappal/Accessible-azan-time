package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** The five dhikrs in one list, one row each, in the same shape as the dua list. */
public class DhikrListActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);

        boolean malayalam = "ml".equals(Lang.code(this));

        ScrollView scroll = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(20), dp(24), dp(20), dp(32));
        scroll.addView(root);

        TextView title = new TextView(this);
        title.setText(malayalam ? "\u0d26\u0d3f\u0d15\u0d7c" : "Dhikr");
        title.setTextSize(22);
        root.addView(title);

        for (int i = 0; i < Dhikr.COUNT; i++) {
            final int index = i;
            String name = getString(malayalam ? Dhikr.NAME_ML[i] : Dhikr.NAME_EN[i]);
            Button row = new Button(this);
            row.setText(name);
            row.setMinHeight(dp(56));
            row.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    Intent open = new Intent(DhikrListActivity.this, DhikrActivity.class);
                    open.putExtra("dhikr_index", index);
                    startActivity(open);
                }
            });
            root.addView(row);
        }

        setContentView(scroll);
        Ui.polish(this);
    }

    private int dp(int value) {
        return Ui.dp(this, value);
    }
}
