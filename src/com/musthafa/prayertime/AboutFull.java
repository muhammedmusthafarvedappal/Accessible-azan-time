package com.musthafa.prayertime;

/**
 * The About page, written out: what the app is, what it does, what it carries, privacy, the
 * licence, and the audio. English and Malayalam; any other language of the app reads the English.
 */
public class AboutFull {

    public static final String[] EN = {
        "Accessible Azan Time is a prayer time and adhan app made for blind and low vision users. "
            + "It is built the other way round from most apps: every control is a real button or a real list with a spoken name, "
            + "the screen runs in one column from top to bottom, nothing is hidden behind a swipe or a long press, and every row "
            + "is at least a finger tall. It works with TalkBack alone, with no sighted help.",

        "It works out today's prayer times for your place: Fajr, Dhuhr, Asr, Maghrib and Isha, and sunrise with them. "
            + "At each prayer time it plays the adhan you chose, and it can remind you before or after a prayer, with a sound "
            + "you pick from the app or record yourself.",

        "It also carries a tasbih counter; duas with their Arabic and their meaning; five dhikrs with their benefits; "
            + "the Quran with thirteen reciters, surah by surah, with a sleep timer and a download so it plays without the internet, "
            + "and translations of the meaning read out loud in fourteen languages, one whole surah at a time; "
            + "the ninety nine names of Allah; the adhan of Makkah and Madinah live; a choice of school of thought; "
            + "and a twelve or twenty four hour clock.",

        "There are no ads, no tracking and no accounts, and nothing is collected about you. The app asks the network only for "
            + "what you ask it to do: looking up a place, checking for an update, and playing or downloading the Quran and the "
            + "live streams. Your prayer times are worked out on the phone itself.",

        "This app is open source. Its licence is the GNU General Public License, version 2. In plain words: anyone may use it, "
            + "study it, change it and share it. Anyone who shares a changed version must share their changes under the same "
            + "licence too, so the app stays open for the next person. The full licence comes with the source code.",

        "The app's own code being open source gives no rights over the audio. The Quran recitations, the adhans, the chimes and "
            + "the beeps belong to the people who made them, and are used here with credit to them. The licence above does not "
            + "cover those recordings.",

        "The Malayalam translation audio is a Malayalam translation of the meanings of the Quran, read out loud by Abdul Hamid Haidar "
            + "Al-Madani and Ali Shihab Ansari Mankada. The item it comes from does not name the translator. The recording is hosted on "
            + "archive.org, and it is the only translation in the app that does not come from the Encyclopedia of the Noble Quran at "
            + "quranenc.com. Every other translation here is that encyclopedia's audio.",

        "The translations of the meaning in this app come from two places, and every one of them is credited "
            + "to the person who made it. The first is the Encyclopedia of the Noble Quran at quranenc.com, which "
            + "supplies twenty nine of the thirty six translations here, and the Malayalam audio as well. Its "
            + "conditions, in its own words, are: \"Contents of the translations can be downloaded and re-published, "
            + "with the following terms and conditions: No modification, addition, or deletion of the content. "
            + "Clearly referring to the publisher and the source (QuranEnc.com). Mentioning the version number when "
            + "re-publishing the translation. Notifying the source (QuranEnc.com) of any note on the translation. "
            + "Updating the translation according to the latest version issued from the source (QuranEnc.com). "
            + "Inappropriate advertisements must not be included when displaying translations of the meanings of the "
            + "Noble Quran.\" This app changes none of that text, it names quranenc.com as the source on this page, it "
            + "keeps each translation's version number where the app takes the text, and it carries no advertisements.",

        "The other seven translations come through the Quran API, a collection of published translations served as "
            + "plain files by jsDelivr: Italian by Hamza Roberto Piccardo, Kazakh by Khalifah Altai, Korean by Hamid "
            + "Choi, Malay by Abdullah Muhammad Basmeih, Nepali by the Ahl Al Hadith Central Society of Nepal, Polish "
            + "by Jozefa Bielawskiego, and Russian by Elmir Kuliev. The collection itself is released into the public "
            + "domain, in its own words: \"This is free and unencumbered software released into the public domain. "
            + "Anyone is free to copy, modify, publish, use, compile, sell, or distribute this software, either in "
            + "source code form or as a compiled binary, for any purpose, commercial or non-commercial, and by any "
            + "means.\" The translations in it are not its own work. Each belongs to its translator and its publisher, "
            + "and the collection names the source of each edition, which for several of them is tanzil.net or "
            + "qurancomplex.gov.sa. None of these seven states separate conditions for reuse in the place the app "
            + "takes it from, so the app credits each translator by name and changes none of their words.",

        "The list of places the app walks - every country, its states and provinces, and its cities and towns - "
            + "comes from GeoNames, the geographical database at geonames.org, and specifically its cities15000 set. "
            + "GeoNames is licensed under the Creative Commons Attribution 4.0 licence, in its own words: \"You are free to "
            + "share - to copy, distribute and transmit the work; and to remix - to adapt the work, for any purpose, even "
            + "commercially, under the following conditions: Attribution - you must attribute the work in the manner "
            + "specified by the author or licensor.\" The attribution is this paragraph: the place data in this app is "
            + "from GeoNames, licensed CC BY 4.0, and it has been reduced to the name, country, state or province and "
            + "population of each place, with nothing added.",

        "The Malayalam audio of the Quran, read by Abdul Hamid Haidar Al-Madani and Ali Shihab Ansari Mankada, comes "
            + "from an item on archive.org. That item's own record states no licence and no rights: it names the two "
            + "readers and gives no conditions for reuse. The app credits them by name and says plainly that the item "
            + "carries no terms it could quote.",

    };

    public static final String[] ML = {
        "ആക്സസിബിൾ അദാൻ ടൈം കാഴ്ച പരിമിതിയുള്ളവർക്കായി ഉണ്ടാക്കിയ നമസ്കാര സമയ ആപ്പ് ആണ്. "
            + "മറ്റ് ആപ്പുകളിൽ നിന്ന് വ്യത്യസ്തമായി ഇത് സ്ക്രീൻ റീഡറിനെ പൂർണമായി മുൻനിർത്തിയാണ് ഉണ്ടാക്കിയത്: ഓരോ കൺട്രോളും "
            + "പേര് വായിച്ചു കേൾക്കുന്ന യഥാർത്ഥ ബട്ടണോ ലിസ്റ്റോ ആണ്, സ്ക്രീൻ മുകളിൽ നിന്ന് താഴേക്ക് ഒരു നിരയിൽ ആണ്, "
            + "സ്വൈപ്പിലും ലോംഗ് പ്രസ്സിലും ഒന്നും ഒളിപ്പിച്ചിട്ടില്ല, ഓരോ വരിയും വിരൽ വയ്ക്കാൻ എളുപ്പമുള്ള ഉയരമുണ്ട്. "
            + "ടോക്ക്‌ബാക്ക് മാത്രം ഉപയോഗിച്ച് ഇത് പൂർണമായി പ്രവർത്തിക്കും.",

        "നിങ്ങളുടെ സ്ഥലത്തെ ഇന്നത്തെ നമസ്കാര സമയങ്ങൾ ഇത് കണക്കാക്കും: സുബഹി, ളുഹ്ർ, അസർ, മഗ്‌രിബ്, ഇശാ, അതോടൊപ്പം സൂര്യോദയവും. "
            + "ഓരോ നമസ്കാര സമയത്തും നിങ്ങൾ തിരഞ്ഞെടുത്ത അദാൻ അടിക്കും. നമസ്കാരത്തിന് മുൻപോ ശേഷമോ ഓർമ്മപ്പെടുത്തലുകൾ "
            + "വയ്ക്കാം, നിങ്ങൾ തിരഞ്ഞെടുക്കുന്ന ശബ്ദത്തോടെ അല്ലെങ്കിൽ നിങ്ങൾ തന്നെ റെക്കോർഡ് ചെയ്ത ശബ്ദത്തോടെ.",

        "കൂടാതെ ഇവയും ഉണ്ട്: തസ്ബീഹ് കൗണ്ടർ; അറബിയും അർത്ഥവുമുള്ള ദുആകൾ; ഗുണങ്ങളോടെ അഞ്ച് ദിക്ർ; "
            + "പതിമൂന്ന് ഖാരികളുടെ ഖുർആൻ, സൂറത്ത് സൂറത്തായി, സ്ലീപ്പ് ടൈമറും ഇന്റർനെറ്റ് ഇല്ലാതെ "
            + "കേൾക്കാനുള്ള ഡൗൺലോഡും; പതിനാല് ഭാഷകളിൽ അർത്ഥങ്ങളുടെ വിവർത്തനങ്ങൾ, ഓരോ സൂറത്തും മുഴുവനായി ഒരു ഫയലായി; "
            + "അല്ലാഹുവിന്റെ തൊണ്ണൂറ്റിയൊമ്പത് നാമങ്ങൾ; മക്കയുടെയും മദീനയുടെയും ലൈവ് അദാൻ; "
            + "കർമ്മശാസ്ത്ര തിരഞ്ഞെടുപ്പ്; പന്ത്രണ്ടോ ഇരുപത്തിനാലോ മണിക്കൂർ ക്ലോക്ക്.",

        "പരസ്യങ്ങളില്ല, ട്രാക്കിംഗ് ഇല്ല, അക്കൗണ്ടുകളില്ല, നിങ്ങളെക്കുറിച്ച് ഒന്നും ശേഖരിക്കുന്നുമില്ല. "
            + "നിങ്ങൾ ആവശ്യപ്പെടുന്ന കാര്യങ്ങൾക്ക് മാത്രമാണ് ആപ്പ് ഇന്റർനെറ്റ് ഉപയോഗിക്കുന്നത്: സ്ഥലം തിരയുമ്പോൾ, "
            + "അപ്ഡേറ്റ് പരിശോധിക്കുമ്പോൾ, ഖുർആൻ കേൾക്കുമ്പോഴും ഡൗൺലോഡ് ചെയ്യുമ്പോഴും, ലൈവ് സ്ട്രീമുകൾക്കും. "
            + "നിങ്ങളുടെ നമസ്കാര സമയങ്ങൾ ഫോണിൽ തന്നെയാണ് കണക്കാക്കുന്നത്.",

        "ഈ ആപ്പ് ഓപ്പൺ സോഴ്സ് ആണ്. ലൈസൻസ് ഗ്നു ജനറൽ പബ്ലിക് ലൈസൻസ് പതിപ്പ് 2 ആണ്. ലളിതമായി പറഞ്ഞാൽ: "
            + "ആർക്കും ഇത് ഉപയോഗിക്കാം, പഠിക്കാം, മാറ്റാം, പങ്കുവയ്ക്കാം. മാറ്റിയ പതിപ്പ് പങ്കുവയ്ക്കുന്ന ആൾ തന്റെ "
            + "മാറ്റങ്ങളും അതേ ലൈസൻസിൽ പങ്കുവയ്ക്കണം, അപ്പോൾ ഈ ആപ്പ് അടുത്തയാൾക്കും തുറന്നതായി തുടരും. "
            + "ലൈസൻസിന്റെ പൂർണരൂപം സോഴ്സ് കോഡിനൊപ്പം ഉണ്ട്.",

        "ആപ്പിന്റെ കോഡ് ഓപ്പൺ സോഴ്സ് ആയതുകൊണ്ട് ശബ്ദങ്ങളിന്മേൽ യാതൊരു അവകാശവും ലഭിക്കുന്നില്ല. ഖുർആൻ പാരായണങ്ങൾ, "
            + "അദാനുകൾ, ചൈമുകൾ, ബീപ്പുകൾ എന്നിവ ഉണ്ടാക്കിയവരുടേതാണ്; അവരെ ക്രെഡിറ്റ് ചെയ്താണ് ഇവിടെ ഉപയോഗിച്ചിരിക്കുന്നത്. "
            + "മേൽപ്പറഞ്ഞ ലൈസൻസ് ആ റെക്കോർഡിംഗുകൾക്ക് ബാധകമല്ല.",

        "മലയാളം ട്രാൻസ്ലേഷൻ ഓഡിയോ ഖുർആൻ അർത്ഥങ്ങളുടെ മലയാള വിവർത്തനമാണ്, അബ്ദുൽ ഹമീദ് ഹൈദർ അൽ-മദനിയും "
            + "അലി ഷിഹാബ് അൻസാരി മങ്കടയും വായിച്ചത്. ഇത് എടുത്ത ഇനത്തിൽ വിവർത്തകന്റെ പേര് ഇല്ല. റെക്കോർഡിംഗ് "
            + "archive.org-ൽ ആണ് സൂക്ഷിച്ചിരിക്കുന്നത്. ആപ്പിലെ മറ്റ് വിവർത്തനങ്ങൾ എല്ലാം quranenc.com-ലെ ഖുർആൻ "
            + "വിജ്ഞാനകോശത്തിന്റെ ഓഡിയോ ആണ്.",

        "ഈ ആപ്പിലെ അർത്ഥവിവർത്തനങ്ങൾ രണ്ട് സ്ഥലങ്ങളിൽ നിന്നാണ് വരുന്നത്, ഓരോന്നും അത് ഉണ്ടാക്കിയ ആളുടെ പേരോടെ "
            + "കൊടുത്തിട്ടുണ്ട്. ആദ്യത്തേത് quranenc.com-ലെ എൻസൈക്ലോപീഡിയ ഓഫ് ദ നോബിൾ ഖുർആൻ ആണ്; ഇവിടെയുള്ള "
            + "മുപ്പത്തിയാറ് വിവർത്തനങ്ങളിൽ ഇരുപത്തിയൊമ്പതും അവിടെ നിന്നാണ്, മലയാളം ഓഡിയോയും. അവരുടെ വ്യവസ്ഥകൾ "
            + "അവരുടെ വാക്കുകളിൽ തന്നെ: \"വിവർത്തനങ്ങളുടെ ഉള്ളടക്കം ഇനിപ്പറയുന്ന നിബന്ധനകളോടെ ഡൗൺലോഡ് ചെയ്ത് "
            + "വീണ്ടും പ്രസിദ്ധീകരിക്കാം: ഉള്ളടക്കത്തിൽ മാറ്റമോ കൂട്ടിച്ചേർക്കലോ ഒഴിവാക്കലോ പാടില്ല. പ്രസാധകനെയും "
            + "സ്രോതസ്സിനെയും (QuranEnc.com) വ്യക്തമായി പരാമർശിക്കണം. വീണ്ടും പ്രസിദ്ധീകരിക്കുമ്പോൾ വിവർത്തനത്തിന്റെ "
            + "പതിപ്പ് നമ്പർ പറയണം. വിവർത്തനത്തെക്കുറിച്ചുള്ള ഏത് കുറിപ്പും സ്രോതസ്സിനെ (QuranEnc.com) അറിയിക്കണം. "
            + "സ്രോതസ്സിൽ (QuranEnc.com) നിന്ന് ഇറങ്ങുന്ന ഏറ്റവും പുതിയ പതിപ്പനുസരിച്ച് വിവർത്തനം പുതുക്കണം. "
            + "ഖുർആന്റെ അർത്ഥവിവർത്തനങ്ങൾ കാണിക്കുമ്പോൾ അനുചിതമായ പരസ്യങ്ങൾ ഉൾപ്പെടുത്തരുത്.\" ആ എഴുത്തിൽ "
            + "ഈ ആപ്പ് ഒന്നും മാറ്റുന്നില്ല; സ്രോതസ്സ് quranenc.com എന്ന് ഈ പേജിൽ പറയുന്നു, ഓരോ വിവർത്തനത്തിന്റെയും "
            + "പതിപ്പ് നമ്പർ സൂക്ഷിക്കുന്നു, പരസ്യങ്ങൾ ഒന്നും ഇല്ല.",

        "ബാക്കി ഏഴ് വിവർത്തനങ്ങൾ ഖുർആൻ എപിഐ വഴിയാണ് വരുന്നത്, jsDelivr പ്ലെയിൻ ഫയലുകളായി നൽകുന്ന പ്രസിദ്ധീകരിച്ച "
            + "വിവർത്തനങ്ങളുടെ ശേഖരം: ഇറ്റാലിയൻ - ഹംസ റോബർട്ടോ പിക്കാർഡോ, കസാഖ് - ഖലീഫ അൽതായ്, കൊറിയൻ - ഹമീദ് ചോയ്, "
            + "മലയ് - അബ്ദുല്ല മുഹമ്മദ് ബസ്മീഹ്, നേപ്പാളി - അഹ്ലുൽ ഹദീസ് സെൻട്രൽ സൊസൈറ്റി ഓഫ് നേപ്പാൾ, പോളിഷ് - "
            + "യോസെഫ ബിയലാവ്സ്കി, റഷ്യൻ - എൽമിർ കുലീവ്. ശേഖരം സ്വയം പൊതുസഞ്ചയത്തിൽ ഇറക്കിയതാണ്, അവരുടെ വാക്കുകളിൽ: "
            + "\"ഇത് പൊതുസഞ്ചയത്തിൽ ഇറക്കിയ സ്വതന്ത്ര സോഫ്റ്റ്വെയർ ആണ്. ഈ സോഫ്റ്റ്വെയർ ആർക്കും ഏത് ആവശ്യത്തിനും "
            + "വാണിജ്യപരമോ അല്ലാതെയോ പകർത്താനും മാറ്റാനും പ്രസിദ്ധീകരിക്കാനും ഉപയോഗിക്കാനും കംപൈൽ ചെയ്യാനും "
            + "വിൽക്കാനും വിതരണം ചെയ്യാനും സ്വാതന്ത്ര്യമുണ്ട്.\" അതിലെ വിവർത്തനങ്ങൾ അവരുടെ സ്വന്തം പണിയല്ല. ഓരോന്നും "
            + "അതിന്റെ വിവർത്തകന്റെയും പ്രസാധകന്റെയും സ്വന്തമാണ്; ശേഖരം ഓരോ പതിപ്പിന്റെയും സ്രോതസ്സ് പറയുന്നു, "
            + "അവയിൽ പലതിനും tanzil.net അല്ലെങ്കിൽ qurancomplex.gov.sa ആണ്. ഈ ഏഴിൽ ഒന്നും ആപ്പ് എടുക്കുന്ന "
            + "സ്ഥലത്ത് പുനരുപയോഗത്തിന് പ്രത്യേക വ്യവസ്ഥകൾ പറയുന്നില്ല; അതിനാൽ ഓരോ വിവർത്തകന്റെയും പേര് "
            + "കൊടുക്കുന്നു, വാക്കുകളിൽ ഒന്നും മാറ്റുന്നുമില്ല.",

        "ആപ്പ് ഓരോ രാജ്യവും സംസ്ഥാനവും ജില്ലയും നഗരവും ആയി ഓടിച്ചുകയറുന്ന സ്ഥലങ്ങളുടെ ലിസ്റ്റ് geonames.org-ലെ "
            + "GeoNames എന്ന ഭൂമിശാസ്ത്ര ഡാറ്റാബേസിൽ നിന്നാണ്, അതിലെ cities15000 ശേഖരത്തിൽ നിന്ന്. GeoNames "
            + "ക്രിയേറ്റീവ് കോമൺസ് ആട്രിബ്യൂഷൻ 4.0 ലൈസൻസിലാണ്; അവരുടെ വാക്കുകളിൽ: \"ഈ കൃതി പകർത്താനും "
            + "വിതരണം ചെയ്യാനും കൈമാറ്റം ചെയ്യാനും, ഏത് ആവശ്യത്തിനും വാണിജ്യപരമായും അല്ലാതെയും മാറ്റിയെടുക്കാനും "
            + "നിങ്ങൾക്ക് സ്വാതന്ത്ര്യമുണ്ട്, ഈ നിബന്ധനയോടെ: ആട്രിബ്യൂഷൻ - കൃതിയുടെ ഉടമസ്ഥൻ നിർദ്ദേശിക്കുന്ന "
            + "രീതിയിൽ കൃതി ആരോപിക്കണം.\" ആ ആരോപണം ഈ ഖണ്ഡികയാണ്: ഈ ആപ്പിലെ സ്ഥല വിവരങ്ങൾ GeoNames-ൽ നിന്നാണ്, "
            + "CC BY 4.0 ലൈസൻസിൽ; ഓരോ സ്ഥലത്തിന്റെയും പേര്, രാജ്യം, സംസ്ഥാനം, ജനസംഖ്യ എന്നിവ മാത്രമായി ചുരുക്കിയിട്ടുണ്ട്, "
            + "കൂടുതലായി ഒന്നും ചേർത്തിട്ടില്ല.",

        "അബ്ദുൽ ഹമീദ് ഹൈദരുൽ മദനിയും അലി ശിഹാബ് അൻസാരി മങ്കടയും വായിച്ച മലയാളം ഖുർആൻ ഓഡിയോ archive.org-ലെ ഒരു "
            + "ഇനത്തിൽ നിന്നാണ്. ആ ഇനത്തിന്റെ രേഖയിൽ ലൈസൻസോ അവകാശങ്ങളോ പറയുന്നില്ല: രണ്ട് പാരായണക്കാരുടെ പേര് "
            + "പറയുന്നു, പുനരുപയോഗത്തിന് ഒരു നിബന്ധനയും നൽകുന്നില്ല. അതിനാൽ ഇരുവരുടെയും പേര് കൊടുക്കുന്നു, "
            + "ഉദ്ധരിക്കാൻ വ്യവസ്ഥകൾ ആ ഇനത്തിൽ ഇല്ല എന്ന് വ്യക്തമായി പറയുന്നു.",

    };

    /** The paragraphs in the language the app is set to; English for every other language. */
    public static String[] paragraphs(boolean malayalam) {
        return malayalam ? ML : EN;
    }
}
