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

/**
 * Choosing the place, the way he walks it: country, then state or province, then district, then the
 * place. Every level is a list on the screen, each row reading its own name and how many rows are
 * under it. Pressing a place hands it back to the screen that asked and closes this one.
 *
 * The countries, states and places come from GeoNames' cities15000 held in the app (CC BY 4.0), so
 * the list works with no internet at all. The districts come from the app's own list; a state with
 * no districts shows its places straight away. The towns he uses every day sit at the top of their
 * own district, ahead of the bigger places the dataset holds.
 *
 * The box at the top still jumps straight to a place by name, from any level, and the voice button
 * fills that box.
 */
public class LocationActivity extends Activity {

    /** One row on the screen, and what pressing it does. */
    private static class Row {
        static final int COUNTRY = 0, STATE = 1, DISTRICT = 2, PLACE = 3;
        final int kind;
        final String label;
        final String code;      // country code or state code
        final String name;      // the name to keep for the level below
        final double lat, lon;
        Row(int kind, String label, String code, String name, double lat, double lon) {
            this.kind = kind; this.label = label; this.code = code; this.name = name;
            this.lat = lat; this.lon = lon;
        }
    }

    private int step = 0;
    private String countryCode = null, countryName = null;
    private String stateCode = null, stateName = null;
    private String districtName = null;

    private TextView path;
    private EditText search;
    private ListView list;
    private final List<Row> rows = new ArrayList<Row>();

    @Override
    protected void onCreate(Bundle b) {
        ThemeMode.apply(this);
        super.onCreate(b);
        CityTree.load(this);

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
        root.addView(search);

        Button voice = new Button(this);
        voice.setText(Loc.t(this, "voicesearch"));
        voice.setMinHeight(dp(48));
        voice.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { startVoice(); }
        });
        root.addView(voice);

        list = new ListView(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        list.setLayoutParams(lp);
        root.addView(list);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
                if (pos < 0 || pos >= rows.size()) return;
                choose(rows.get(pos));
            }
        });

        search.addTextChangedListener(new TextWatcher() {
            public void beforeTextChanged(CharSequence s, int a, int b, int c) {}
            public void onTextChanged(CharSequence s, int a, int b, int c) {}
            public void afterTextChanged(Editable s) { refresh(); }
        });

        setContentView(root);
        Ui.polish(this);
        refresh();
    }

    private int dp(int v) {
        return Ui.dp(this, v);
    }

    private String query() {
        return search.getText() == null ? "" : search.getText().toString().trim().toLowerCase();
    }

    private void refresh() {
        rows.clear();
        String q = query();

        // Typing a place name jumps straight to it, whatever level he is on.
        if (q.length() >= 3) {
            List<CityTree.Entry> found = CityTree.searchEverywhere(this, q, 12);
            for (CityTree.Entry e : found) {
                String stateLabel = CityTree.stateName(e.country, e.admin1);
                rows.add(new Row(Row.PLACE, e.label(CityTree.countryName(e.country), stateLabel),
                        e.country, stateLabel, e.lat, e.lon));
            }
            for (int i = 0; i < NearbyPlaces.count(); i++) {
                if (NearbyPlaces.full(i).toLowerCase().contains(q)) {
                    rows.add(new Row(Row.PLACE, NearbyPlaces.full(i), "", "",
                            NearbyPlaces.lat(i), NearbyPlaces.lon(i)));
                }
            }
            if (!rows.isEmpty()) {
                path.setText("Places matching " + q);
                fill();
                return;
            }
        }

        if (step == 0) {
            path.setText(Loc.t(this, "country"));
            for (String code : CityTree.countries(this)) {
                String name = CityTree.countryName(code);
                if (q.length() > 0 && !name.toLowerCase().contains(q)) continue;
                int n = CityTree.countryCount(this, code);
                rows.add(new Row(Row.COUNTRY, name + ", " + n + " places", code, name, 0, 0));
            }
        } else if (step == 1) {
            path.setText(Loc.t(this, "state") + " - " + countryName);
            for (String[] s : CityTree.states(this, countryCode)) {
                String name = s[1].length() == 0 ? "Other places" : s[1];
                if (q.length() > 0 && !name.toLowerCase().contains(q)) continue;
                rows.add(new Row(Row.STATE, name + ", " + s[2] + " places", s[0], name, 0, 0));
            }
        } else if (step == 2) {
            path.setText(Loc.t(this, "district") + " - " + countryName + ", " + stateName);
            for (String d : Places.districtNames(this, countryName, stateName)) {
                if (q.length() > 0 && !d.toLowerCase().contains(q)) continue;
                rows.add(new Row(Row.DISTRICT, d, "", d, 0, 0));
            }
        } else {
            path.setText(Loc.t(this, "place") + " - " + countryName + ", " + stateName
                    + (districtName == null ? "" : ", " + districtName));
            // His own towns first, then the places the dataset holds around them, biggest first.
            double centreLat = 0, centreLon = 0;
            int centreCount = 0;
            for (int i = 0; i < NearbyPlaces.count(); i++) {
                String[] parts = NearbyPlaces.full(i).split(",");
                String ownCountry = parts[parts.length - 1].trim();
                String ownDistrict = parts.length >= 4 ? parts[1].trim() : "";
                if (parts.length == 3 && ownCountry.equals("Kerala")) ownDistrict = parts[1].trim();
                if (districtName != null && ownDistrict.equalsIgnoreCase(districtName)
                        && ownCountry.equalsIgnoreCase(countryName)) {
                    centreLat += NearbyPlaces.lat(i);
                    centreLon += NearbyPlaces.lon(i);
                    centreCount++;
                }
            }
            if (centreCount > 0) { centreLat /= centreCount; centreLon /= centreCount; }

            for (int i = 0; i < NearbyPlaces.count(); i++) {
                String[] parts = NearbyPlaces.full(i).split(",");
                String ownCountry = parts[parts.length - 1].trim();
                String ownState = parts.length >= 3 ? parts[parts.length - 2].trim() : "";
                String ownDistrict = parts.length >= 4 ? parts[1].trim() : "";
                if (parts.length == 3 && ownCountry.equals("Kerala")) {
                    ownCountry = "India";
                    ownState = "Kerala";
                    ownDistrict = parts[1].trim();
                } else if (parts.length == 2 && ownCountry.equals("India")) {
                    // "Delhi, India": the city is a state of its own, so it belongs under Delhi.
                    ownState = parts[0].trim();
                } else if (parts.length == 2) {
                    // A city of the world: the dataset says which state or province holds it, so it
                    // is listed there and nowhere else.
                    ownState = CityTree.stateOf(this, parts[0].trim(), ownCountry);
                }
                // Inside a district, only that district's own towns; a state-level town belongs to
                // no district and is not listed inside one.
                boolean here = ownCountry.equalsIgnoreCase(countryName)
                        && (ownState.length() == 0 || ownState.equalsIgnoreCase(stateName))
                        && (districtName == null
                        ? ownDistrict.length() == 0
                        : ownDistrict.equalsIgnoreCase(districtName));
                if (!here) continue;
                if (q.length() > 0 && !NearbyPlaces.full(i).toLowerCase().contains(q)) continue;
                String ownLabel = NearbyPlaces.full(i);
                if (parts.length == 2) {
                    // "Makkah, Saudi Arabia" reads "Makkah, Mecca Region, Saudi Arabia".
                    String resolved = CityTree.stateOf(this, parts[0].trim(), ownCountry);
                    if (resolved.length() > 0) {
                        ownLabel = parts[0].trim() + ", " + resolved + ", " + ownCountry;
                    }
                }
                rows.add(new Row(Row.PLACE, ownLabel, "", "",
                        NearbyPlaces.lat(i), NearbyPlaces.lon(i)));
            }
            List<CityTree.Entry> places = (districtName != null && centreCount > 0)
                    ? CityTree.placesNear(this, countryCode, stateCode, centreLat, centreLon, 45)
                    : CityTree.places(this, countryCode, stateCode);
            for (CityTree.Entry e : places) {
                if (q.length() > 0 && !e.name.toLowerCase().contains(q)) continue;
                boolean already = false;
                for (Row r : rows) {
                    if (r.kind == Row.PLACE && PlaceMatch.norm(r.label).startsWith(PlaceMatch.norm(e.name))) {
                        already = true;
                        break;
                    }
                }
                if (already) continue;
                rows.add(new Row(Row.PLACE, e.label(countryName, stateName), e.country, stateName,
                        e.lat, e.lon));
                if (rows.size() > 400) break;
            }
        }
        if (rows.isEmpty()) rows.add(new Row(Row.PLACE, Loc.t(this, "noplaces"), "", "", 0, 0));
        fill();
    }

    private void fill() {
        List<String> labels = new ArrayList<String>();
        for (Row r : rows) labels.add(r.label);
        list.setAdapter(Ui.listAdapter(this, labels));
    }

    private void choose(Row row) {
        if (row.kind == Row.COUNTRY) {
            countryCode = row.code;
            countryName = row.name;
            stateCode = null; stateName = null; districtName = null;
            search.setText("");
            step = 1;
            refresh();
        } else if (row.kind == Row.STATE) {
            stateCode = row.code;
            stateName = row.name;
            districtName = null;
            search.setText("");
            step = Places.districtNames(this, countryName, stateName).isEmpty() ? 3 : 2;
            refresh();
        } else if (row.kind == Row.DISTRICT) {
            districtName = row.name;
            search.setText("");
            step = 3;
            refresh();
        } else {
            if (row.lat == 0 && row.lon == 0) return;   // the "nothing found" row
            finishWith(new Places.Item(row.label, row.lat, row.lon));
        }
    }

    /** Hands the chosen place back to the screen that asked for it and closes this one. */
    private void finishWith(Places.Item it) {
        Intent out = new Intent();
        out.putExtra("name", it.name);
        out.putExtra("lat", it.lat);
        out.putExtra("lon", it.lon);
        setResult(RESULT_OK, out);
        finish();
    }

    private void goBack() {
        if (step == 3) {
            step = districtName == null ? 1 : 2;
            search.setText("");
            refresh();
            return;
        }
        if (step == 2) { step = 1; stateCode = null; stateName = null; districtName = null;
            search.setText(""); refresh(); return; }
        if (step == 1) { step = 0; countryCode = null; countryName = null;
            search.setText(""); refresh(); return; }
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
