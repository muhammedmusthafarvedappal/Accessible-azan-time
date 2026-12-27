package com.musthafa.prayertime;

import android.content.Context;
import android.content.SharedPreferences;

public class Lang {
    public static final String[] CODES = {"az", "id", "ms", "de", "en", "es", "fr", "it", "sw", "nl", "pl", "pt", "so", "tl", "vi", "tr", "ru", "uk", "kk", "he", "ur", "ar", "fa", "ne", "mr", "hi", "bn", "pa", "gu", "ta", "te", "kn", "ml", "th", "zh", "ja", "ko"};
    public static final String[] NAMES = {"Azərbaycanca", "Bahasa Indonesia", "Bahasa Melayu", "Deutsch", "English", "Español", "Français", "Italiano", "Kiswahili", "Nederlands", "Polski", "Português", "Soomaali", "Tagalog", "Tiếng Việt", "Türkçe", "Русский", "Українська", "Қазақша", "עברית", "اردو", "العربية", "فارسی", "नेपाली", "मराठी", "हिन्दी", "বাংলা", "ਪੰਜਾਬੀ", "ગુજરાતી", "தமிழ்", "తెలుగు", "ಕನ್ನಡ", "മലയാളം", "ไทย", "中文", "日本語", "한국어"};
    public static final String[] KEYS = {"fajr", "dhuhr", "asr", "maghrib", "isha", "help", "flip", "test", "note", "mute", "vibrate", "adhan", "style", "sunni", "shia", "fajradhan", "sunniadhan", "shiaadhan", "save", "cancel", "saytime", "typeinstead", "language", "about", "developer", "sound", "theme", "dark", "light", "testalarm", "asma", "previous", "next", "changetime", "savelog"};

    /**
     * The order the languages used to be listed in, before the list was put in alphabetical
     * order. A language that was already chosen is remembered by its code, and this is only
     * used once to turn an old saved position into that code, so nobody's language changes
     * by itself when the list moves.
     */
    /** What a fresh install starts in. The app is not made for one language. */
    public static final String DEFAULT_CODE = "en";

    /**
     * The language list in A to Z order of the names as they are written, which is the order he
     * reads and hears them in. Latin-script names come first, A to Z, then the other scripts in
     * their own order. Malayalam sits where its name puts it, not at the top.
     */
    public static final int[] ALPHA = buildAlpha();

    private static int[] buildAlpha() {
        int[] idx = new int[NAMES.length];
        for (int i = 0; i < idx.length; i++) idx[i] = i;
        for (int i = 1; i < idx.length; i++) {
            int v = idx[i];
            int j = i - 1;
            while (j >= 0 && NAMES[idx[j]].compareToIgnoreCase(NAMES[v]) > 0) {
                idx[j + 1] = idx[j];
                j--;
            }
            idx[j + 1] = v;
        }
        return idx;
    }

    /** The names in the order they are shown. */
    public static String[] namesAlphabetical() {
        String[] out = new String[ALPHA.length];
        for (int i = 0; i < ALPHA.length; i++) out[i] = NAMES[ALPHA[i]];
        return out;
    }

    /** Where a language stands in the alphabetical list, from its place in CODES. */
    public static int positionOf(int codeIndex) {
        for (int i = 0; i < ALPHA.length; i++) {
            if (ALPHA[i] == codeIndex) return i;
        }
        return 0;
    }

    private static final String[] OLD_CODES = {"en", "ml", "hi", "ta", "te", "kn", "bn", "mr", "gu", "pa", "ur", "ar", "fa", "tr", "id", "fr", "es", "pt", "ru", "de", "it", "nl", "pl", "uk", "he", "zh", "ja", "ko", "vi", "th", "ms", "ne", "kk"};

    private static final String[][] T = {
        {"Fəcr", "Zöhr", "Əsr", "Məğrib", "İşa", "Hər namazın vaxtını özünüz təyin edin. Vaxtı yazmaq və ya səslə demək üçün namazın adına toxunun. Səssiz, vibrasiya və ya azan seçmək üçün səs düyməsinə toxunun. Azan hər gün o vaxt səslənir.", "Telefonu üzü aşağı çevirəndə azanı dayandır", "Azanı indi sına", "Fəcr yalnız Fəcr azanlarından istifadə edir. Digər namazlar digər azanlardan istifadə edir. Azanın eşidilməsi üçün telefonu səssiz rejimdə saxlamayın.", "Səssiz", "Vibrasiya", "Azan", "Azan növünü seç", "Sünni", "Şiə", "Fəcr azanı", "Sünni azanı", "Şiə azanı", "Yadda saxla", "Ləğv et", "Vaxtı səslə de", "Əvəzinə yaz", "Dil", "Haqqında", "Tərtibatçı", "Səs", "Tema", "Qaranlıq", "İşıqlı", "1 dəqiqə sonra həyəcan siqnalını sına", "Əsməül-hüsnə - 99 ad", "Əvvəlki", "Növbəti", "Vaxtı dəyiş", "Jurnalı saxla və e-poçtla göndər"},
        {"Subuh", "Zuhur", "Asar", "Magrib", "Isya", "Atur sendiri waktu setiap salat. Ketuk nama salat untuk mengetik waktu atau mengucapkannya. Ketuk tombol suara untuk memilih senyap, getar, atau azan. Azan akan berbunyi pada waktu itu setiap hari.", "Hentikan azan saat ponsel ditelungkupkan", "Coba azan sekarang", "Subuh hanya memakai azan Subuh. Salat lain memakai azan lain. Jangan setel ponsel ke mode senyap agar azan terdengar.", "Senyap", "Getar", "Azan", "Pilih jenis azan", "Sunni", "Syiah", "Azan Subuh", "Azan Sunni", "Azan Syiah", "Simpan", "Batal", "Ucapkan waktu", "Ketik saja", "Bahasa", "Tentang aplikasi", "Pengembang", "Suara", "Tema", "Gelap", "Terang", "Uji alarm dalam 1 menit", "Asmaul Husna - 99 nama", "Sebelumnya", "Berikutnya", "Ubah waktu", "Simpan log dan kirim lewat email"},
        {"Subuh", "Zuhur", "Asar", "Maghrib", "Isyak", "Tetapkan sendiri waktu setiap solat. Ketik nama solat untuk menaip waktu atau menyebutnya. Ketik butang bunyi untuk memilih senyap, getaran atau azan. Azan akan berbunyi pada waktu itu setiap hari.", "Hentikan azan apabila telefon diletakkan menghadap ke bawah", "Cuba azan sekarang", "Subuh hanya menggunakan azan Subuh. Solat lain menggunakan azan lain. Jangan set telefon ke mod senyap supaya azan kedengaran.", "Senyap", "Getaran", "Azan", "Pilih jenis azan", "Sunni", "Syiah", "Azan Subuh", "Azan Sunni", "Azan Syiah", "Simpan", "Batal", "Sebut waktu", "Taip sebaliknya", "Bahasa", "Perihal", "Pembangun", "Bunyi", "Tema", "Gelap", "Cerah", "Uji penggera dalam 1 minit", "Asma ul Husna - 99 nama", "Sebelum", "Seterusnya", "Tukar waktu", "Simpan log dan hantar melalui e-mel"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Stellen Sie jede Gebetszeit selbst ein. Tippen Sie auf ein Gebet, um die Zeit einzugeben oder zu sagen. Tippen Sie auf die Klangtaste, um lautlos, Vibration oder Azan zu wählen. Der Azan erklingt jeden Tag zu dieser Zeit.", "Azan stoppen, wenn ich das Telefon mit dem Display nach unten lege", "Azan jetzt testen", "Für Fajr gibt es nur die Fajr-Azans. Die anderen Gebete nutzen die übrigen Azans. Schalten Sie das Telefon nicht auf lautlos, damit der Azan zu hören ist.", "Lautlos", "Vibration", "Azan", "Azan-Art wählen", "Sunnitisch", "Schiitisch", "Fajr-Azan", "Sunnitischer Azan", "Schiitischer Azan", "Speichern", "Abbrechen", "Zeit sprechen", "Stattdessen eingeben", "Sprache", "Über", "Entwickler", "Klang", "Design", "Dunkel", "Hell", "Alarm in 1 Minute testen", "Asma ul Husna - 99 Namen", "Zurück", "Weiter", "Zeit ändern", "Protokoll speichern und per E-Mail senden"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Set each prayer time yourself. Tap a prayer to type the time or say it out loud. Tap the sound button to choose mute, vibration or an adhan. The adhan plays at that time every day.", "Stop the adhan when I turn the phone face down", "Test the adhan now", "Fajr uses the Fajr adhans only. The other prayers use the other adhans. Keep the phone off silent so the adhan can be heard.", "Mute", "Vibration", "Adhan", "Choose adhan style", "Sunni", "Shia", "Fajr adhan", "Sunni adhan", "Shia adhan", "Save", "Cancel", "Speak the time", "Type instead", "Language", "About", "Developer", "Sound", "Theme", "Dark", "Light", "Test alarm in 1 minute", "Asma ul Husna - 99 names", "Previous", "Next", "Change time", "Save log and send by email"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Ajusta tú mismo la hora de cada oración. Toca el nombre de una oración para escribir la hora o decirla en voz alta. Toca el botón de sonido para elegir silencio, vibración o adhan. El adhan suena a esa hora todos los días.", "Detener el adhan al poner el teléfono boca abajo", "Probar el adhan ahora", "El Fajr usa solo los adhanes de Fajr. Las demás oraciones usan los otros adhanes. No pongas el teléfono en silencio para que se oiga el adhan.", "Silencio", "Vibración", "Adhan", "Elegir estilo de adhan", "Suní", "Chií", "Adhan de Fajr", "Adhan suní", "Adhan chií", "Guardar", "Cancelar", "Di la hora", "Escribir en su lugar", "Idioma", "Acerca de", "Desarrollador", "Sonido", "Tema", "Oscuro", "Claro", "Probar la alarma en 1 minuto", "Asma ul Husna - 99 nombres", "Anterior", "Siguiente", "Cambiar la hora", "Guardar registro y enviar por correo"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Réglez vous-même l'heure de chaque prière. Touchez le nom d'une prière pour saisir l'heure ou la dire à voix haute. Touchez le bouton son pour choisir muet, vibration ou adhan. L'adhan se joue à cette heure chaque jour.", "Arrêter l'adhan quand je retourne le téléphone face contre table", "Tester l'adhan maintenant", "Le Fajr n'utilise que les adhans du Fajr. Les autres prières utilisent les autres adhans. Ne mettez pas le téléphone en silencieux pour entendre l'adhan.", "Muet", "Vibration", "Adhan", "Choisir le style d'adhan", "Sunnite", "Chiite", "Adhan du Fajr", "Adhan sunnite", "Adhan chiite", "Enregistrer", "Annuler", "Dire l'heure", "Saisir à la place", "Langue", "À propos", "Développeur", "Son", "Thème", "Sombre", "Clair", "Tester l'alarme dans 1 minute", "Asma ul Husna - 99 noms", "Précédent", "Suivant", "Changer l'heure", "Enregistrer le journal et l'envoyer par e-mail"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Imposta tu stesso l'orario di ogni preghiera. Tocca una preghiera per scrivere l'ora o dirla a voce. Tocca il pulsante del suono per scegliere silenzioso, vibrazione o adhan. L'adhan suona a quell'ora ogni giorno.", "Ferma l'adhan quando metto il telefono a faccia in giù", "Prova l'adhan ora", "Per il Fajr ci sono solo gli adhan del Fajr. Le altre preghiere usano gli altri adhan. Non mettere il telefono in silenzioso per sentire l'adhan.", "Silenzioso", "Vibrazione", "Adhan", "Scegli il tipo di adhan", "Sunnita", "Sciita", "Adhan del Fajr", "Adhan sunnita", "Adhan sciita", "Salva", "Annulla", "Di' l'ora", "Scrivi invece", "Lingua", "Informazioni", "Sviluppatore", "Suono", "Tema", "Scuro", "Chiaro", "Prova la sveglia tra 1 minuto", "Asma ul Husna - 99 nomi", "Precedente", "Successivo", "Cambia ora", "Salva registro e invia per email"},
        {"Alfajiri", "Adhuhuri", "Alasiri", "Magharibi", "Isha", "Weka muda wa kila swala wewe mwenyewe. Gusa jina la swala ili kuandika muda au kuusema kwa sauti. Gusa kitufe cha sauti kuchagua ukimya, mtetemo au adhana. Adhana itasikika muda huo kila siku.", "Simamisha adhana nikigeuza simu chini", "Jaribu adhana sasa", "Fajr hutumia adhana za Fajr tu. Swala nyingine hutumia adhana nyingine. Weka simu bila ukimya ili adhana isikike.", "Ukimya", "Mtetemo", "Adhana", "Chagua aina ya adhana", "Sunni", "Shia", "Adhana ya Fajr", "Adhana ya Sunni", "Adhana ya Shia", "Hifadhi", "Ghairi", "Sema muda", "Andika badala yake", "Lugha", "Kuhusu", "Msanidi", "Sauti", "Mandhari", "Giza", "Mwanga", "Jaribu kengele baada ya dakika 1", "Asma ul Husna - majina 99", "Iliyotangulia", "Ifuatayo", "Badilisha muda", "Hifadhi kumbukumbu na uitume kwa barua pepe"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Stel elke gebedstijd zelf in. Tik op een gebed om de tijd te typen of te zeggen. Tik op de geluidsknop om stil, trillen of azan te kiezen. De azan klinkt elke dag op dat tijdstip.", "Stop de azan als ik de telefoon met het scherm naar beneden leg", "Test de azan nu", "Voor Fajr zijn er alleen de Fajr-azans. De andere gebeden gebruiken de andere azans. Zet de telefoon niet op stil, anders hoor je de azan niet.", "Stil", "Trillen", "Azan", "Kies azan-soort", "Soennitisch", "Sjiitisch", "Fajr-azan", "Soennitische azan", "Sjiitische azan", "Opslaan", "Annuleren", "Zeg de tijd", "Typ in plaats daarvan", "Taal", "Over", "Ontwikkelaar", "Geluid", "Thema", "Donker", "Licht", "Alarm over 1 minuut testen", "Asma ul Husna - 99 namen", "Vorige", "Volgende", "Tijd wijzigen", "Log opslaan en e-mailen"},
        {"Fadżr", "Zuhr", "Asr", "Maghrib", "Isza", "Ustaw sam czas każdej modlitwy. Dotknij nazwy modlitwy, aby wpisać godzinę lub ją wypowiedzieć. Dotknij przycisku dźwięku, aby wybrać ciszę, wibrację lub azan. Azan zabrzmi o tej godzinie codziennie.", "Zatrzymaj azan, gdy położę telefon ekranem do dołu", "Przetestuj azan teraz", "Dla Fadżr są tylko azany Fadżr. Pozostałe modlitwy mają inne azany. Nie ustawiaj telefonu w tryb cichy, aby słyszeć azan.", "Cisza", "Wibracja", "Azan", "Wybierz rodzaj azanu", "Sunnicki", "Szyicki", "Azan Fadżr", "Azan sunnicki", "Azan szyicki", "Zapisz", "Anuluj", "Wypowiedz godzinę", "Wpisz zamiast tego", "Język", "O aplikacji", "Twórca", "Dźwięk", "Motyw", "Ciemny", "Jasny", "Test alarmu za 1 minutę", "Asma ul Husna - 99 imion", "Wstecz", "Dalej", "Zmień godzinę", "Zapisz dziennik i wyślij e-mailem"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Defina você mesmo a hora de cada oração. Toque no nome da oração para digitar a hora ou dizê-la em voz alta. Toque no botão de som para escolher silencioso, vibração ou adhan. O adhan toca nessa hora todos os dias.", "Parar o adhan quando eu virar o telemóvel com a face para baixo", "Testar o adhan agora", "O Fajr usa apenas os adhans de Fajr. As outras orações usam os outros adhans. Não deixe o telemóvel em silencioso para ouvir o adhan.", "Silencioso", "Vibração", "Adhan", "Escolher estilo de adhan", "Sunita", "Xiita", "Adhan de Fajr", "Adhan sunita", "Adhan xiita", "Guardar", "Cancelar", "Diga a hora", "Escrever em vez disso", "Idioma", "Sobre a app", "Programador", "Som", "Tema", "Escuro", "Claro", "Testar o alarme em 1 minuto", "Asma ul Husna - 99 nomes", "Anterior", "Seguinte", "Alterar a hora", "Guardar registo e enviar por email"},
        {"Fajr", "Duhur", "Casr", "Maqrib", "Cishaa", "Waqtiga salaad kasta adigaa goosanaysa. Taabo magaca salaadda si aad waqtiga u qorto ama cod ahaan u sheegto. Taabo badhanka codka si aad u doorato aamusnaan, gariir ama aadaan. Aadaan waxa uu dhacaa waqtigaas maalin kasta.", "Jooji aadaanka marka aan telefoonka wejiga hoos u rogo", "Tijaabi aadaanka hadda", "Fajr waxa ay isticmaashaa aadaannada Fajr oo keliya. Salaadaha kale waxa ay isticmaalaan aadaannada kale. Telefoonka ha uga tagin aamusnaan si aadaanka loo maqlo.", "Aamusnaan", "Gariir", "Aadaan", "Dooro nooca aadaanka", "Sunni", "Shiica", "Aadaanka Fajr", "Aadaanka Sunni", "Aadaanka Shiica", "Kaydi", "Ka noqo", "Cod ku sheeg waqtiga", "Qor halkii", "Luqad", "Ku saabsan", "Sameeyaha", "Cod", "Muuqaal", "Madow", "Iftiin", "Tijaabi digniinta 1 daqiiqo", "Asma ul Husna - 99 magac", "Hore", "Xiga", "Beddel waqtiga", "Kaydi diiwaanka oo iimayl ku dir"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Ikaw mismo ang magtatakda ng oras ng bawat salah. Pindutin ang pangalan ng salah para i-type ang oras o sabihin ito nang malakas. Pindutin ang pindutan ng tunog para pumili ng naka-silent, vibration o adhan. Tumatunog ang adhan sa oras na iyon araw-araw.", "Ihinto ang adhan kapag ibinaba ko ang telepono nang nakaharap sa ibaba", "Subukan ang adhan ngayon", "Fajr lang ang gumagamit ng mga adhan ng Fajr. Ibang adhan ang gamit ng ibang salah. Huwag i-silent ang telepono para marinig ang adhan.", "Naka-silent", "Vibration", "Adhan", "Pumili ng uri ng adhan", "Sunni", "Shia", "Adhan ng Fajr", "Adhan ng Sunni", "Adhan ng Shia", "I-save", "Kanselahin", "Sabihin ang oras", "I-type na lang", "Wika", "Tungkol", "Developer", "Tunog", "Tema", "Madilim", "Maliwanag", "Subukan ang alarm sa loob ng 1 minuto", "Asma ul Husna - 99 pangalan", "Bumalik", "Susunod", "Palitan ang oras", "I-save ang log at ipadala sa email"},
        {"Fajr", "Dhuhr", "Asr", "Maghrib", "Isha", "Bạn tự đặt giờ cho từng lời cầu nguyện. Chạm vào tên lời cầu nguyện để nhập giờ hoặc nói giờ. Chạm nút âm thanh để chọn im lặng, rung hoặc azan. Azan sẽ vang lên vào giờ đó mỗi ngày.", "Dừng azan khi tôi úp điện thoại xuống", "Nghe thử azan ngay", "Fajr chỉ dùng các azan của Fajr. Các lời cầu nguyện khác dùng azan khác. Đừng để điện thoại ở chế độ im lặng nếu muốn nghe azan.", "Im lặng", "Rung", "Azan", "Chọn kiểu azan", "Sunni", "Shia", "Azan Fajr", "Azan Sunni", "Azan Shia", "Lưu", "Hủy", "Nói giờ", "Nhập thay vì nói", "Ngôn ngữ", "Giới thiệu", "Nhà phát triển", "Âm thanh", "Giao diện", "Tối", "Sáng", "Thử báo thức sau 1 phút", "Asma ul Husna - 99 tên", "Trước", "Tiếp", "Đổi giờ", "Lưu nhật ký và gửi email"},
        {"İmsak", "Öğle", "İkindi", "Akşam", "Yatsı", "Her namaz vaktini kendiniz ayarlayın. Namaz adına dokunup saati yazın ya da söyleyin. Ses düğmesine dokunup sessiz, titreşim veya ezan seçin. Ezan o saatte her gün çalar.", "Telefonu yüzü aşağı çevirince ezan dursun", "Ezanı şimdi dene", "İmsak için yalnızca imsak ezanları vardır. Diğer vakitler için diğer ezanlar. Ezanı duymak için telefonu sessizde bırakmayın.", "Sessiz", "Titreşim", "Ezan", "Ezan türünü seç", "Sünni", "Şii", "İmsak ezanı", "Sünni ezan", "Şii ezan", "Kaydet", "İptal", "Saati söyle", "Yazarak gir", "Dil", "Uygulama hakkında", "Geliştirici", "Ses", "Tema", "Koyu", "Açık", "1 dakika sonra alarmı dene", "Esma-ül Hüsna - 99 isim", "Önceki", "Sonraki", "Saati değiştir", "Günlüğü kaydet ve e-postayla gönder"},
        {"Фаджр", "Зухр", "Аср", "Магриб", "Иша", "Задайте время каждой молитвы сами. Нажмите на название молитвы, чтобы ввести время или произнести его. Нажмите кнопку звука, чтобы выбрать без звука, вибрацию или азан. Азан будет звучать в это время каждый день.", "Останавливать азан, когда телефон лежит экраном вниз", "Проверить азан сейчас", "Для Фаджра только азаны Фаджра. Для остальных молитв другие азаны. Не ставьте телефон на беззвучный режим, чтобы было слышно азан.", "Без звука", "Вибрация", "Азан", "Выберите вид азана", "Суннитский", "Шиитский", "Азан Фаджра", "Суннитский азан", "Шиитский азан", "Сохранить", "Отмена", "Скажите время", "Ввести вручную", "Язык", "О приложении", "Разработчик", "Звук", "Тема", "Тёмная", "Светлая", "Проверить будильник через минуту", "Асма уль-Хусна - 99 имён", "Назад", "Вперёд", "Изменить время", "Сохранить журнал и отправить по почте"},
        {"Фаджр", "Зухр", "Аср", "Магриб", "Іша", "Встановіть час кожної молитви самостійно. Торкніться назви молитви, щоб ввести час або сказати його. Торкніться кнопки звуку, щоб вибрати без звуку, вібрацію або азан. Азан лунатиме щодня в цей час.", "Зупиняти азан, коли телефон лежить екраном донизу", "Перевірити азан зараз", "Для Фаджру є лише азани Фаджру. Інші молитви мають інші азани. Не ставте телефон на беззвучний режим, щоб чути азан.", "Без звуку", "Вібрація", "Азан", "Виберіть вид азану", "Сунітський", "Шиїтський", "Азан Фаджру", "Сунітський азан", "Шиїтський азан", "Зберегти", "Скасувати", "Скажіть час", "Ввести вручну", "Мова", "Про програму", "Розробник", "Звук", "Тема", "Темна", "Світла", "Перевірити будильник через хвилину", "Асма уль-Хусна - 99 імен", "Назад", "Далі", "Змінити час", "Зберегти журнал і надіслати поштою"},
        {"Фаджр", "Зухр", "Аср", "Магриб", "Иша", "Әр намаздың уақытын өзіңіз белгілеңіз. Намаз атына түртіп, уақытты жазыңыз немесе айтыңыз. Дыбыс түймесін түртіп, дыбыссыз, діріл немесе азан таңдаңыз. Сол уақытта күн сайын азан шалынады.", "Телефонды бетін төмен қаратып қойсам, азан тоқтасын", "Азанды қазір тыңдап көру", "Фаджр үшін тек Фаджр азандар. Басқа намаздар басқа азандарды қолданады. Азан естілуі үшін телефонды дыбыссыз режимге қоймаңыз.", "Дыбыссыз", "Діріл", "Азан", "Азан түрін таңдау", "Сүнниттік", "Шииттік", "Фаджр азаны", "Сүнниттік азан", "Шииттік азан", "Сақтау", "Болдырмау", "Уақытты айту", "Оның орнына жазу", "Тіл", "Қолданба туралы", "Әзірлеуші", "Дыбыс", "Тақырып", "Қараңғы", "Жарық", "1 минуттан кейін дабылды тексеру", "Асма ул-Хусна - 99 есім", "Алдыңғы", "Келесі", "Уақытты өзгерту", "Журналды сақтап, поштаға жіберу"},
        {"פג'ר", "דהור", "אסר", "מע'רב", "עשא", "אפשר לקבוע לבד את הזמן של כל תפילה. נגיעה בשם התפילה פותחת כתיבה או אמירה של השעה. כפתור הצליל בוחר שקט, רטט או אזאן. האזאן יישמע בכל יום בשעה הזאת.", "לעצור את האזאן כשהטלפון מונח עם המסך כלפי מטה", "לבדוק את האזאן עכשיו", "לפג'ר יש רק אזאני פג'ר. שאר התפילות משתמשות באזאנים האחרים. אין להשאיר את הטלפון על שקט כדי לשמוע את האזאן.", "שקט", "רטט", "אזאן", "בחירת סוג אזאן", "סוני", "שיעי", "אזאן פג'ר", "אזאן סוני", "אזאן שיעי", "שמירה", "ביטול", "אמרו את השעה", "כתיבה במקום", "שפה", "אודות", "מפתח", "צליל", "ערכת נושא", "כהה", "בהיר", "בדיקת התראה בעוד דקה", "אסמאא אל-חוסנא - 99 שמות", "הקודם", "הבא", "שינוי השעה", "שמירת יומן ושליחה במייל"},
        {"فجر", "ظہر", "عصر", "مغرب", "عشاء", "ہر نماز کا وقت خود مقرر کریں۔ نماز کے نام پر ٹیپ کر کے وقت لکھیں یا بول دیں۔ آواز کے بٹن پر ٹیپ کر کے خاموش، وائبریشن یا اذان چنیں۔ اُس وقت روزانہ اذان بجے گی۔", "فون اُلٹا رکھنے پر اذان بند ہو جائے", "ابھی اذان سنیں", "فجر کے لیے صرف فجر کی اذانیں۔ باقی نمازوں کے لیے باقی اذانیں۔ اذان سننے کے لیے فون سائلنٹ میں نہ رکھیں۔", "خاموش", "وائبریشن", "اذان", "اذان کی قسم چنیں", "سنی", "شیعہ", "فجر اذان", "سنی اذان", "شیعہ اذان", "محفوظ کریں", "منسوخ", "وقت بولیں", "لکھیں", "زبان", "ایپ کے بارے میں", "ڈویلپر", "آواز", "تھیم", "ڈارک", "لائٹ", "1 منٹ میں الارم آزمائیں", "اسماء الحسنیٰ - 99 نام", "پچھلا", "اگلا", "وقت بدلیں", "لاگ محفوظ کر کے ای میل کریں"},
        {"الفجر", "الظهر", "العصر", "المغرب", "العشاء", "اضبط وقت كل صلاة بنفسك. اضغط على اسم الصلاة لتكتب الوقت أو تقوله بصوتك. اضغط زر الصوت لاختيار الصامت أو الاهتزاز أو الأذان. يُشغَّل الأذان في ذلك الوقت كل يوم.", "أوقف الأذان عند قلب الهاتف على وجهه", "جرّب الأذان الآن", "الفجر له أذانات الفجر فقط. وبقية الصلوات لها بقية الأذانات. لا تضع الهاتف على الصامت حتى يُسمع الأذان.", "صامت", "اهتزاز", "أذان", "اختر نوع الأذان", "سنّي", "شيعي", "أذان الفجر", "أذان سنّي", "أذان شيعي", "حفظ", "إلغاء", "قل الوقت", "اكتب بدلاً من ذلك", "اللغة", "حول التطبيق", "المطوّر", "الصوت", "المظهر", "داكن", "فاتح", "اختبار المنبه بعد دقيقة", "أسماء الحسنى - 99 اسماً", "السابق", "التالي", "تغيير الوقت", "حفظ السجل وإرساله بالبريد"},
        {"فجر", "ظهر", "عصر", "مغرب", "عشا", "زمان هر نماز را خودتان تنظیم کنید. روی نام نماز بزنید تا زمان را تایپ کنید یا بگویید. روی دکمه صدا بزنید تا بی‌صدا، لرزش یا اذان را انتخاب کنید. هر روز در آن زمان اذان پخش می‌شود.", "با گذاشتن گوشی به صورت رو به پایین اذان قطع شود", "همین حالا اذان را امتحان کنید", "برای فجر فقط اذان‌های فجر است. بقیه نمازها اذان‌های دیگر دارند. برای شنیدن اذان گوشی را بی‌صدا نگذارید.", "بی‌صدا", "لرزش", "اذان", "نوع اذان را انتخاب کنید", "سنی", "شیعه", "اذان فجر", "اذان سنی", "اذان شیعه", "ذخیره", "لغو", "زمان را بگویید", "تایپ کنید", "زبان", "درباره برنامه", "توسعه‌دهنده", "صدا", "پوسته", "تیره", "روشن", "آزمایش زنگ پس از یک دقیقه", "اسماء الحسنی - ۹۹ نام", "قبلی", "بعدی", "تغییر زمان", "ذخیره گزارش و ارسال با ایمیل"},
        {"फज्र", "जुहर", "असर", "मगरिब", "इशा", "हरेक नमाजको समय आफैं सेट गर्नुहोस्। नमाजको नाममा ट्याप गरेर समय टाइप गर्नुहोस् वा बोल्नुहोस्। ध्वनि बटनमा ट्याप गरेर म्युट, भाइब्रेशन वा अजान छान्नुहोस्। त्यो समयमा हरेक दिन अजान बज्छ।", "फोन उल्टो राख्दा अजान रोक्नुहोस्", "अहिले अजान सुन्नुहोस्", "फज्रका लागि फज्रका अजान मात्र छन्। अरू नमाजका लागि अरू अजान। अजान सुन्न फोन साइलेन्टमा नराख्नुहोस्।", "म्युट", "भाइब्रेशन", "अजान", "अजानको प्रकार छान्नुहोस्", "सुन्नी", "शिया", "फज्र अजान", "सुन्नी अजान", "शिया अजान", "सुरक्षित गर्नुहोस्", "रद्द गर्नुहोस्", "समय बोल्नुहोस्", "टाइप गर्नुहोस्", "भाषा", "एपको बारेमा", "विकासकर्ता", "ध्वनि", "थिम", "गाढा", "उज्यालो", "१ मिनेटमा अलार्म परीक्षण", "अस्माउल हुस्ना - ९९ नाम", "अघिल्लो", "अर्को", "समय बदल्नुहोस्", "लग सुरक्षित गरी इमेल पठाउनुहोस्"},
        {"फज्र", "झुहर", "असर", "मगरिब", "इशा", "प्रत्येक नमाजाची वेळ स्वतः सेट करा. नमाजाच्या नावावर टॅप करून वेळ टाइप करा किंवा बोला. आवाज बटणावर टॅप करून म्यूट, व्हायब्रेशन किंवा अजान निवडा. त्या वेळी रोज अजान वाजेल.", "फोन उलटा ठेवल्यास अजान थांबेल", "आता अजान ऐकून पहा", "फज्रसाठी फक्त फज्रच्या अजानी. इतर नमाजांसाठी इतर अजानी. अजान ऐकण्यासाठी फोन सायलेंटमध्ये ठेवू नका.", "म्यूट", "व्हायब्रेशन", "अजान", "अजानचा प्रकार निवडा", "सुन्नी", "शिया", "फज्र अजान", "सुन्नी अजान", "शिया अजान", "सेव्ह करा", "रद्द", "वेळ सांगा", "टाइप करा", "भाषा", "अ‍ॅपबद्दल", "डेव्हलपर", "आवाज", "थीम", "डार्क", "लाइट", "१ मिनिटात अलार्म तपासा", "अस्माउल हुस्ना - ९९ नावे", "मागील", "पुढील", "वेळ बदला", "लॉग जतन करा आणि ईमेल करा"},
        {"फज्र", "ज़ुहर", "असर", "मग़रिब", "इशा", "हर नमाज़ का समय खुद सेट करें। नमाज़ के नाम पर टैप करके समय टाइप करें या बोलकर बताएं। आवाज़ बटन पर टैप करके म्यूट, वाइब्रेशन या अज़ान चुनें। उस समय रोज़ अज़ान बजेगी।", "फ़ोन उल्टा रखने पर अज़ान बंद करें", "अभी अज़ान सुनकर देखें", "फज्र के लिए सिर्फ़ फज्र की अज़ानें हैं। बाकी नमाज़ों के लिए बाकी अज़ानें। अज़ान सुनने के लिए फ़ोन साइलेंट में न रखें।", "म्यूट", "वाइब्रेशन", "अज़ान", "अज़ान की तरह चुनें", "सुन्नी", "शिया", "फज्र अज़ान", "सुन्नी अज़ान", "शिया अज़ान", "सेव करें", "रद्द करें", "समय बोलें", "टाइप करें", "भाषा", "ऐप के बारे में", "डेवलपर", "आवाज़", "थीम", "डार्क", "लाइट", "1 मिनट में अलार्म जांचें", "अस्माउल हुस्ना - 99 नाम", "पिछला", "अगला", "समय बदलें", "लॉग सहेजें और ईमेल करें"},
        {"ফজর", "যোহর", "আসর", "মাগরিব", "ইশা", "প্রতিটি নামাজের সময় নিজেই সেট করুন। নামাজের নামে চাপ দিয়ে সময় টাইপ করুন বা বলে দিন। শব্দ বোতামে চাপ দিয়ে মিউট, কম্পন বা আজান বাছুন। ওই সময়ে প্রতিদিন আজান বাজবে।", "ফোন উল্টো রাখলে আজান বন্ধ হবে", "এখনই আজান শুনে দেখুন", "ফজরের জন্য শুধু ফজরের আজান। বাকি নামাজের জন্য বাকি আজান। আজান শুনতে ফোন সাইলেন্টে রাখবেন না।", "মিউট", "কম্পন", "আজান", "আজানের ধরন বাছুন", "সুন্নি", "শিয়া", "ফজর আজান", "সুন্নি আজান", "শিয়া আজান", "সেভ করুন", "বাতিল", "সময় বলুন", "টাইপ করুন", "ভাষা", "অ্যাপ সম্পর্কে", "ডেভেলপার", "শব্দ", "থিম", "ডার্ক", "লাইট", "১ মিনিটে অ্যালার্ম পরীক্ষা করুন", "আসমাউল হুসনা - ৯৯টি নাম", "আগেরটি", "পরেরটি", "সময় বদলান", "লগ সংরক্ষণ করে ইমেইল করুন"},
        {"ਫ਼ਜਰ", "ਜ਼ੁਹਰ", "ਅਸਰ", "ਮਗ਼ਰਿਬ", "ਇਸ਼ਾ", "ਹਰ ਨਮਾਜ਼ ਦਾ ਸਮਾਂ ਆਪ ਸੈੱਟ ਕਰੋ। ਨਮਾਜ਼ ਦੇ ਨਾਂ 'ਤੇ ਟੈਪ ਕਰਕੇ ਸਮਾਂ ਟਾਈਪ ਕਰੋ ਜਾਂ ਬੋਲੋ। ਆਵਾਜ਼ ਬਟਨ 'ਤੇ ਟੈਪ ਕਰਕੇ ਮਿਊਟ, ਵਾਈਬ੍ਰੇਸ਼ਨ ਜਾਂ ਅਜ਼ਾਨ ਚੁਣੋ। ਉਸ ਸਮੇਂ ਰੋਜ਼ ਅਜ਼ਾਨ ਵੱਜੇਗੀ।", "ਫ਼ੋਨ ਉਲਟਾ ਰੱਖਣ 'ਤੇ ਅਜ਼ਾਨ ਬੰਦ ਹੋ ਜਾਵੇ", "ਹੁਣੇ ਅਜ਼ਾਨ ਸੁਣੋ", "ਫ਼ਜਰ ਲਈ ਸਿਰਫ਼ ਫ਼ਜਰ ਦੀਆਂ ਅਜ਼ਾਨਾਂ। ਬਾਕੀ ਨਮਾਜ਼ਾਂ ਲਈ ਬਾਕੀ ਅਜ਼ਾਨਾਂ। ਅਜ਼ਾਨ ਸੁਣਨ ਲਈ ਫ਼ੋਨ ਸਾਈਲੈਂਟ ਵਿੱਚ ਨਾ ਰੱਖੋ।", "ਮਿਊਟ", "ਵਾਈਬ੍ਰੇਸ਼ਨ", "ਅਜ਼ਾਨ", "ਅਜ਼ਾਨ ਦੀ ਕਿਸਮ ਚੁਣੋ", "ਸੁੰਨੀ", "ਸ਼ੀਆ", "ਫ਼ਜਰ ਅਜ਼ਾਨ", "ਸੁੰਨੀ ਅਜ਼ਾਨ", "ਸ਼ੀਆ ਅਜ਼ਾਨ", "ਸੇਵ ਕਰੋ", "ਰੱਦ ਕਰੋ", "ਸਮਾਂ ਬੋਲੋ", "ਟਾਈਪ ਕਰੋ", "ਭਾਸ਼ਾ", "ਐਪ ਬਾਰੇ", "ਡਿਵੈਲਪਰ", "ਆਵਾਜ਼", "ਥੀਮ", "ਡਾਰਕ", "ਲਾਈਟ", "1 ਮਿੰਟ ਵਿੱਚ ਅਲਾਰਮ ਟੈਸਟ ਕਰੋ", "ਅਸਮਾਉਲ ਹੁਸਨਾ - 99 ਨਾਮ", "ਪਿਛਲਾ", "ਅਗਲਾ", "ਸਮਾਂ ਬਦਲੋ", "ਲਾਗ ਸੇਵ ਕਰੋ ਅਤੇ ਈਮੇਲ ਕਰੋ"},
        {"ફજર", "ઝુહર", "અસર", "મગરિબ", "ઇશા", "દરેક નમાઝનો સમય જાતે સેટ કરો. નમાઝના નામ પર ટેપ કરીને સમય ટાઇપ કરો અથવા બોલો. અવાજ બટન પર ટેપ કરીને મ્યૂટ, વાઇબ્રેશન કે અઝાન પસંદ કરો. તે સમયે રોજ અઝાન વાગશે.", "ફોન ઊંધો રાખો તો અઝાન બંધ થાય", "હમણાં અઝાન સાંભળો", "ફજર માટે ફક્ત ફજરની અઝાન. બાકી નમાઝ માટે બાકી અઝાન. અઝાન સાંભળવા ફોન સાઇલેન્ટમાં ન રાખો.", "મ્યૂટ", "વાઇબ્રેશન", "અઝાન", "અઝાનનો પ્રકાર પસંદ કરો", "સુન્ની", "શિયા", "ફજર અઝાન", "સુન્ની અઝાન", "શિયા અઝાન", "સેવ કરો", "રદ કરો", "સમય બોલો", "ટાઇપ કરો", "ભાષા", "એપ વિશે", "ડેવલપર", "અવાજ", "થીમ", "ડાર્ક", "લાઇટ", "1 મિનિટમાં એલાર્મ ચકાસો", "અસ્માઉલ હુસ્ના - 99 નામ", "પાછલું", "આગળ", "સમય બદલો", "લોગ સેવ કરો અને ઈમેલ કરો"},
        {"பஜ்ர்", "ளுஹர்", "அஸர்", "மக்ரிப்", "இஷா", "ஒவ்வொரு தொழுகையின் நேரத்தையும் நீங்களே அமைக்கவும். தொழுகையின் பெயரைத் தொட்டு நேரத்தை தட்டச்சு செய்யவும் அல்லது சொல்லவும். ஒலி பொத்தானைத் தொட்டு மியூட், அதிர்வு அல்லது அதான் தேர்வு செய்யவும். அந்த நேரத்தில் தினமும் அதான் ஒலிக்கும்.", "போனை கவிழ்த்து வைத்தால் அதான் நிற்கும்", "இப்போது அதானை சோதிக்கவும்", "பஜ்ருக்கு பஜ்ர் அதான்கள் மட்டும். மற்ற தொழுகைகளுக்கு மற்ற அதான்கள். அதான் கேட்க போனை சைலன்ட்டில் வைக்க வேண்டாம்.", "மியூட்", "அதிர்வு", "அதான்", "அதான் வகையைத் தேர்வு செய்யவும்", "சுன்னி", "ஷியா", "பஜ்ர் அதான்", "சுன்னி அதான்", "ஷியா அதான்", "சேமி", "ரத்து", "நேரத்தைச் சொல்லுங்கள்", "தட்டச்சு செய்", "மொழி", "செயலி பற்றி", "உருவாக்கியவர்", "ஒலி", "தீம்", "இருண்ட", "ஒளி", "1 நிமிடத்தில் அலாரத்தை சோதிக்கவும்", "அஸ்மாவுல் ஹுஸ்னா - 99 பெயர்கள்", "முந்தையது", "அடுத்தது", "நேரத்தை மாற்று", "பதிவைச் சேமித்து மின்னஞ்சல் அனுப்பு"},
        {"ఫజ్ర్", "జుహ్ర్", "అసర్", "మగ్రిబ్", "ఇషా", "ప్రతి నమాజ్ సమయాన్ని మీరే సెట్ చేయండి. నమాజ్ పేరుపై నొక్కి సమయాన్ని టైప్ చేయండి లేదా చెప్పండి. శబ్దం బటన్ నొక్కి మ్యూట్, వైబ్రేషన్ లేదా అజాన్ ఎంచుకోండి. ఆ సమయానికి రోజూ అజాన్ వినిపిస్తుంది.", "ఫోన్ తలకిందులుగా పెడితే అజాన్ ఆగిపోతుంది", "ఇప్పుడే అజాన్ పరీక్షించండి", "ఫజ్ర్ కు ఫజ్ర్ అజాన్లు మాత్రమే. మిగతా నమాజులకు మిగతా అజాన్లు. అజాన్ వినిపించడానికి ఫోన్ సైలెంట్ లో పెట్టవద్దు.", "మ్యూట్", "వైబ్రేషన్", "అజాన్", "అజాన్ రకం ఎంచుకోండి", "సున్నీ", "షియా", "ఫజ్ర్ అజాన్", "సున్నీ అజాన్", "షియా అజాన్", "సేవ్ చేయండి", "రద్దు", "సమయం చెప్పండి", "టైప్ చేయండి", "భాష", "యాప్ గురించి", "డెవలపర్", "శబ్దం", "థీమ్", "డార్క్", "లైట్", "1 నిమిషంలో అలారం పరీక్షించండి", "అస్మాఉల్ హుస్నా - 99 పేర్లు", "మునుపటి", "తదుపరి", "సమయం మార్చు", "లాగ్ సేవ్ చేసి ఇమెయిల్ చేయి"},
        {"ಫಜ್ರ್", "ಜುಹ್ರ್", "ಅಸರ್", "ಮಗ್ರಿಬ್", "ಇಶಾ", "ಪ್ರತಿ ನಮಾಜ್ ಸಮಯವನ್ನು ನೀವೇ ಸೆಟ್ ಮಾಡಿ. ನಮಾಜ್ ಹೆಸರನ್ನು ಒತ್ತಿ ಸಮಯವನ್ನು ಟೈಪ್ ಮಾಡಿ ಅಥವಾ ಹೇಳಿ. ಶಬ್ದ ಬಟನ್ ಒತ್ತಿ ಮ್ಯೂಟ್, ವೈಬ್ರೇಷನ್ ಅಥವಾ ಅಜಾನ್ ಆಯ್ಕೆ ಮಾಡಿ. ಆ ಸಮಯಕ್ಕೆ ಪ್ರತಿದಿನ ಅಜಾನ್ ಕೇಳಿಸುತ್ತದೆ.", "ಫೋನ್ ಬೋರಲು ಮಾಡಿದರೆ ಅಜಾನ್ ನಿಲ್ಲುತ್ತದೆ", "ಈಗಲೇ ಅಜಾನ್ ಪರೀಕ್ಷಿಸಿ", "ಫಜ್ರ್‌ಗೆ ಫಜ್ರ್ ಅಜಾನ್‌ಗಳು ಮಾತ್ರ. ಉಳಿದ ನಮಾಜ್‌ಗಳಿಗೆ ಉಳಿದ ಅಜಾನ್‌ಗಳು. ಅಜಾನ್ ಕೇಳಲು ಫೋನ್ ಸೈಲೆಂಟ್‌ನಲ್ಲಿ ಇಡಬೇಡಿ.", "ಮ್ಯೂಟ್", "ವೈಬ್ರೇಷನ್", "ಅಜಾನ್", "ಅಜಾನ್ ಬಗೆ ಆಯ್ಕೆ ಮಾಡಿ", "ಸುನ್ನಿ", "ಶಿಯಾ", "ಫಜ್ರ್ ಅಜಾನ್", "ಸುನ್ನಿ ಅಜಾನ್", "ಶಿಯಾ ಅಜಾನ್", "ಉಳಿಸಿ", "ರದ್ದು", "ಸಮಯ ಹೇಳಿ", "ಟೈಪ್ ಮಾಡಿ", "ಭಾಷೆ", "ಆ್ಯಪ್ ಬಗ್ಗೆ", "ಡೆವಲಪರ್", "ಶಬ್ದ", "ಥೀಮ್", "ಡಾರ್ಕ್", "ಲೈಟ್", "1 ನಿಮಿಷದಲ್ಲಿ ಅಲಾರಂ ಪರೀಕ್ಷಿಸಿ", "ಅಸ್ಮಾಉಲ್ ಹುಸ್ನಾ - 99 ಹೆಸರುಗಳು", "ಹಿಂದಿನದು", "ಮುಂದಿನದು", "ಸಮಯ ಬದಲಿಸಿ", "ಲಾಗ್ ಉಳಿಸಿ ಮತ್ತು ಇಮೇಲ್ ಮಾಡಿ"},
        {"ഫജർ", "ദുഹ്ർ", "അസ്ർ", "മഗ്‌രിബ്", "ഇശാ", "ഓരോ നമസ്കാരത്തിന്റെയും സമയം നിങ്ങൾ തന്നെ സെറ്റ് ചെയ്യുക. നമസ്കാരത്തിന്റെ പേരിൽ തൊട്ടാൽ സമയം ടൈപ്പ് ചെയ്യാം, അല്ലെങ്കിൽ പറയാം. ശബ്ദ ബട്ടണിൽ തൊട്ടാൽ മ്യൂട്ട്, വൈബ്രേഷൻ അല്ലെങ്കിൽ അദാൻ തിരഞ്ഞെടുക്കാം. ആ സമയം ആകുമ്പോൾ ദിവസവും അദാൻ അടിക്കും.", "ഫോൺ കമഴ്ത്തിയാൽ അദാൻ നിർത്തുക", "ഇപ്പോൾ അദാൻ ടെസ്റ്റ് ചെയ്യുക", "ഫജറിന് ഫജറിന്റെ അദാനുകൾ മാത്രം. മറ്റ് നമസ്കാരങ്ങൾക്ക് മറ്റ് അദാനുകൾ. അദാൻ കേൾക്കാൻ ഫോൺ സൈലന്റിൽ ആകരുത്.", "മ്യൂട്ട്", "വൈബ്രേഷൻ", "അദാൻ", "അദാൻ തരം തിരഞ്ഞെടുക്കുക", "സുന്നി", "ഷിയ", "ഫജർ അദാൻ", "സുന്നി അദാൻ", "ഷിയ അദാൻ", "സേവ് ചെയ്യുക", "ക്യാൻസൽ", "സമയം പറയുക", "ടൈപ്പ് ചെയ്യുക", "ഭാഷ", "ആപ്പിനെപ്പറ്റി", "ഡെവലപ്പർ", "ശബ്ദം", "തീം", "ഡാർക്ക്", "ലൈറ്റ്", "1 മിനിറ്റിൽ അലാറം ടെസ്റ്റ് ചെയ്യുക", "അസ്മാഉൽ ഹുസ്ന - 99 പേരുകൾ", "മുൻപ്", "അടുത്തത്", "സമയം മാറ്റുക", "ലോഗ് സേവ് ചെയ്ത് ഇമെയിലിൽ അയക്കുക"},
        {"ฟัจร์", "ซุฮร์", "อัศร์", "มัฆริบ", "อิชา", "ตั้งเวลาแต่ละละหมาดได้เอง แตะชื่อละหมาดเพื่อพิมพ์เวลาหรือพูดเวลา แตะปุ่มเสียงเพื่อเลือกปิดเสียง สั่น หรืออาซาน ทุกวันเมื่อถึงเวลานั้นแอปจะเล่นอาซาน", "หยุดอาซานเมื่อคว่ำโทรศัพท์", "ลองฟังอาซานตอนนี้", "ละหมาดฟัจร์ใช้เฉพาะอาซานของฟัจร์ ละหมาดอื่นใช้อาซานอื่น อย่าตั้งโทรศัพท์เป็นโหมดเงียบเพื่อให้ได้ยินอาซาน", "ปิดเสียง", "สั่น", "อาซาน", "เลือกแบบอาซาน", "สุหนี่", "ชีอะห์", "อาซานฟัจร์", "อาซานสุหนี่", "อาซานชีอะห์", "บันทึก", "ยกเลิก", "พูดเวลา", "พิมพ์แทน", "ภาษา", "เกี่ยวกับ", "ผู้พัฒนา", "เสียง", "ธีม", "มืด", "สว่าง", "ทดสอบการแจ้งเตือนใน 1 นาที", "อัสมาอุลฮุสนา - 99 พระนาม", "ก่อนหน้า", "ถัดไป", "เปลี่ยนเวลา", "บันทึกบันทึกและส่งทางอีเมล"},
        {"晨礼", "晌礼", "晡礼", "昏礼", "宵礼", "每番拜的时间由你自己设置。点按拜功名称即可输入时间或直接说出时间。点按声音按钮可选择静音、振动或宣礼。每天到点会自动播放宣礼。", "手机屏幕朝下时停止宣礼", "现在试听宣礼", "晨礼只使用晨礼的宣礼，其他拜功使用其他宣礼。请勿将手机调为静音，否则听不到宣礼。", "静音", "振动", "宣礼", "选择宣礼类型", "逊尼派", "什叶派", "晨礼宣礼", "逊尼派宣礼", "什叶派宣礼", "保存", "取消", "说出时间", "改为输入", "语言", "关于", "开发者", "声音", "主题", "深色", "浅色", "1 分钟后测试提醒", "真主九十九个美名", "上一个", "下一个", "修改时间", "保存日志并通过邮件发送"},
        {"ファジュル", "ズフル", "アスル", "マグリブ", "イシャー", "礼拝の時間は自分で設定します。礼拝の名前をタップすると、時間を入力するか声で伝えられます。音のボタンで消音・振動・アザーンを選べます。毎日その時刻にアザーンが鳴ります。", "スマホを伏せたときにアザーンを止める", "今すぐアザーンを試す", "ファジュルはファジュルのアザーンのみです。他の礼拝は他のアザーンを使います。アザーンが聞こえるよう、スマホを消音にしないでください。", "消音", "振動", "アザーン", "アザーンの種類を選ぶ", "スンナ派", "シーア派", "ファジュルのアザーン", "スンナ派のアザーン", "シーア派のアザーン", "保存", "キャンセル", "時間を話す", "入力する", "言語", "このアプリについて", "開発者", "音", "テーマ", "ダーク", "ライト", "1分後にアラームをテスト", "アスマウル・フスナ - 99の名前", "前へ", "次へ", "時刻を変更", "ログを保存してメールで送る"},
        {"파즈르", "주흐르", "아스르", "마그립", "이샤", "각 예배 시간을 직접 설정하세요. 예배 이름을 누르면 시간을 입력하거나 말할 수 있습니다. 소리 버튼을 눌러 무음, 진동, 아잔 중에서 고르세요. 매일 그 시간에 아잔이 재생됩니다.", "휴대폰을 뒤집어 놓으면 아잔을 멈춤", "지금 아잔 들어보기", "파즈르에는 파즈르 아잔만 있습니다. 다른 예배는 다른 아잔을 사용합니다. 아잔이 들리도록 휴대폰을 무음으로 두지 마세요.", "무음", "진동", "아잔", "아잔 종류 선택", "수니파", "시아파", "파즈르 아잔", "수니파 아잔", "시아파 아잔", "저장", "취소", "시간 말하기", "직접 입력", "언어", "정보", "개발자", "소리", "테마", "어둡게", "밝게", "1분 뒤 알람 테스트", "아스마 울 후스나 - 99개의 이름", "이전", "다음", "시간 변경", "로그를 저장하고 이메일로 보내기"},
    };

    public static int index(Context c) {
        SharedPreferences p = c.getSharedPreferences("prayer_times", Context.MODE_PRIVATE);
        String code = p.getString("lang_code", null);
        if (code == null) {
            if (p.contains("lang_index")) {
                // An older build saved a position instead of a code; turn it into the code once.
                int old = p.getInt("lang_index", 0);
                if (old < 0 || old >= OLD_CODES.length) old = 0;
                code = OLD_CODES[old];
            } else {
                // Nothing saved: a fresh install starts in English.
                code = DEFAULT_CODE;
            }
            p.edit().putString("lang_code", code).commit();
        }
        for (int i = 0; i < CODES.length; i++) {
            if (CODES[i].equals(code)) return i;
        }
        for (int i = 0; i < CODES.length; i++) {
            if (CODES[i].equals(DEFAULT_CODE)) return i;
        }
        return 0;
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

    /** The locale to speak with, for the system text to speech engine. */
    public static java.util.Locale speechLocale(Context c) {
        String code = code(c);
        String tag;
        if (code.equals("ml")) tag = "ml-IN";
        else if (code.equals("hi")) tag = "hi-IN";
        else if (code.equals("ta")) tag = "ta-IN";
        else if (code.equals("te")) tag = "te-IN";
        else if (code.equals("kn")) tag = "kn-IN";
        else if (code.equals("bn")) tag = "bn-IN";
        else if (code.equals("mr")) tag = "mr-IN";
        else if (code.equals("gu")) tag = "gu-IN";
        else if (code.equals("pa")) tag = "pa-IN";
        else if (code.equals("ur")) tag = "ur-IN";
        else if (code.equals("ar")) tag = "ar-SA";
        else if (code.equals("fa")) tag = "fa-IR";
        else if (code.equals("tr")) tag = "tr-TR";
        else if (code.equals("id")) tag = "id-ID";
        else if (code.equals("fr")) tag = "fr-FR";
        else if (code.equals("es")) tag = "es-ES";
        else if (code.equals("pt")) tag = "pt-PT";
        else if (code.equals("ru")) tag = "ru-RU";
        else if (code.equals("de")) tag = "de-DE";
        else if (code.equals("it")) tag = "it-IT";
        else if (code.equals("nl")) tag = "nl-NL";
        else if (code.equals("pl")) tag = "pl-PL";
        else if (code.equals("uk")) tag = "uk-UA";
        else if (code.equals("he")) tag = "he-IL";
        else if (code.equals("zh")) tag = "zh-CN";
        else if (code.equals("ja")) tag = "ja-JP";
        else if (code.equals("ko")) tag = "ko-KR";
        else if (code.equals("vi")) tag = "vi-VN";
        else if (code.equals("th")) tag = "th-TH";
        else if (code.equals("ms")) tag = "ms-MY";
        else if (code.equals("ne")) tag = "ne-NP";
        else if (code.equals("kk")) tag = "kk-KZ";
        else if (code.equals("az")) tag = "az-AZ";
        else if (code.equals("sw")) tag = "sw-KE";
        else if (code.equals("so")) tag = "so-SO";
        else if (code.equals("tl")) tag = "tl-PH";
        else tag = "en-IN";
        return java.util.Locale.forLanguageTag(tag);
    }

    /**
     * The display size row: its name, then the three choices, in each language, in the same order
     * as CODES. The row is one more setting in Settings, so it speaks the language the app is in.
     */
    private static final String[][] SIZE = {
        /* az */ {"Şrift ölçüsü", "Kiçik", "Orta", "Böyük"},
        /* id */ {"Ukuran tampilan", "Kecil", "Sedang", "Besar"},
        /* ms */ {"Saiz paparan", "Kecil", "Sederhana", "Besar"},
        /* de */ {"Anzeigegröße", "Klein", "Mittel", "Groß"},
        /* en */ {"Display size", "Small", "Medium", "Large"},
        /* es */ {"Tamaño del texto", "Pequeño", "Mediano", "Grande"},
        /* fr */ {"Taille du texte", "Petite", "Moyenne", "Grande"},
        /* it */ {"Dimensione del testo", "Piccola", "Media", "Grande"},
        /* sw */ {"Ukubwa wa maandishi", "Ndogo", "Wastani", "Kubwa"},
        /* nl */ {"Weergavegrootte", "Klein", "Normaal", "Groot"},
        /* pl */ {"Rozmiar tekstu", "Mały", "Średni", "Duży"},
        /* pt */ {"Tamanho do texto", "Pequeno", "Médio", "Grande"},
        /* so */ {"Cabbirka qoraalka", "Yar", "Dhexdhexaad", "Weeyn"},
        /* tl */ {"Laki ng teksto", "Maliit", "Katamtaman", "Malaki"},
        /* vi */ {"Cỡ chữ", "Nhỏ", "Vừa", "Lớn"},
        /* tr */ {"Yazı boyutu", "Küçük", "Orta", "Büyük"},
        /* ru */ {"Размер текста", "Мелкий", "Средний", "Крупный"},
        /* uk */ {"Розмір тексту", "Малий", "Середній", "Великий"},
        /* kk */ {"Мәтін өлшемі", "Кіші", "Орташа", "Үлкен"},
        /* he */ {"גודל תצוגה", "קטן", "בינוני", "גדול"},
        /* ur */ {"ڈسپلے سائز", "چھوٹا", "درمیانہ", "بڑا"},
        /* ar */ {"حجم العرض", "صغير", "متوسط", "كبير"},
        /* fa */ {"اندازه نمایش", "کوچک", "متوسط", "بزرگ"},
        /* ne */ {"देखाइ आकार", "सानो", "मध्यम", "ठूलो"},
        /* mr */ {"दर्शन आकार", "लहान", "मध्यम", "मोठा"},
        /* hi */ {"डिस्प्ले आकार", "छोटा", "मध्यम", "बड़ा"},
        /* bn */ {"প্রদর্শনের আকার", "ছোট", "মাঝারি", "বড়"},
        /* pa */ {"ਡਿਸਪਲੇ ਆਕਾਰ", "ਛੋਟਾ", "ਦਰਮਿਆਨਾ", "ਵੱਡਾ"},
        /* gu */ {"ડિસ્પ્લે કદ", "નાનું", "મધ્યમ", "મોટું"},
        /* ta */ {"திரை அளவு", "சிறியது", "நடுத்தரம்", "பெரியது"},
        /* te */ {"ప్రదర్శన పరిమాణం", "చిన్నది", "మధ్యస్థం", "పెద్దది"},
        /* kn */ {"ಪ್ರದರ್ಶನ ಗಾತ್ರ", "ಚಿಕ್ಕದು", "ಮಧ್ಯಮ", "ದೊಡ್ಡದು"},
        /* ml */ {"പ്രദർശന വലുപ്പം", "ചെറുത്", "ഇടത്തരം", "വലുത്"},
        /* th */ {"ขนาดการแสดงผล", "เล็ก", "กลาง", "ใหญ่"},
        /* zh */ {"显示大小", "小", "中", "大"},
        /* ja */ {"表示サイズ", "小", "中", "大"},
        /* ko */ {"표시 크기", "작게", "보통", "크게"},
    };

    /** which: 0 is the row's own name, 1 Small, 2 Medium, 3 Large. */
    public static String displaySize(Context c, int which) {
        if (which < 0) which = 0;
        if (which > 3) which = 3;
        int i = index(c);
        if (i < 0 || i >= SIZE.length) i = 4;
        return SIZE[i][which];
    }
}
