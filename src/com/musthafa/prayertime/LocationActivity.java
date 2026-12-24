package com.musthafa.prayertime;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class LocationActivity extends Activity {

    private int step = 0;
    private String country = null, state = null, district = null;
    private TextView path;
    private EditText search;
    private ListView list;
    private final List<Places.Item> placeResults = new ArrayList<Places.Item>();
    private final List<String> names = new ArrayList<String>();

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));

        path = new TextView(this);
        path.setTextSize(18);
        path.setPadding(0, 0, 0, dp(8));
        root.addView(path);

        Button back = new Button(this);
        back.setText(Loc.t(this, "back"));
        back.setMinHeight(dp(48));
        back.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { goBack(); }
        });
        root.addView(back);

        search = new EditText(this);
        search.setHint(Loc.t(this, "searchhint"));
        search.setSingleLine(true);
        search.setTextSize(18);
        search.setContentDescription(Loc.t(this, "search"));
        root.addView(search);

        Button voice = new Button(this);
        voice.setText(Loc.t(this, "voicesearch"));
        voice.setMinHeight(dp(48));
        voice.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startVoice(); }
        });
        root.addView(voice);

        list = new ListView(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        list.setLayoutParams(lp);
        root.addView(list);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
                if (pos < 0 || pos >= names.size()) return;
                choose(pos);
            }
        });

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) { refresh(); }
        });

        setContentView(root);
        refresh();
    }

    private int dp(int v) { return (int) (v * getResources().getDisplayMetrics().density); }

    private String query() { return search.getText().toString().trim().toLowerCase(); }

    private void refresh() {
        names.clear();
        placeResults.clear();
        String q = query();
        String title;
        if (step == 0) title = Loc.t(this, "country");
        else if (step == 1) title = Loc.t(this, "state");
        else if (step == 2) title = Loc.t(this, "district");
        else title = Loc.t(this, "place");
        StringBuilder crumb = new StringBuilder(title);
        if (country != null) crumb.append(" - ").append(country);
        if (state != null) crumb.append(", ").append(state);
        if (district != null) crumb.append(", ").append(district);
        path.setText(crumb.toString());

        if (step == 0) {
            for (String s : Places.countryNames(this)) {
                if (q.length() == 0 || s.toLowerCase().contains(q)) names.add(s);
            }
            if (q.length() >= 2) {
                for (Places.Item it : Places.searchAll(this, q, 15)) {
                    placeResults.add(it);
                    names.add(it.full());
                }
            }
        } else if (step == 1) {
            for (String s : Places.stateNames(this, country)) {
                if (q.length() == 0 || s.toLowerCase().contains(q)) names.add(s);
            }
        } else if (step == 2) {
            for (String s : Places.districtNames(this, country, state)) {
                if (q.length() == 0 || s.toLowerCase().contains(q)) names.add(s);
            }
        } else {
            for (Places.Item it : Places.places(this, country, state, district)) {
                if (q.length() == 0 || it.name.toLowerCase().contains(q)) {
                    placeResults.add(it);
                    names.add(it.name);
                }
            }
        }
        if (names.isEmpty()) names.add(Loc.t(this, "noplaces"));
        ArrayAdapter<String> ad = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, names);
        list.setAdapter(ad);
    }

    private void choose(int pos) {
        String picked = names.get(pos);
        if (step == 0) {
            for (Places.Item it : placeResults) {
                if (it.full().equals(picked)) { finishWith(it); return; }
            }
            country = picked; state = null; district = null;
            search.setText("");
            step = Places.stateNames(this, country).isEmpty() ? 3 : 1;
            refresh();
        } else if (step == 1) {
            state = picked; district = null;
            search.setText("");
            step = Places.districtNames(this, country, state).isEmpty() ? 3 : 2;
            refresh();
        } else if (step == 2) {
            district = picked;
            search.setText("");
            step = 3;
            refresh();
        } else {
            if (pos < placeResults.size()) finishWith(placeResults.get(pos));
        }
    }

    private void finishWith(Places.Item it) {
        Intent out = new Intent();
        out.putExtra("name", it.full());
        out.putExtra("short", it.name);
        out.putExtra("lat", it.lat);
        out.putExtra("lon", it.lon);
        setResult(RESULT_OK, out);
        finish();
    }

    private void goBack() {
        if (step == 3) { step = district == null ? 1 : 2; search.setText(""); refresh(); return; }
        if (step == 2) { step = 1; state = null; district = null; search.setText(""); refresh(); return; }
        if (step == 1) { step = 0; country = null; search.setText(""); refresh(); return; }
        finish();
    }

    @Override
    public void onBackPressed() { goBack(); }

    private void startVoice() {
        try {
            Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "en-IN");
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, "en-IN");
            i.putExtra(RecognizerIntent.EXTRA_ONLY_RETURN_LANGUAGE_PREFERENCE, "en-IN");
            i.putExtra(RecognizerIntent.EXTRA_PROMPT, Loc.t(this, "voicesearch"));
            startActivityForResult(i, 7001);
        } catch (Exception e) {
            search.requestFocus();
        }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        super.onActivityResult(req, res, data);
        if (req == 7001 && res == RESULT_OK && data != null) {
            ArrayList<String> r = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
            if (r != null && !r.isEmpty()) {
                search.setText(r.get(0));
                search.setSelection(search.getText().length());
            }
        }
    }
}
