package com.musthafa.prayertime;

import android.app.AlertDialog;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;

import java.util.ArrayList;
import java.util.List;

/**
 * A list he can type into to narrow down, and then pick one row from. Every dropdown that has
 * more than a handful of choices uses this, so the same way of choosing works everywhere.
 */
public class Picker {

    public interface OnPick {
        void picked(int index);
    }

    public static void show(Context c, String title, String[] items, int current, final OnPick onPick) {
        LinearLayout box = new LinearLayout(c);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setPadding(dp(c, 16), dp(c, 8), dp(c, 16), dp(c, 8));

        final EditText search = new EditText(c);
        search.setSingleLine(true);
        search.setTextSize(16);
        search.setHint("Type to search");
        box.addView(search);

        final ListView list = new ListView(c);
        final List<Integer> shown = new ArrayList<Integer>();
        final List<String> labels = new ArrayList<String>();
        final ArrayAdapter<String> adapter = new ArrayAdapter<String>(c, android.R.layout.simple_list_item_1, labels);
        list.setAdapter(adapter);
        box.addView(list, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(c, 340)));

        final AlertDialog dialog = new AlertDialog.Builder(c)
                .setTitle(title)
                .setView(box)
                .setNegativeButton("Cancel", null)
                .create();

        fill(items, "", shown, labels, adapter);
        int start = shown.indexOf(current);
        if (start >= 0) list.setSelection(start);

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int d) {
            }

            public void onTextChanged(CharSequence s, int a, int b, int d) {
            }

            public void afterTextChanged(Editable s) {
                fill(items, s == null ? "" : s.toString(), shown, labels, adapter);
            }
        });

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
                if (pos < 0 || pos >= shown.size()) return;
                int picked = shown.get(pos);
                dialog.dismiss();
                onPick.picked(picked);
            }
        });

        dialog.show();
    }

    private static void fill(String[] items, String query, List<Integer> shown, List<String> labels, ArrayAdapter<String> adapter) {
        String q = query == null ? "" : query.trim().toLowerCase();
        shown.clear();
        labels.clear();
        for (int i = 0; i < items.length; i++) {
            if (q.length() > 0 && !items[i].toLowerCase().contains(q)) continue;
            shown.add(i);
            labels.add(items[i]);
        }
        adapter.notifyDataSetChanged();
    }

    private static int dp(Context c, int value) {
        return Ui.dp(c, value);
    }
}
