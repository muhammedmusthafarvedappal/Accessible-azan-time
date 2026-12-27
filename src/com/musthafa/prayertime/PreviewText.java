package com.musthafa.prayertime;

/**
 * The words on the adhan buttons: Play, Pause, Set as default, Add adhan from file, Record adhan,
 * Stop recording, Delete.
 *
 * One row per language, and the rows are in exactly the order of Lang.CODES, because a row is
 * found by the position of the chosen language in that list. A language with no words of its own
 * yet reads the English row. Keep this order when a language is added to Lang.
 */
public class PreviewText {
    public static final String[][] T = {
        /* az */ {"Play", "Pause", "Set as default", "Add adhan from file", "Record adhan", "Stop recording", "Delete"},
        /* id */ {"Putar", "Jeda", "Jadikan bawaan", "Tambah azan dari file", "Rekam azan", "Hentikan rekaman", "Hapus"},
        /* ms */ {"Main", "Jeda", "Jadikan lalai", "Tambah azan dari fail", "Rakam azan", "Hentikan rakaman", "Padam"},
        /* de */ {"Abspielen", "Pause", "Als Standard", "Azan aus Datei hinzufügen", "Azan aufnehmen", "Aufnahme stoppen", "Löschen"},
        /* en */ {"Play", "Pause", "Set as default", "Add adhan from file", "Record adhan", "Stop recording", "Delete"},
        /* es */ {"Reproducir", "Pausa", "Predeterminado", "Añadir adhan desde archivo", "Grabar adhan", "Detener grabación", "Eliminar"},
        /* fr */ {"Lire", "Pause", "Par défaut", "Ajouter un adhan depuis un fichier", "Enregistrer un adhan", "Arrêter l'enregistrement", "Supprimer"},
        /* it */ {"Riproduci", "Pausa", "Imposta come predefinito", "Aggiungi adhan da file", "Registra adhan", "Ferma registrazione", "Elimina"},
        /* sw */ {"Play", "Pause", "Set as default", "Add adhan from file", "Record adhan", "Stop recording", "Delete"},
        /* nl */ {"Afspelen", "Pauze", "Als standaard instellen", "Azan uit bestand toevoegen", "Azan opnemen", "Opname stoppen", "Verwijderen"},
        /* pl */ {"Odtwórz", "Pauza", "Ustaw jako domyślny", "Dodaj azan z pliku", "Nagraj azan", "Zatrzymaj nagrywanie", "Usuń"},
        /* pt */ {"Reproduzir", "Pausa", "Predefinido", "Adicionar adhan de ficheiro", "Gravar adhan", "Parar gravação", "Eliminar"},
        /* so */ {"Play", "Pause", "Set as default", "Add adhan from file", "Record adhan", "Stop recording", "Delete"},
        /* tl */ {"Play", "Pause", "Set as default", "Add adhan from file", "Record adhan", "Stop recording", "Delete"},
        /* vi */ {"Phát", "Tạm dừng", "Đặt làm mặc định", "Thêm azan từ tệp", "Ghi âm azan", "Dừng ghi âm", "Xóa"},
        /* tr */ {"Çal", "Duraklat", "Varsayılan yap", "Dosyadan ezan ekle", "Ezan kaydet", "Kaydı durdur", "Sil"},
        /* ru */ {"Играть", "Пауза", "По умолчанию", "Добавить азан из файла", "Записать азан", "Остановить запись", "Удалить"},
        /* uk */ {"Відтворити", "Пауза", "Зробити типовим", "Додати азан із файлу", "Записати азан", "Зупинити запис", "Видалити"},
        /* kk */ {"Қою", "Кідірту", "Әдепкі ету", "Файлдан азан қосу", "Азанды жазу", "Жазуды тоқтату", "Жою"},
        /* he */ {"הפעלה", "השהיה", "קביעה כברירת מחדל", "הוספת אזאן מקובץ", "הקלטת אזאן", "עצירת הקלטה", "מחיקה"},
        /* ur */ {"چلائیں", "روکیں", "ڈیفالٹ کریں", "فائل سے اذان شامل کریں", "اذان ریکارڈ کریں", "ریکارڈنگ روکیں", "حذف کریں"},
        /* ar */ {"تشغيل", "إيقاف مؤقت", "تعيين كافتراضي", "إضافة أذان من ملف", "تسجيل أذان", "إيقاف التسجيل", "حذف"},
        /* fa */ {"پخش", "توقف", "پیش‌فرض کن", "افزودن اذان از فایل", "ضبط اذان", "پایان ضبط", "حذف"},
        /* ne */ {"बजाउनुहोस्", "रोक्नुहोस्", "पूर्वनिर्धारित बनाउनुहोस्", "फाइलबाट अजान थप्नुहोस्", "अजान रेकर्ड गर्नुहोस्", "रेकर्डिङ रोक्नुहोस्", "मेट्नुहोस्"},
        /* mr */ {"चालवा", "थांबवा", "डीफॉल्ट करा", "फाइलमधून अजान जोडा", "अजान रेकॉर्ड करा", "रेकॉर्डिंग थांबवा", "काढा"},
        /* hi */ {"चलाएं", "रोकें", "डिफ़ॉल्ट बनाएं", "फ़ाइल से अज़ान जोड़ें", "अज़ान रिकॉर्ड करें", "रिकॉर्डिंग रोकें", "हटाएं"},
        /* bn */ {"চালান", "থামান", "ডিফল্ট করুন", "ফাইল থেকে আজান যোগ করুন", "আজান রেকর্ড করুন", "রেকর্ডিং থামান", "মুছুন"},
        /* pa */ {"ਚਲਾਓ", "ਰੋਕੋ", "ਡਿਫਾਲਟ ਕਰੋ", "ਫਾਈਲ ਤੋਂ ਅਜ਼ਾਨ ਸ਼ਾਮਲ ਕਰੋ", "ਅਜ਼ਾਨ ਰਿਕਾਰਡ ਕਰੋ", "ਰਿਕਾਰਡਿੰਗ ਰੋਕੋ", "ਮਿਟਾਓ"},
        /* gu */ {"ચલાવો", "થોભાવો", "ડિફોલ્ટ કરો", "ફાઇલમાંથી અઝાન ઉમેરો", "અઝાન રેકોર્ડ કરો", "રેકોર્ડિંગ થોભાવો", "કાઢી નાખો"},
        /* ta */ {"இயக்கு", "இடைநிறுத்து", "இயல்புநிலையாக்கு", "கோப்பிலிருந்து அதான் சேர்", "அதான் பதிவு செய்", "பதிவை நிறுத்து", "நீக்கு"},
        /* te */ {"ప్లే చేయి", "పాజ్ చేయి", "డిఫాల్ట్ చేయి", "ఫైల్ నుండి అజాన్ జోడించు", "అజాన్ రికార్డ్ చేయి", "రికార్డింగ్ ఆపు", "తొలగించు"},
        /* kn */ {"ಪ್ಲೇ ಮಾಡಿ", "ವಿರಾಮಿಸಿ", "ಡಿಫಾಲ್ಟ್ ಮಾಡಿ", "ಫೈಲ್‌ನಿಂದ ಅಜಾನ್ ಸೇರಿಸಿ", "ಅಜಾನ್ ರೆಕಾರ್ಡ್ ಮಾಡಿ", "ರೆಕಾರ್ಡಿಂಗ್ ನಿಲ್ಲಿಸಿ", "ಅಳಿಸಿ"},
        /* ml */ {"പ്ലേ ചെയ്യുക", "പോസ് ചെയ്യുക", "ഡിഫോൾട്ട് ആക്കുക", "ഫയലിൽ നിന്ന് അദാൻ ചേർക്കുക", "അദാൻ റെക്കോർഡ് ചെയ്യുക", "റെക്കോർഡിംഗ് നിർത്തുക", "ഡിലീറ്റ് ചെയ്യുക"},
        /* th */ {"เล่น", "หยุดชั่วคราว", "ตั้งเป็นค่าเริ่มต้น", "เพิ่มอาซานจากไฟล์", "บันทึกอาซาน", "หยุดบันทึก", "ลบ"},
        /* zh */ {"播放", "暂停", "设为默认", "从文件添加宣礼", "录制宣礼", "停止录音", "删除"},
        /* ja */ {"再生", "一時停止", "既定に設定", "ファイルからアザーンを追加", "アザーンを録音", "録音を停止", "削除"},
        /* ko */ {"재생", "일시정지", "기본으로 설정", "파일에서 아잔 추가", "아잔 녹음", "녹음 중지", "삭제"},
    };
}
