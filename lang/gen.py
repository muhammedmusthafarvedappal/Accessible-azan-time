import json
d=json.load(open("strings.json"))
langs=d["langs"]; keys=d["keys"]
for f in ("new1.json","new2.json","new3.json"):
    for c,L in json.load(open(f)).items():
        assert len(L)==42,(c,len(L))
        langs[c]={"main":L[0:27],"about":L[27:35],"preview":L[35:42]}
extra=json.load(open("theme3.json"))
if "theme" not in keys:
    keys=keys+["theme","dark","light"]
for c in langs:
    if len(langs[c]["main"])==27:
        langs[c]["main"]=langs[c]["main"]+extra[c]
alarm=json.load(open("alarm.json"))
if "testalarm" not in keys:
    keys=keys+["testalarm"]
for c in langs:
    langs[c]["main"]=langs[c]["main"]+[alarm[c]]
asma=json.load(open("asma.json"))
if "asma" not in keys:
    keys=keys+["asma","previous","next"]
for c in langs:
    langs[c]["main"]=langs[c]["main"]+asma[c]
ct=json.load(open("changetime.json"))
if "changetime" not in keys:
    keys=keys+["changetime"]
for c in langs:
    langs[c]["main"]=langs[c]["main"]+[ct[c]]
sl=json.load(open("savelog.json"))
if "savelog" not in keys:
    keys=keys+["savelog"]
for c in langs:
    langs[c]["main"]=langs[c]["main"]+[sl[c]]
order=["en","ml","hi","ta","te","kn","bn","mr","gu","pa","ur","ar","fa","tr","id","fr","es","pt","ru",
       "de","it","nl","pl","uk","he","zh","ja","ko","vi","th","ms","ne","kk"]
missing=[c for c in order if c not in langs]
print("missing",missing)
def esc(s):
    s=s.replace("Accessible Adhan Time","Accessible Azan Time")
    return s.replace("\\","\\\\").replace('"','\\"')
def arr(xs): return ", ".join('"%s"'%esc(x) for x in xs)
out=["package com.musthafa.prayertime;\n\nimport android.content.Context;\nimport android.content.SharedPreferences;\n\npublic class Lang {\n"]
out.append("    public static final String[] CODES = {" + arr(order) + "};\n")
out.append("    public static final String[] NAMES = {" + arr([langs[c]["main"][0] for c in order]) + "};\n")
out.append("    public static final String[] KEYS = {" + arr(keys) + "};\n\n")
out.append("    private static final String[][] T = {\n")
for c in order:
    row=langs[c]["main"][1:]
    assert len(row)==len(keys), (c,len(row),len(keys))
    out.append("        {" + arr(row) + "},\n")
out.append("""    };

    public static int index(Context c) {
        SharedPreferences p = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        int i = p.getInt("lang_index", 0);
        if (i < 0 || i >= CODES.length) i = 0;
        return i;
    }

    public static String code(Context c) {
        return CODES[index(c)];
    }

    public static String name(Context c, int i) {
        if (i < 0 || i >= NAMES.length) i = 0;
        return NAMES[i];
    }

    public static String t(Context c, String key) {
        int k = -1;
        for (int i = 0; i < KEYS.length; i++) {
            if (KEYS[i].equals(key)) { k = i; break; }
        }
        if (k < 0) return key;
        return T[index(c)][k];
    }
}
""")
open("../src/com/musthafa/prayertime/Lang.java","w").write("".join(out))
out=["package com.musthafa.prayertime;\n\npublic class AboutText {\n","    public static final String[][] T = {\n"]
for c in order:
    row=langs[c]["about"]; assert len(row)==8,(c,len(row))
    out.append("        {" + arr(row) + "},\n")
out.append("    };\n}\n")
open("../src/com/musthafa/prayertime/AboutText.java","w").write("".join(out))
out=["package com.musthafa.prayertime;\n\npublic class PreviewText {\n","    public static final String[][] T = {\n"]
for c in order:
    row=langs[c]["preview"]; assert len(row)==7,(c,len(row))
    out.append("        {" + arr(row) + "},\n")
out.append("    };\n}\n")
open("../src/com/musthafa/prayertime/PreviewText.java","w").write("".join(out))
print("generated for", len(order))
