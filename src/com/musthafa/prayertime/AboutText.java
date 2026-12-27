package com.musthafa.prayertime;

/**
 * The long pages that sit behind the About list: what the app does, the privacy policy, the user
 * agreement, and what each permission is for. Each is a list of paragraphs; a paragraph that starts
 * with "# " is a heading. Every paragraph is drawn on its own, so TalkBack reads the page a piece at
 * a time instead of one wall of text.
 *
 * Everything here is written from what this app actually does. When the app changes, this text has
 * to change with it.
 *
 * Every page follows the app's language. The full text is in English and in Malayalam; every other
 * language reads the English text under its own names for the rows and the titles, so no page is
 * ever titled in a language the app is not in.
 */
public class AboutText {

    public static final String ABOUT = "about";
    public static final String PRIVACY = "privacy";
    public static final String TERMS = "terms";
    public static final String PERMISSIONS = "permissions";
    public static final String CREDITS = "credits";

    /** The five page names, one row per language, in the order of Lang.CODES. */
    private static final String[][] TITLES = {
        {"Bu tətbiq nə edir", "Məxfilik siyasəti", "İstifadəçi müqaviləsi", "İcazələr", "Mənbələr və lisenziyalar"},
        {"Apa yang aplikasi ini lakukan", "Kebijakan Privasi", "Perjanjian Pengguna", "Izin yang diminta aplikasi ini", "Sumber dan lisensi"},
        {"Apa yang aplikasi ini lakukan", "Dasar Privasi", "Perjanjian Pengguna", "Kebenaran yang diminta aplikasi ini", "Sumber dan lesen"},
        {"Was diese App tut", "Datenschutzerklärung", "Nutzungsvereinbarung", "Berechtigungen dieser App", "Quellen und Lizenzen"},
        {"What this app does", "Privacy Policy", "User Agreement", "Permissions this app asks for", "Credits and sources"},
        {"Qué hace esta aplicación", "Política de privacidad", "Acuerdo del usuario", "Permisos que pide esta aplicación", "Fuentes y licencias"},
        {"Ce que fait cette application", "Politique de confidentialité", "Contrat d'utilisation", "Autorisations demandées", "Sources et licences"},
        {"Che cosa fa questa app", "Informativa sulla privacy", "Accordo per l'utente", "Autorizzazioni richieste", "Fonti e licenze"},
        {"Programu hii inafanya nini", "Sera ya Faragha", "Makubaliano ya Mtumiaji", "Ruhusa zinazoombwa", "Vyanzo na leseni"},
        {"Wat deze app doet", "Privacybeleid", "Gebruikersovereenkomst", "Machtigingen die deze app vraagt", "Bronnen en licenties"},
        {"Co robi ta aplikacja", "Polityka prywatności", "Umowa użytkownika", "Uprawnienia, o które prosi aplikacja", "Źródła i licencje"},
        {"O que esta aplicação faz", "Política de privacidade", "Acordo do utilizador", "Permissões que a aplicação pede", "Fontes e licenças"},
        {"Waxa ay app-kanu qabato", "Siyaasadda Asturnaanta", "Heshiiska Isticmaalaha", "Oggolaanshaha app-kanu codsado", "Ilo iyo laysanno"},
        {"Ano ang ginagawa ng app na ito", "Patakaran sa Privacy", "Kasunduan sa Gumagamit", "Mga pahintulot na hinihingi", "Mga pinagmulan at lisensya"},
        {"Ứng dụng này làm gì", "Chính sách quyền riêng tư", "Thỏa thuận người dùng", "Quyền ứng dụng yêu cầu", "Nguồn và giấy phép"},
        {"Bu uygulama ne yapar", "Gizlilik Politikası", "Kullanıcı Sözleşmesi", "İstediği izinler", "Kaynaklar ve lisanslar"},
        {"Что делает это приложение", "Политика конфиденциальности", "Пользовательское соглашение", "Разрешения", "Источники и лицензии"},
        {"Що робить цей застосунок", "Політика конфіденційності", "Угода користувача", "Дозволи", "Джерела та ліцензії"},
        {"Бұл қолданба не істейді", "Құпиялық саясаты", "Пайдаланушы келісімі", "Рұқсаттар", "Дереккөздер мен лицензиялар"},
        {"מה האפליקציה הזו עושה", "מדיניות פרטיות", "הסכם משתמש", "הרשאות", "מקורות ורישיונות"},
        {"یہ ایپ کیا کرتی ہے", "رازداری کی پالیسی", "صارف کا معاہدہ", "اجازتیں", "ذرائع اور لائسنس"},
        {"ما يفعله هذا التطبيق", "سياسة الخصوصية", "اتفاقية المستخدم", "الأذونات", "المصادر والتراخيص"},
        {"این برنامه چه می‌کند", "سیاست حریم خصوصی", "توافق‌نامه کاربر", "مجوزها", "منابع و پروانه‌ها"},
        {"यो एपले के गर्छ", "गोपनीयता नीति", "प्रयोगकर्ता सम्झौता", "अनुमतिहरू", "स्रोत र इजाजतपत्र"},
        {"हे अ‍ॅप काय करते", "गोपनीयता धोरण", "वापरकर्ता करार", "परवानग्या", "स्रोत आणि परवाने"},
        {"यह ऐप क्या करता है", "गोपनीयता नीति", "उपयोगकर्ता समझौता", "अनुमतियाँ", "स्रोत और लाइसेंस"},
        {"এই অ্যাপ কী করে", "গোপনীয়তা নীতি", "ব্যবহারকারী চুক্তি", "অনুমতিসমূহ", "উৎস ও লাইসেন্স"},
        {"ਇਹ ਐਪ ਕੀ ਕਰਦੀ ਹੈ", "ਪਰਦੇਦਾਰੀ ਨੀਤੀ", "ਉਪਭੋਗਤਾ ਸਮਝੌਤਾ", "ਇਜਾਜ਼ਤਾਂ", "ਸਰੋਤ ਅਤੇ ਲਾਇਸੈਂਸ"},
        {"આ એપ શું કરે છે", "ગોપનીયતા નીતિ", "વપરાશકર્તા કરાર", "પરવાનગીઓ", "સ્રોત અને લાઇસન્સ"},
        {"இந்த ஆப் என்ன செய்கிறது", "தனியுரிமைக் கொள்கை", "பயனர் ஒப்பந்தம்", "அனுமதிகள்", "மூலங்களும் உரிமங்களும்"},
        {"ఈ యాప్ ఏమి చేస్తుంది", "గోప్యతా విధానం", "వినియోగదారు ఒప్పందం", "అనుమతులు", "మూలాలు మరియు లైసెన్సులు"},
        {"ಈ ಆ್ಯಪ್ ಏನು ಮಾಡುತ್ತದೆ", "ಗೋಪ್ಯತಾ ನೀತಿ", "ಬಳಕೆದಾರ ಒಪ್ಪಂದ", "ಅನುಮತಿಗಳು", "ಮೂಲಗಳು ಮತ್ತು ಪರವಾನಗಿಗಳು"},
        {"ഈ ആപ്പ് എന്തു ചെയ്യുന്നു", "സ്വകാര്യതാ നയം", "ഉപയോക്തൃ കരാർ", "അനുമതികൾ", "സ്രോതസ്സുകളും അനുമതികളും"},
        {"แอปนี้ทำอะไร", "นโยบายความเป็นส่วนตัว", "ข้อตกลงผู้ใช้", "สิทธิ์ที่แอปขอ", "แหล่งที่มาและสัญญาอนุญาต"},
        {"本应用做什么", "隐私政策", "用户协议", "本应用请求的权限", "来源与许可"},
        {"このアプリの機能", "プライバシーポリシー", "利用者契約", "このアプリが求める権限", "出典とライセンス"},
        {"이 앱이 하는 일", "개인정보 처리방침", "사용자 계약", "이 앱이 요청하는 권한", "출처와 라이선스"},
    };

    /** The page name in the language the app is in. */
    public static String title(String which, String code) {
        int i = rowFor(code);
        int col = 0;
        if (PRIVACY.equals(which)) col = 1;
        else if (TERMS.equals(which)) col = 2;
        else if (PERMISSIONS.equals(which)) col = 3;
        else if (CREDITS.equals(which)) col = 4;
        return TITLES[i][col];
    }

    private static int rowFor(String code) {
        for (int i = 0; i < Lang.CODES.length && i < TITLES.length; i++) {
            if (Lang.CODES[i].equals(code)) return i;
        }
        return 4;
    }

    /** True when this language has the whole text; the others read the English text for now. */
    public static boolean hasFullText(String code) {
        return "ml".equals(code) || "en".equals(code);
    }

    public static String[] paragraphs(String which, String code) {
        boolean ml = "ml".equals(code);
        if (PRIVACY.equals(which)) return ml ? PRIVACY_ML : PRIVACY_EN;
        if (TERMS.equals(which)) return ml ? TERMS_ML : TERMS_EN;
        if (PERMISSIONS.equals(which)) return ml ? PERMISSIONS_ML : PERMISSIONS_EN;
        return ml ? ABOUT_ML : ABOUT_EN;
    }

    private static final String[] ABOUT_EN = {
        "# What it is",
        "Accessible Azan Time is a prayer time and adhan app for Android, made for blind and low vision "
            + "users and built to be used with a screen reader alone. Every control is a real button or a "
            + "real list row with a spoken name, one control per row, nothing behind a swipe or a long "
            + "press, and every row tall enough to find with a finger. It works just as well for anyone "
            + "else.",

        "# The prayer times",
        "All five, and sunrise, are worked out on the phone itself from the place you chose, "
            + "using the sun's position for that day. You can choose the calculation method and the Asr "
            + "method, and a twelve or twenty four hour clock. The main screen shows the clock, the next "
            + "prayer, and how long is left until it, for example: Next Asr at 3:45 PM, in 1 hour 12 "
            + "minutes. That line counts down as the time passes and moves to the next prayer by itself.",

        "You can set any prayer's time yourself, by saying it or typing it. A time you set is kept as "
            + "your difference from the calculated time, so it stays where you put it and still moves "
            + "with the place's own drift, day after day, until you set it again.",

        "# The adhan",
        "Each prayer has its own answer: mute, vibration only, or an adhan. If you choose an adhan, you "
            + "choose Sunni or Shia first, then a recording from that list. Every adhan is named by its "
            + "number, Adhan 1, Adhan 2, and so on, and every one can be played before you take it.",

        "There is a volume for the adhan, a length for the vibration, a tick box to vibrate while the "
            + "adhan plays, and a choice of whether the adhan also shows a notification. There is a "
            + "persistent notification that keeps the next prayer and the last prayer in the shade. The "
            + "adhan can be stopped by turning the phone face down, it can be held back during a call, "
            + "and it can be held back while something else is playing. The dua after the adhan can be "
            + "shown and read. Any adhan can be tested at once from the main screen.",

        "# The place",
        "You can find your place by walking through country, then state, then district, then place, "
            + "with India first and the places near you at the top of their district. Or you can let the "
            + "app find it once a day from the network, which you can turn off in Settings.",

        "# What else it carries",
        "A tasbih counter, with a vibration at the round numbers, saved dhikrs that can be opened again "
            + "and carried on, and a count that is written onto the same dhikr when you save it again.",

        "Duas with their Arabic and their meaning, and five dhikrs with their benefits.",

        "The Quran: thirteen reciters, surah by surah, with a sleep timer and a download so a surah "
            + "plays without the internet, and the meaning read out loud in fourteen languages. There is "
            + "also a reader screen that shows one ayah at a time with its meaning.",

        "The ninety nine names of Allah. The adhan of Makkah and Madinah, live.",

        "Reminders of your own, each with a sound chosen from the app or recorded by you.",

        "A check for update that reads the newest release of this app from GitHub, downloads it if you "
            + "say yes, and hands it to Android's own installer.",

        "Thirty seven languages for the app itself, a dark and a light theme, and a log of what the app "
            + "has done that you can save and send if something goes wrong.",

        "# What it does not do",
        "No advertisements, no analytics, no crash reporting, no accounts and no sign in. Nothing about "
            + "you is collected, and nothing is sold or shared. The prayer times are worked out on the "
            + "phone and need no network at all. The Privacy Policy, two rows down in this list, says "
            + "exactly what leaves the phone and when.",
    };

    private static final String[] PRIVACY_EN = {
        "# The short version",
        "This app has no account, no sign in and no profile. It does not collect information about you. "
            + "It keeps what it needs to work on your own phone, and it uses the network only for the "
            + "four things listed below.",

        "# What is kept on your phone",
        "These are kept in the app's own private storage, which other apps cannot read:",

        "The place you chose, with its coordinates, and the times worked out for it. Any prayer time "
            + "you set yourself, and your difference from the calculated time.",

        "Your choices: the sound for each prayer, the adhan volume, the vibration length, whether the "
            + "phone vibrates with the adhan, whether a notification is shown, the persistent "
            + "notification, the calculation and Asr methods, the clock format, the theme, the language, "
            + "and the two quiet options.",

        "Your own content: saved dhikrs and their counts, reminders and their sounds, any adhan or sound "
            + "file you added from the phone or recorded, and the duas and dhikr you have opened.",

        "A log of what the app has done, kept to help if something goes wrong. It stays on the phone "
            + "unless you press Save log and send it yourself.",

        "Uninstalling the app deletes all of it. Nothing above is copied anywhere else by the app.",

        "# What leaves the phone, and when",
        "Only these, and only when they are needed:",

        "The update check. When you press Check for update, the app asks GitHub for the newest release of "
            + "this app, at api.github.com, from its own repository, "
            + "muhammedmusthafarvedappal/Accessible-azan-time. That request carries nothing about you "
            + "beyond what any web request carries, your network address. Nothing is sent when you do "
            + "not press it.",

        "The daily place lookup. If automatic location is on, the app asks ipapi.co once a day where the "
            + "phone is, and that service sees your network address, which is how it answers. The answer "
            + "is used to pick the nearest place from a list built into the app. Nothing else is sent. "
            + "You can turn this off in Settings, and the app then uses only the place you chose.",

        "The Quran and its meanings. When you play or download a recitation, the app asks the reciter's "
            + "server at mp3quran.net, or everyayah.com for ayah by ayah audio. When you play or read a "
            + "translation, it asks quranenc.com for the text and d.quranenc.com for the audio, "
            + "archive.org for the Malayalam audio, and cdn.jsdelivr.net for the text of seven other "
            + "translations. These servers see your network address and which surah you asked for, as any "
            + "download does.",

        "The live streams. When you open Makkah or Madinah live, the app connects to the stream at "
            + "m.live.net.sa or cdn-globecast.akamaized.net.",

        "Links you press. The GitHub, Telegram and email rows in this About page open your browser, the "
            + "Telegram app or your mail app. What happens then is up to those apps.",

        "# What is never done",
        "No advertisements, and no advertising identifier is read.",

        "No analytics, no usage tracking, no crash reporting and no profiling.",

        "No access to your contacts, your messages, your photos, your files or your calendar. The app "
            + "asks for no such permission.",

        "No location history. The app keeps the one place you chose, not a record of where you have been.",

        "Nothing is sold, rented or shared with anyone. There is no third party in this app that "
            + "receives your information.",

        "# Your control",
        "Automatic location can be turned off in Settings, and the app then never asks ipapi.co "
            + "anything. The update check runs only when you press it. The log leaves the phone only if "
            + "you send it. Uninstalling the app removes everything it kept.",

        "# Children",
        "The app collects nothing from anyone, children included, and has no accounts, no chat and no "
            + "purchases.",

        "# Changes to this policy",
        "If a future version of the app uses the network in a new way, this page is changed in the same "
            + "version, and the new text is what applies from the moment you install it.",

        "# Contact",
        "Questions about this policy go to the developer, Muhammed Musthafa R V, at "
            + "muhammedmuthu888@gmail.com, or through the Telegram row in this About page.",
    };

    private static final String[] TERMS_EN = {
        "# What this agreement is",
        "This is an agreement between you and the developer of this app, Muhammed Musthafa R V, "
            + "Edappal, Kerala, India. By using the app you accept it. If you do not accept it, please do "
            + "not use the app.",

        "# The prayer times are worked out, not announced",
        "The app calculates the prayer times from the sun's position for the place and the methods you "
            + "chose. It is not an official source and it does not speak for any mosque, authority or "
            + "scholar. Calculated times can differ from your mosque's by a minute or two, and different "
            + "methods give different times. Please check your times against your mosque or your local "
            + "authority, and set any prayer yourself if you need to. The app lets you.",

        "Times can also be wrong because of the phone rather than the app: a wrong place, a wrong "
            + "method, a wrong clock, or a battery setting that stops alarms. Please keep the phone's "
            + "clock right, and allow the app to run in the background if your phone offers to stop it.",

        "# The adhan and the other audio",
        "The adhan recordings, the Quran recitations, the translations of the meaning read out loud, the "
            + "chimes and the beeps belong to the people who made them, not to this app. They are here "
            + "with credit to them, for listening in this app. They are not yours to redistribute, sell "
            + "or use in another app, and this agreement gives you no rights over them.",

        "# The Quran text and the translations",
        "The translations in this app are translations of the "
            + "meanings, made by their translators and published by their publishers, and they are not "
            + "the Quran. The app changes none of their words and names each source where the text "
            + "is used. The sources and their conditions are listed on the Credits page, which is the "
            + "other row in this About list.",

        "# The app's own code",
        "The app's own code is open source under the GNU General Public License, version 2: anyone may "
            + "use it, study it, change it and share it, and anyone who shares a changed version must "
            + "share their changes under the same licence. That licence covers the code only, not the "
            + "audio.",

        "# Updates",
        "The app can read the newest release from GitHub, download it, and hand it to Android's "
            + "installer. It installs only if you say yes, and only over this same app, because an update "
            + "must be signed with the same key. An update can change how the app works and can change "
            + "this agreement and the Privacy Policy, and the version you install carries the current "
            + "text of both.",

        "# No warranty",
        "The app is given as it is, without warranty of any kind. The developer does not promise that it "
            + "will be free of faults, that the times will match your mosque, that an alarm will always "
            + "sound, or that it will work on every phone. To the extent the law allows, the developer is "
            + "not liable for any loss arising from using the app, including a missed prayer, a missed "
            + "alarm or a wrong time.",

        "# Cost and accounts",
        "The app is free. There is no account, no subscription and no purchase inside it.",

        "# Changes to this agreement",
        "This agreement may change with a new version of the app. The text in the version you are using "
            + "is the one that applies to you.",

        "# Contact",
        "Questions about this agreement go to Muhammed Musthafa R V at muhammedmuthu888@gmail.com.",
    };

    private static final String[] PERMISSIONS_EN = {
        "# Why the app asks",
        "Android asks you to allow each of these the first time it is needed, and you can refuse any of "
            + "them. Each is used for the one thing written here, and for nothing else.",

        "# Internet, and network state",
        "Internet lets the app reach GitHub for an update you asked for, ipapi.co for the daily place if "
            + "you left automatic location on, and the Quran, translation and live stream servers for what "
            + "you play or download. Network state lets it tell whether there is a connection before it "
            + "tries. The prayer times themselves need no network.",

        "# Vibrate",
        "Vibrates the phone for the vibration choice of a prayer, for vibrate while the adhan plays, and "
            + "for the round numbers when you count a dhikr.",

        "# Phone state",
        "Reads only whether a call is happening, so the adhan can be held back during a call if you "
            + "asked for that. It reads no number, no contact and no call history, and it is asked for "
            + "only when you turn that option on.",

        "# Record audio",
        "Records only while you are recording a sound of your own, an adhan or a reminder sound. It "
            + "records nothing at any other time, and what it records stays on your phone.",

        "# Keep the phone awake",
        "Holds the phone awake while the adhan is playing, so it is not cut off when the screen turns "
            + "off. It is used for nothing else.",

        "# Start at boot",
        "Lets the app set the day's alarms again after the phone is restarted, so a prayer is not missed "
            + "because the phone was switched off.",

        "# Notifications",
        "Shows the adhan notification, the notification choice of a prayer, the persistent notification "
            + "if you turn it on, and the update download's progress. Without it, the app can still play "
            + "the adhan but cannot show you anything in the shade.",

        "# Exact alarms",
        "Lets the adhan ring at the minute the prayer begins rather than whenever the phone next wakes "
            + "up. Without it, Android may delay an alarm by several minutes.",

        "# Run in the foreground, and play media",
        "Keeps the adhan playing to its end with a notification you can see and stop, even if you leave "
            + "the app. It is used only while a sound is playing.",

        "# Install packages",
        "Lets the app hand an update it downloaded to Android's own installer. The install happens only "
            + "if you press install in Android's screen. The app cannot install anything by itself, and "
            + "it downloads only from this app's own GitHub releases.",
    };

    private static final String[] ABOUT_ML = {
        "# ഈ ആപ്പ് എന്താണ് ",

        "ആക്സസിബിൾ അദാൻ ടൈം ആൻഡ്രോയിഡിനുള്ള നമസ്കാര സമയ ആപ്പ് ആണ്. കാഴ്ച പരിമിതിയുള്ളവർക്കായി, "
            + "സ്ക്രീൻ റീഡർ മാത്രം കൊണ്ട് ഉപയോഗിക്കാൻ വിധത്തിൽ ഉണ്ടാക്കിയത്. ഓരോ കൺട്രോളും പേര് "
            + "വായിക്കുന്ന യഥാർത്ഥ ബട്ടണോ ലിസ്റ്റ് വരിയോ ആണ്, ഓരോ വരിയിലും ഒരു കൺട്രോൾ മാത്രം, "
            + "സ്വൈപ്പിലും ലോംഗ് പ്രസ്സിലും ഒന്നും ഒളിപ്പിച്ചിട്ടില്ല, ഓരോ വരിയും വിരൽ വയ്ക്കാൻ "
            + "എളുപ്പമുള്ള ഉയരമുണ്ട്. മറ്റാർക്കും ഇത് അതേപോലെ ഉപയോഗിക്കാം. ",

        "# നമസ്കാര സമയങ്ങൾ ",

        "അവയും സൂര്യോദയവും ഫോണിൽ തന്നെ, നിങ്ങൾ തിരഞ്ഞെടുത്ത സ്ഥലത്തെ സൂര്യന്റെ "
            + "സ്ഥാനത്തിൽ നിന്ന് കണക്കാക്കുന്നു. കണക്കുകൂട്ടൽ രീതിയും അസർ രീതിയും തിരഞ്ഞെടുക്കാം, "
            + "പന്ത്രണ്ടോ ഇരുപത്തിനാലോ മണിക്കൂർ ക്ലോക്ക് തിരഞ്ഞെടുക്കാം. പ്രധാന സ്ക്രീനിൽ ക്ലോക്ക്, "
            + "അടുത്ത നമസ്കാരം, അതിന് എത്ര സമയം ബാക്കിയുണ്ട് എന്നിവ കാണാം: ഉദാഹരണത്തിന് അസർ 3:45 PM, ഇനി "
            + "1 മണിക്കൂർ 12 മിനിറ്റ്. ആ വരി സമയം കഴിയുമ്പോൾ തന്നെ കുറഞ്ഞുവരും, ഒരു നമസ്കാരം കഴിഞ്ഞാൽ "
            + "അടുത്തതിലേക്ക് മാറും. ",

        "ഏത് നമസ്കാരത്തിന്റെയും സമയം നിങ്ങൾക്ക് പറഞ്ഞോ എഴുതിയോ സെറ്റ് ചെയ്യാം. നിങ്ങൾ സെറ്റ് "
            + "ചെയ്യുന്ന സമയം കണക്കാക്കിയ സമയവുമായുള്ള വ്യത്യാസമായി സൂക്ഷിക്കുന്നു, അതിനാൽ അത് നിങ്ങൾ "
            + "വച്ചിടത്ത് തന്നെ നിൽക്കും, സ്ഥലത്തിന്റെ സമയങ്ങൾ മാറുന്നതിനൊപ്പം ദിവസേന അല്പം മാറുകയും "
            + "ചെയ്യും, നിങ്ങൾ വീണ്ടും സെറ്റ് ചെയ്യുന്നതുവരെ. ",

        "# അദാൻ ",

        "ഓരോ നമസ്കാരത്തിനും സ്വന്തം തിരഞ്ഞെടുപ്പ് ഉണ്ട്: മ്യൂട്ട്, വൈബ്രേഷൻ മാത്രം, അല്ലെങ്കിൽ "
            + "അദാൻ. അദാൻ തിരഞ്ഞെടുത്താൽ ആദ്യം സുന്നി അല്ലെങ്കിൽ ഷിയ, പിന്നെ ആ ലിസ്റ്റിലെ ഒരു "
            + "റെക്കോർഡിംഗ്. ഓരോ അദാനും അതിന്റെ നമ്പർ കൊണ്ടാണ് അറിയപ്പെടുന്നത്: അദാൻ 1, അദാൻ 2, അങ്ങനെ. "
            + "എടുക്കുന്നതിന് മുൻപ് ഓരോന്നും കേട്ട് നോക്കാം. ",

        "അദാന്റെ വോളിയം, വൈബ്രേഷന്റെ ദൈർഘ്യം, അദാൻ കേൾക്കുമ്പോൾ വൈബ്രേറ്റ് ചെയ്യണോ എന്നതിനുള്ള "
            + "ടിക്ക് ബോക്സ്, അദാനോടൊപ്പം നോട്ടിഫിക്കേഷൻ വേണോ എന്നത്, അടുത്ത നമസ്കാരവും കഴിഞ്ഞ നമസ്കാരവും "
            + "ഷേഡിൽ കാണിക്കുന്ന സ്ഥിരം നോട്ടിഫിക്കേഷൻ എന്നിവ ഉണ്ട്. ഫോൺ കമിഴ്ത്തിവച്ചാൽ അദാൻ നിൽക്കും, "
            + "കോൾ വരുമ്പോൾ അദാൻ മാറ്റിവയ്ക്കാം, മറ്റെന്തെങ്കിലും കേൾക്കുമ്പോൾ അദാൻ മാറ്റിവയ്ക്കാം. അദാന് "
            + "ശേഷമുള്ള ദുആ കാണാനും വായിക്കാനും കഴിയും. ഏത് അദാനും പ്രധാന സ്ക്രീനിൽ നിന്ന് ഉടൻ "
            + "പരീക്ഷിക്കാം. ",

        "# സ്ഥലം ",

        "രാജ്യം, സംസ്ഥാനം, ജില്ല, സ്ഥലം എന്ന ക്രമത്തിൽ നടന്ന് നിങ്ങളുടെ സ്ഥലം കണ്ടെത്താം. ഇന്ത്യ "
            + "ആദ്യം, നിങ്ങളുടെ ജില്ലയിലെ അടുത്ത സ്ഥലങ്ങൾ ആ ജില്ലയുടെ മുകളിൽ. അല്ലെങ്കിൽ ദിവസത്തിൽ "
            + "ഒരിക്കൽ നെറ്റ്വർക്കിൽ നിന്ന് സ്ഥലം കണ്ടെത്താൻ അനുവദിക്കാം; അത് സെറ്റിംഗ്സിൽ ഓഫ് ചെയ്യാം. ",

        "# മറ്റെന്തെല്ലാം ഉണ്ട് ",

        "തസ്ബീഹ് കൗണ്ടർ: വട്ടത്തിലുള്ള സംഖ്യകളിൽ വൈബ്രേഷൻ, സേവ് ചെയ്ത ദിക്ർ വീണ്ടും തുറന്ന് തുടരാം, "
            + "വീണ്ടും സേവ് ചെയ്യുമ്പോൾ അതേ ദിക്ർ ആണ് പുതുക്കുന്നത്. ",

        "അറബിയും അർത്ഥവുമുള്ള ദുആകൾ, ഗുണങ്ങളോടെ അഞ്ച് ദിക്ർ. ",

        "ഖുർആൻ: പതിമൂന്ന് ഖാരികൾ, സൂറത്ത് സൂറത്തായി, സ്ലീപ്പ് ടൈമറും ഇന്റർനെറ്റ് ഇല്ലാതെ "
            + "കേൾക്കാനുള്ള ഡൗൺലോഡും, പതിനാല് ഭാഷകളിൽ അർത്ഥങ്ങളുടെ വിവർത്തനം കേൾക്കാനും കഴിയും. ഓരോ "
            + "ആയത്തും അർത്ഥത്തോടെ കാണിക്കുന്ന റീഡർ സ്ക്രീനും ഉണ്ട്. ",

        "അല്ലാഹുവിന്റെ തൊണ്ണൂറ്റിയൊമ്പത് നാമങ്ങൾ. മക്കയുടെയും മദീനയുടെയും ലൈവ് അദാൻ. ",

        "നിങ്ങളുടെ സ്വന്തം ഓർമ്മപ്പെടുത്തലുകൾ, ഓരോന്നിനും ആപ്പിലെ ശബ്ദമോ നിങ്ങൾ റെക്കോർഡ് ചെയ്തതോ. ",

        "അപ്ഡേറ്റ് പരിശോധന: GitHub-ൽ നിന്ന് പുതിയ പതിപ്പ് വായിക്കും, നിങ്ങൾ സമ്മതിച്ചാൽ ഡൗൺലോഡ് "
            + "ചെയ്ത് ആൻഡ്രോയിഡിന്റെ ഇൻസ്റ്റാളറിൽ ഏൽപ്പിക്കും. ",

        "ആപ്പിന് മുപ്പത്തിയേഴ് ഭാഷകൾ, ഇരുണ്ടതും വെളുത്തതുമായ തീം, എന്തെങ്കിലും കുഴപ്പമുണ്ടെങ്കിൽ "
            + "സേവ് ചെയ്ത് അയക്കാവുന്ന ഒരു ലോഗ്. ",

        "# ഇത് ചെയ്യുന്നില്ല ",

        "പരസ്യങ്ങളില്ല, അനലിറ്റിക്സില്ല, ക്രാഷ് റിപ്പോർട്ടിംഗില്ല, അക്കൗണ്ടുകളില്ല, സൈൻ ഇൻ ഇല്ല. "
            + "നിങ്ങളെക്കുറിച്ച് ഒന്നും ശേഖരിക്കുന്നില്ല, ഒന്നും വിൽക്കുന്നില്ല, പങ്കുവയ്ക്കുന്നില്ല. "
            + "നമസ്കാര സമയങ്ങൾ ഫോണിൽ തന്നെ കണക്കാക്കുന്നു, അതിന് നെറ്റ്വർക്ക് വേണ്ട. ഫോണിൽ നിന്ന് "
            + "എന്തെല്ലാം പുറത്തുപോകുന്നു എന്നത് ഈ ലിസ്റ്റിലെ സ്വകാര്യതാ നയം കൃത്യമായി പറയുന്നു. ",
    };

    private static final String[] PRIVACY_ML = {
        "# ചുരുക്കം ",

        "ഈ ആപ്പിന് അക്കൗണ്ടില്ല, സൈൻ ഇൻ ഇല്ല, പ്രൊഫൈൽ ഇല്ല. നിങ്ങളെക്കുറിച്ചുള്ള വിവരങ്ങൾ ഇത് "
            + "ശേഖരിക്കുന്നില്ല. പ്രവർത്തിക്കാൻ വേണ്ടത് നിങ്ങളുടെ ഫോണിൽ തന്നെ സൂക്ഷിക്കുന്നു, താഴെ "
            + "പറയുന്ന നാല് കാര്യങ്ങൾക്ക് മാത്രമാണ് നെറ്റ്വർക്ക് ഉപയോഗിക്കുന്നത്. ",

        "# ഫോണിൽ സൂക്ഷിക്കുന്നത് ",

        "ഇവ ആപ്പിന്റെ സ്വന്തം സ്വകാര്യ സ്റ്റോറേജിൽ ആണ്, മറ്റ് ആപ്പുകൾക്ക് വായിക്കാൻ കഴിയില്ല: ",

        "നിങ്ങൾ തിരഞ്ഞെടുത്ത സ്ഥലവും അതിന്റെ കോർഡിനേറ്റുകളും, അതിന് കണക്കാക്കിയ സമയങ്ങളും. നിങ്ങൾ "
            + "സ്വയം സെറ്റ് ചെയ്ത സമയവും കണക്കിൽ നിന്നുള്ള വ്യത്യാസവും. ",

        "നിങ്ങളുടെ തിരഞ്ഞെടുപ്പുകൾ: ഓരോ നമസ്കാരത്തിന്റെയും ശബ്ദം, അദാന്റെ വോളിയം, വൈബ്രേഷന്റെ "
            + "ദൈർഘ്യം, അദാനോടൊപ്പം വൈബ്രേഷൻ വേണോ, നോട്ടിഫിക്കേഷൻ വേണോ, സ്ഥിരം നോട്ടിഫിക്കേഷൻ, "
            + "കണക്കുകൂട്ടൽ രീതിയും അസർ രീതിയും, ക്ലോക്ക് രീതി, തീം, ഭാഷ, രണ്ട് നിശ്ശബ്ദ ഓപ്ഷനുകൾ. ",

        "നിങ്ങളുടെ സ്വന്തം ഉള്ളടക്കം: സേവ് ചെയ്ത ദിക്ർ ഉം അവയുടെ എണ്ണവും, ഓർമ്മപ്പെടുത്തലുകളും "
            + "അവയുടെ ശബ്ദങ്ങളും, നിങ്ങൾ ചേർത്തതോ റെക്കോർഡ് ചെയ്തതോ ആയ അദാൻ ഫയലുകൾ, നിങ്ങൾ തുറന്ന ദുആകളും "
            + "ദിക്ർ ഉം. ",

        "എന്തെങ്കിലും കുഴപ്പമുണ്ടെങ്കിൽ സഹായത്തിനായി സൂക്ഷിക്കുന്ന ഒരു ലോഗ്. നിങ്ങൾ സേവ് ചെയ്ത് "
            + "അയക്കുന്നില്ലെങ്കിൽ അത് ഫോണിൽ തന്നെ നിൽക്കും. ",

        "ആപ്പ് അൺഇൻസ്റ്റാൾ ചെയ്താൽ ഇവയെല്ലാം പോകും. മേൽപ്പറഞ്ഞ ഒന്നും ആപ്പ് മറ്റെങ്ങോട്ടും "
            + "പകർത്തുന്നില്ല. ",

        "# എന്തെല്ലാം പുറത്തുപോകുന്നു, എപ്പോൾ ",

        "ഇവ മാത്രം, ആവശ്യമുള്ളപ്പോൾ: ",

        "അപ്ഡേറ്റ് പരിശോധന. നിങ്ങൾ അപ്ഡേറ്റ് പരിശോധിക്കുക അമർത്തുമ്പോൾ, ഈ ആപ്പിന്റെ ഏറ്റവും പുതിയ "
            + "റിലീസ് GitHub-ൽ നിന്ന്, api.github.com-ൽ, ആപ്പിന്റെ സ്വന്തം റിപോസിറ്ററിയായ "
            + "muhammedmusthafarvedappal/Accessible-azan-time-ൽ നിന്ന് വായിക്കുന്നു. ഏതൊരു വെബ് "
            + "അഭ്യർത്ഥനയും കൊണ്ടുപോകുന്ന നിങ്ങളുടെ നെറ്റ്വർക്ക് വിലാസം അല്ലാതെ മറ്റൊന്നും അതിൽ "
            + "പോകുന്നില്ല. നിങ്ങൾ അമർത്തിയില്ലെങ്കിൽ ഒന്നും അയക്കുന്നില്ല. ",

        "ദിവസേനയുള്ള സ്ഥലം നോക്കൽ. ഓട്ടോമാറ്റിക് ലൊക്കേഷൻ ഓണാണെങ്കിൽ, ദിവസത്തിൽ ഒരിക്കൽ "
            + "ipapi.co-യോട് ഫോൺ എവിടെയാണെന്ന് ചോദിക്കുന്നു; ആ സേവനം നിങ്ങളുടെ നെറ്റ്വർക്ക് വിലാസം "
            + "കാണുന്നു, അതിൽ നിന്നാണ് ഉത്തരം നൽകുന്നത്. ആ ഉത്തരം ഉപയോഗിച്ച് ആപ്പിൽ ഉള്ള ലിസ്റ്റിൽ നിന്ന് "
            + "അടുത്ത സ്ഥലം തിരഞ്ഞെടുക്കുന്നു. മറ്റൊന്നും അയക്കുന്നില്ല. ഇത് സെറ്റിംഗ്സിൽ ഓഫ് ചെയ്യാം; "
            + "അപ്പോൾ നിങ്ങൾ തിരഞ്ഞെടുത്ത സ്ഥലം മാത്രം ഉപയോഗിക്കും. ",

        "ഖുർആനും അതിന്റെ അർത്ഥങ്ങളും. ഒരു പാരായണം കേൾക്കുമ്പോഴോ ഡൗൺലോഡ് ചെയ്യുമ്പോഴോ ഖാരിയുടെ "
            + "സെർവറിനോട്, mp3quran.net-ലോ ആയത്ത് തിരിച്ചുള്ള ശബ്ദത്തിന് everyayah.com-ലോ ചോദിക്കുന്നു. "
            + "വിവർത്തനം കേൾക്കുമ്പോഴോ വായിക്കുമ്പോഴോ quranenc.com-ൽ നിന്ന് എഴുത്തും d.quranenc.com-ൽ "
            + "നിന്ന് ശബ്ദവും, മലയാളം ശബ്ദത്തിന് archive.org-ൽ നിന്നും, മറ്റ് ഏഴ് വിവർത്തനങ്ങളുടെ "
            + "എഴുത്തിന് cdn.jsdelivr.net-ൽ നിന്നും എടുക്കുന്നു. ഈ സെർവറുകൾ നിങ്ങളുടെ നെറ്റ്വർക്ക് "
            + "വിലാസവും നിങ്ങൾ ചോദിച്ച സൂറത്തും കാണുന്നു, ഏതൊരു ഡൗൺലോഡും പോലെ. ",

        "ലൈവ് സ്ട്രീമുകൾ. മക്കയോ മദീനയോ ലൈവ് തുറക്കുമ്പോൾ m.live.net.sa അല്ലെങ്കിൽ "
            + "cdn-globecast.akamaized.net-ലേക്ക് ബന്ധിപ്പിക്കുന്നു. ",

        "നിങ്ങൾ അമർത്തുന്ന കണ്ണികൾ. ഈ പേജിലെ GitHub, Telegram, ഇമെയിൽ വരികൾ നിങ്ങളുടെ ബ്രൗസറോ "
            + "Telegram ആപ്പോ മെയിൽ ആപ്പോ തുറക്കും. അതിന് ശേഷം നടക്കുന്നത് ആ ആപ്പുകളുടെ കാര്യമാണ്. ",

        "# ഒരിക്കലും ചെയ്യാത്തത് ",

        "പരസ്യങ്ങളില്ല, പരസ്യ ഐഡന്റിഫയർ വായിക്കുന്നുമില്ല. ",

        "അനലിറ്റിക്സില്ല, ഉപയോഗം ട്രാക്ക് ചെയ്യുന്നില്ല, ക്രാഷ് റിപ്പോർട്ടിംഗില്ല, പ്രൊഫൈലിംഗില്ല. ",

        "നിങ്ങളുടെ കോൺടാക്റ്റുകൾ, സന്ദേശങ്ങൾ, ഫോട്ടോകൾ, ഫയലുകൾ, കലണ്ടർ എന്നിവയിലേക്ക് പ്രവേശനമില്ല. "
            + "അതിനുള്ള അനുമതി ആപ്പ് ചോദിക്കുന്നുമില്ല. ",

        "സ്ഥലത്തിന്റെ ചരിത്രമില്ല. നിങ്ങൾ തിരഞ്ഞെടുത്ത ഒരു സ്ഥലം മാത്രമാണ് സൂക്ഷിക്കുന്നത്, നിങ്ങൾ "
            + "എവിടെയൊക്കെ പോയി എന്നതല്ല. ",

        "ഒന്നും വിൽക്കുന്നില്ല, വാടകയ്ക്ക് നൽകുന്നില്ല, ആരുമായും പങ്കുവയ്ക്കുന്നില്ല. നിങ്ങളുടെ "
            + "വിവരങ്ങൾ സ്വീകരിക്കുന്ന മൂന്നാം കക്ഷി ഈ ആപ്പിൽ ഇല്ല. ",

        "# നിങ്ങളുടെ നിയന്ത്രണം ",

        "ഓട്ടോമാറ്റിക് ലൊക്കേഷൻ സെറ്റിംഗ്സിൽ ഓഫ് ചെയ്യാം; അപ്പോൾ ആപ്പ് ipapi.co-യോട് ഒന്നും "
            + "ചോദിക്കില്ല. അപ്ഡേറ്റ് പരിശോധന നിങ്ങൾ അമർത്തുമ്പോൾ മാത്രം. ലോഗ് നിങ്ങൾ അയച്ചാൽ മാത്രമേ "
            + "ഫോണിൽ നിന്ന് പുറത്തുപോകൂ. അൺഇൻസ്റ്റാൾ ചെയ്താൽ ആപ്പ് സൂക്ഷിച്ചതെല്ലാം പോകും. ",

        "# കുട്ടികൾ ",

        "ആരിൽ നിന്നും, കുട്ടികളിൽ നിന്നും പോലും, ഒന്നും ശേഖരിക്കുന്നില്ല. അക്കൗണ്ടുകളോ ചാറ്റോ "
            + "വാങ്ങലുകളോ ഇല്ല. ",

        "# ഈ നയത്തിലെ മാറ്റങ്ങൾ ",

        "ഭാവിയിലെ ഒരു പതിപ്പ് നെറ്റ്വർക്ക് പുതിയ രീതിയിൽ ഉപയോഗിച്ചാൽ, ഈ പേജ് അതേ പതിപ്പിൽ തന്നെ "
            + "മാറ്റും; നിങ്ങൾ ഇൻസ്റ്റാൾ ചെയ്യുന്ന പതിപ്പിലെ എഴുത്താണ് അപ്പോൾ ബാധകമാകുന്നത്. ",

        "# ബന്ധപ്പെടാൻ ",

        "ഈ നയത്തെക്കുറിച്ചുള്ള ചോദ്യങ്ങൾ ഡെവലപ്പർ മുഹമ്മദ് മുസ്തഫ ആർ വി യോട്, "
            + "muhammedmuthu888@gmail.com-ൽ, അല്ലെങ്കിൽ ഈ പേജിലെ Telegram വരി വഴി ചോദിക്കാം. ",
    };

    private static final String[] TERMS_ML = {
        "# ഈ കരാർ എന്താണ് ",

        "ഇത് നിങ്ങളും ഈ ആപ്പിന്റെ ഡെവലപ്പർ മുഹമ്മദ് മുസ്തഫ ആർ വി, എടപ്പാൾ, കേരളം, ഇന്ത്യ "
            + "എന്നിവർക്കിടയിലുള്ളതാണ്. ആപ്പ് ഉപയോഗിക്കുന്നതിലൂടെ നിങ്ങൾ ഇത് സ്വീകരിക്കുന്നു. "
            + "സ്വീകരിക്കുന്നില്ലെങ്കിൽ ആപ്പ് ഉപയോഗിക്കരുത്. ",

        "# നമസ്കാര സമയങ്ങൾ കണക്കാക്കുന്നതാണ്, പ്രഖ്യാപിക്കുന്നതല്ല ",

        "നിങ്ങൾ തിരഞ്ഞെടുത്ത സ്ഥലത്തെയും രീതിയെയും അടിസ്ഥാനമാക്കി സൂര്യന്റെ സ്ഥാനത്തിൽ നിന്ന് ആപ്പ് "
            + "സമയങ്ങൾ കണക്കാക്കുന്നു. ഇത് ഔദ്യോഗിക സ്രോതസ്സല്ല, ഒരു പള്ളിയെയോ അധികാരിയെയോ "
            + "പ്രതിനിധീകരിക്കുന്നുമില്ല. കണക്കാക്കിയ സമയങ്ങൾ നിങ്ങളുടെ പള്ളിയുടേതിൽ നിന്ന് ഒന്നോ രണ്ടോ "
            + "മിനിറ്റ് വ്യത്യാസപ്പെടാം, രീതികൾ വ്യത്യസ്തമായാൽ സമയവും വ്യത്യസ്തമാകും. നിങ്ങളുടെ പള്ളിയോ "
            + "പ്രാദേശിക അധികാരിയോ ആയി ഒത്തുനോക്കുക, ആവശ്യമെങ്കിൽ ഏത് നമസ്കാരത്തിന്റെയും സമയം സ്വയം "
            + "സെറ്റ് ചെയ്യുക. ആപ്പ് അതിന് അനുവദിക്കുന്നു. ",

        "ആപ്പിന് പുറത്തുള്ള കാരണങ്ങളാലും സമയം തെറ്റാം: തെറ്റായ സ്ഥലം, തെറ്റായ രീതി, തെറ്റായ "
            + "ക്ലോക്ക്, അലാറം നിർത്തുന്ന ബാറ്ററി ക്രമീകരണം. ഫോണിന്റെ ക്ലോക്ക് ശരിയായി സൂക്ഷിക്കുക, ഫോൺ "
            + "ആപ്പ് പിന്നിൽ നിർത്താൻ വാഗ്ദാനം ചെയ്താൽ അനുവദിക്കുക. ",

        "# അദാനും മറ്റ് ശബ്ദങ്ങളും ",

        "അദാൻ റെക്കോർഡിംഗുകൾ, ഖുർആൻ പാരായണങ്ങൾ, അർത്ഥങ്ങളുടെ വിവർത്തനങ്ങൾ കേൾക്കുന്ന ശബ്ദം, ചൈമുകൾ, "
            + "ബീപ്പുകൾ എന്നിവ ഉണ്ടാക്കിയവരുടേതാണ്, ഈ ആപ്പിന്റേതല്ല. അവരുടെ പേരോടെ, ഈ ആപ്പിൽ കേൾക്കാൻ "
            + "മാത്രമാണ് ഇവിടെ ഉള്ളത്. അവ വീണ്ടും വിതരണം ചെയ്യാനോ വിൽക്കാനോ മറ്റൊരു ആപ്പിൽ ഉപയോഗിക്കാനോ "
            + "നിങ്ങൾക്ക് അവകാശമില്ല; ഈ കരാർ അവയുടെ മേൽ നിങ്ങൾക്ക് ഒരു അവകാശവും നൽകുന്നില്ല. ",

        "# ഖുർആൻ എഴുത്തും വിവർത്തനങ്ങളും ",

        "ഈ ആപ്പിലെ വിവർത്തനങ്ങൾ അർത്ഥങ്ങളുടെ "
            + "വിവർത്തനങ്ങളാണ്, അവയുടെ വിവർത്തകരും പ്രസാധകരും ഉണ്ടാക്കിയത്; അവ ഖുർആൻ തന്നെയല്ല. ആപ്പ് "
            + "അവരുടെ വാക്കുകളിൽ ഒന്നും മാറ്റുന്നില്ല, എഴുത്ത് എടുക്കുന്ന ഇടത്ത് ഓരോ സ്രോതസ്സിന്റെയും "
            + "പേര് പറയുന്നു. സ്രോതസ്സുകളും അവയുടെ വ്യവസ്ഥകളും ഈ ലിസ്റ്റിലെ സ്രോതസ്സുകളും അനുമതികളും എന്ന "
            + "പേജിൽ ഉണ്ട്. ",

        "# ആപ്പിന്റെ സ്വന്തം കോഡ് ",

        "ആപ്പിന്റെ സ്വന്തം കോഡ് ഗ്നു ജനറൽ പബ്ലിക് ലൈസൻസ് പതിപ്പ് 2 പ്രകാരം ഓപ്പൺ സോഴ്സ് ആണ്: "
            + "ആർക്കും ഉപയോഗിക്കാം, പഠിക്കാം, മാറ്റാം, പങ്കുവയ്ക്കാം; മാറ്റിയ പതിപ്പ് പങ്കുവയ്ക്കുന്നയാൾ "
            + "അതേ ലൈസൻസിൽ തന്നെ മാറ്റങ്ങളും പങ്കുവയ്ക്കണം. ആ ലൈസൻസ് കോഡിന് മാത്രമാണ്, ശബ്ദത്തിനല്ല. ",

        "# അപ്ഡേറ്റുകൾ ",

        "ഏറ്റവും പുതിയ റിലീസ് GitHub-ൽ നിന്ന് വായിക്കാം, ഡൗൺലോഡ് ചെയ്യാം, ആൻഡ്രോയിഡിന്റെ "
            + "ഇൻസ്റ്റാളറിൽ ഏൽപ്പിക്കാം. നിങ്ങൾ സമ്മതിച്ചാൽ മാത്രമേ ഇൻസ്റ്റാൾ ആകൂ, അതും ഇതേ ആപ്പിന് മേലെ "
            + "മാത്രം, കാരണം അപ്ഡേറ്റ് ഒരേ കീ കൊണ്ട് ഒപ്പിട്ടതായിരിക്കണം. ഒരു അപ്ഡേറ്റ് ആപ്പിന്റെ "
            + "പ്രവർത്തനവും ഈ കരാറും സ്വകാര്യതാ നയവും മാറ്റാം; നിങ്ങൾ ഇൻസ്റ്റാൾ ചെയ്യുന്ന പതിപ്പിലെ "
            + "എഴുത്താണ് അപ്പോൾ ബാധകം. ",

        "# യാതൊരു ഉറപ്പുമില്ല ",

        "ആപ്പ് ഉള്ളതുപോലെ നൽകുന്നു, ഒരു ഉറപ്പുമില്ല. കുറ്റങ്ങൾ ഉണ്ടാകില്ല എന്നോ, സമയങ്ങൾ നിങ്ങളുടെ "
            + "പള്ളിയുമായി ഒത്തുവരും എന്നോ, അലാറം എപ്പോഴും അടിക്കും എന്നോ, എല്ലാ ഫോണുകളിലും "
            + "പ്രവർത്തിക്കും എന്നോ ഡെവലപ്പർ വാഗ്ദാനം ചെയ്യുന്നില്ല. നിയമം അനുവദിക്കുന്ന പരിധിവരെ, ഒരു "
            + "നമസ്കാരം നഷ്ടപ്പെടുക, അലാറം നഷ്ടപ്പെടുക, സമയം തെറ്റുക എന്നിവയുൾപ്പെടെ ആപ്പ് "
            + "ഉപയോഗിക്കുന്നതിൽ നിന്നുണ്ടാകുന്ന നഷ്ടങ്ങൾക്ക് ഡെവലപ്പർ ഉത്തരവാദിയല്ല. ",

        "# ചെലവും അക്കൗണ്ടും ",

        "ആപ്പ് സൗജന്യമാണ്. അക്കൗണ്ടോ സബ്സ്ക്രിപ്ഷനോ ആപ്പിനുള്ളിൽ വാങ്ങലോ ഇല്ല. ",

        "# ഈ കരാറിലെ മാറ്റങ്ങൾ ",

        "ആപ്പിന്റെ പുതിയ പതിപ്പിനൊപ്പം ഈ കരാർ മാറാം. നിങ്ങൾ ഉപയോഗിക്കുന്ന പതിപ്പിലെ എഴുത്താണ് "
            + "നിങ്ങൾക്ക് ബാധകമാകുന്നത്. ",

        "# ബന്ധപ്പെടാൻ ",

        "ഈ കരാറിനെക്കുറിച്ചുള്ള ചോദ്യങ്ങൾ മുഹമ്മദ് മുസ്തഫ ആർ വി യോട് muhammedmuthu888@gmail.com-ൽ. ",
    };

    private static final String[] PERMISSIONS_ML = {
        "# എന്തിനാണ് ആപ്പ് ചോദിക്കുന്നത് ",

        "ആവശ്യം വരുമ്പോൾ ആദ്യമായി ആൻഡ്രോയിഡ് ഇവ ഓരോന്നും അനുവദിക്കാൻ ചോദിക്കും; ഏതും നിങ്ങൾക്ക് "
            + "വേണ്ടെന്ന് പറയാം. ഇവിടെ എഴുതിയ ഒരു കാര്യത്തിന് മാത്രമാണ് ഓരോന്നും ഉപയോഗിക്കുന്നത്, "
            + "മറ്റൊന്നിനുമല്ല. ",

        "# ഇന്റർനെറ്റും നെറ്റ്വർക്ക് നിലയും ",

        "ഇന്റർനെറ്റ്: നിങ്ങൾ ആവശ്യപ്പെട്ട അപ്ഡേറ്റിന് GitHub-ലേക്ക്, ഓട്ടോമാറ്റിക് ലൊക്കേഷൻ "
            + "ഓണാണെങ്കിൽ ദിവസത്തിലൊരിക്കൽ ipapi.co-യിലേക്ക്, നിങ്ങൾ കേൾക്കുന്നതോ ഡൗൺലോഡ് ചെയ്യുന്നതോ ആയ "
            + "ഖുർആൻ, വിവർത്തനം, ലൈവ് സ്ട്രീം സെർവറുകളിലേക്ക്. നെറ്റ്വർക്ക് നില: ബന്ധം ഉണ്ടോ എന്ന് "
            + "അറിയാൻ, ശ്രമിക്കുന്നതിന് മുൻപ്. നമസ്കാര സമയങ്ങൾക്ക് നെറ്റ്വർക്ക് വേണ്ട. ",

        "# വൈബ്രേറ്റ് ",

        "ഒരു നമസ്കാരത്തിന് വൈബ്രേഷൻ തിരഞ്ഞെടുത്താൽ, അദാനോടൊപ്പം വൈബ്രേഷൻ ഓണാക്കിയാൽ, ദിക്ർ "
            + "എണ്ണുമ്പോൾ വട്ടത്തിലുള്ള സംഖ്യകളിൽ എന്നിവയ്ക്ക് ഫോൺ വൈബ്രേറ്റ് ചെയ്യിക്കുന്നു. ",

        "# ഫോൺ നില ",

        "ഒരു കോൾ നടക്കുന്നുണ്ടോ എന്ന് മാത്രം വായിക്കുന്നു; നിങ്ങൾ ആവശ്യപ്പെട്ടാൽ കോളിനിടയിൽ അദാൻ "
            + "മാറ്റിവയ്ക്കാൻ വേണ്ടി. നമ്പറോ കോൺടാക്റ്റോ കോൾ ചരിത്രമോ വായിക്കുന്നില്ല, ആ ഓപ്ഷൻ "
            + "ഓണാക്കുമ്പോൾ മാത്രമാണ് ഈ അനുമതി ചോദിക്കുന്നത്. ",

        "# ശബ്ദം റെക്കോർഡ് ചെയ്യുക ",

        "നിങ്ങൾ സ്വന്തം ശബ്ദം റെക്കോർഡ് ചെയ്യുമ്പോൾ മാത്രം, ഒരു അദാനോ ഓർമ്മപ്പെടുത്തലിന്റെ ശബ്ദമോ. "
            + "മറ്റൊരു സമയത്തും ഒന്നും റെക്കോർഡ് ചെയ്യുന്നില്ല, റെക്കോർഡ് ചെയ്യുന്നത് നിങ്ങളുടെ ഫോണിൽ "
            + "തന്നെ നിൽക്കും. ",

        "# ഫോൺ ഉണർന്നിരിക്കാൻ അനുവദിക്കുക ",

        "അദാൻ കേൾക്കുമ്പോൾ സ്ക്രീൻ ഓഫ് ആയാലും അദാൻ നിൽക്കാതിരിക്കാൻ ഫോണിനെ ഉണർന്നിരിക്കാൻ "
            + "അനുവദിക്കുന്നു. മറ്റൊന്നിനും ഉപയോഗിക്കുന്നില്ല. ",

        "# ബൂട്ടിൽ തുടങ്ങുക ",

        "ഫോൺ റീസ്റ്റാർട്ട് ചെയ്തതിന് ശേഷം അന്നത്തെ അലാറങ്ങൾ വീണ്ടും വയ്ക്കാൻ അനുവദിക്കുന്നു; ഫോൺ "
            + "ഓഫ് ചെയ്തിരുന്നത് കൊണ്ട് ഒരു നമസ്കാരം നഷ്ടപ്പെടാതിരിക്കാൻ. ",

        "# നോട്ടിഫിക്കേഷനുകൾ ",

        "അദാന്റെ നോട്ടിഫിക്കേഷൻ, ഒരു നമസ്കാരത്തിന് നോട്ടിഫിക്കേഷൻ തിരഞ്ഞെടുത്താൽ അത്, നിങ്ങൾ "
            + "ഓണാക്കിയാൽ സ്ഥിരം നോട്ടിഫിക്കേഷൻ, അപ്ഡേറ്റ് ഡൗൺലോഡിന്റെ പുരോഗതി എന്നിവ കാണിക്കുന്നു. "
            + "ഇതില്ലെങ്കിലും അദാൻ കേൾക്കാം, പക്ഷേ ഷേഡിൽ ഒന്നും കാണിക്കാൻ കഴിയില്ല. ",

        "# കൃത്യമായ അലാറങ്ങൾ ",

        "നമസ്കാര സമയം തുടങ്ങുന്ന മിനിറ്റിൽ തന്നെ അദാൻ അടിക്കാൻ, ഫോൺ പിന്നീട് ഉണരുമ്പോൾ അല്ല. "
            + "ഇതില്ലെങ്കിൽ ആൻഡ്രോയിഡ് ഒരു അലാറം കുറേ മിനിറ്റ് വൈകിപ്പിക്കാം. ",

        "# മുൻപന്തിയിൽ പ്രവർത്തിക്കുക, മീഡിയ പ്ലേ ചെയ്യുക ",

        "നിങ്ങൾ ആപ്പിൽ നിന്ന് പുറത്തുപോയാലും, കാണാനും നിർത്താനും കഴിയുന്ന ഒരു നോട്ടിഫിക്കേഷനോടെ "
            + "അദാൻ അവസാനം വരെ കേൾക്കാൻ സഹായിക്കുന്നു. ഒരു ശബ്ദം കേൾക്കുമ്പോൾ മാത്രം ഉപയോഗിക്കുന്നു. ",

        "# പാക്കേജുകൾ ഇൻസ്റ്റാൾ ചെയ്യുക ",

        "ഡൗൺലോഡ് ചെയ്ത അപ്ഡേറ്റ് ആൻഡ്രോയിഡിന്റെ സ്വന്തം ഇൻസ്റ്റാളറിൽ ഏൽപ്പിക്കാൻ അനുവദിക്കുന്നു. "
            + "ആൻഡ്രോയിഡിന്റെ സ്ക്രീനിൽ നിങ്ങൾ ഇൻസ്റ്റാൾ അമർത്തിയാൽ മാത്രമേ ഇൻസ്റ്റാൾ ആകൂ. ആപ്പിന് സ്വയം "
            + "ഒന്നും ഇൻസ്റ്റാൾ ചെയ്യാൻ കഴിയില്ല, ഈ ആപ്പിന്റെ സ്വന്തം GitHub റിലീസുകളിൽ നിന്ന് മാത്രമാണ് "
            + "ഡൗൺലോഡ് ചെയ്യുന്നത്. ",
    };
}
