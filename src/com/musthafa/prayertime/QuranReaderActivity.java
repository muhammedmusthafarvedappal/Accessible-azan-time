package com.musthafa.prayertime;

import android.app.Activity;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

/**
 * Reading the Quran with the screen reader, the way the names of Allah are read: one ayah on each
 * row of a list he moves through, and every move says where he now is.
 *
 * Two ways in: the Arabic alone, or the Arabic with its Malayalam meaning. The text comes from the
 * Encyclopedia of the Noble Quran at quranenc.com, the same place the Malayalam audio and its
 * translation come from, so the app stays consistent with itself. Each surah is fetched once and
 * kept on the phone, so reading it again needs no internet.
 *
 * Nothing here touches the audio screens.
 */
public class QuranReaderActivity extends Activity {

    private static final String QURANENC = "https://quranenc.com/api/v1/translation/sura/";
    private static final String CDN = "https://cdn.jsdelivr.net/gh/fawazahmed0/quran-api@1/editions/";
    /** The Arabic on its own, and the stand-in for any language the first source does not carry. */
    private static final String ARABIC_ONLY_KEY = "malayalam_kunhi";

    /**
     * The published translation the reader shows for each language the app offers. Two sources:
     * the Encyclopedia of the Noble Quran at quranenc.com, where the Malayalam text and the audio
     * already come from, and for the languages it does not carry, the Quran API edition of a
     * published translation (jsDelivr carries it as plain files). A language with no entry here has
     * no translation in the app yet, and the reader says so instead of showing another language.
     */
    private static final String[][] TRANSLATIONS = {
            {"az", "quranenc", "azeri_musayev"},
            {"bn", "quranenc", "bengali_rwwad"},
            {"de", "quranenc", "german_rwwad"},
            {"en", "quranenc", "english_rwwad"},
            {"es", "quranenc", "spanish_garcia"},
            {"fa", "quranenc", "persian_ih"},
            {"fr", "quranenc", "french_rashid"},
            {"gu", "quranenc", "gujarati_omari"},
            {"he", "quranenc", "hebrew_darussalam"},
            {"hi", "quranenc", "hindi_omari"},
            {"id", "quranenc", "indonesian_sabiq"},
            {"ja", "quranenc", "japanese_saeedsato"},
            {"kn", "quranenc", "kannada_hamza"},
            {"ml", "quranenc", "malayalam_kunhi"},
            {"mr", "quranenc", "marathi_ansari"},
            {"nl", "quranenc", "dutch_center"},
            {"pa", "quranenc", "punjabi_arif"},
            {"pt", "quranenc", "portuguese_nasr"},
            {"so", "quranenc", "somali_yacob"},
            {"sw", "quranenc", "swahili_rwwad"},
            {"ta", "quranenc", "tamil_omar"},
            {"te", "quranenc", "telugu_muhammad"},
            {"th", "quranenc", "thai_rwwad"},
            {"tl", "quranenc", "tagalog_rwwad"},
            {"tr", "quranenc", "turkish_rwwad"},
            {"uk", "quranenc", "ukrainian_yakubovych"},
            {"ur", "quranenc", "urdu_junagarhi"},
            {"vi", "quranenc", "vietnamese_rwwad"},
            {"zh", "quranenc", "chinese_suliman"},
            {"it", "cdn", "ita-hamzarobertopic"},
            {"kk", "cdn", "kaz-khalifahaltai"},
            {"ko", "cdn", "kor-hamidchoi"},
            {"ms", "cdn", "msa-abdullahmuhamma"},
            {"ne", "cdn", "nep-ahlalhadithcent"},
            {"pl", "cdn", "pol-jozefabielawski"},
            {"ru", "cdn", "rus-elmirkuliev"},
    };

    /**
     * The language the meaning is shown in. It starts as the app's own language, and the Languages
     * row changes it for this screen only: the app keeps talking in the language he set for it.
     */
    private String code = "en";
    private static final String PREFS = "prayer_times";
    private static final String READER_LANG = "reader_language";
    private Button languageButton;

    private boolean withMeaning = false;
    private int surah = 1;

    private TextView status;
    private TextView title;
    private Button surahButton;
    private Button ayahButton;
    private Button prevButton;
    private Button nextButton;
    private Button goButton;
    private ListView list;

    private String[] arabic = new String[0];
    private String[] meaning = new String[0];
    private int at = 0;
    private boolean loading = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        ThemeMode.apply(this);
        super.onCreate(savedInstanceState);
        withMeaning = getIntent() != null && getIntent().getBooleanExtra("meaning", false);
        code = getSharedPreferences(PREFS, MODE_PRIVATE).getString(READER_LANG, Lang.code(this));
        if (code == null || code.length() == 0) code = Lang.code(this);
        // Arabic is the Quran's own language: there is nothing to translate it into, so the
        // Arabic reader is what an Arabic-language app gets.
        if ("ar".equals(code)) withMeaning = false;

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(dp(16), dp(16), dp(16), dp(16));

        title = new TextView(this);
        title.setText(withMeaning ? "Quran with meaning in " + langName(code) : "Quran reader");
        title.setTextSize(22);
        title.setPadding(0, 0, 0, dp(8));
        root.addView(title);

        surahButton = new Button(this);
        surahButton.setMinHeight(dp(56));
        surahButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseSurah(); }
        });
        root.addView(surahButton);

        ayahButton = new Button(this);
        ayahButton.setMinHeight(dp(56));
        ayahButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseAyah(); }
        });
        root.addView(ayahButton);

        languageButton = new Button(this);
        languageButton.setMinHeight(dp(56));
        languageButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { chooseLanguage(); }
        });
        root.addView(languageButton);

        prevButton = new Button(this);
        prevButton.setText("Previous ayah");
        prevButton.setMinHeight(dp(56));
        prevButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { step(-1); }
        });
        root.addView(prevButton);

        nextButton = new Button(this);
        nextButton.setText("Next ayah");
        nextButton.setMinHeight(dp(56));
        nextButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { step(1); }
        });
        root.addView(nextButton);

        goButton = new Button(this);
        goButton.setText("Go to ayah number");
        goButton.setMinHeight(dp(56));
        goButton.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { goToAyah(); }
        });
        root.addView(goButton);

        status = new TextView(this);
        status.setTextSize(16);
        status.setPadding(0, dp(10), 0, dp(6));
        status.setAccessibilityLiveRegion(View.ACCESSIBILITY_LIVE_REGION_POLITE);
        root.addView(status);

        list = new ListView(this);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(LinearLayout.LayoutParams.MATCH_PARENT, 0, 1f);
        list.setLayoutParams(lp);
        root.addView(list);

        list.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> parent, View view, int pos, long id) {
                at = pos;
                announceAt(false);
            }
        });

        Button close = new Button(this);
        close.setText("Close");
        close.setMinHeight(dp(56));
        close.setOnClickListener(new View.OnClickListener() {
            public void onClick(View v) { finish(); }
        });
        root.addView(close);

        setContentView(root);
        Ui.polish(this);
        updateLabels();
        load(false);
    }

    private int dp(int v) {
        return Ui.dp(this, v);
    }

    private void updateLabels() {
        surahButton.setText("Surah: " + QuranData.surahLabel(surah));
        ayahButton.setText("Ayah: " + (arabic.length == 0 ? "not loaded" : (at + 1) + " of " + arabic.length));
        languageButton.setText("Languages: " + langName(code));
        // The Arabic reader is the Quran alone and carries no language choice at all; only the
        // reader with meaning has one, because only it has a language to choose.
        languageButton.setVisibility(withMeaning ? View.VISIBLE : View.GONE);
        prevButton.setEnabled(arabic.length > 0);
        nextButton.setEnabled(arabic.length > 0);
        goButton.setEnabled(arabic.length > 0);
    }

    /** The ayahs of this surah by number, with the picker's own box to type a number into. */
    private void chooseAyah() {
        if (arabic.length == 0) {
            say("The surah is not loaded yet.");
            return;
        }
        String[] items = new String[arabic.length];
        for (int i = 0; i < items.length; i++) items[i] = String.valueOf(i + 1);
        Picker.show(this, "Ayah", items, at, new Picker.OnPick() {
            public void picked(int index) {
                at = index;
                updateLabels();
                list.setSelection(at);
                announceAt(false);
            }
        });
    }

    /** Every language the app offers, named the way the app names them. */
    private void chooseLanguage() {
        int codeIndex = 0;
        for (int i = 0; i < Lang.CODES.length; i++) {
            if (Lang.CODES[i].equals(code)) codeIndex = i;
        }
        int current = Lang.positionOf(codeIndex);
        Picker.show(this, "Languages", Lang.namesAlphabetical(), current, new Picker.OnPick() {
            public void picked(int index) {
                String chosen = Lang.CODES[Lang.ALPHA[index]];
                if (chosen.equals(code)) {
                    say(langName(chosen) + " is already the language of the meaning.");
                    return;
                }
                code = chosen;
                getSharedPreferences(PREFS, MODE_PRIVATE).edit().putString(READER_LANG, code).apply();
                withMeaning = !"ar".equals(code);
                at = 0;
                updateLabels();
                title.setText(withMeaning ? "Quran with meaning in " + langName(code) : "Quran reader");
                say("Reading in " + langName(code) + ".");
                load(false);
            }
        });
    }

    private void chooseSurah() {
        String[] items = new String[114];
        for (int i = 0; i < 114; i++) items[i] = QuranData.surahLabel(i + 1);
        Picker.show(this, "Surah", items, surah - 1, new Picker.OnPick() {
            public void picked(int index) {
                surah = index + 1;
                at = 0;
                updateLabels();
                load(false);
            }
        });
    }

    // ---- the text ----

    private File cacheFile() {
        File dir = new File(getFilesDir(), "quran_text");
        if (!dir.exists()) dir.mkdirs();
        return new File(dir, (withMeaning ? code + "_" : "ar_") + surah + ".json");
    }

    private void load(final boolean onlyCache) {
        if (loading) return;
        loading = true;
        arabic = new String[0];
        meaning = new String[0];
        list.setAdapter(new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1,
                new java.util.ArrayList<String>()));
        updateLabels();
        say("Loading " + QuranData.surahLabel(surah) + ".");
        new Thread(new Runnable() {
            public void run() {
                String json = readCache();
                if (json == null && !onlyCache) json = fetch();
                final boolean ok = json != null && parse(json);
                runOnUiThread(new Runnable() {
                    public void run() {
                        loading = false;
                        if (!ok) {
                            say("This surah is not on the phone yet and could not be fetched. Check the internet connection and press the surah again.");
                            updateLabels();
                            return;
                        }
                        fill();
                    }
                });
            }
        }, "quran-text").start();
    }

    private String readCache() {
        FileInputStream in = null;
        try {
            File f = cacheFile();
            if (!f.exists() || f.length() == 0) return null;
            in = new FileInputStream(f);
            StringBuilder b = new StringBuilder();
            BufferedReader r = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) b.append(line);
            return b.toString();
        } catch (Exception e) {
            return null;
        } finally {
            try { if (in != null) in.close(); } catch (Exception ignored) { }
        }
    }

    private String fetch() {
        String[] src = source(code);
        if (src == null) return null;
        StringBuilder b = new StringBuilder();
        if ("quranenc".equals(src[0])) {
            if (!fetchUrl(QURANENC + src[1] + "/" + surah, b)) return null;
            return save(b.toString());
        }
        // The second source keeps the Arabic and each translation in separate files, so both are
        // fetched and put together in the shape the reader already reads.
        StringBuilder ar = new StringBuilder();
        StringBuilder tr = new StringBuilder();
        if (!fetchUrl(CDN + "ara-quransimple/" + surah + ".json", ar)) return null;
        if (!fetchUrl(CDN + src[1] + "/" + surah + ".json", tr)) return null;
        String merged = merge(ar.toString(), tr.toString());
        if (merged == null) return null;
        return save(merged);
    }

    private boolean fetchUrl(String url, StringBuilder out) {
        HttpURLConnection con = null;
        InputStream in = null;
        try {
            con = (HttpURLConnection) new URL(url).openConnection();
            con.setConnectTimeout(15000);
            con.setReadTimeout(20000);
            con.setRequestProperty("User-Agent", "AccessibleAzanTime/0.2");
            if (con.getResponseCode() != 200) return false;
            in = con.getInputStream();
            BufferedReader r = new BufferedReader(new InputStreamReader(in, "UTF-8"));
            String line;
            while ((line = r.readLine()) != null) out.append(line);
            return out.length() > 0;
        } catch (Exception e) {
            return false;
        } finally {
            try { if (in != null) in.close(); } catch (Exception ignored) { }
            if (con != null) con.disconnect();
        }
    }

    private String save(String json) {
        FileOutputStream out = null;
        try {
            out = new FileOutputStream(cacheFile());
            out.write(json.getBytes("UTF-8"));
            out.flush();
            return json;
        } catch (Exception e) {
            return json;
        } finally {
            try { if (out != null) out.close(); } catch (Exception ignored) { }
        }
    }

    /** Arabic and a translation from the second source, joined into one list of ayahs. */
    private String merge(String arabicJson, String translationJson) {
        try {
            JSONArray a = new JSONObject(arabicJson).getJSONArray("chapter");
            JSONArray t = new JSONObject(translationJson).getJSONArray("chapter");
            int n = Math.min(a.length(), t.length());
            if (n == 0) return null;
            JSONArray result = new JSONArray();
            for (int i = 0; i < n; i++) {
                String arabicText = a.getJSONObject(i).optString("text", "");
                String translation = t.getJSONObject(i).optString("text", "");
                if (arabicText.trim().length() == 0 || translation.trim().length() == 0) return null;
                JSONObject row = new JSONObject();
                row.put("arabic_text", arabicText);
                row.put("translation", translation);
                result.put(row);
            }
            JSONObject root = new JSONObject();
            root.put("result", result);
            return root.toString();
        } catch (Exception e) {
            return null;
        }
    }

    /** The source and its key for a language, or null when the app has no translation for it. */
    private static String[] source(String code) {
        for (String[] row : TRANSLATIONS) {
            if (row[0].equals(code)) return new String[] {row[1], row[2]};
        }
        return null;
    }

    /** The language's own name, as the app's language list writes it. */
    private static String langName(String code) {
        for (int i = 0; i < Lang.CODES.length; i++) {
            if (Lang.CODES[i].equals(code)) return Lang.NAMES[i];
        }
        return code;
    }

    private boolean parse(String json) {
        try {
            JSONArray arr = new JSONObject(json).getJSONArray("result");
            int n = arr.length();
            if (n == 0) return false;
            String[] a = new String[n];
            String[] m = new String[n];
            for (int i = 0; i < n; i++) {
                JSONObject o = arr.getJSONObject(i);
                a[i] = o.optString("arabic_text", "");
                m[i] = o.optString("translation", "");
            }
            arabic = a;
            meaning = m;
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * One ayah on each row: its number in small type, the Arabic large and right to left, and the
     * meaning under it in smaller, quieter type. The row is still the one thing TalkBack lands on,
     * so it reads the same three pieces of text it always read, in the same order, once.
     */
    private class AyahAdapter extends android.widget.BaseAdapter {
        public int getCount() { return arabic.length; }
        public Object getItem(int position) { return position; }
        public long getItemId(int position) { return position; }

        public View getView(int position, View convertView, android.view.ViewGroup parent) {
            LinearLayout row = new LinearLayout(QuranReaderActivity.this);
            row.setOrientation(LinearLayout.VERTICAL);
            // The same left and right margin the button words have, so the ayah, its number and its
            // meaning all sit in one column with the buttons and nothing reaches the screen edge.
            row.setPadding(dp(18), dp(14), dp(18), dp(18));
            row.addView(Ui.ayahLabel(QuranReaderActivity.this, "Ayah " + (position + 1)));
            row.addView(Ui.arabic(QuranReaderActivity.this, arabic[position]));
            if (withMeaning) row.addView(Ui.meaning(QuranReaderActivity.this, meaning[position]));
            return row;
        }
    }

    private void fill() {
        list.setAdapter(new AyahAdapter());
        if (at >= arabic.length) at = 0;
        updateLabels();
        list.setSelection(at);
        announceAt(true);
    }

    // ---- moving about ----

    private void step(int direction) {
        if (arabic.length == 0) {
            say("Choose a surah first.");
            return;
        }
        int to = at + direction;
        if (to < 0) {
            say("That is the first ayah of " + QuranData.surahLabel(surah) + ".");
            return;
        }
        if (to >= arabic.length) {
            say("That is the last ayah of " + QuranData.surahLabel(surah) + ".");
            return;
        }
        at = to;
        list.setSelection(at);
        announceAt(true);
    }

    private void goToAyah() {
        if (arabic.length == 0) {
            say("Choose a surah first.");
            return;
        }
        final String[] items = new String[arabic.length];
        for (int i = 0; i < items.length; i++) items[i] = "Ayah " + (i + 1);
        Picker.show(this, "Go to ayah", items, at, new Picker.OnPick() {
            public void picked(int index) {
                at = index;
                list.setSelection(at);
                announceAt(true);
            }
        });
    }

    /** Says where he is, and what is there, so nothing has to be found by touch. */
    /**
     * Where he is, and nothing else. The ayah itself is the text of the row he has landed on, so
     * TalkBack reads it once. Reading it here as well is what made every ayah speak twice.
     */
    private void announceAt(boolean speakText) {
        if (arabic.length == 0) return;
        say("Ayah " + (at + 1) + " of " + arabic.length + ".");
    }

    private void say(String message) {
        if (status != null) status.setText(message);
    }
}
