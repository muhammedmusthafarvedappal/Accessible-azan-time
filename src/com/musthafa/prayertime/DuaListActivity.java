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

/** Every dua in one list, one row each, in the same shape as Asma ul Husna. */
public class DuaListActivity extends Activity {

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
        title.setText("Duas");
        title.setTextSize(22);
        root.addView(title);

        for (int i = 0; i < Dua.COUNT; i++) {
            final int index = i;
            if (i == Dua.RAMADAN_START) {
                TextView group = new TextView(this);
                group.setText(malayalam ? "\u0d31\u0d2e\u0d26\u0d3e\u0d7b" : "Ramadan");
                group.setTextSize(20);
                group.setPadding(0, dp(24), 0, dp(8));
                root.addView(group);
            }
            String name = getString(malayalam ? Dua.NAME_ML[i] : Dua.NAME_EN[i]);
            Button row = new Button(this);
            row.setText(name);
            row.setMinHeight(dp(56));
            row.setOnClickListener(new View.OnClickListener() {
                public void onClick(View v) {
                    Intent open = new Intent(DuaListActivity.this, DuaActivity.class);
                    open.putExtra("dua_index", index);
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
