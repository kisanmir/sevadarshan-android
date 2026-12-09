package com.sevadarshan.app.data

object ContentRepository {

    val dailyMantras = listOf(
        DailyMantra(
            title = BilingualText("आज का मंत्र", "Mantra of the Day"),
            mantra = "सर्वे भवन्तु सुखिनः सर्वे सन्तु निरामयाः।",
            meaning = BilingualText(
                "सभी प्राणी सुखी हों, सभी रोगमुक्त रहें और सबका कल्याण हो।",
                "May all beings be happy, may all be free from illness, and may all see auspiciousness."
            )
        ),
        DailyMantra(
            title = BilingualText("जीव दया सूत्र", "Compassion Verse"),
            mantra = "अहिंसा परमो धर्मः धर्म हिंसा तथैव च।",
            meaning = BilingualText(
                "किसी निर्दोष जीव को कष्ट न देना और करुणा रखना सबसे बड़ा धर्म है।",
                "Non-violence and compassion toward innocent living beings is the highest dharma."
            )
        ),
        DailyMantra(
            title = BilingualText("प्रातः स्मरण", "Morning Reflection"),
            mantra = "करग्रे वसते लक्ष्मीः करमध्ये सरस्वती।",
            meaning = BilingualText(
                "हमारे कर्मठ हाथों में ही लक्ष्मी, सरस्वती और ईश्वर का वास है।",
                "Prosperity, wisdom, and grace reside in dedicated, selfless action."
            )
        )
    )

    val reels = listOf(
        ReelItem(
            id = "reel_1",
            category = ReelCategory.GAU_SEVA,
            title = BilingualText("पहली रोटी गाय के नाम", "First Roti for Gau Mata"),
            sanskritOrQuote = "गावो विश्वस्य मातरः",
            meaning = BilingualText(
                "भारतीय परंपरा में घर की पहली रोटी गाय और आखिरी रोटी श्वान (कुत्ते) के लिए निकालने का विधान करुणा सिखाता है।",
                "Traditional Indian households set aside the first roti for cows and the last for dogs — a daily habit of compassion."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: किसी भी बेजुबान को ताज़ा रोटी या साफ पानी दें।",
                "Today's Seva: Offer fresh roti or clean drinking water to a stray animal."
            ),
            gradientStartHex = 0xFFB71C1C,
            gradientEndHex = 0xFFFF6F00,
            badge = BilingualText("गौ सेवा", "Gau Seva"),
            initialLikes = 284
        ),
        ReelItem(
            id = "reel_2",
            category = ReelCategory.SHLOKA,
            title = BilingualText("निष्काम कर्म का संदेश", "Wisdom of Selfless Action"),
            sanskritOrQuote = "कर्मण्येवाधिकारस्ते मा फलेषु कदाचन।",
            meaning = BilingualText(
                "आपका अधिकार केवल अपने कर्तव्य और अच्छे कर्म करने पर है, फल की चिंता में कर्म न छोड़ें।",
                "You have the right to your actions alone, never let anxiety over results stop you from doing good."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: बिना किसी स्वार्थ के एक व्यक्ति या जीव की मदद करें।",
                "Today's Seva: Help someone or an animal quietly without expecting praise."
            ),
            gradientStartHex = 0xFF4A148C,
            gradientEndHex = 0xFFE65100,
            badge = BilingualText("गीता सार", "Gita Saar"),
            initialLikes = 412
        ),
        ReelItem(
            id = "reel_3",
            category = ReelCategory.ANIMAL_CARE,
            title = BilingualText("गर्मी में पक्षियों के लिए पानी", "Water Bowl for Birds"),
            sanskritOrQuote = "जलं जीवनम् अस्ति",
            meaning = BilingualText(
                "छत या बालकनी में मिट्टी के सकोरे में रखा थोड़ा सा पानी रोज़ कई पक्षियों की प्यास बुझा सकता है।",
                "A small earthen bowl of clean water on your terrace or balcony can save dozens of thirsty birds every day."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: छत पर पक्षियों के लिए साफ पानी का बर्तन रखें।",
                "Today's Seva: Place and refill a clean water bowl for birds."
            ),
            gradientStartHex = 0xFF00695C,
            gradientEndHex = 0xFFF57C00,
            badge = BilingualText("जीव दया", "Animal Care"),
            initialLikes = 356
        ),
        ReelItem(
            id = "reel_4",
            category = ReelCategory.INSPIRATION,
            title = BilingualText("सेवा ही सच्ची पूजा", "Service is True Prayer"),
            sanskritOrQuote = "परोपकाराय सतां विभूतयः",
            meaning = BilingualText(
                "सज्जनों का धन, समय और शक्ति हमेशा दूसरों के कल्याण और सहायता के लिए होती है।",
                "The true wealth of noble hearts is always dedicated to the welfare of others."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: अपने आस-पास की किसी गौशाला या आश्रय की जानकारी जानें।",
                "Today's Seva: Learn about a nearby Gaushala or animal shelter."
            ),
            gradientStartHex = 0xFF880E4F,
            gradientEndHex = 0xFFFF8F00,
            badge = BilingualText("प्रेरणा", "Inspiration"),
            initialLikes = 198
        ),
        ReelItem(
            id = "reel_5",
            category = ReelCategory.GAU_SEVA,
            title = BilingualText("गिर, साहीवाल और थारपारकर", "Native Indian Cow Breeds"),
            sanskritOrQuote = "स्वदेशी गौ वंश संरक्षण",
            meaning = BilingualText(
                "गिर, साहीवाल, थारपारकर और कांकरेज जैसी देसी नस्लें भारत की जलवायु के अनुकूल और रोग-प्रतिरोधक होती हैं।",
                "Indigenous breeds like Gir, Sahiwal, Tharparkar, and Kankrej are naturally resilient and suited to India's climate."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: देसी गौ वंश के संरक्षण के बारे में परिवार से साझा करें।",
                "Today's Seva: Share a fact about indigenous cow conservation with family."
            ),
            gradientStartHex = 0xFFBF360C,
            gradientEndHex = 0xFFFFA000,
            badge = BilingualText("गौ ज्ञान", "Gau Wisdom"),
            initialLikes = 247
        ),
        ReelItem(
            id = "reel_6",
            category = ReelCategory.SHLOKA,
            title = BilingualText("शांति और सकारात्मकता", "Peace & Clarity"),
            sanskritOrQuote = "ॐ असतो मा सद्गमय। तमसो मा ज्योतिर्गमय।",
            meaning = BilingualText(
                "हे ईश्वर, हमें असत्य से सत्य की ओर और अंधकार से ज्ञान के प्रकाश की ओर ले चलो।",
                "Lead us from the unreal to the real, and from darkness to the light of wisdom."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: सुबह 5 मिनट शांत मन से ध्यान और प्रार्थना करें।",
                "Today's Seva: Spend 5 calm minutes in morning gratitude and prayer."
            ),
            gradientStartHex = 0xFF1A237E,
            gradientEndHex = 0xFFF57C00,
            badge = BilingualText("उपनिषद", "Upanishad"),
            initialLikes = 520
        ),
        ReelItem(
            id = "reel_7",
            category = ReelCategory.ANIMAL_CARE,
            title = BilingualText("सड़क के जीवों से सावधानी", "Drive Slow for Strays"),
            sanskritOrQuote = "करुणा सबसे बड़ा आभूषण है",
            meaning = BilingualText(
                "रात या बारिश में गाड़ियां धीमी चलाने और रिफ्लेक्टिव कॉलर लगवाने से कई बेजुबान जीवों की जान बचती है।",
                "Driving carefully at night and supporting reflective collars saves countless stray animals from road accidents."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: वाहन चलाते समय सड़क के जीवों का ध्यान रखें।",
                "Today's Seva: Stay alert and drive gently around street animals."
            ),
            gradientStartHex = 0xFF3E2723,
            gradientEndHex = 0xFFFF6D00,
            badge = BilingualText("सुरक्षा", "Safety"),
            initialLikes = 309
        ),
        ReelItem(
            id = "reel_8",
            category = ReelCategory.INSPIRATION,
            title = BilingualText("छोटी शुरुआत, बड़ा बदलाव", "Small Acts, Big Change"),
            sanskritOrQuote = "दानं परमं भूषणम्",
            meaning = BilingualText(
                "मदद करने के लिए बड़ा धनवान होना जरूरी नहीं; मन में करुणा और नियमित छोटा प्रयास ही काफी है।",
                "You don't need huge wealth to make a difference — a compassionate heart and small daily acts matter most."
            ),
            sevaTip = BilingualText(
                "आज का संकल्प: प्लास्टिक कचरे को खुले में न फेंकें ताकि गायें उसे न खाएं।",
                "Today's Seva: Dispose of plastic bags safely so stray cows don't swallow them."
            ),
            gradientStartHex = 0xFFE65100,
            gradientEndHex = 0xFFFFB300,
            badge = BilingualText("संकल्प", "Pledge"),
            initialLikes = 465
        )
    )

    val gaushalas = listOf(
        GaushalaInfo(
            id = "g1",
            name = BilingualText("श्री कृष्ण गौशाला", "Shree Krishna Gaushala"),
            city = BilingualText("अहमदाबाद, गुजरात", "Ahmedabad, Gujarat"),
            animalsCount = "450+ Gaumata",
            sevaTimings = "07:00 AM - 06:30 PM",
            needs = BilingualText("हरा चारा, गुड़ और चिकित्सा सेवा", "Green fodder, jaggery & vet care"),
            searchQuery = "Shree Krishna Gaushala Ahmedabad"
        ),
        GaushalaInfo(
            id = "g2",
            name = BilingualText("ब्रज कामधेनु गौ सेवा धाम", "Braj Kamdhenu Gau Seva Dham"),
            city = BilingualText("मथुरा - वृंदावन, उ.प्र.", "Mathura - Vrindavan, UP"),
            animalsCount = "1200+ Gaumata",
            sevaTimings = "06:00 AM - 07:00 PM",
            needs = BilingualText("भूसा, औषधि और शीतकालीन कंबल", "Dry fodder, medicines & winter shelter"),
            searchQuery = "Kamdhenu Gaushala Vrindavan"
        ),
        GaushalaInfo(
            id = "g3",
            name = BilingualText("पिंगलवाड़ा & जीव आश्रय", "Jeev Daya & Animal Care Trust"),
            city = BilingualText("जयपुर, राजस्थान", "Jaipur, Rajasthan"),
            animalsCount = "600+ Animals",
            sevaTimings = "08:00 AM - 06:00 PM",
            needs = BilingualText("घायल जीवों की देखभाल और जल पात्र", "Injury recovery care & water troughs"),
            searchQuery = "Gaushala Animal Shelter Jaipur"
        ),
        GaushalaInfo(
            id = "g4",
            name = BilingualText("श्री राधे गौशाला सेवा ट्रस्ट", "Shree Radhe Gaushala Seva Trust"),
            city = BilingualText("इंदौर, मध्य प्रदेश", "Indore, Madhya Pradesh"),
            animalsCount = "320+ Gaumata",
            sevaTimings = "07:30 AM - 06:00 PM",
            needs = BilingualText("दैनिक चारा और स्वयंसेवक सहयोग", "Daily green grass & weekend volunteers"),
            searchQuery = "Shree Radhe Gaushala Indore"
        )
    )

    val quizQuestions = listOf(
        // GAU_SEVA
        QuizQuestion(
            id = "q_g1",
            category = QuizCategory.GAU_SEVA,
            question = BilingualText(
                "निम्न में से कौन-सी भारत की प्रसिद्ध देसी गाय नस्ल है जो गुजरात से जानी जाती है?",
                "Which famous indigenous Indian cow breed originates from Gujarat?"
            ),
            options = listOf(
                BilingualText("गिर (Gir)", "Gir"),
                BilingualText("जर्सी (Jersey)", "Jersey"),
                BilingualText("होल्स्टीन (Holstein)", "Holstein"),
                BilingualText("ब्राउन स्विस", "Brown Swiss")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "गिर (Gir) गुजरात के सौराष्ट्र क्षेत्र की प्रसिद्ध देसी गाय नस्ल है।",
                "Gir is a renowned indigenous cow breed native to the Gir forests of Gujarat."
            )
        ),
        QuizQuestion(
            id = "q_g2",
            category = QuizCategory.GAU_SEVA,
            question = BilingualText(
                "सड़क पर घूमने वाले पशुओं के लिए प्लास्टिक की थैलियां क्यों खतरनाक हैं?",
                "Why are plastic bags dangerous for stray cows and animals?"
            ),
            options = listOf(
                BilingualText("वे पचती नहीं और पेट में जमा होकर जानलेवा बनती हैं", "They are indigestible and cause fatal blockages"),
                BilingualText("उनसे रंग बदल जाता है", "They change coat color"),
                BilingualText("वे बहुत ठंडी होती हैं", "They are too cold"),
                BilingualText("कोई नुकसान नहीं होता", "They cause no harm")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "खाद्य कचरे के साथ प्लास्टिक खाने से पशुओं के पाचन तंत्र में गंभीर रुकावट आ जाती है।",
                "Animals accidentally swallow plastic mixed with food waste, causing severe digestive blockages."
            )
        ),
        QuizQuestion(
            id = "q_g3",
            category = QuizCategory.GAU_SEVA,
            question = BilingualText(
                "गर्मियों में पक्षियों के लिए पानी रखने के लिए कौन-सा बर्तन सबसे अच्छा माना जाता है?",
                "Which type of bowl is best for keeping water cool for birds in summer?"
            ),
            options = listOf(
                BilingualText("मिट्टी का सकोरा (Earthen bowl)", "Earthen clay bowl"),
                BilingualText("काला लोहा", "Black iron pan"),
                BilingualText("गहरा कांच का जार", "Deep narrow glass jar"),
                BilingualText("ढका हुआ डिब्बा", "Closed box")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "मिट्टी के सकोरे में पानी प्राकृतिक रूप से ठंडा रहता है और पक्षियों की पकड़ भी मजबूत रहती है।",
                "Earthen clay bowls keep water naturally cool and give birds a safe grip."
            )
        ),
        QuizQuestion(
            id = "q_g4",
            category = QuizCategory.GAU_SEVA,
            question = BilingualText(
                "गोपाष्टमी पर्व किसकी पूजा और सेवा से जुड़ा है?",
                "The festival of Gopashtami is dedicated to the worship and care of whom?"
            ),
            options = listOf(
                BilingualText("गौ माता और गोवंश", "Gaumata & cattle"),
                BilingualText("समुद्र देव", "Ocean deity"),
                BilingualText("केवल पर्वत", "Mountains only"),
                BilingualText("वायु देव", "Wind deity")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "कार्तिक शुक्ल अष्टमी को गोपाष्टमी मनाई जाती है, जब श्रीकृष्ण ने गौ चारण प्रारंभ किया था।",
                "Gopashtami celebrates Lord Krishna's first day herding cows and honors Gau Seva."
            )
        ),
        QuizQuestion(
            id = "q_g5",
            category = QuizCategory.GAU_SEVA,
            question = BilingualText(
                "इनमें से कौन-सी भारत की देसी गाय की नस्ल नहीं है?",
                "Which of the following is NOT an indigenous Indian cow breed?"
            ),
            options = listOf(
                BilingualText("साहीवाल", "Sahiwal"),
                BilingualText("थारपारकर", "Tharparkar"),
                BilingualText("राठी", "Rathi"),
                BilingualText("होल्स्टीन फ्रीजियन", "Holstein Friesian")
            ),
            correctIndex = 3,
            explanation = BilingualText(
                "साहीवाल, थारपारकर और राठी देसी नस्लें हैं; होल्स्टीन फ्रीजियन विदेशी नस्ल है।",
                "Sahiwal, Tharparkar, and Rathi are Indian breeds, whereas Holstein Friesian is European."
            )
        ),

        // RAMAYAN_GITA
        QuizQuestion(
            id = "q_r1",
            category = QuizCategory.RAMAYAN_GITA,
            question = BilingualText(
                "श्रीमद्भगवद्गीता में कुल कितने अध्याय हैं?",
                "How many chapters are there in the Shrimad Bhagavad Gita?"
            ),
            options = listOf(
                BilingualText("12 अध्याय", "12 Chapters"),
                BilingualText("18 अध्याय", "18 Chapters"),
                BilingualText("24 अध्याय", "24 Chapters"),
                BilingualText("10 अध्याय", "10 Chapters")
            ),
            correctIndex = 1,
            explanation = BilingualText(
                "भगवद्गीता में कुल 18 अध्याय और 700 श्लोक हैं।",
                "The Bhagavad Gita consists of 18 chapters and 700 verses."
            )
        ),
        QuizQuestion(
            id = "q_r2",
            category = QuizCategory.RAMAYAN_GITA,
            question = BilingualText(
                "रामायण में गिलहरी के छोटे से योगदान की कथा किस घटना से जुड़ी है?",
                "In the Ramayan, the story of the little squirrel's service is linked to which event?"
            ),
            options = listOf(
                BilingualText("राम सेतु निर्माण", "Building of Ram Setu"),
                BilingualText("सीता स्वयंवर", "Sita Swayamvar"),
                BilingualText("भरत मिलाप", "Bharat Milap"),
                BilingualText("अश्वमेध यज्ञ", "Ashwamedha Yagna")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "गिलहरी ने रेत के कण लाकर राम सेतु बनाने में मदद की थी, जो सिखाता है कि हर छोटी सेवा अमूल्य है।",
                "The squirrel carried tiny grains of sand for Ram Setu, teaching that no sincere service is too small."
            )
        ),
        QuizQuestion(
            id = "q_r3",
            category = QuizCategory.RAMAYAN_GITA,
            question = BilingualText(
                "गीता के अनुसार बिना फल की इच्छा के किया गया कर्म क्या कहलाता है?",
                "According to the Gita, action performed without selfish attachment to results is called?"
            ),
            options = listOf(
                BilingualText("निष्काम कर्म", "Nishkama Karma"),
                BilingualText("तामसिक कर्म", "Tamasic Karma"),
                BilingualText("प्रमाद", "Pramada"),
                BilingualText("अकर्मण्यता", "Inaction")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "कर्तव्य भाव से बिना स्वार्थ के किया गया कार्य निष्काम कर्मयोग कहलाता है।",
                "Dedicated duty performed without selfish craving for fruits is Nishkama Karma."
            )
        ),
        QuizQuestion(
            id = "q_r4",
            category = QuizCategory.RAMAYAN_GITA,
            question = BilingualText(
                "महर्षि वाल्मीकि द्वारा रचित रामायण किस भाषा में लिखी गई थी?",
                "In which language did Maharishi Valmiki compose the original Ramayan?"
            ),
            options = listOf(
                BilingualText("संस्कृत", "Sanskrit"),
                BilingualText("अवधी", "Awadhi"),
                BilingualText("पाली", "Pali"),
                BilingualText("तमिल", "Tamil")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "वाल्मीकि रामायण संस्कृत में लिखी गई, जबकि रामचरितमानस गोस्वामी तुलसीदास जी ने अवधी में रची।",
                "Valmiki Ramayan was composed in Sanskrit; Goswami Tulsidas wrote Ramcharitmanas in Awadhi."
            )
        ),
        QuizQuestion(
            id = "q_r5",
            category = QuizCategory.RAMAYAN_GITA,
            question = BilingualText(
                "रामायण में माता सीता की रक्षा के लिए रावण से युद्ध करने वाले पक्षीराज कौन थे?",
                "Who was the noble bird in the Ramayan who fought Ravan to protect Mata Sita?"
            ),
            options = listOf(
                BilingualText("जटायु", "Jatayu"),
                BilingualText("गरुड़", "Garuda"),
                BilingualText("काकभुशुंडि", "Kakbhushundi"),
                BilingualText("हंस", "Hamsa")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "जटायु ने धर्म और करुणा के लिए अपने प्राण न्योछावर कर दिए थे।",
                "Jatayu bravely sacrificed his life defending dharma and protecting Mata Sita."
            )
        ),

        // FESTIVALS
        QuizQuestion(
            id = "q_f1",
            category = QuizCategory.FESTIVALS,
            question = BilingualText(
                "मकर संक्रांति और उत्तरायण किस प्रमुख दान से जुड़े पर्व हैं?",
                "Makar Sankranti / Uttarayan is especially associated with what auspicious practice?"
            ),
            options = listOf(
                BilingualText("तिल-गुड़ दान, गौ ग्रास और स्नान", "Charity (til-gud), feeding cows & holy bath"),
                BilingualText("केवल उपवास", "Fasting only"),
                BilingualText("रात्रि जागरण केवल", "Night vigil only"),
                BilingualText("मौन व्रत", "Silent vow only")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "मकर संक्रांति पर तिल, गुड़, अन्न दान और गौ सेवा का विशेष महत्व है।",
                "Makar Sankranti celebrates generosity, feeding cows, and sharing sesame-jaggery sweets."
            )
        ),
        QuizQuestion(
            id = "q_f2",
            category = QuizCategory.FESTIVALS,
            question = BilingualText(
                "गोवर्धन पूजा किस पर्व के अगले दिन मनाई जाती है?",
                "Govardhan Puja is celebrated the day after which major festival?"
            ),
            options = listOf(
                BilingualText("दीपावली", "Diwali"),
                BilingualText("होली", "Holi"),
                BilingualText("रक्षाबंधन", "Raksha Bandhan"),
                BilingualText("नवरात्रि", "Navratri")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "दीपावली के अगले दिन (कार्तिक शुक्ल प्रतिपदा) गोवर्धन पूजा और अन्नकूट मनाया जाता है।",
                "Govardhan Puja / Annakut is observed the day after Diwali to honor nature and cattle."
            )
        ),
        QuizQuestion(
            id = "q_f3",
            category = QuizCategory.FESTIVALS,
            question = BilingualText(
                "वसंत पंचमी किस देवी की आराधना के लिए जानी जाती है?",
                "Vasant Panchami is dedicated to the worship of which Devi?"
            ),
            options = listOf(
                BilingualText("माँ सरस्वती", "Devi Saraswati"),
                BilingualText("माँ अन्नपूर्णा", "Devi Annapurna"),
                BilingualText("माँ गंगा", "Devi Ganga"),
                BilingualText("माँ शीतला", "Devi Sheetala")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "वसंत पंचमी ज्ञान, कला और विद्या की अधिष्ठात्री माँ सरस्वती को समर्पित है।",
                "Vasant Panchami honors Devi Saraswati, the goddess of wisdom, music, and learning."
            )
        ),
        QuizQuestion(
            id = "q_f4",
            category = QuizCategory.FESTIVALS,
            question = BilingualText(
                "गुरु पूर्णिमा किस ऋषि के सम्मान में मनाई जाती है?",
                "Guru Purnima is celebrated in honor of which great sage?"
            ),
            options = listOf(
                BilingualText("महर्षि वेद व्यास", "Maharishi Ved Vyasa"),
                BilingualText("ऋषि अगस्त्य", "Rishi Agastya"),
                BilingualText("ऋषि दुर्वासा", "Rishi Durvasa"),
                BilingualText("ऋषि विश्वामित्र", "Rishi Vishwamitra")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "आषाढ़ पूर्णिमा को वेद व्यास जी के सम्मान में व्यास पूर्णिमा / गुरु पूर्णिमा मनाई जाती है।",
                "Guru Purnima (Vyasa Purnima) honors Maharishi Ved Vyasa and all teachers."
            )
        ),

        // BHAKTI_GENERAL
        QuizQuestion(
            id = "q_b1",
            category = QuizCategory.BHAKTI_GENERAL,
            question = BilingualText(
                "'अतिथि देवो भव' भारतीय संस्कृति के किस उपनिषद से लिया गया है?",
                "The famous motto 'Atithi Devo Bhava' comes from which Upanishad?"
            ),
            options = listOf(
                BilingualText("तैत्तिरीय उपनिषद", "Taittiriya Upanishad"),
                BilingualText("केन उपनिषद", "Kena Upanishad"),
                BilingualText("ईश उपनिषद", "Isha Upanishad"),
                BilingualText("मांडूक्य उपनिषद", "Mandukya Upanishad")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "तैत्तिरीय उपनिषद में 'मातृदेवो भव, पितृदेवो भव, आचार्यदेवो भव, अतिथिदेवो भव' का उपदेश है।",
                "The Taittiriya Upanishad teaches reverence toward mother, father, teacher, and guest."
            )
        ),
        QuizQuestion(
            id = "q_b2",
            category = QuizCategory.BHAKTI_GENERAL,
            question = BilingualText(
                "संत कबीर और संत रैदास किस भक्ति परंपरा के प्रमुख संत थे?",
                "Sant Kabir and Sant Ravidas were prominent saints of which movement?"
            ),
            options = listOf(
                BilingualText("निर्गुण भक्ति परंपरा", "Nirguna Bhakti tradition"),
                BilingualText("न्याय दर्शन", "Nyaya philosophy"),
                BilingualText("मीमांसा", "Mimamsa"),
                BilingualText("चार्वाक", "Charvaka")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "संत कबीर और संत रैदास ने प्रेम, समानता और निर्गुण भक्ति का संदेश जन-जन तक पहुंचाया।",
                "Sant Kabir and Sant Ravidas spread messages of equality, devotion, and inner purity."
            )
        ),
        QuizQuestion(
            id = "q_b3",
            category = QuizCategory.BHAKTI_GENERAL,
            question = BilingualText(
                "भक्ति मार्ग में 'नवधा भक्ति' के अंतर्गत कितने प्रकार की भक्ति बताई गई है?",
                "How many forms of devotion are described under 'Navadha Bhakti'?"
            ),
            options = listOf(
                BilingualText("5 प्रकार", "5 forms"),
                BilingualText("7 प्रकार", "7 forms"),
                BilingualText("9 प्रकार", "9 forms"),
                BilingualText("12 प्रकार", "12 forms")
            ),
            correctIndex = 2,
            explanation = BilingualText(
                "नवधा भक्ति में श्रवण, कीर्तन, स्मरण, पादसेवन, अर्चन, वंदन, दास्य, सख्य और आत्मनिवेदन — कुल 9 प्रकार हैं।",
                "Navadha Bhakti describes nine pathways of devotion, from listening (Shravana) to surrender."
            )
        ),
        QuizQuestion(
            id = "q_b4",
            category = QuizCategory.BHAKTI_GENERAL,
            question = BilingualText(
                "'वसुधैव कुटुम्बकम्' का अर्थ क्या है?",
                "What does 'Vasudhaiva Kutumbakam' mean?"
            ),
            options = listOf(
                BilingualText("संपूर्ण पृथ्वी एक परिवार है", "The whole world is one family"),
                BilingualText("धन ही सब कुछ है", "Wealth is everything"),
                BilingualText("केवल स्वयं की रक्षा", "Protect only oneself"),
                BilingualText("अकेले यात्रा करना", "Travel alone")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                "महाउपनिषद का यह वाक्य सभी मनुष्यों और जीवों के प्रति एकत्व और करुणा सिखाता है।",
                "From the Maha Upanishad, it teaches unity and compassion toward all beings on Earth."
            )
        )
    )

    fun questionsFor(category: QuizCategory): List<QuizQuestion> =
        quizQuestions.filter { it.category == category }
}
