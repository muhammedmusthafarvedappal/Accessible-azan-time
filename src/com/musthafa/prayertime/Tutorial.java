package com.musthafa.prayertime;

/**
 * The Tutorial, in the order he meets things in the app: one heading and one short paragraph
 * each, so TalkBack can walk him through it heading by heading. English and Malayalam.
 */
public class Tutorial {

    public static final String[][] EN = {
        {"Setting your place",
            "Open Settings, press Place and location, then the place button. You can search for your town or pick it "
            + "from the list. Once a place is set, the app works out the times for it, and works them out again by itself each new day."},

        {"Choosing the place",
            "The place screen is a walk, one step at a time. First the countries, with India at the top and everything else alphabetical; "
            + "press one and you get its states or provinces; press one of those and you get its districts; press a district and you get the places in it. "
            + "Each row says its own name and how many rows are under it. A country or a state with no districts goes straight to its places, so the walk is "
            + "only as long as it needs to be. Your own towns, the Malappuram district towns and the rest of Kerala, come first in their district. "
            + "Press a place and it becomes your place. The box above the list jumps straight to any place by name, from any step."},

        {"Adhan with or without a notification",
            "In Settings, under Adhan and sound, one row chooses whether a notification also shows when the adhan plays: "
            + "\"Adhan with a notification\" or \"Adhan without a notification\". It applies to all five prayers and says the new answer out loud. "
            + "It never changes whether the adhan plays: that is still the per-prayer Mute, Vibration or Adhan in the prayer times screen."},

        {"The prayer times",
            "Press Prayer Times on the main screen. Each row says the prayer and its time, and the line at the top of the main screen tells you the next "
            + "prayer and when it is."},

        {"Changing a time by hand",
            "Open Prayer Times, press the row you want, then Change the time. You can say the time out loud, or type it like 5:00 AM or 17:30. "
            + "The new time is kept for today, and tomorrow the app works the time out again."},

        {"Sunrise and its alert",
            "Sunrise is the last row on the Prayer Times screen, under Isha. It has its own alert and its own sound: press the row, then Sound, then "
            + "Choose a sound. You can take a chime, a beep, a file from the phone, or a recording of your own, or set it to No sound."},

        {"The sections in Settings",
            "Settings opens on a short list: Prayer times, Place and location, Adhan and sound, Language and display, and About and updates. "
            + "Press one and only those settings open. Close, at the bottom, takes you straight back to the main screen."},

        {"How the times are worked out",
            "In Settings, press Prayer times. The first row is Asr method: Standard, which is the Shafi, Maliki and Hanbali position, or Hanafi. "
            + "The second row is Calculation method, which sets the twilight for Fajr, Isha and Maghrib: the Egyptian General Authority, the Muslim "
            + "World League, the Islamic Society of North America, Umm al-Qura of Makkah, Karachi, Tehran, or Shia Ithna-Ashari, Jafari. "
            + "The Egyptian one is what the app has always used and it stays chosen unless you change it. The times are worked out again the moment "
            + "you choose."},

        {"The time format",
            "In Settings, press Prayer times, then Time format. You can choose a twelve hour clock or a twenty four hour clock. Every time in the app "
            + "follows it, here and on the spoken lines."},

        {"The adhan sounds",
            "Open Prayer Times, press a prayer, then Sound. Choose Mute, Vibration or Adhan. If you choose Adhan, pick Sunni or Shia first, then a "
            + "recording. Every recording has a Play button, so you hear it before you take it."},

        {"Reminders and their sounds",
            "Press Reminders on the main screen. Choose the days, the prayer, whether it is before or after, how long before, and the sound. A reminder keeps running until you delete it. "
            + "Add sound offers the chimes, the beeps and your own files. Record sound records your voice, plays it back, and asks you to keep it or record again."},

        {"The tasbih counter",
            "Press Tasbih counter. Each press counts one, and the count is read out to you. You can set it back to zero when you begin again."},

        {"The duas",
            "Press Duas. Every dua is a row; open one to read its name, the Arabic and the meaning. The Ramadan duas are at the end, under their own heading."},

        {"The dhikr",
            "Press Dhikr. There are five. Open one to read its name, the Arabic, the meaning and its benefits."},

        {"The Quran",
            "Press Quran and you get two choices. Quran audio is the recitation in Arabic: choose the reciter and the surah, and pressing a surah loads "
            + "it without starting, so Play is the only thing that starts it. Translation audio is the meaning read out loud: choose the language first, "
            + "then the surah. Each surah plays as one file, with the sleep timer and the download working the same way as for the recitation."},

        {"Makkah and Madinah live",
            "Press Makkah and Madinah Live to hear the live adhan and recitation from the two holy mosques. It needs the internet."},

        {"The names of Allah",
            "Press the row of the names of Allah to read the ninety nine names, one at a time."},

        {"Check for update",
            "In Settings, press About and updates, then Check for update. If a newer version is there it says so. Press Download app, wait for it to "
            + "finish, and Android asks you to install it."},

        {"The language",
            "In Settings, press Language and display, then Language. The list is in alphabetical order. The app shows and speaks everything in the "
            + "language you choose."}
    };

    public static final String[][] ML = {
        {"നിങ്ങളുടെ സ്ഥലം സെറ്റ് ചെയ്യുക",
            "സെറ്റിങ്സ് തുറന്ന് സ്ഥലവും ലൊക്കേഷനും അമർത്തി, പിന്നെ സ്ഥലം എന്ന ബട്ടൺ അമർത്തുക. ഫോണിനോട് സ്ഥലം കണ്ടെത്താൻ പറയാം, നിങ്ങളുടെ നാട് "
            + "തിരയാം, അല്ലെങ്കിൽ ലിസ്റ്റിൽ നിന്ന് തിരഞ്ഞെടുക്കാം. സ്ഥലം സെറ്റ് ചെയ്താൽ ആ സ്ഥലത്തെ സമയങ്ങൾ ആപ്പ് കണക്കാക്കും, ഓരോ പുതിയ "
            + "ദിവസവും അത് തന്നെത്താൻ വീണ്ടും കണക്കാക്കും."},

        {"സ്ഥലം തിരഞ്ഞെടുക്കുന്നത്",
            "സ്ഥലം തിരഞ്ഞെടുക്കുന്ന സ്ക്രീൻ ഒരു പടിപടിയായ യാത്രയാണ്. ആദ്യം രാജ്യങ്ങൾ, ഇന്ത്യ ഏറ്റവും മുകളിൽ, "
            + "ബാക്കിയുള്ളവ അക്ഷരമാല ക്രമത്തിൽ; ഒന്ന് അമർത്തിയാൽ അതിന്റെ സംസ്ഥാനങ്ങൾ; ഒന്ന് അമർത്തിയാൽ ജില്ലകൾ; "
            + "ജില്ല അമർത്തിയാൽ അതിലെ സ്ഥലങ്ങൾ. ഓരോ വരിയും അതിന്റെ പേരും അതിനു കീഴിൽ എത്ര വരികളുണ്ടെന്നും പറയും. "
            + "ജില്ലകൾ ഇല്ലാത്ത രാജ്യമോ സംസ്ഥാനമോ നേരെ അതിലെ സ്ഥലങ്ങളിലേക്ക് പോകും. നിങ്ങളുടെ സ്വന്തം പട്ടണങ്ങൾ, "
            + "മലപ്പുറം ജില്ലയിലെ പട്ടണങ്ങളും ബാക്കി കേരളവും, അവയുടെ ജില്ലയിൽ ആദ്യം വരും. ഒന്ന് അമർത്തിയാൽ അത് "
            + "നിങ്ങളുടെ സ്ഥലമാകും. ലിസ്റ്റിന് മുകളിലുള്ള ബോക്സിൽ പേര് ടൈപ്പ് ചെയ്താൽ ഏത് പടിയിൽ നിന്നും നേരെ അതിലേക്ക് പോകാം."},

        {"അദാനോടൊപ്പം നോട്ടിഫിക്കേഷൻ വേണോ",
            "സെറ്റിങ്സിൽ, അദാനും ശബ്ദവും എന്നതിന് കീഴിൽ, അദാൻ അടിക്കുമ്പോൾ ഒരു നോട്ടിഫിക്കേഷനും കാണണോ എന്ന് ഒരു വരി "
            + "തിരഞ്ഞെടുപ്പിക്കും: \"അദാനോടൊപ്പം നോട്ടിഫിക്കേഷൻ\" അല്ലെങ്കിൽ \"നോട്ടിഫിക്കേഷൻ ഇല്ലാതെ അദാൻ\". "
            + "ഇത് അഞ്ച് നമസ്കാരത്തിനും ബാധകമാകും, പുതിയ കാര്യം കേൾക്കാം. അദാൻ അടിക്കണോ എന്നത് ഇത് മാറ്റുന്നില്ല - അത് "
            + "അതിന് മുകളിലെ വരിയാണ്; മ്യൂട്ട്, വൈബ്രേഷൻ, അദാൻ എന്നിവ അതേപടി തുടരും."},

        {"നമസ്കാര സമയങ്ങൾ",
            "പ്രധാന സ്ക്രീനിൽ നമസ്കാര സമയം അമർത്തുക. ഓരോ വരിയിലും നമസ്കാരത്തിന്റെ പേരും സമയവും ഉണ്ട്. പ്രധാന സ്ക്രീനിലെ മുകളിലെ വരി "
            + "അടുത്ത നമസ്കാരം ഏതാണെന്നും എപ്പോഴാണെന്നും പറയും."},

        {"ഒരു സമയം കൈകൊണ്ട് മാറ്റുക",
            "നമസ്കാര സമയം തുറന്ന് വേണ്ട വരി അമർത്തി സമയം മാറ്റുക തിരഞ്ഞെടുക്കുക. സമയം വായിച്ചു പറയാം, അല്ലെങ്കിൽ 5:00 AM അല്ലെങ്കിൽ 17:30 "
            + "പോലെ ടൈപ്പ് ചെയ്യാം. പുതിയ സമയം അന്നേ ദിവസത്തേക്ക് സൂക്ഷിക്കും; നാളെ ആപ്പ് വീണ്ടും കണക്കാക്കും."},

        {"സൂര്യോദയവും അതിന്റെ അലേർട്ടും",
            "നമസ്കാര സമയ സ്ക്രീനിൽ ഏറ്റവും അവസാന വരിയാണ് സൂര്യോദയം, ഇശായ്ക്ക് ശേഷം. അതിന് സ്വന്തമായി ഒരു അലേർട്ടും ശബ്ദവുമുണ്ട്: വരി അമർത്തി "
            + "ശബ്ദം, പിന്നെ ഒരു ശബ്ദം തിരഞ്ഞെടുക്കുക. ചൈം, ബീപ്പ്, ഫോണിലെ ഒരു ഫയൽ, അല്ലെങ്കിൽ നിങ്ങൾ റെക്കോർഡ് ചെയ്തത് എന്നിവയിൽ നിന്ന് "
            + "തിരഞ്ഞെടുക്കാം, അല്ലെങ്കിൽ ശബ്ദം വേണ്ട എന്ന് വയ്ക്കാം."},

        {"സെറ്റിങ്സിലെ വിഭാഗങ്ങൾ",
            "സെറ്റിങ്സ് തുറക്കുമ്പോൾ ചെറിയ ഒരു ലിസ്റ്റ് കാണാം: നമസ്കാര സമയങ്ങൾ, സ്ഥലവും ലൊക്കേഷനും, അദാനും ശബ്ദവും, ഭാഷയും രൂപവും, "
            + "ആപ്പിനെപ്പറ്റിയും അപ്ഡേറ്റും. ഒന്ന് അമർത്തിയാൽ അതിലെ ക്രമീകരണങ്ങൾ മാത്രം തുറക്കും. താഴെയുള്ള ക്ലോസ് "
            + "അമർത്തിയാൽ നേരെ പ്രധാന സ്ക്രീനിലേക്ക് തിരികെ വരും."},

        {"സമയങ്ങൾ എങ്ങനെ കണക്കാക്കുന്നു",
            "സെറ്റിങ്സിൽ നമസ്കാര സമയങ്ങൾ അമർത്തുക. ആദ്യ വരി അസർ രീതി: സ്റ്റാൻഡേർഡ്, അതായത് ശാഫി, മാലികി, ഹൻബലി എന്നിവയുടെ നിലപാട്, "
            + "അല്ലെങ്കിൽ ഹനഫി. രണ്ടാമത്തെ വരി കണക്കുകൂട്ടൽ രീതി: ഫജ്ർ, ഇശാ, മഗ്‌രിബ് എന്നിവയുടെ സന്ധ്യ നിർണ്ണയിക്കുന്നത് അതാണ്. "
            + "ഈജിപ്ഷ്യൻ ജനറൽ അതോറിറ്റി, മുസ്ലിം വേൾഡ് ലീഗ്, ഇസ്‌ന, ഉമ്മുൽ ഖുറാ മക്ക, കറാച്ചി, ടെഹ്‌റാൻ, അല്ലെങ്കിൽ ശിയ ഇസ്‌നാ "
            + "അശരി ജഅ്ഫരി. ആപ്പ് എപ്പോഴും ഉപയോഗിച്ചിരുന്ന ഈജിപ്ഷ്യൻ രീതി തന്നെയാണ് തുടക്കത്തിൽ തിരഞ്ഞെടുത്തിരിക്കുന്നത്; "
            + "മാറ്റിയാൽ മാത്രമേ സമയം മാറൂ. തിരഞ്ഞെടുക്കുന്ന നിമിഷം സമയങ്ങൾ വീണ്ടും കണക്കാക്കും."},

        {"സമയത്തിന്റെ രീതി",
            "സെറ്റിങ്സിൽ നമസ്കാര സമയങ്ങൾ അമർത്തി, പിന്നെ സമയത്തിന്റെ രീതി അമർത്തുക. പന്ത്രണ്ട് മണിക്കൂർ ക്ലോക്കോ ഇരുപത്തിനാല് മണിക്കൂർ "
            + "ക്ലോക്കോ തിരഞ്ഞെടുക്കാം. ആപ്പിലെ എല്ലാ സമയവും, വായിച്ചു കേൾക്കുന്ന സമയങ്ങളും, അതനുസരിച്ച് ആകും."},

        {"അദാന്റെ ശബ്ദങ്ങൾ",
            "നമസ്കാര സമയം തുറന്ന് ഒരു നമസ്കാരം അമർത്തി ശബ്ദം തിരഞ്ഞെടുക്കുക. നിശബ്ദം, വൈബ്രേഷൻ, അല്ലെങ്കിൽ അദാൻ എന്നിവയിൽ നിന്ന് "
            + "തിരഞ്ഞെടുക്കാം. അദാൻ തിരഞ്ഞെടുത്താൽ ആദ്യം സുന്നി അല്ലെങ്കിൽ ശിയ, പിന്നെ ഒരു റെക്കോർഡിംഗ്. ഓരോന്നിനും Play ബട്ടൺ ഉണ്ട്, "
            + "എടുക്കുന്നതിന് മുൻപ് കേട്ട് നോക്കാം."},

        {"ഓർമ്മപ്പെടുത്തലുകളും അവയുടെ ശബ്ദവും",
            "പ്രധാന സ്ക്രീനിൽ ഓർമ്മപ്പെടുത്തലുകൾ അമർത്തുക. ദിവസങ്ങൾ, നമസ്കാരം, അതിന് മുൻപോ ശേഷമോ, എത്ര മിനിറ്റ് മുൻപ്, "
            + "ശബ്ദം എന്നിവ തിരഞ്ഞെടുക്കുക. നിങ്ങൾ ഡിലീറ്റ് ചെയ്യുന്നതുവരെ ഓർമ്മപ്പെടുത്തൽ തുടരും. ശബ്ദം ചേർക്കുക ചൈമുകളും ബീപ്പുകളും നിങ്ങളുടെ ഫയലുകളും തരും. ശബ്ദം റെക്കോർഡ് ചെയ്യുക "
            + "നിങ്ങളുടെ ശബ്ദം റെക്കോർഡ് ചെയ്ത് തിരികെ കേൾപ്പിച്ച്, സൂക്ഷിക്കണോ വീണ്ടും ചെയ്യണോ എന്ന് ചോദിക്കും."},

        {"തസ്ബീഹ് കൗണ്ടർ",
            "തസ്ബീഹ് കൗണ്ടർ അമർത്തുക. ഓരോ അമർത്തലും ഒന്ന് കണക്കാക്കും, എണ്ണം വായിച്ചു കേൾക്കാം. വീണ്ടും തുടങ്ങുമ്പോൾ പൂജ്യമാക്കാം."},

        {"ദുആകൾ",
            "ദുആകൾ അമർത്തുക. ഓരോ ദുആയും ഒരു വരിയാണ്; തുറന്നാൽ പേര്, അറബി, അർത്ഥം എന്നിവ കാണാം. റമദാൻ ദുആകൾ അവസാനം, "
            + "സ്വന്തം തലക്കെട്ടിന് കീഴിൽ ഉണ്ട്."},

        {"ദിക്ർ",
            "ദിക്ർ അമർത്തുക. അഞ്ച് ദിക്ർ ഉണ്ട്. ഒന്ന് തുറന്നാൽ പേര്, അറബി, അർത്ഥം, ഗുണങ്ങൾ എന്നിവ കാണാം."},

        {"ഖുർആൻ",
            "ഖുർആൻ അമർത്തിയാൽ രണ്ട് തിരഞ്ഞെടുപ്പുകൾ കാണാം. ഖുർആൻ ഓഡിയോ അറബിയിലെ പാരായണമാണ്: ഖാരിയും സൂറത്തും തിരഞ്ഞെടുക്കുക; "
            + "സൂറത്ത് അമർത്തിയാൽ അത് ലോഡ് ആകും, പാട്ടില്ല; Play അമർത്തിയാൽ മാത്രമേ തുടങ്ങൂ. ട്രാൻസ്ലേഷൻ ഓഡിയോ അർത്ഥം വായിച്ചു "
            + "കേൾപ്പിക്കുന്നതാണ്: ആദ്യം ഭാഷ, പിന്നെ സൂറത്ത്. ഓരോ സൂറത്തും ഒരു ഫയലായി കേൾക്കാം; സ്ലീപ്പ് ടൈമറും ഡൗൺലോഡും പാരായണത്തിന് എന്ന പോലെ തന്നെ പ്രവർത്തിക്കും."},

        {"മക്കയും മദീനയും ലൈവ്",
            "മക്കയും മദീനയും ലൈവ് അമർത്തിയാൽ ആ രണ്ട് പള്ളികളിൽ നിന്നുള്ള അദാനും പാരായണവും നേരിട്ട് കേൾക്കാം. ഇതിന് ഇന്റർനെറ്റ് വേണം."},

        {"അല്ലാഹുവിന്റെ നാമങ്ങൾ",
            "അല്ലാഹുവിന്റെ നാമങ്ങൾ എന്ന വരി അമർത്തി തൊണ്ണൂറ്റിയൊമ്പത് നാമങ്ങളും ഓരോന്നായി വായിക്കാം."},

        {"അപ്ഡേറ്റ് പരിശോധിക്കുക",
            "സെറ്റിങ്സിൽ ആപ്പിനെപ്പറ്റിയും അപ്ഡേറ്റും അമർത്തി, പിന്നെ അപ്ഡേറ്റ് പരിശോധിക്കുക അമർത്തുക. പുതിയ പതിപ്പ് ഉണ്ടെങ്കിൽ "
            + "പറയും. ആപ്പ് ഡൗൺലോഡ് ചെയ്യുക അമർത്തി തീരുന്നത് വരെ കാത്തിരിക്കുക, ആൻഡ്രോയിഡ് ഇൻസ്റ്റാൾ ചെയ്യാൻ ചോദിക്കും."},

        {"ഭാഷ",
            "സെറ്റിങ്സിൽ ഭാഷയും രൂപവും അമർത്തി, പിന്നെ ഭാഷ അമർത്തുക. ലിസ്റ്റ് അക്ഷരമാല ക്രമത്തിലാണ്. തിരഞ്ഞെടുത്ത ഭാഷയിൽ "
            + "ആപ്പ് സംസാരിക്കും, എല്ലാം കാണിക്കും."}
    };

    public static String[][] sections(boolean malayalam) {
        return malayalam ? ML : EN;
    }
}
