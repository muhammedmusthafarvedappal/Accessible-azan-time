package com.musthafa.prayertime;

/**
 * The five dhikrs' meaning and benefits, in the app's languages.
 *
 * Each row is ten lines for one language: the meaning of the five dhikrs first, then the benefits
 * of the five, in the same order as Dhikr. A null row means that language has not been written yet,
 * and the screen then reads English and says so. Nothing is ever machine turned into another
 * language and passed off as a translation.
 *
 * The meaning is the sense of the Arabic, not a word for word rendering, and where a language has
 * an established religious vocabulary it is used: for example the Urdu and Hindi keep the Arabic
 * terms that are already used in those languages for praise, forgiveness and blessings.
 */
public class DhikrText {

    /** Language codes, the same codes Lang uses. */
    public static final String[] CODES = {
            "az", "id", "ms", "de", "en", "es", "fr", "it", "sw", "nl", "pl", "pt", "so", "tl", "vi", "tr",
            "ru", "uk", "kk", "he", "ur", "ar", "fa", "ne", "mr", "hi", "bn", "pa", "gu", "ta", "te", "kn",
            "ml", "th", "zh", "ja", "ko",
    };

    /** Ten lines per language, or null when that language is not written yet. */
    public static final String[][] TEXT = {

        // Azerbaijani
        {
            "Allah pakdır və həmd Ona məxsusdur. Allah pakdır, Ən Ucadır.",
            "Bağışlanma diləyirəm Allahdan, Ondan başqa ilah yoxdur, O diridir və hər şeyi qoruyandır, və Ona tövbə edirəm.",
            "Allahdan başqa ilah yoxdur, O təkdir, şəriki yoxdur. Mülk və həmd Ona məxsusdur, və O hər şeyə qadirdir.",
            "Güc və qüvvət yalnız Allahın köməyi ilədir, O Ucadır və Böyükdür.",
            "Allahım, Muhəmmədə və onun ailəsinə rəhmət et.",
            "Faydası: qəlbin rahatlığı, Allahın razılığı və savabı.",
            "Faydası: günahlar bağışlanır, qəlbin yükü yüngülləşir və çətinlikdə rahatlıq gəlir.",
            "Faydası: iman güclənir, böyük savab verilir və gündəlik həyatında qoruyur.",
            "Faydası: çətinlikdə güc və səbir, Allaha təvəkkül edə bilmək.",
            "Faydası: qəlbə sevinc və bərəkət dolur, Peyğəmbərə olan sevgi artır.",
        },

        // Indonesian
        {
            "Maha Suci Allah dan segala puji bagi-Nya. Maha Suci Allah, Yang Maha Agung.",
            "Aku memohon ampun kepada Allah, yang tiada tuhan selain Dia, Yang Maha Hidup, Yang Maha Berdiri sendiri, dan aku bertaubat kepada-Nya.",
            "Tiada tuhan selain Allah semata, tiada sekutu bagi-Nya. Milik-Nya kerajaan dan bagi-Nya segala puji, dan Dia Maha Kuasa atas segala sesuatu.",
            "Tiada daya dan tiada kekuatan kecuali dengan pertolongan Allah, Yang Maha Tinggi, Yang Maha Besar.",
            "Ya Allah, limpahkanlah selawat kepada Nabi Muhammad dan kepada keluarga Nabi Muhammad.",
            "Manfaat: hati menjadi tenang, serta mendapat keredaan dan pahala daripada Allah.",
            "Manfaat: dosa diampunkan, beban di hati menjadi ringan, dan kesulitan mendapat kelegaan.",
            "Manfaat: iman menjadi kukuh, pahala yang besar diberi, dan ia menjaga dirinya dalam kehidupan seharian.",
            "Manfaat: kekuatan dan kesabaran dalam kesusahan, serta kemampuan berserah diri kepada Allah.",
            "Manfaat: hati dipenuhi kegembiraan dan keberkatan, dan cinta kepada Nabi bertambah.",
        },

        // Malay
        {
            "Maha Suci Allah dan segala pujian bagi-Nya. Maha Suci Allah, Yang Maha Agung.",
            "Aku memohon keampunan daripada Allah, yang tiada tuhan selain Dia, Yang Maha Hidup, Yang Maha Berdiri sendiri, dan aku bertaubat kepada-Nya.",
            "Tiada tuhan selain Allah semata-mata, tiada sekutu bagi-Nya. Milik-Nya kerajaan dan bagi-Nya segala pujian, dan Dia Maha Berkuasa atas segala sesuatu.",
            "Tiada daya dan tiada kekuatan melainkan dengan pertolongan Allah, Yang Maha Tinggi, Yang Maha Besar.",
            "Ya Allah, limpahkanlah selawat kepada Nabi Muhammad dan kepada keluarga Nabi Muhammad.",
            "Manfaat: hati menjadi tenang, serta mendapat keredaan dan pahala daripada Allah.",
            "Manfaat: dosa diampunkan, beban di hati menjadi ringan, dan kesusahan mendapat kelegaan.",
            "Manfaat: iman menjadi kukuh, pahala yang besar diberi, dan ia menjadi penjaga dalam kehidupan seharian.",
            "Manfaat: kekuatan dan kesabaran dalam kesusahan, serta kemampuan berserah diri kepada Allah.",
            "Manfaat: hati dipenuhi kegembiraan dan keberkatan, dan cinta kepada Nabi bertambah.",
        },

        // German
        {
            "Gepriesen sei Allah und Ihm gebührt das Lob. Gepriesen sei Allah, der Allerhöchste.",
            "Ich bitte Allah um Vergebung, außer dem es keinen Gott gibt, den Lebendigen, den Beständigen, und ich wende mich Ihm reuig zu.",
            "Es gibt keinen Gott außer Allah allein, ohne Teilhaber. Sein ist die Herrschaft und Sein ist das Lob, und Er ist zu allem imstande.",
            "Es gibt keine Macht und keine Kraft außer durch Allah, den Allerhöchsten, den Gewaltigen.",
            "O Allah, segne Muhammad und die Familie Muhammads.",
            "Nutzen: Ruhe für das Herz, und Allahs Wohlgefallen und Lohn.",
            "Nutzen: Sünden werden vergeben, die Last auf dem Herzen wird leichter, und in der Not kommt Erleichterung.",
            "Nutzen: der Glaube wird stärker, großer Lohn wird gegeben, und es behütet ihn im täglichen Leben.",
            "Nutzen: Kraft und Geduld in der Not, und die Fähigkeit, sich auf Allah zu verlassen.",
            "Nutzen: Freude und Segen erfüllen das Herz, und die Liebe zum Propheten wächst.",
        },

        // English
        {
            "Glory be to Allah, and praise be to Him. Glory be to Allah, the Most Great.",
            "I seek the forgiveness of Allah, besides whom there is no god, the Ever-Living, the Sustainer, and I turn to Him in repentance.",
            "There is no god but Allah alone, with no partner. His is the kingdom and His is the praise, and He is able to do all things.",
            "There is no power and no strength except with Allah, the Most High, the Most Great.",
            "O Allah, send blessings on Muhammad and on the family of Muhammad.",
            "Benefits: peace of mind, and the pleasure and reward of Allah.",
            "Benefits: sins are forgiven, the heaviness of the heart lifts, and there is relief in hardship.",
            "Benefits: faith grows stronger, a great reward is given, and it guards him through his daily life.",
            "Benefits: strength and patience in hardship, and the ability to place his trust in Allah.",
            "Benefits: joy and blessing fill the heart, and love for the Prophet grows.",
        },

        // Spanish
        {
            "Gloria a Allah y alabanza a Él. Gloria a Allah, el Más Grande.",
            "Pido perdón a Allah, fuera de quien no hay divinidad, el Viviente, el que todo lo sostiene, y me vuelvo a Él arrepentido.",
            "No hay divinidad sino Allah solo, sin asociado. Suyo es el reino y Suya es la alabanza, y Él es capaz de toda cosa.",
            "No hay fuerza ni poder sino con Allah, el Altísimo, el Más Grande.",
            "Oh Allah, bendice a Muhammad y a la familia de Muhammad.",
            "Beneficios: paz para el corazón, y el agrado y la recompensa de Allah.",
            "Beneficios: los pecados son perdonados, se aligera la carga del corazón, y llega el alivio en la dificultad.",
            "Beneficios: la fe se fortalece, se da una gran recompensa, y le protege en su vida diaria.",
            "Beneficios: fuerza y paciencia en la dificultad, y poder confiar en Allah.",
            "Beneficios: la alegría y la bendición llenan el corazón, y crece el amor al Profeta.",
        },

        // French
        {
            "Gloire à Allah et louange à Lui. Gloire à Allah, le Très Grand.",
            "Je demande pardon à Allah, en dehors de qui il n'y a pas de divinité, le Vivant, Celui qui subsiste par Lui-même, et je reviens à Lui en me repentant.",
            "Il n'y a de divinité qu'Allah seul, sans associé. À Lui la royauté et à Lui la louange, et Il est capable de toute chose.",
            "Il n'y a de force et de puissance que par Allah, le Très Haut, le Très Grand.",
            "Ô Allah, prie sur Muhammad et sur la famille de Muhammad.",
            "Bienfaits : la paix du cœur, et l'agrément et la récompense d'Allah.",
            "Bienfaits : les péchés sont pardonnés, le poids du cœur s'allège, et l'épreuve trouve son soulagement.",
            "Bienfaits : la foi se renforce, une grande récompense est donnée, et cela le protège dans sa vie de chaque jour.",
            "Bienfaits : la force et la patience dans l'épreuve, et la capacité de s'en remettre à Allah.",
            "Bienfaits : la joie et la bénédiction remplissent le cœur, et l'amour du Prophète grandit.",
        },

        // Italian
        {
            "Gloria ad Allah e a Lui la lode. Gloria ad Allah, il Più Grande.",
            "Chiedo perdono ad Allah, fuori del quale non c'è divinità, il Vivente, il Sussistente, e a Lui torno pentito.",
            "Non c'è divinità all'infuori di Allah solo, senza associati. Suo è il regno e Sua è la lode, ed Egli è capace di ogni cosa.",
            "Non c'è forza né potenza se non con Allah, l'Altissimo, il Più Grande.",
            "O Allah, benedici Muhammad e la famiglia di Muhammad.",
            "Benefici: pace del cuore, e il gradimento e la ricompensa di Allah.",
            "Benefici: i peccati sono perdonati, il peso del cuore si alleggerisce, e nella difficoltà arriva il sollievo.",
            "Benefici: la fede si rafforza, viene data una grande ricompensa, e lo protegge nella vita di ogni giorno.",
            "Benefici: forza e pazienza nella difficoltà, e la capacità di affidarsi ad Allah.",
            "Benefici: gioia e benedizione riempiono il cuore, e cresce l'amore per il Profeta.",
        },

        // Swahili
        {
            "Utukufu ni wa Allah na sifa zote ni zake. Utukufu ni wa Allah, aliye mkubwa kabisa.",
            "Ninaomba msamaha kwa Allah, ambaye hakuna mungu isipokuwa yeye, aliye hai na anayesimamia kila kitu, na ninatubu kwake.",
            "Hakuna mungu isipokuwa Allah peke yake, hana mshirika. Ufalme ni wake na sifa ni zake, na yeye ni muweza wa kila kitu.",
            "Hakuna nguvu wala uwezo isipokuwa kwa msaada wa Allah, aliye juu na mkubwa.",
            "Ee Allah, mrehemu Mtume Muhammad na familia yake.",
            "Faida: utulivu wa moyo, na radhi na thawabu za Allah.",
            "Faida: dhambi zinasamehewa, mzigo wa moyo unapungua, na shida hupata nafuu.",
            "Faida: imani inaimarika, thawabu kubwa hutolewa, na inamlinda katika maisha ya kila siku.",
            "Faida: nguvu na subira wakati wa shida, na uwezo wa kumtegemea Allah.",
            "Faida: furaha na baraka hujaa moyoni, na upendo kwa Mtume unaongezeka.",
        },

        // Dutch
        {
            "Verheven is Allah, en alle lof is aan Hem. Verheven is Allah, de Meest Verhevene.",
            "Ik vraag Allah om vergeving, naast wie er geen god is, de Eeuwig Levende, de Onderhouder, en ik keer mij in berouw tot Hem.",
            "Er is geen god dan Allah alleen, zonder deelgenoot. Van Hem is het koninkrijk en van Hem is de lof, en Hij is tot alles in staat.",
            "Er is geen kracht en geen macht dan met Allah, de Allerhoogste, de Meest Verhevene.",
            "O Allah, zend zegeningen over Muhammad en over de familie van Muhammad.",
            "Voordelen: rust in het hart, en het welbehagen en de beloning van Allah.",
            "Voordelen: zonden worden vergeven, de zwaarte van het hart neemt af, en er is verlichting in tegenspoed.",
            "Voordelen: het geloof wordt sterker, een grote beloning wordt gegeven, en het beschermt hem in zijn dagelijks leven.",
            "Voordelen: kracht en geduld in tegenspoed, en het vermogen om op Allah te vertrouwen.",
            "Voordelen: vreugde en zegen vervullen het hart, en de liefde voor de Profeet groeit.",
        },

        // Polish
        {
            "Chwała Allahowi i Jemu należy się pochwała. Chwała Allahowi, Największemu.",
            "Proszę Allaha o przebaczenie, poza którym nie ma boga, Żyjącego, Podtrzymującego wszystko, i zwracam się do Niego w skrusze.",
            "Nie ma boga oprócz samego Allaha, bez wspólnika. Do Niego należy królestwo i do Niego należy chwała, i On jest władny nad wszystkim.",
            "Nie ma siły ani mocy bez Allaha, Najwyższego, Największego.",
            "O Allahu, ześlij błogosławieństwo na Muhammada i na rodzinę Muhammada.",
            "Korzyści: spokój serca oraz zadowolenie i nagroda od Allaha.",
            "Korzyści: grzechy zostają wybaczone, ciężar serca się zmniejsza, a w trudnościach przychodzi ulga.",
            "Korzyści: wiara się wzmacnia, otrzymuje się wielką nagrodę, i chroni go to w codziennym życiu.",
            "Korzyści: siła i cierpliwość w trudnościach oraz zdolność zaufania Allahowi.",
            "Korzyści: radość i błogosławieństwo wypełniają serce, a miłość do Proroka rośnie.",
        },

        // Portuguese
        {
            "Glorificado seja Allah e a Ele o louvor. Glorificado seja Allah, o Muito Grande.",
            "Peço perdão a Allah, fora de quem não há divindade, o Vivente, o que tudo sustenta, e volto-me para Ele arrependido.",
            "Não há divindade senão Allah, único, sem associado. Dele é o reino e Dele é o louvor, e Ele é capaz de todas as coisas.",
            "Não há força nem poder senão com Allah, o Altíssimo, o Muito Grande.",
            "Ó Allah, envia bênçãos sobre Muhammad e sobre a família de Muhammad.",
            "Benefícios: paz no coração, e o agrado e a recompensa de Allah.",
            "Benefícios: os pecados são perdoados, o peso do coração diminui, e vem o alívio na dificuldade.",
            "Benefícios: a fé fortalece-se, é dada uma grande recompensa, e ele fica protegido na vida de cada dia.",
            "Benefícios: força e paciência na dificuldade, e poder confiar em Allah.",
            "Benefícios: a alegria e a bênção enchem o coração, e cresce o amor pelo Profeta.",
        },

        // Somali
        {
            "Ammaan iyo mahadba waxaa leh Allah. Ammaan iyo mahadba waxaa leh Allah, Kan ugu weyn.",
            "Waxaan Allah ka baryayaa dambi dhaaf, oo aan ka ahayn Ilaah kale ma jiro, Kan nool oo wax walba haya, waana uga toobad keenayaa.",
            "Ilaah ma jiro aan ahayn Allah kelidiis, wax qaybsi la ma leh. Boqortooyada iyo ammaantu isagaa leh, wax walbana wuu karaa.",
            "Xoog iyo awood ma jiro aan ahayn caawimaadda Allah, Kan sarreeya oo weyn.",
            "Allahow, naxariiso Nabiga Muhammad iyo qoyskiisa.",
            "Faa'iido: xasillooni qalbiga, iyo raalli ahaanshaha iyo abaalmarinta Allah.",
            "Faa'iido: dembiyada waa la dhaafaa, culeyska qalbiga wuu fududaadaa, dhibaatadana fudayd baa la helaa.",
            "Faa'iido: iimaanku wuu xoogaystaa, abaalmarin weyn baa la helaa, wuuna ku ilaalinayaa nolol maalmeedka.",
            "Faa'iido: xoog iyo samir marka dhibaatadu timaaddo, iyo awoodda inuu Allah isku halleeyo.",
            "Faa'iido: farxad iyo barako qalbiga buuxiya, jacaylka Nabigana wuu kordhaa.",
        },

        // Tagalog
        {
            "Luwalhati kay Allah at papuri sa Kanya. Luwalhati kay Allah, ang Pinakadakila.",
            "Humingi ako ng tawad kay Allah, na walang diyos maliban sa Kanya, ang Buhay, ang Nagpapanatili sa lahat, at nagbabalik-loob ako sa Kanya.",
            "Walang diyos maliban kay Allah lamang, walang katambal. Sa Kanya ang kaharian at sa Kanya ang papuri, at Siya ay may kapangyarihan sa lahat ng bagay.",
            "Walang lakas at walang kapangyarihan maliban sa tulong ni Allah, ang Kataas-taasan, ang Pinakadakila.",
            "O Allah, pagpalain mo si Muhammad at ang pamilya ni Muhammad.",
            "Pakikinabang: kapayapaan ng puso, at ang kaluguran at gantimpala ni Allah.",
            "Pakikinabang: pinapatawad ang mga kasalanan, gumagaan ang bigat sa puso, at may ginhawa sa hirap.",
            "Pakikinabang: lumalakas ang pananampalataya, malaking gantimpala ang ibinibigay, at nagiging sanggalang ito sa araw-araw niyang buhay.",
            "Pakikinabang: lakas at pagtitiis sa hirap, at kakayahang magtiwala kay Allah.",
            "Pakikinabang: napupuno ng saya at biyaya ang puso, at lumalago ang pagmamahal sa Propeta.",
        },

        // Vietnamese
        {
            "Vinh quang thay Allah, và mọi lời ca ngợi thuộc về Ngài. Vinh quang thay Allah, Đấng Tối Cao.",
            "Con cầu xin Allah tha thứ, Đấng không có thần linh nào ngoài Ngài, Đấng Hằng Sống, Đấng Duy Trì, và con quay về với Ngài trong sự sám hối.",
            "Không có thần linh nào ngoài Allah, Ngài là Duy Nhất, không có đối tác. Vương quyền thuộc về Ngài, lời ca ngợi thuộc về Ngài, và Ngài có quyền trên mọi thứ.",
            "Không có sức mạnh và không có quyền lực nào ngoài Allah, Đấng Tối Cao, Đấng Vĩ Đại.",
            "Lạy Allah, xin ban phước lành cho Muhammad và gia đình của Muhammad.",
            "Lợi ích: tâm trí an bình, và sự hài lòng cùng phần thưởng từ Allah.",
            "Lợi ích: tội lỗi được tha, gánh nặng trong lòng nhẹ đi, và có sự nhẹ nhõm khi gặp khó khăn.",
            "Lợi ích: đức tin mạnh hơn, được phần thưởng lớn, và được che chở trong đời sống hằng ngày.",
            "Lợi ích: sức mạnh và kiên nhẫn khi khó khăn, và khả năng phó thác cho Allah.",
            "Lợi ích: niềm vui và phước lành tràn đầy trái tim, và tình yêu với vị Nabi lớn lên.",
        },

        // Turkish
        {
            "Allah'ı tesbih ederim ve O'na hamd olsun. Yüce Allah'ı tesbih ederim.",
            "Kendisinden başka ilah olmayan, diri ve her şeyi ayakta tutan Allah'tan bağışlanma diler ve O'na tevbe ederim.",
            "Allah'tan başka ilah yoktur, O birdir, ortağı yoktur. Mülk O'nundur, hamd O'nadır ve O her şeye kadirdir.",
            "Güç ve kuvvet ancak yüce ve büyük olan Allah'ın yardımıyladır.",
            "Allah'ım, Muhammed'e ve Muhammed'in ailesine rahmet et.",
            "Faydası: gönül huzuru, Allah'ın rızası ve sevabı.",
            "Faydası: günahlar bağışlanır, gönüldeki ağırlık hafifler ve sıkıntıya ferahlık gelir.",
            "Faydası: iman güçlenir, büyük sevap verilir ve günlük hayatında koruma olur.",
            "Faydası: sıkıntıda güç ve sabır, Allah'a tevekkül edebilme.",
            "Faydası: gönle sevinç ve bereket dolar, Peygamber'e olan sevgi artar.",
        },

        // Russian
        {
            "Пречист Аллах, и Ему принадлежит хвала. Пречист Аллах, Величайший.",
            "Я прошу прощения у Аллаха, кроме Которого нет бога, Живого, Поддерживающего всё, и я обращаюсь к Нему с покаянием.",
            "Нет бога, кроме одного лишь Аллаха, у Которого нет сотоварища. Ему принадлежит власть и Ему принадлежит хвала, и Он способен на всё.",
            "Нет силы и нет мощи, кроме как с Аллахом, Всевышним, Великим.",
            "О Аллах, благослови Мухаммада и род Мухаммада.",
            "Польза: покой в душе, а также довольство и награда от Аллаха.",
            "Польза: грехи прощаются, тяжесть с сердца уходит, и в трудностях приходит облегчение.",
            "Польза: вера становится крепче, даётся большая награда, и это хранит его в повседневной жизни.",
            "Польза: сила и терпение в трудностях, и способность полагаться на Аллаха.",
            "Польза: радость и благодать наполняют сердце, и любовь к Пророку растёт.",
        },

        // Ukrainian
        {
            "Пречистий Аллах, і Йому належить хвала. Пречистий Аллах, Найвеличніший.",
            "Я прошу прощення в Аллаха, крім Якого немає бога, Живого, Який утримує все, і я звертаюся до Нього з каяттям.",
            "Немає бога, крім одного лише Аллаха, Який не має співтовариша. Йому належить влада і Йому належить хвала, і Він спроможний на все.",
            "Немає сили й немає могутності, крім як з Аллахом, Всевишнім, Великим.",
            "О Аллах, благослови Мухаммада і родину Мухаммада.",
            "Користь: спокій у душі, а також задоволення і нагорода від Аллаха.",
            "Користь: гріхи прощаються, тягар із серця спадає, і в труднощах приходить полегшення.",
            "Користь: віра міцнішає, дається велика нагорода, і це береже його в повсякденному житті.",
            "Користь: сила й терпіння в труднощах, і здатність покладатися на Аллаха.",
            "Користь: радість і благодать наповнюють серце, і любов до Пророка зростає.",
        },

        // Kazakh
        {
            "Аллах пәк, және барлық мадақ Оған тиесілі. Аллах пәк, Ол ең ұлы.",
            "Мен Аллаһтан кешірім сұраймын, Одан басқа құдай жоқ, Ол мәңгі тірі және бәрін ұстап тұрушы, және мен Оған тәубе етемін.",
            "Аллахтан басқа құдай жоқ, Ол жалғыз, Оның серігі жоқ. Патшалық Оған тиесілі, мадақ Оған тиесілі, және Ол барлық нәрсеге құдіретті.",
            "Аллахтың көмегінсіз ешқандай күш те қуат та жоқ, Ол ең жоғары, ең ұлы.",
            "Уа, Аллах, Мұхаммедке және Мұхаммедтің әулетіне игілік жібер.",
            "Пайда: жүрек тыныштығы, және Аллаһтың разылығы мен сауабы.",
            "Пайда: күнәлар кешіріледі, жүрек жүгі жеңілдейді, және қиындықта жеңілдік келеді.",
            "Пайда: иман күшейеді, үлкен сауап беріледі, және күнделікті өмірде қорғаныш болады.",
            "Пайда: қиындықта күш пен сабыр, және Аллаһқа тәуекел ету қабілеті.",
            "Пайда: жүрекке қуаныш пен береке толады, және Пайғамбарға деген сүйіспеншілік артады.",
        },

        // Hebrew
        {
            "יתברך אללה, והשבח לו. יתברך אללה, הגדול מכול.",
            "אני מבקש סליחה מאללה, שאין אלוה מלבדו, החי לעד, המקיים הכול, ואני שב אליו בתשובה.",
            "אין אלוה מלבד אללה לבדו, בלי שותף. לו המלכות ולו השבח, והוא הכול-יכול.",
            "אין כוח ואין גבורה אלא בעזרת אללה, העליון, הגדול.",
            "הו אללה, שלח ברכה על מוחמד ועל משפחת מוחמד.",
            "תועלת: שלוות נפש, ורצונו ושכרו של אללה.",
            "תועלת: החטאים נמחלים, כובד הלב מתמעט, ויש הקלה בצרה.",
            "תועלת: האמונה מתחזקת, ניתן שכר גדול, והיא שומרת עליו בחיי היום-יום.",
            "תועלת: כוח וסבלנות בעת צרה, והיכולת להישען על אללה.",
            "תועלת: שמחה וברכה ממלאות את הלב, והאהבה לנביא גוברת.",
        },

        // Urdu
        {
            "اللہ پاک ہے اور اسی کے لیے تمام تعریفیں ہیں۔ اللہ پاک ہے، جو سب سے بلند و برتر ہے۔",
            "میں اللہ سے بخشش مانگتا ہوں، جس کے سوا کوئی معبود نہیں، جو زندہ اور سب کو قائم رکھنے والا ہے، اور میں اسی کی طرف رجوع کرتا ہوں۔",
            "اللہ کے سوا کوئی معبود نہیں، وہ اکیلا ہے، اس کا کوئی شریک نہیں۔ اسی کی بادشاہی اور اسی کی تعریف ہے، اور وہ ہر چیز پر قادر ہے۔",
            "اللہ کی مدد کے بغیر نہ کوئی طاقت ہے نہ کوئی قوت، وہ بلند و برتر اور عظمت والا ہے۔",
            "اے اللہ، محمدؐ پر اور محمدؐ کی آل پر رحمت نازل فرما۔",
            "فائدہ: دل کو سکون، اور اللہ کی رضا اور ثواب۔",
            "فائدہ: گناہ معاف ہوتے ہیں، دل کا بوجھ ہلکا ہوتا ہے، اور مشکل میں آسانی ملتی ہے۔",
            "فائدہ: ایمان مضبوط ہوتا ہے، بڑا ثواب ملتا ہے، اور روزمرہ زندگی میں حفاظت رہتی ہے۔",
            "فائدہ: مشکل میں طاقت اور صبر، اور اللہ پر بھروسہ کرنے کی توفیق۔",
            "فائدہ: دل میں خوشی اور برکت بھر جاتی ہے، اور نبیؐ سے محبت بڑھتی ہے۔",
        },

        // Arabic
        {
            "سبحان الله وبحمده، سبحان الله العظيم.",
            "أستغفر الله الذي لا إله إلا هو الحي القيوم وأتوب إليه.",
            "لا إله إلا الله وحده لا شريك له، له الملك وله الحمد وهو على كل شيء قدير.",
            "لا حول ولا قوة إلا بالله العلي العظيم.",
            "اللهم صل على محمد وعلى آل محمد.",
            "من فوائده: طمأنينة القلب، ورضا الله وثوابه.",
            "من فوائده: مغفرة الذنوب، وخفة الحمل عن القلب، وفرج عند الشدة.",
            "من فوائده: قوة الإيمان، وأجر عظيم، وحفظ في الحياة اليومية.",
            "من فوائده: القوة والصبر عند الشدة، والتوفيق للتوكل على الله.",
            "من فوائده: فرح وبركة في القلب، وزيادة المحبة للنبي.",
        },

        // Persian
        {
            "پاک است خداوند و ستایش از آن اوست. پاک است خداوند، آن بلندمرتبه.",
            "از خداوند آمرزش می‌خواهم، آن که جز او خدایی نیست، زنده و پایدار است، و به سوی او بازمی‌گردم.",
            "خدایی جز الله نیست، یگانه است و شریکی ندارد. فرمانروایی و ستایش از آن اوست و بر هر چیز تواناست.",
            "هیچ نیرو و توانی نیست مگر به یاری خداوند بلندمرتبه و بزرگ.",
            "خداوندا، بر محمد و خاندان محمد درود فرست.",
            "فایده: آرامش دل، و خشنودی و پاداش خداوند.",
            "فایده: آمرزش گناهان، سبک شدن بار دل، و گشایش در سختی.",
            "فایده: نیرومندی ایمان، پاداش بزرگ، و نگهداری در زندگی روزانه.",
            "فایده: توان و شکیبایی در سختی، و توانایی توکل بر خداوند.",
            "فایده: شادی و برکت در دل، و افزایش محبت به پیامبر.",
        },

        // Nepali
        {
            "अल्लाह पवित्र हुनुहुन्छ र सम्पूर्ण प्रशंसा उहाँकै हो। अल्लाह पवित्र हुनुहुन्छ, उहाँ सबैभन्दा महान् हुनुहुन्छ।",
            "म अल्लाहसँग क्षमा माग्छु, जसबाहेक कोही इलाह छैन, उहाँ सधैं जीवित र सबैको धारण गर्ने हुनुहुन्छ, र म उहाँतर्फ तौबा गर्छु।",
            "अल्लाहबाहेक कोही इलाह छैन, उहाँ एक्लै हुनुहुन्छ, उहाँको कुनै साझेदार छैन। राज्य उहाँकै हो, प्रशंसा उहाँकै हो, र उहाँ हरेक कुरामा सक्षम हुनुहुन्छ।",
            "अल्लाहको सहायताबिना कुनै शक्ति र सामर्थ्य छैन, उहाँ सर्वोच्च र महान् हुनुहुन्छ।",
            "हे अल्लाह, मुहम्मद र मुहम्मदको परिवारमाथि कृपा अवतरण गराउनुहोस्।",
            "लाभ: मनको शान्ति, र अल्लाहको प्रसन्नता तथा प्रतिफल।",
            "लाभ: पाप क्षमा हुन्छ, मनको भार हल्का हुन्छ, र कष्टमा राहत मिल्छ।",
            "लाभ: ईमान बलियो हुन्छ, ठूलो प्रतिफल मिल्छ, र दैनिक जीवनमा रक्षा हुन्छ।",
            "लाभ: कष्टमा शक्ति र धैर्य, र अल्लाहमा भरोसा गर्ने सामर्थ्य।",
            "लाभ: हृदयमा आनन्द र बरकत भरिन्छ, र नबीप्रतिको माया बढ्छ।",
        },

        // Marathi
        {
            "अल्लाह पवित्र आहे आणि सर्व प्रशंसा त्याचीच आहे. अल्लाह पवित्र आहे, तो सर्वात महान आहे.",
            "मी अल्लाहकडे क्षमा मागतो, ज्याच्याशिवाय कोणताही इलाह नाही, तो सदैव जिवंत आणि सर्वांचा धारक आहे, आणि मी त्याच्याकडे तौबा करतो.",
            "अल्लाहशिवाय कोणताही इलाह नाही, तो एकटाच आहे, त्याला कोणी भागीदार नाही. राज्य त्याचे आहे, प्रशंसा त्याची आहे, आणि तो प्रत्येक गोष्टीवर सक्षम आहे.",
            "अल्लाहच्या मदतीशिवाय कोणतीही शक्ती किंवा सामर्थ्य नाही, तो सर्वोच्च आणि महान आहे.",
            "हे अल्लाह, मुहम्मद आणि मुहम्मदच्या कुटुंबावर कृपा कर.",
            "फायदा: मनाची शांती, आणि अल्लाहची प्रसन्नता व प्रतिफळ.",
            "फायदा: पापे माफ होतात, मनावरचे ओझे हलके होते, आणि संकटात दिलासा मिळतो.",
            "फायदा: ईमान मजबूत होते, मोठे प्रतिफळ मिळते, आणि दैनंदिन जीवनात संरक्षण मिळते.",
            "फायदा: संकटात शक्ती आणि संयम, आणि अल्लाहवर भरवसा ठेवण्याची क्षमता.",
            "फायदा: हृदयात आनंद आणि बरकत भरते, आणि नबीविषयी प्रेम वाढते.",
        },

        // Hindi
        {
            "अल्लाह पवित्र है और उसी के लिए सारी प्रशंसा है। अल्लाह पवित्र है, जो सबसे ऊँचा और महान है।",
            "मैं अल्लाह से क्षमा माँगता हूँ, जिसके सिवा कोई पूज्य नहीं, जो जीवित और सबको थामने वाला है, और मैं उसी की ओर लौटता हूँ।",
            "अल्लाह के सिवा कोई पूज्य नहीं, वह अकेला है, उसका कोई साझी नहीं। उसी की बादशाही और उसी की प्रशंसा है, और वह हर चीज़ पर सामर्थ्य रखता है।",
            "अल्लाह की मदद के बिना न कोई शक्ति है न कोई सामर्थ्य, वह सबसे ऊँचा और महान है।",
            "ऐ अल्लाह, मुहम्मद पर और मुहम्मद के परिवार पर रहमत नाज़िल फ़रमा।",
            "लाभ: दिल को सुकून, और अल्लाह की प्रसन्नता और सवाब।",
            "लाभ: गुनाह माफ़ होते हैं, दिल का बोझ हल्का होता है, और मुश्किल में राहत मिलती है।",
            "लाभ: ईमान मज़बूत होता है, बड़ा सवाब मिलता है, और रोज़मर्रा की ज़िंदगी में हिफ़ाज़त रहती है।",
            "लाभ: मुश्किल में ताक़त और सब्र, और अल्लाह पर भरोसा करने की तौफ़ीक़।",
            "लाभ: दिल में ख़ुशी और बरकत भर जाती है, और नबी से मुहब्बत बढ़ती है।",
        },

        // Bengali
        {
            "আল্লাহ পবিত্র এবং সমস্ত প্রশংসা তাঁরই। আল্লাহ পবিত্র, তিনি সর্বোচ্চ মহান।",
            "আমি আল্লাহর কাছে ক্ষমা চাই, যিনি ছাড়া কোনো ইলাহ নেই, তিনি চিরঞ্জীব ও সবকিছুর ধারক, এবং আমি তাঁর কাছে তাওবা করছি।",
            "আল্লাহ ছাড়া কোনো ইলাহ নেই, তিনি এক, তাঁর কোনো শরিক নেই। রাজত্ব তাঁরই, প্রশংসাও তাঁরই, এবং তিনি সবকিছুর উপর ক্ষমতাবান।",
            "আল্লাহর সাহায্য ছাড়া কোনো শক্তি ও সামর্থ্য নেই, তিনি সর্বোচ্চ ও মহান।",
            "হে আল্লাহ, মুহাম্মদ এবং মুহাম্মদের পরিবারের উপর রহমত বর্ষণ করুন।",
            "উপকার: মনের প্রশান্তি, এবং আল্লাহর সন্তুষ্টি ও প্রতিদান।",
            "উপকার: গুনাহ মাফ হয়, মনের ভার হালকা হয়, এবং বিপদে স্বস্তি মেলে।",
            "উপকার: ঈমান মজবুত হয়, বিরাট প্রতিদান পাওয়া যায়, এবং দৈনন্দিন জীবনে রক্ষা মেলে।",
            "উপকার: বিপদে শক্তি ও ধৈর্য, এবং আল্লাহর উপর ভরসা করার সামর্থ্য।",
            "উপকার: হৃদয়ে আনন্দ ও বরকত ভরে যায়, এবং নবীর প্রতি ভালোবাসা বাড়ে।",
        },

        // Punjabi
        {
            "ਅੱਲਾਹ ਪਵਿੱਤਰ ਹੈ ਅਤੇ ਸਾਰੀ ਪ੍ਰਸ਼ੰਸਾ ਉਸੇ ਦੀ ਹੈ। ਅੱਲਾਹ ਪਵਿੱਤਰ ਹੈ, ਉਹ ਸਭ ਤੋਂ ਮਹਾਨ ਹੈ।",
            "ਮੈਂ ਅੱਲਾਹ ਤੋਂ ਮਾਫ਼ੀ ਮੰਗਦਾ ਹਾਂ, ਜਿਸ ਤੋਂ ਬਿਨਾਂ ਕੋਈ ਰੱਬ ਨਹੀਂ, ਉਹ ਸਦਾ ਜੀਵਿਤ ਤੇ ਸਭ ਦਾ ਧਾਰਨ ਕਰਨ ਵਾਲਾ ਹੈ, ਅਤੇ ਮੈਂ ਉਸ ਵੱਲ ਤੌਬਾ ਕਰਦਾ ਹਾਂ।",
            "ਅੱਲਾਹ ਤੋਂ ਬਿਨਾਂ ਕੋਈ ਰੱਬ ਨਹੀਂ, ਉਹ ਇਕੱਲਾ ਹੈ, ਉਸ ਦਾ ਕੋਈ ਸਾਥੀ ਨਹੀਂ। ਰਾਜ ਉਸੇ ਦਾ ਹੈ, ਸ਼ਲਾਘਾ ਉਸੇ ਦੀ ਹੈ, ਅਤੇ ਉਹ ਹਰ ਚੀਜ਼ ਤੇ ਕਾਬੂ ਰੱਖਦਾ ਹੈ।",
            "ਅੱਲਾਹ ਦੀ ਮਦਦ ਤੋਂ ਬਿਨਾਂ ਨਾ ਕੋਈ ਤਾਕਤ ਹੈ ਨਾ ਕੋਈ ਸਮਰੱਥਾ, ਉਹ ਸਭ ਤੋਂ ਉੱਚਾ ਤੇ ਮਹਾਨ ਹੈ।",
            "ਹੇ ਅੱਲਾਹ, ਮੁਹੰਮਦ ਅਤੇ ਮੁਹੰਮਦ ਦੇ ਪਰਿਵਾਰ ਤੇ ਰਹਿਮਤ ਨਾਜ਼ਲ ਕਰ।",
            "ਲਾਭ: ਮਨ ਦੀ ਸ਼ਾਂਤੀ, ਅਤੇ ਅੱਲਾਹ ਦੀ ਖੁਸ਼ੀ ਤੇ ਇਨਾਮ।",
            "ਲਾਭ: ਗੁਨਾਹ ਮਾਫ਼ ਹੁੰਦੇ ਹਨ, ਦਿਲ ਦਾ ਭਾਰ ਹਲਕਾ ਹੁੰਦਾ ਹੈ, ਅਤੇ ਮੁਸੀਬਤ ਵਿੱਚ ਰਾਹਤ ਮਿਲਦੀ ਹੈ।",
            "ਲਾਭ: ਈਮਾਨ ਮਜ਼ਬੂਤ ਹੁੰਦਾ ਹੈ, ਵੱਡਾ ਇਨਾਮ ਮਿਲਦਾ ਹੈ, ਅਤੇ ਰੋਜ਼ਾਨਾ ਜੀਵਨ ਵਿੱਚ ਰੱਖਿਆ ਮਿਲਦੀ ਹੈ।",
            "ਲਾਭ: ਮੁਸੀਬਤ ਵਿੱਚ ਤਾਕਤ ਤੇ ਸਬਰ, ਅਤੇ ਅੱਲਾਹ ਤੇ ਭਰੋਸਾ ਕਰਨ ਦੀ ਸਮਰੱਥਾ।",
            "ਲਾਭ: ਦਿਲ ਵਿੱਚ ਖੁਸ਼ੀ ਤੇ ਬਰਕਤ ਭਰ ਜਾਂਦੀ ਹੈ, ਅਤੇ ਨਬੀ ਨਾਲ ਪਿਆਰ ਵਧਦਾ ਹੈ।",
        },

        // Gujarati
        {
            "અલ્લાહ પવિત્ર છે અને બધી પ્રશંસા તેની જ છે. અલ્લાહ પવિત્ર છે, તે સૌથી મહાન છે.",
            "હું અલ્લાહ પાસે માફી માંગું છું, જેના સિવાય કોઈ ઈલાહ નથી, તે હંમેશા જીવંત અને બધું ટકાવનાર છે, અને હું તેની તરફ તૌબા કરું છું.",
            "અલ્લાહ સિવાય કોઈ ઈલાહ નથી, તે એકલો છે, તેનો કોઈ ભાગીદાર નથી. રાજ્ય તેનું છે, પ્રશંસા તેની છે, અને તે દરેક વસ્તુ પર સમર્થ છે.",
            "અલ્લાહની મદદ સિવાય ના કોઈ શક્તિ છે ના સામર્થ્ય, તે સર્વોચ્ચ અને મહાન છે.",
            "હે અલ્લાહ, મુહમ્મદ અને મુહમ્મદના પરિવાર પર રહેમત ઉતાર.",
            "લાભ: મનની શાંતિ, અને અલ્લાહની પ્રસન્નતા તથા ઈનામ.",
            "લાભ: પાપ માફ થાય છે, હૃદયનું ભારણ હળવું થાય છે, અને મુશ્કેલીમાં રાહત મળે છે.",
            "લાભ: ઈમાન મજબૂત થાય છે, મોટું ઈનામ મળે છે, અને રોજિંદા જીવનમાં રક્ષા મળે છે.",
            "લાભ: મુશ્કેલીમાં શક્તિ અને ધીરજ, અને અલ્લાહ પર ભરોસો મૂકવાની ક્ષમતા.",
            "લાભ: હૃદયમાં આનંદ અને બરકત ભરાય છે, અને નબી પ્રત્યે પ્રેમ વધે છે.",
        },

        // Tamil
        {
            "அல்லாஹ் தூய்மையானவன், எல்லாப் புகழும் அவனுக்கே. அல்லாஹ் தூய்மையானவன், அவன் மிக உயர்ந்தவன்.",
            "அல்லாஹ்விடம் நான் மன்னிப்புக் கேட்கிறேன், அவனைத் தவிர வேறு இறைவன் இல்லை, அவன் எப்போதும் வாழ்பவன், எல்லாவற்றையும் தாங்குபவன், நான் அவனிடம் தவ்பா செய்கிறேன்.",
            "அல்லாஹ்வைத் தவிர வேறு இறைவன் இல்லை, அவன் ஒருவனே, அவனுக்கு இணை இல்லை. ஆட்சி அவனுக்கே, புகழும் அவனுக்கே, அவன் எல்லாவற்றின் மீதும் ஆற்றலுடையவன்.",
            "அல்லாஹ்வின் உதவியின்றி எந்த வலிமையும் ஆற்றலும் இல்லை, அவன் மிக உயர்ந்தவன், மிகப் பெரியவன்.",
            "இறைவனே, முஹம்மது மீதும் முஹம்மதின் குடும்பத்தார் மீதும் அருள் புரிவாயாக.",
            "நன்மை: மன அமைதி, அல்லாஹ்வின் திருப்தி மற்றும் நன்மை.",
            "நன்மை: பாவங்கள் மன்னிக்கப்படும், மனச்சுமை இலகுவாகும், துன்பத்தில் நிவாரணம் கிடைக்கும்.",
            "நன்மை: ஈமான் வலுப்பெறும், பெரும் நன்மை வழங்கப்படும், அன்றாட வாழ்வில் பாதுகாப்பு கிடைக்கும்.",
            "நன்மை: துன்பத்தில் வலிமையும் பொறுமையும், அல்லாஹ்வை நம்பி ஒப்படைக்கும் ஆற்றல்.",
            "நன்மை: இதயத்தில் மகிழ்ச்சியும் அருளும் நிறையும், நபி மீதான அன்பு வளரும்.",
        },

        // Telugu
        {
            "అల్లాహ్ పవిత్రుడు, సమస్త స్తోత్రం ఆయనకే. అల్లాహ్ పవిత్రుడు, ఆయన అత్యున్నతుడు.",
            "నేను అల్లాహ్‌ను క్షమాపణ కోరుతున్నాను, ఆయన తప్ప వేరే దైవం లేదు, ఆయన ఎల్లప్పుడూ జీవించేవాడు, సమస్తాన్ని నిలిపేవాడు, నేను ఆయన వైపు తౌబా చేస్తున్నాను.",
            "అల్లాహ్ తప్ప వేరే దైవం లేదు, ఆయన ఒక్కడే, ఆయనకు భాగస్వామి లేదు. రాజ్యం ఆయనదే, స్తోత్రం ఆయనదే, ఆయన సమస్తానికి శక్తిమంతుడు.",
            "అల్లాహ్ సహాయం లేకుండా ఏ శక్తీ సామర్థ్యమూ లేదు, ఆయన అత్యున్నతుడు, మహా గొప్పవాడు.",
            "ఓ అల్లాహ్, ముహమ్మద్‌పై, ముహమ్మద్ కుటుంబంపై కరుణ చూపించు.",
            "ప్రయోజనం: మనసుకు ప్రశాంతత, అల్లాహ్ సంతృప్తి మరియు ప్రతిఫలం.",
            "ప్రయోజనం: పాపాలు క్షమించబడతాయి, మనసు భారం తగ్గుతుంది, కష్టాల్లో ఉపశమనం లభిస్తుంది.",
            "ప్రయోజనం: విశ్వాసం బలపడుతుంది, గొప్ప ప్రతిఫలం లభిస్తుంది, రోజువారీ జీవితంలో రక్షణ ఉంటుంది.",
            "ప్రయోజనం: కష్టాల్లో బలం, ఓర్పు, అల్లాహ్‌పై భరోసా పెట్టుకునే సామర్థ్యం.",
            "ప్రయోజనం: హృదయంలో ఆనందం, ఆశీర్వాదం నిండుతాయి, ప్రవక్తపై ప్రేమ పెరుగుతుంది.",
        },

        // Kannada
        {
            "ಅಲ್ಲಾಹ್ ಪರಿಶುದ್ಧನು, ಎಲ್ಲಾ ಸ್ತುತಿ ಅವನಿಗೇ. ಅಲ್ಲಾಹ್ ಪರಿಶುದ್ಧನು, ಅವನು ಅತ್ಯುನ್ನತನು.",
            "ನಾನು ಅಲ್ಲಾಹ್ನಿಂದ ಕ್ಷಮೆ ಕೇಳುತ್ತೇನೆ, ಅವನನ್ನು ಬಿಟ್ಟು ಬೇರೆ ದೇವರಿಲ್ಲ, ಅವನು ಸದಾ ಜೀವಂತನು, ಎಲ್ಲವನ್ನೂ ನಿಲ್ಲಿಸುವವನು, ನಾನು ಅವನ ಕಡೆಗೆ ತೌಬಾ ಮಾಡುತ್ತೇನೆ.",
            "ಅಲ್ಲಾಹ್ನನ್ನು ಬಿಟ್ಟು ಬೇರೆ ದೇವರಿಲ್ಲ, ಅವನು ಒಬ್ಬನೇ, ಅವನಿಗೆ ಪಾಲುದಾರರಿಲ್ಲ. ಆಳ್ವಿಕೆ ಅವನದೇ, ಸ್ತುತಿ ಅವನದೇ, ಅವನು ಎಲ್ಲದಕ್ಕೂ ಶಕ್ತನು.",
            "ಅಲ್ಲಾಹ್ನ ಸಹಾಯವಿಲ್ಲದೆ ಯಾವ ಶಕ್ತಿಯೂ ಸಾಮರ್ಥ್ಯವೂ ಇಲ್ಲ, ಅವನು ಅತ್ಯುನ್ನತನು, ಮಹಾನ್.",
            "ಓ ಅಲ್ಲಾಹ್, ಮುಹಮ್ಮದ್ ಮತ್ತು ಮುಹಮ್ಮದರ ಕುಟುಂಬದ ಮೇಲೆ ಕರುಣೆ ತೋರು.",
            "ಪ್ರಯೋಜನ: ಮನಸ್ಸಿನ ಶಾಂತಿ, ಅಲ್ಲಾಹ್ನ ಮೆಚ್ಚುಗೆ ಮತ್ತು ಪ್ರತಿಫಲ.",
            "ಪ್ರಯೋಜನ: ಪಾಪಗಳು ಕ್ಷಮಿಸಲ್ಪಡುತ್ತವೆ, ಮನಸ್ಸಿನ ಭಾರ ಕಡಿಮೆಯಾಗುತ್ತದೆ, ಕಷ್ಟದಲ್ಲಿ ಪರಿಹಾರ ಸಿಗುತ್ತದೆ.",
            "ಪ್ರಯೋಜನ: ನಂಬಿಕೆ ಬಲಗೊಳ್ಳುತ್ತದೆ, ದೊಡ್ಡ ಪ್ರತಿಫಲ ಸಿಗುತ್ತದೆ, ದಿನನಿತ್ಯದ ಜೀವನದಲ್ಲಿ ರಕ್ಷಣೆ ಸಿಗುತ್ತದೆ.",
            "ಪ್ರಯೋಜನ: ಕಷ್ಟದಲ್ಲಿ ಶಕ್ತಿ ಮತ್ತು ತಾಳ್ಮೆ, ಅಲ್ಲಾಹ್ನ ಮೇಲೆ ಭರವಸೆ ಇಡುವ ಸಾಮರ್ಥ್ಯ.",
            "ಪ್ರಯೋಜನ: ಹೃದಯದಲ್ಲಿ ಸಂತೋಷ ಮತ್ತು ಆಶೀರ್ವಾದ ತುಂಬುತ್ತದೆ, ಪ್ರವಾದಿಯ ಮೇಲಿನ ಪ್ರೀತಿ ಹೆಚ್ಚುತ್ತದೆ.",
        },

        // Malayalam (from the app's own text)
        {
            "അല്ലാഹുവിന് സ്തുതിയും മഹത്വവും; അവൻ ഏറ്റവും ഉന്നതനായവനാണ്.",
            "അല്ലാഹുവിനോട് ഞാൻ പൊറുതി തേടുന്നു. അവനല്ലാതെ ദൈവമില്ല; അവൻ ജീവിക്കുന്നവനും എല്ലാത്തിനെയും നിലനിർത്തുന്നവനുമാണ്. ഞാൻ അവനിലേക്ക് മടങ്ങുന്നു.",
            "അല്ലാഹുവല്ലാതെ ദൈവമില്ല, അവൻ ഒരുവൻ മാത്രം, പങ്കാളിയില്ല. ആധിപത്യവും സ്തുതിയും അവനുള്ളതാണ്; അവൻ എല്ലാത്തിനും കഴിവുള്ളവനാണ്.",
            "അല്ലാഹുവിന്റെ സഹായമല്ലാതെ ശക്തിയും കഴിവും ഇല്ല; അവൻ ഉന്നതനും മഹാനുമാണ്.",
            "അല്ലാഹുവേ, മുഹമ്മദ് നബിക്കും അദ്ദേഹത്തിന്റെ കുടുംബത്തിനും നീ അനുഗ്രഹം നൽകേണമേ.",
            "ഗുണങ്ങൾ: മനസ്സിന് സമാധാനം കിട്ടും, അല്ലാഹുവിന്റെ പ്രീതിയും പ്രതിഫലവും ലഭിക്കും.",
            "ഗുണങ്ങൾ: പാപങ്ങൾ പൊറുക്കപ്പെടും, മനസ്സിലെ ഭാരം കുറയും, പ്രയാസങ്ങൾക്ക് ആശ്വാസം കിട്ടും.",
            "ഗുണങ്ങൾ: ഈമാൻ ബലപ്പെടും, വലിയ പ്രതിഫലം ലഭിക്കും, ദൈനംദിന ജീവിതത്തിൽ കാവലാകും.",
            "ഗുണങ്ങൾ: പ്രയാസങ്ങളിൽ കരുത്തും ക്ഷമയും കിട്ടും, അല്ലാഹുവിൽ ഭരമേൽപ്പിക്കാൻ സാധിക്കും.",
            "ഗുണങ്ങൾ: മനസ്സിൽ സന്തോഷവും അനുഗ്രഹവും നിറയും, നബി തങ്ങളോടുള്ള സ്നേഹം കൂടും.",
        },

        // Thai
        {
            "มหาบริสุทธิ์แด่อัลลอฮ์ และการสรรเสริญเป็นของพระองค์ มหาบริสุทธิ์แด่อัลลอฮ์ ผู้ทรงยิ่งใหญ่ที่สุด",
            "ข้าขออภัยโทษต่ออัลลอฮ์ ผู้ซึ่งไม่มีพระเจ้าอื่นใดนอกจากพระองค์ ผู้ทรงมีชีวิตตลอดกาล ผู้ทรงดูแลทุกสิ่ง และข้าหวนกลับไปหาพระองค์ด้วยการสารภาพผิด",
            "ไม่มีพระเจ้าอื่นใดนอกจากอัลลอฮ์เพียงผู้เดียว ไม่มีภาคีใด ๆ อำนาจปกครองเป็นของพระองค์ การสรรเสริญเป็นของพระองค์ และพระองค์ทรงสามารถเหนือทุกสิ่ง",
            "ไม่มีพลังและไม่มีกำลังใด ๆ นอกจากด้วยอัลลอฮ์ ผู้ทรงสูงส่ง ผู้ทรงยิ่งใหญ่",
            "โอ้อัลลอฮ์ ขอโปรดประทานพรแก่มุฮัมมัดและวงศ์วานของมุฮัมมัด",
            "ประโยชน์: ความสงบในใจ และความพอพระทัยและผลบุญจากอัลลอฮ์",
            "ประโยชน์: บาปได้รับการอภัย ความหนักอึ้งในใจเบาลง และมีความผ่อนคลายเมื่อเผชิญความยากลำบาก",
            "ประโยชน์: ศรัทธาเข้มแข็งขึ้น ได้รับผลบุญมากมาย และปกป้องเขาในชีวิตประจำวัน",
            "ประโยชน์: กำลังใจและความอดทนเมื่อยากลำบาก และความสามารถในการมอบหมายต่ออัลลอฮ์",
            "ประโยชน์: ความยินดีและความจำเริญเต็มเปี่ยมหัวใจ และความรักต่อท่านนบีเพิ่มขึ้น",
        },

        // Chinese
        {
            "赞颂安拉超绝万物，一切赞美归于他。赞颂安拉超绝万物，至大的主。",
            "我向安拉求饶恕，除他外绝无应受崇拜的，他是永生的、维护万物的，我向他忏悔。",
            "除独一的安拉外，绝无应受崇拜的，他绝无伙伴。国权归他，赞美归他，他对于万事是全能的。",
            "无法无力，唯凭安拉，至高的、至大的主。",
            "主啊，求你赐福穆罕默德和穆罕默德的家属。",
            "益处：内心安宁，并获得安拉的喜悦与回赐。",
            "益处：罪过被饶恕，心中的重负减轻，困境中得到宽慰。",
            "益处：信仰更加坚定，获得巨大回赐，并在日常生活中得到护佑。",
            "益处：困境中获得力量与忍耐，并能托靠安拉。",
            "益处：喜悦与吉庆充满心灵，对先知的爱加深。",
        },

        // Japanese
        {
            "アッラーに栄光あれ、称賛はかれにこそある。アッラーに栄光あれ、最も偉大なる方に。",
            "私はアッラーに赦しを乞います。かれのほかに神はなく、かれは永遠に生き、すべてを支える方です。私はかれに悔い改めて立ち返ります。",
            "アッラーのほかに神はなく、かれは唯一で、並ぶものはありません。王権はかれにあり、称賛もかれにあり、かれはすべてのことに力をもつ方です。",
            "アッラーの助けのほかに、力も能力もありません。かれは最も高く、最も偉大なる方です。",
            "アッラーよ、ムハンマドとムハンマドの家族に祝福を授けてください。",
            "利益：心の安らぎ、そしてアッラーの喜びと報奨。",
            "利益：罪が赦され、心の重荷が軽くなり、困難の中に安らぎが訪れる。",
            "利益：信仰が強まり、大きな報奨が与えられ、日々の暮らしの中で守られる。",
            "利益：困難の中での力と忍耐、そしてアッラーに委ねる力。",
            "利益：喜びと祝福が心に満ち、預言者への愛が深まる。",
        },

        // Korean
        {
            "알라께 영광을, 찬양은 그분께 있습니다. 알라께 영광을, 가장 위대하신 분께.",
            "저는 알라께 용서를 구합니다. 그분 외에는 신이 없으며, 그분은 영원히 살아 계시고 모든 것을 지탱하시는 분입니다. 저는 그분께 회개하며 돌아갑니다.",
            "알라 외에는 신이 없으며, 그분은 홀로이고 동반자가 없습니다. 왕권은 그분의 것이며 찬양도 그분의 것이고, 그분은 모든 일에 능하십니다.",
            "알라의 도움 없이는 어떤 힘도 능력도 없습니다. 그분은 가장 높고 가장 위대하십니다.",
            "알라여, 무함마드와 무함마드의 가족에게 축복을 내려 주소서.",
            "유익: 마음의 평안, 그리고 알라의 기쁨과 보상.",
            "유익: 죄가 용서되고 마음의 무거움이 가벼워지며, 어려움 속에서 안도가 찾아옵니다.",
            "유익: 믿음이 굳세어지고 큰 보상을 받으며, 일상에서 지켜 주십니다.",
            "유익: 어려움 속의 힘과 인내, 그리고 알라께 의탁하는 능력.",
            "유익: 기쁨과 축복이 마음에 가득하고, 예언자에 대한 사랑이 깊어집니다.",
        },
    };

    /** The ten lines for a language code, or null when it is not written yet. */
    public static String[] forCode(String code) {
        for (int i = 0; i < CODES.length; i++) {
            if (CODES[i].equals(code)) return TEXT[i];
        }
        return null;
    }
}
