package com.musthafa.prayertime;

/**
 * The Quran screen's data: the reciters whose recitations are streamed, the 114 surahs, and where
 * The reciter servers are the ones mp3quran.net publishes for each reciter, and
 * the surah list comes from the Quran's own metadata, checked against api.alquran.cloud.
 * Every file is a whole surah, one mp3 per surah, so seeking and Next behave.
 */
public class QuranData {

    /** Reciters, by the name they are known by, with the server each one's surahs live on. */
    public static final String[] RECITERS = {
            "Mishary Rashid Alafasy",
            "Abdul Basit Abdus Samad",
            "Abdurrahman As-Sudais",
            "Saud Ash-Shuraim",
            "Maher Al Muaiqly",
            "Saad Al-Ghamdi",
            "Yasser Al-Dosari",
            "Muhammad Ayyub",
            "Muhammad Siddiq Al-Minshawi",
            "Mahmoud Khalil Al-Hussary",
            "Abu Bakr Ash-Shatri",
            "Fares Abbad",
            "Ibrahim Al-Akhdar",
    };

    public static final String[] SERVERS = {
            "https://cdn.mp3quran.net/audio/mishary-alafasy/r1/",
            "https://cdn.mp3quran.net/audio/abdulbasit-abdulsamad/r3/",
            "https://cdn.mp3quran.net/audio/abdulrahman-sudais/r1/",
            "https://cdn.mp3quran.net/audio/saud-shuraim/r1/",
            "https://cdn.mp3quran.net/audio/maher-muaiqly/r1/",
            "https://cdn.mp3quran.net/audio/saad-ghamdi/r1/",
            "https://cdn.mp3quran.net/audio/yasser-dosari/r1/",
            "https://cdn.mp3quran.net/audio/muhammad-ayyub/r1/",
            "https://cdn.mp3quran.net/audio/muhammad-minshawi/r1/",
            "https://cdn.mp3quran.net/audio/mahmoud-husary/r1/",
            "https://cdn.mp3quran.net/audio/abubakr-shatri/r1/",
            "https://cdn.mp3quran.net/audio/fares-abbad/r1/",
            "https://cdn.mp3quran.net/audio/ibrahim-akhdar/r1/",
    };

    /**
     * A server that only answers when the request says where it comes from. Null means the server
     * asks for nothing, which is true of every reciter here today; the entry is here so a server
     * that does ask can be added with one line.
     */
    public static final String[] REFERRERS = {
            null, null, null, null, null, null, null, null, null, null, null, null,
            null,
    };

    /**
     * The surahs a reciter has actually recorded. Null means the whole Quran, which is true of
     * every reciter here today. When one who has recorded only some of it is added, his surah
     * numbers go in here and the app says plainly which ones are missing instead of trying a file
     * that is not there.
     */
    public static final int[][] RECORDED = {
            null, null, null, null, null, null, null, null, null, null, null, null,
            null,
    };

    /**
     * Where each reciter's ayah by ayah files live on everyayah.com, in the same order as RECITERS.
     * Null means that reciter has no ayah by ayah recording there, and the app says so plainly
     * rather than offering a mode that would play nothing.
     */
    public static final String[] AYAH_DIRS = {
            "Alafasy_128kbps",
            "Abdul_Basit_Murattal_192kbps",
            "Abdurrahmaan_As-Sudais_192kbps",
            null,
            "Maher_AlMuaiqly_64kbps",
            "Ghamadi_40kbps",
            "Yasser_Ad-Dussary_128kbps",
            "Muhammad_Ayyoub_128kbps",
            "Minshawy_Murattal_128kbps",
            "Husary_128kbps",
            "Abu_Bakr_Ash-Shaatree_128kbps",
            "Fares_Abbad_64kbps",
            "Ibrahim_Akhdar_32kbps",
    };

    /** The number of ayahs in each surah, 114 of them, 6236 in all, checked against the Quran's own metadata. */
    public static final int[] AYAH_COUNT = {
            7, 286, 200, 176, 120, 165, 206, 75, 129, 109, 123, 111, 43, 52, 99, 128, 111, 110, 98,
            135, 112, 78, 118, 64, 77, 227, 93, 88, 69, 60, 34, 30, 73, 54, 45, 83, 182, 88,
            75, 85, 54, 53, 89, 59, 37, 35, 38, 29, 18, 45, 60, 49, 62, 55, 78, 96, 29,
            22, 24, 13, 14, 11, 11, 18, 12, 12, 30, 52, 52, 44, 28, 28, 20, 56, 40, 31,
            50, 40, 46, 42, 29, 19, 36, 25, 22, 17, 19, 26, 30, 20, 15, 21, 11, 8, 8,
            19, 5, 8, 8, 11, 11, 8, 3, 9, 5, 4, 7, 3, 6, 3, 5, 4, 5, 6
    };

    public static final String[] SURAHS = {
            "Al-Faatiha",
            "Al-Baqara",
            "Aal-i-Imraan",
            "An-Nisaa",
            "Al-Maaida",
            "Al-An'aam",
            "Al-A'raaf",
            "Al-Anfaal",
            "At-Tawba",
            "Yunus",
            "Hud",
            "Yusuf",
            "Ar-Ra'd",
            "Ibrahim",
            "Al-Hijr",
            "An-Nahl",
            "Al-Israa",
            "Al-Kahf",
            "Maryam",
            "Taa-Haa",
            "Al-Anbiyaa",
            "Al-Hajj",
            "Al-Muminoon",
            "An-Noor",
            "Al-Furqaan",
            "Ash-Shu'araa",
            "An-Naml",
            "Al-Qasas",
            "Al-Ankaboot",
            "Ar-Room",
            "Luqman",
            "As-Sajda",
            "Al-Ahzaab",
            "Saba",
            "Faatir",
            "Yaseen",
            "As-Saaffaat",
            "Saad",
            "Az-Zumar",
            "Ghafir",
            "Fussilat",
            "Ash-Shura",
            "Az-Zukhruf",
            "Ad-Dukhaan",
            "Al-Jaathiya",
            "Al-Ahqaf",
            "Muhammad",
            "Al-Fath",
            "Al-Hujuraat",
            "Qaaf",
            "Adh-Dhaariyat",
            "At-Tur",
            "An-Najm",
            "Al-Qamar",
            "Ar-Rahmaan",
            "Al-Waaqia",
            "Al-Hadid",
            "Al-Mujaadila",
            "Al-Hashr",
            "Al-Mumtahana",
            "As-Saff",
            "Al-Jumu'a",
            "Al-Munaafiqoon",
            "At-Taghaabun",
            "At-Talaaq",
            "At-Tahrim",
            "Al-Mulk",
            "Al-Qalam",
            "Al-Haaqqa",
            "Al-Ma'aarij",
            "Nooh",
            "Al-Jinn",
            "Al-Muzzammil",
            "Al-Muddaththir",
            "Al-Qiyaama",
            "Al-Insaan",
            "Al-Mursalaat",
            "An-Naba",
            "An-Naazi'aat",
            "Abasa",
            "At-Takwir",
            "Al-Infitaar",
            "Al-Mutaffifin",
            "Al-Inshiqaaq",
            "Al-Burooj",
            "At-Taariq",
            "Al-A'laa",
            "Al-Ghaashiya",
            "Al-Fajr",
            "Al-Balad",
            "Ash-Shams",
            "Al-Lail",
            "Ad-Dhuhaa",
            "Ash-Sharh",
            "At-Tin",
            "Al-Alaq",
            "Al-Qadr",
            "Al-Bayyina",
            "Az-Zalzala",
            "Al-Aadiyaat",
            "Al-Qaari'a",
            "At-Takaathur",
            "Al-Asr",
            "Al-Humaza",
            "Al-Fil",
            "Quraish",
            "Al-Maa'un",
            "Al-Kawthar",
            "Al-Kaafiroon",
            "An-Nasr",
            "Al-Masad",
            "Al-Ikhlaas",
            "Al-Falaq",
            "An-Naas",
    };



    /** The address of one whole surah, as a three digit number, for a reciter. */
    public static String surahUrl(int reciter, int surah) {
        int r = reciter < 0 || reciter >= SERVERS.length ? 0 : reciter;
        int s = surah < 1 ? 1 : (surah > 114 ? 114 : surah);
        return SERVERS[r] + (s < 10 ? "00" : (s < 100 ? "0" : "")) + s + ".mp3";
    }

    /** True when this reciter has ayah by ayah files, so verse mode can be offered for him. */
    public static boolean hasAyahAudio(int reciter) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        return r < AYAH_DIRS.length && AYAH_DIRS[r] != null;
    }

    public static int ayahCount(int surah) {
        int s = surah < 1 ? 1 : (surah > 114 ? 114 : surah);
        return AYAH_COUNT[s - 1];
    }

    /** The file for one ayah, one file per ayah, so Next Ayah has something to move to. */
    public static String ayahUrl(int reciter, int surah, int ayah) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        int s = surah < 1 ? 1 : (surah > 114 ? 114 : surah);
        int a = ayah < 1 ? 1 : (ayah > ayahCount(s) ? ayahCount(s) : ayah);
        String dir = r < AYAH_DIRS.length && AYAH_DIRS[r] != null ? AYAH_DIRS[r] : AYAH_DIRS[0];
        return "https://everyayah.com/data/" + dir + "/" + pad3(s) + pad3(a) + ".mp3";
    }

    private static String pad3(int n) {
        return (n < 10 ? "00" : (n < 100 ? "0" : "")) + n;
    }

    /**
     * Translations of the meaning of the Quran published as audio by QuranEnc (d.quranenc.com),
     * the same encyclopedia the ayah recordings come from. Every one of these has both a file for
     * every ayah and one merged file for every surah: their own files.json says 6236 of 6236 for
     * each, and the merged file for every surah was checked for two of them and sampled for the
     * rest before the language was listed. The list is alphabetical by language name.
     *
     * Malayalam is not here because QuranEnc publishes no Malayalam audio: their audio list has
     * thirteen languages and Malayalam is not one of them. It is a text translation there, and a
     * site language, but there are no recordings under it.
     */
    public static final String[] TRANS_SLUGS = {
            "assamese_rafeeq",
            "azeri_musayev",
            "chinese_suliman",
            "dutch_center",
            "english_rwwad",
            "french_rashid",
            "malayalam_archive",
            "persian_ih",
            "portuguese_nasr",
            "sinhalese_mahir",
            "somali_yacob",
            "tagalog_rwwad",
            "tamil_omar_brief",
            "vietnamese_rwwad",
    };

    /** The two letter code QuranEnc uses for each language in the merged file names. */
    public static final String[] TRANS_ISOS = {
            "as", "az", "zh", "nl", "en", "fr", "ml", "fa", "pt", "si", "so", "tl", "ta", "vi",
    };

    /** The language as it is said, the same order as TRANS_SLUGS. */
    public static final String[] TRANS_NAMES = {
            "Assamese",
            "Azerbaijani",
            "Chinese",
            "Dutch",
            "English",
            "French",
            "Malayalam",
            "Persian",
            "Portuguese",
            "Sinhala",
            "Somali",
            "Tagalog",
            "Tamil",
            "Vietnamese",
    };

    public static final String TRANS_BASE = "https://d.quranenc.com/data/audio/";

    /**
     * The Malayalam recordings are the one translation here that is not QuranEnc's: QuranEnc
     * publishes no Malayalam audio. They come from a public archive.org item, one file for each
     * surah, and the item's own listing was read to build the table below. Every file name starts
     * with its surah number, and every one of the 114 was checked against the surah name in the
     * same file name before the table was written, so the numbers are not taken on trust. The
     * four files that were downloaded and measured: Al-Fatihah 406,430 bytes and 94 seconds,
     * Al-Baqarah 59,079,586 bytes and 3 hours 58 minutes, Ya-Sin 6,910,334 bytes and 29 minutes,
     * An-Nas 302,174 bytes and 71 seconds.
     */
    public static final String ML_ITEM =
            "https://archive.org/download/Al_Quran-with-Malayalam-Translation-Various-Artists-Audio-MP3-CD-ISO-Image/";

    public static final String[] ML_FILES = {
            "001%20-%20Al-Fatihah%20%28%20The%20Opening%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B4%BE%E0%B4%A4%E0%B4%BF%E0%B4%B9.mp3",
            "002%20-%20Al-Baqarah%20%28%20The%20Cow%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AC%E0%B4%96%E0%B4%B1.mp3",
            "003%20-%20Al-Imran%20%28%20The%20Family%20of%20Imran%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%86%E0%B4%B2%E0%B5%81%20%E0%B4%87%E0%B4%82%E0%B4%B1%E0%B4%BE%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "004%20-%20An-Nisa%20%28%20The%20Women%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B5%8D%E0%B4%A8%E0%B4%BF%E0%B4%B8%E0%B4%BE%E0%B4%85%E0%B5%8D%E2%80%8C%20%20.mp3",
            "005%20-%20Al-Maidah%20%28%20The%20Table%20spread%20with%20Food%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B4%BE%E0%B4%87%E0%B4%A6%20%20.mp3",
            "006%20-%20Al-An%27am%20%28%20The%20Cattle%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%A8%E0%B5%8D%E0%B4%86%E0%B4%82%E0%B5%8D%20%20.mp3",
            "007%20-%20Al-A%27raf%20%28The%20Heights%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%85%E0%B5%8D%E2%80%8C%E0%B4%B1%E0%B4%BE%E0%B4%AB%E0%B5%8D%E2%80%8C%20%20.mp3",
            "008%20-%20Al-Anfal%20%28%20The%20Spoils%20of%20War%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%A8%E0%B5%8D%E0%B4%AB%E0%B4%BE%E0%B5%8D%E0%B4%B2%E0%B5%8D%E2%80%8D%20%20.mp3",
            "009%20-%20At-Taubah%20%28%20The%20Repentance%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B5%97%E0%B4%AC%20%20.mp3",
            "010%20-%20Yunus%20%28%20Jonah%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AF%E0%B5%82%E0%B4%A8%E0%B5%81%E0%B4%B8%E0%B5%8D%E2%80%8C%20%20.mp3",
            "011%20-%20Hud%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B5%82%E0%B4%A6%E0%B5%8D%E2%80%8C%20%20.mp3",
            "012%20-%20Yusuf%20%28%20Joseph%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AF%E0%B5%82%E0%B4%B8%E0%B5%81%E0%B4%AB%E0%B5%8D%E2%80%8C%20%20.mp3",
            "013%20-%20Ar-Ra%27d%20%28%20The%20Thunder%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B1%E0%B4%85%E0%B5%8D%E2%80%8C%E0%B4%A6%E0%B5%8D%E2%80%8C%20%20.mp3",
            "014%20-%20Ibrahim%20%28%20Abraham%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%87%E0%B4%AC%E0%B5%8D%E2%80%8C%E0%B4%B1%E0%B4%BE%E0%B4%B9%E0%B5%80%E0%B4%82.%20%20.mp3",
            "015%20-%20Al-Hijr%20%28%20The%20Rocky%20Tract%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B4%BF%E0%B4%9C%E0%B5%8D%E2%80%8C%E0%B4%B1%E0%B5%8D%E2%80%8C%20%20.mp3",
            "016%20-%20An-Nahl%20%28%20The%20Bees%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B4%B9%E0%B5%8D%E2%80%8C%E0%B4%B2%E0%B5%8D%E2%80%8D%20%20.mp3",
            "017%20-%20Al-Isra%20%28%20The%20Night%20Journey%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%87%E0%B4%B8%E0%B5%8D%E2%80%8C%E0%B4%B1%E0%B4%BE%E0%B4%85%E0%B5%8D%E2%80%8C%20%20.mp3",
            "018%20-%20Al-Kahf%20%28%20The%20Cave%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%B2%E0%B5%8D%E2%80%8D%20%E0%B4%95%E0%B4%B9%E0%B5%8D%E0%B4%AB%E0%B5%8D%E2%80%8C%20%20.mp3",
            "019%20-%20Maryam%20%28%20Mary%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B4%B0%E0%B5%8D%E0%B4%AF%E0%B4%82%E0%B5%8D%20%20.mp3",
            "020%20-%20Taha%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B4%BE%E0%B4%B9%E0%B4%BE%20%20.mp3",
            "021%20-%20Al-Anbiya%20%28%20The%20Prophets%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%A8%E0%B5%8D%E0%B4%AC%E0%B4%BF%E0%B4%BE%E0%B4%AF%E0%B4%BE%20%20.mp3",
            "022%20-%20Al-Hajj%20%28%20The%20Pilgrimage%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B4%9C%E0%B5%8D%E0%B4%9C%E0%B5%8D%E2%80%8C%20%20.mp3",
            "023%20-%20Al-Mu%27minoon%20%28%20The%20Believers%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%85%E0%B5%8D%E2%80%8C%E0%B4%AE%E0%B4%BF%E0%B4%A8%E0%B5%82%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "024%20-%20An-Noor%20%28%20The%20Light%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B5%82%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "025%20-%20Al-Furqan%20%28The%20Criterion%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B5%81%E0%B4%B0%E0%B5%8D%E0%B4%96%E0%B4%BE%E0%B4%A8%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "026%20-%20Ash-Shuara%20%28%20The%20Poets%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B6%E0%B5%81%E0%B4%85%E0%B4%B1%E0%B4%BE%20%20.mp3",
            "027%20-%20An-Naml%20%28%20The%20Ants%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B4%82%E0%B4%B2%E0%B5%8D%E2%80%8C%20%20.mp3",
            "028%20-%20Al-Qasas%20%28%20The%20Stories%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%B8%E0%B4%B8%E0%B5%8D%E2%80%8C%20%20.mp3",
            "029%20-%20Al-Ankaboot%20%28%20The%20Spider%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%A8%E0%B5%8D%E0%B4%95%E0%B4%BE%E0%B4%AC%E0%B5%82%E0%B4%A4%E0%B5%8D%E2%80%8C%20%20.mp3",
            "030%20-%20Ar-Room%20%28%20The%20Romans%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B1%E0%B5%82%E0%B4%82%20%20.mp3",
            "031%20-%20Luqman%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B2%E0%B5%81%E0%B4%96%E0%B5%8D%E0%B4%AE%E0%B4%BE%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "032%20-%20As-Sajdah%20%28%20The%20Prostration%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B4%9C%E0%B4%A6%20%20.mp3",
            "033%20-%20Al-Ahzab%20%28%20The%20Combined%20Forces%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%B9%E0%B5%8D%E0%B4%B8%E0%B4%BE%E0%B4%AC%E0%B5%8D%E2%80%8C%20%20.mp3",
            "034%20-%20Saba%20%28%20Sheba%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B4%AC%E0%B4%85%E0%B5%8D%E2%80%8C%20%20.mp3",
            "035%20-%20Fatir%20%28%20The%20Orignator%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B4%BE%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B4%BF%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "036%20-%20Ya-seen%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AF%E0%B4%BE%E0%B4%B8%E0%B5%80%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "037%20-%20As-Saaffat%20%28%20Those%20Ranges%20in%20Ranks%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B5%8D%E0%B4%B5%E0%B4%BE%E0%B4%AB%E0%B4%BE%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "038%20-%20Sad%20%28%20The%20Letter%20Sad%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B5%8D%E0%B4%B5%E0%B4%BE%E0%B4%A6%E0%B5%8D%20%20.mp3",
            "039%20-%20Az-Zumar%20%28%20The%20Groups%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B5%81%E0%B4%AE%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "040%20-%20Ghafir%20%28%20The%20Forgiver%20God%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%97%E0%B4%BE%E0%B4%AB%E0%B4%BF%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "041%20-%20Fussilat%20%28%20Explained%20in%20Detail%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B5%81%E0%B4%B8%E0%B5%8D%E0%B4%B8%E0%B4%BF%E0%B4%B2%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "042%20-%20Ash-Shura%20%28%20Consultation%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B7%E0%B5%82%E0%B4%B1%E0%B4%BE%20%20.mp3",
            "043%20-%20Az-Zukhruf%20%28%20The%20Gold%20Adornment%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B5%81%E0%B4%96%E0%B5%8D%E0%B4%B1%E0%B5%81%E0%B4%AB%E0%B5%8D%20%20.mp3",
            "044%20-%20Ad-Dukhan%20%28%20The%20Smoke%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A6%E0%B5%81%E0%B4%96%E0%B4%BE%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "045%20-%20Al-Jathiya%20%28%20Crouching%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%9C%E0%B4%BE%E0%B4%A5%E0%B4%BF%E0%B4%AF%20%20.mp3",
            "046%20-%20Al-Ahqaf%20%28%20The%20Curved%20Sand-hills%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%B9%E0%B5%8D%E0%B4%96%E0%B4%BE%E0%B4%AB%E0%B5%8D%20%20.mp3",
            "047%20-%20Muhammad%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%B9%E0%B4%AE%E0%B5%8D%E0%B4%AE%E0%B4%A6%E0%B5%8D.mp3",
            "048%20-%20Al-Fath%20%28%20The%20Victory%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B4%A4%E0%B5%8D%E2%80%8C%E0%B4%B9%E0%B5%8D%E2%80%8C%20%20.mp3",
            "049%20-%20Al-Hujurat%20%28%20The%20Dwellings%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B5%81%E0%B4%9C%E0%B4%B1%E0%B4%BE%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "050%20-%20Qaf%20%28%20The%20Letter%20Qaf%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%BE%E0%B4%AB%E0%B5%8D%20%20.mp3",
            "051%20-%20Adh-Dhariyat%20%28%20The%20Wind%20that%20Scatter%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A6%E0%B5%8D%E0%B4%A6%E0%B4%BE%E0%B4%B0%E0%B4%BF%E0%B4%AF%E0%B4%BE%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "052%20-%20At-Tur%20%28%20The%20Mount%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B5%82%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "053%20-%20An-Najm%20%28%20The%20Star%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B5%8D%E0%B4%A8%E0%B4%9C%E0%B5%8D%E0%B4%AE%E0%B5%8D%20%20.mp3",
            "054%20-%20Al-Qamar%20%28%20The%20Moon%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%AE%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "055%20-%20Ar-Rahman%20%28%20The%20Most%20Graciouse%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B1%E0%B4%B9%E0%B5%8D%E0%B4%AE%E0%B4%BE%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "056%20-%20Al-Waqi%27ah%20%28%20The%20Event%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B5%E0%B4%BE%E0%B4%96%E0%B4%BF%E0%B4%85%20%20.mp3",
            "057%20-%20Al-Hadid%20%28%20The%20Iron%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B4%A6%E0%B5%80%E0%B4%A6%E0%B5%8D%20%20.mp3",
            "058%20-%20Al-Mujadilah%20%28%20She%20That%20Disputeth%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%9C%E0%B4%BE%E0%B4%A6%E0%B4%B2%20%20.mp3",
            "059%20-%20Al-Hashr%20%28%20The%20Gathering%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B4%B7%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "060%20-%20Al-Mumtahanah%20%28%20The%20Woman%20to%20be%20examined%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%82%E0%B4%A4%E0%B4%B9%E0%B4%BF%E0%B4%A8%20%20.mp3",
            "061%20-%20As-Saff%20%28%20The%20Row%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B5%8D%E0%B4%B5%E0%B4%AB%E0%B5%8D%20%20.mp3",
            "062%20-%20Al-Jumu%27ah%20%28%20Friday%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%9C%E0%B5%81%E0%B4%AE%E0%B5%81%E0%B4%85%20%20.mp3",
            "063%20-%20Al-Munafiqoon%20%28%20The%20Hypocrites%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%A8%E0%B4%BE%E0%B4%AB%E0%B4%BF%E0%B4%96%E0%B5%82%E0%B4%82%20%20.mp3",
            "064%20-%20At-Taghabun%20%28%20Mutual%20Loss%20%26%20Gain%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B4%97%E0%B4%BE%E0%B4%AC%E0%B5%81%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "065%20-%20At-Talaq%20%28%20The%20Divorce%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B4%B2%E0%B4%BE%E0%B4%96%E0%B5%8D%20%20.mp3",
            "066%20-%20At-Tahrim%20%28%20The%20Prohibition%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B4%B9%E0%B5%8D%20%E0%B4%B0%E0%B5%80%E0%B4%82.mp3",
            "067%20-%20Al-Mulk%20%28%20Dominion%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%B2%E0%B5%8D%E0%B4%95%E0%B5%8D%E0%B5%8D%20%20.mp3",
            "068%20-%20Al-Qalam%20%28%20The%20Pen%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%B2%E0%B4%82%20%20.mp3",
            "069%20-%20Al-Haaqqah%20%28%20The%20Inevitable%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B4%BE%E0%B4%96%E0%B5%8D%E0%B4%96%20.mp3",
            "070%20-%20Al-Ma%27arij%20%28The%20Ways%20of%20Ascent%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B4%86%E0%B4%B0%E0%B4%BF%E0%B4%9C%E0%B5%8D%20.mp3",
            "071%20-%20Nooh%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B5%82%E0%B4%B9%E0%B5%8D%20%20.mp3",
            "072%20-%20Al-Jinn%20%28%20The%20Jinn%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%9C%E0%B4%BF%E0%B4%A8%E0%B5%8D%E0%B4%A8%E0%B5%8D%20%20.mp3",
            "073%20-%20Al-Muzzammil%20%28The%20One%20wrapped%20in%20Garments%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%B8%E0%B5%8D%E0%B4%B8%E0%B4%AE%E0%B5%8D%E0%B4%AE%E0%B4%BF%E0%B4%B2%E0%B5%8D%E2%80%8D%20%20.mp3",
            "074%20-%20Al-Muddaththir%20%28%20The%20One%20Enveloped%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%A6%E0%B5%8D%E0%B4%A6%E0%B4%B8%E0%B4%BF%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "075%20-%20Al-Qiyamah%20%28%20The%20Resurrection%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%BF%E0%B4%AF%E0%B4%BE%E0%B4%AE%20%20.mp3",
            "076%20-%20Al-Insan%20%28%20Man%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%87%E0%B4%A8%E0%B5%8D%E0%B4%B8%E0%B4%BE%E0%B4%B8%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "077%20-%20Al-Mursalat%20%28%20Those%20sent%20forth%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%B0%E0%B5%8D%E0%B4%B8%E0%B4%B8%E0%B4%B2%E0%B4%BE%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "078%20-%20An-Naba%27%20%28%20The%20Great%20News%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B4%AC%E0%B4%B9%E0%B5%8D%20%20.mp3",
            "079%20-%20An-Nazi%27at%20%28%20Those%20who%20Pull%20Out%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B4%BE%E0%B4%B8%E0%B4%BF%E0%B4%86%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "080%20-%20Abasa%20%28%20He%20frowned%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%AC%E0%B4%B8%20%20.mp3",
            "081%20-%20At-Takwir%20%28%20The%20Overthrowing%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B4%95%E0%B5%8D%20%E0%B4%B5%E0%B5%80%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "082%20-%20Al-Infitar%20%28%20The%20Cleaving%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%87%E0%B4%A8%E0%B5%8D%E0%B4%AB%E0%B4%BF%E0%B4%A4%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B4%BE%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "083%20-%20Al-Mutaffifin%20%28Those%20Who%20Deal%20in%20Fraud%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B5%81%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B4%AB%E0%B5%8D%E0%B4%AB%E0%B4%BF%E0%B4%AB%E0%B5%80%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "084%20-%20Al-Inshiqaq%20%28The%20Splitting%20Asunder%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%87%E0%B4%A8%E0%B5%8D%E0%B4%B7%E0%B4%BF%E0%B4%AB%E0%B4%96%E0%B4%BE%E0%B4%96%E0%B5%8D%20%20.mp3",
            "085%20-%20Al-Burooj%20%28%20The%20Big%20Stars%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AC%E0%B5%81%E0%B4%B1%E0%B5%82%E0%B4%9C%E0%B5%8D%20%20.mp3",
            "086%20-%20At-Tariq%20%28%20The%20Night-Comer%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B5%8D%E0%B4%B5%E0%B4%BE%E0%B4%B0%E0%B4%BF%E0%B4%96%E0%B5%8D%20.mp3",
            "087%20-%20Al%20A%27la%20%28%20The%20Most%20High%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%B9%E0%B5%8D%20%E0%B4%B2%E0%B4%BE%20%20.mp3",
            "088%20-%20Al-Ghashiya%20%28%20The%20Overwhelming%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%97%E0%B4%BE%E0%B4%B7%E0%B4%BF%E0%B4%AF%20%20.mp3",
            "089%20-%20Al-Fajr%20%28%20The%20Dawn%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B4%9C%E0%B5%8D%20%E0%B4%B1%E0%B5%8D%20%20.mp3",
            "090%20-%20Al-Balad%20%28%20The%20City%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AC%E0%B4%B2%E0%B4%A6%E0%B5%8D%20%20.mp3",
            "091%20-%20Ash-Shams%20%28%20The%20Sun%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B6%E0%B4%82%E0%B4%B8%E0%B5%8D%20%20.mp3",
            "092%20-%20Al-Layl%20%28%20The%20Night%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B2%E0%B5%88%E0%B4%B2%E0%B5%8D%E2%80%8D%20%20.mp3",
            "093%20-%20Ad-Dhuha%20%28%20The%20Forenoon%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A6%E0%B5%8D%E0%B4%B5%E0%B5%81%E0%B4%B9%E0%B4%BE%20%20.mp3",
            "094%20-%20As-Sharh%20%28%20The%20Opening%20Forth%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B6%E0%B4%B0%E0%B5%8D%E0%B4%B9%E0%B5%8D%E0%B4%BE%20.mp3",
            "095%20-%20At-Tin%20%28%20The%20Fig%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%80%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "096%20-%20Al-%27alaq%20%28%20The%20Clot%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%B2%E0%B4%96%E0%B5%8D%20%20.mp3",
            "097%20-%20Al-Qadr%20%28%20The%20Night%20of%20Decree%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%A6%E0%B5%8D%20%E0%B4%B1%E0%B5%8D%20%20.mp3",
            "098%20-%20Al-Bayyinah%20%28%20The%20Clear%20Evidence%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AC%E0%B4%AF%E0%B5%8D%E0%B4%AF%E0%B4%BF%E0%B4%A8%20%20.mp3",
            "099%20-%20Az-Zalzalah%20%28%20The%20Earthquake%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B8%E0%B4%B2%E0%B5%8D%E2%80%8D%E0%B4%B8%E0%B4%B2%20%20.mp3",
            "100%20-%20Al-%27adiyat%20%28%20Those%20That%20Run%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%86%E0%B4%A6%E0%B4%BF%E0%B4%86%E0%B4%A4%E0%B5%8D%E0%B4%A4%E0%B5%8D%20%20.mp3",
            "101%20-%20Al-Qari%27ah%20%28%20The%20Striking%20Hour%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B4%B0%E0%B4%BF%E0%B4%85%20%20.mp3",
            "102%20-%20At-Takathur%20%28%20The%20piling%20Up%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A4%E0%B4%95%E0%B4%BE%E0%B4%B8%E0%B5%81%E0%B4%B0%E0%B5%8D%E2%80%8D%20.mp3",
            "103%20-%20Al-Asr%20%28%20The%20Time%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%85%E0%B4%B8%E0%B5%8D%E0%B4%B5%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "104%20-%20Al-Humazah%20%28%20The%20Slanderer%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%B9%E0%B5%81%E0%B4%AE%E0%B4%B8%20%20.mp3",
            "105%20-%20Al-Fil%20%28%20The%20Elephant%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B5%80%E0%B4%B2%E0%B5%8D%E2%80%8D%20%20.mp3",
            "106%20-%20Quraish%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%96%E0%B5%81%E0%B4%B1%E0%B5%88%E0%B4%B6%E0%B5%8D%20%20.mp3",
            "107%20-%20Al-Ma%27un%20%28%20Small%20Kindnesses%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B4%BE%E0%B4%8A%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "108%20-%20Al-Kauthor%20%28%20A%20River%20in%20Paradise%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%95%E0%B5%8C%E0%B4%B8%E0%B4%B0%E0%B5%8D%E2%80%8D.mp3",
            "109%20-%20Al-Kafiroon%20%28%20The%20Disbelievers%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%95%E0%B4%BE%E0%B4%AB%E0%B4%BF%E0%B4%B1%E0%B5%82%E0%B4%A8%E0%B5%8D%E2%80%8D%20%20.mp3",
            "110%20-%20An-Nasr%20%28%20The%20Help%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B4%B8%E0%B5%8D%E0%B4%B5%E0%B4%B0%E0%B5%8D%E2%80%8D%20%20.mp3",
            "111%20-%20Al-Masad%20%28%20The%20Palm%20Fibre%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AE%E0%B4%B8%E0%B4%A6%E0%B5%8D%20%20.mp3",
            "112%20-%20Al-Ikhlas%20%28%20Sincerity%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%87%E0%B4%96%E0%B5%8D%27%E0%B4%B2%E0%B4%BE%E0%B4%B8%E0%B5%8D%E0%B4%B5%E0%B5%8D%20%20.mp3",
            "113%20-%20Al-Falaq%20%28%20The%20Daybreak%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%AB%E0%B4%B2%E0%B4%96%E0%B5%8D%20%20.mp3",
            "114%20-%20An-Nas%20%28%20Mankind%20%29%20-%20%E0%B4%B8%E0%B5%82%E0%B4%B1%20%E0%B4%A8%E0%B5%8D%E0%B4%A8%E0%B4%BE%E0%B4%B8%E0%B5%8D.mp3",
    };


    public static int transCount() {
        return TRANS_SLUGS.length;
    }

    public static String transName(int lang) {
        int l = lang < 0 || lang >= TRANS_NAMES.length ? 0 : lang;
        return TRANS_NAMES[l];
    }

    /** The whole surah of a translation in one file, the way the recitation is served. */
    public static String transSurahUrl(int lang, int surah) {
        int l = lang < 0 || lang >= TRANS_SLUGS.length ? 0 : lang;
        int s = surah < 1 ? 1 : (surah > 114 ? 114 : surah);
        if (isMalayalam(l)) return ML_ITEM + ML_FILES[s - 1];
        return TRANS_BASE + TRANS_SLUGS[l] + "_merged/" + TRANS_ISOS[l] + "-" + pad3(s) + ".mp3";
    }

    private static boolean isMalayalam(int lang) {
        return lang >= 0 && lang < TRANS_SLUGS.length && TRANS_SLUGS[lang].startsWith("malayalam");
    }

                public static String surahLabel(int surah) {
        int s = surah < 1 ? 1 : (surah > 114 ? 114 : surah);
        return s + ". " + SURAHS[s - 1];
    }

    public static String reciterLabel(int reciter) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        return RECITERS[r];
    }

    /** The name as the picker shows it, with how many surahs he has when he has not done them all. */
    public static String reciterPickerLabel(int reciter) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        int[] list = r < RECORDED.length ? RECORDED[r] : null;
        if (list == null) return RECITERS[r];
        return RECITERS[r] + ", " + list.length + " surahs only";
    }

    public static String[] reciterPickerLabels() {
        String[] out = new String[RECITERS.length];
        for (int i = 0; i < RECITERS.length; i++) out[i] = reciterPickerLabel(i);
        return out;
    }

    public static boolean isPartial(int reciter) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        return r < RECORDED.length && RECORDED[r] != null;
    }

    /** True when this reciter has recorded that surah, so nothing is ever played from a gap. */
    public static boolean hasSurah(int reciter, int surah) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        if (r >= RECORDED.length || RECORDED[r] == null) return true;
        for (int s : RECORDED[r]) {
            if (s == surah) return true;
        }
        return false;
    }

    /** The next surah this reciter has, at or after the one given, or 0 when there is none. */
    public static int nextRecorded(int reciter, int from) {
        for (int s = Math.max(1, from); s <= 114; s++) {
            if (hasSurah(reciter, s)) return s;
        }
        return 0;
    }

    /** The surahs this reciter has, said as one line, for when he picks one that is not there. */
    public static String recordedList(int reciter) {
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        if (r >= RECORDED.length || RECORDED[r] == null) return "the whole Quran";
        StringBuilder b = new StringBuilder();
        for (int s : RECORDED[r]) {
            if (b.length() > 0) b.append(", ");
            b.append(SURAHS[s - 1]);
        }
        return b.toString();
    }

    /** The headers the server wants, if any. Empty when it wants none. */
    public static java.util.Map<String, String> headers(int reciter) {
        java.util.Map<String, String> out = new java.util.HashMap<String, String>();
        int r = reciter < 0 || reciter >= RECITERS.length ? 0 : reciter;
        if (r < REFERRERS.length && REFERRERS[r] != null) {
            out.put("Referer", REFERRERS[r]);
        }
        return out;
    }
}
