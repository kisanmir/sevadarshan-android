package com.sevadarshan.app.data

enum class AppLanguage {
    HINDI,
    ENGLISH
}

data class BilingualText(
    val hi: String,
    val en: String
) {
    fun get(language: AppLanguage): String = if (language == AppLanguage.HINDI) hi else en
}

enum class ReelCategory(val label: BilingualText) {
    ALL(BilingualText("सभी", "All")),
    GAU_SEVA(BilingualText("गौ सेवा", "Gau Seva")),
    SHLOKA(BilingualText("श्लोक & मंत्र", "Shlokas")),
    INSPIRATION(BilingualText("प्रेरणा", "Inspiration")),
    ANIMAL_CARE(BilingualText("जीव दया", "Animal Care"))
}

data class ReelItem(
    val id: String,
    val category: ReelCategory,
    val title: BilingualText,
    val sanskritOrQuote: String,
    val meaning: BilingualText,
    val sevaTip: BilingualText,
    val gradientStartHex: Long,
    val gradientEndHex: Long,
    val badge: BilingualText,
    val initialLikes: Int
)

enum class QuizCategory(
    val id: String,
    val title: BilingualText,
    val subtitle: BilingualText,
    val emoji: String
) {
    GAU_SEVA(
        id = "gau_seva",
        title = BilingualText("गौ सेवा & प्रकृति", "Gau Seva & Nature"),
        subtitle = BilingualText("भारतीय नस्लें और जीव दया", "Indian breeds & animal care"),
        emoji = "🐄"
    ),
    RAMAYAN_GITA(
        id = "ramayan_gita",
        title = BilingualText("रामायण & गीता", "Ramayan & Gita"),
        subtitle = BilingualText("धर्म, नीति और जीवन सूत्र", "Dharma, wisdom & life lessons"),
        emoji = "🪔"
    ),
    FESTIVALS(
        id = "festivals",
        title = BilingualText("पर्व & परंपरा", "Festivals & Culture"),
        subtitle = BilingualText("त्योहार और सांस्कृतिक ज्ञान", "Traditions & cultural heritage"),
        emoji = "🪷"
    ),
    BHAKTI_GENERAL(
        id = "bhakti_general",
        title = BilingualText("भक्ति & संत", "Bhakti & Saints"),
        subtitle = BilingualText("मंत्र, तीर्थ और संत वाणी", "Mantras, shrines & saints"),
        emoji = "🙏"
    )
}

data class QuizQuestion(
    val id: String,
    val category: QuizCategory,
    val question: BilingualText,
    val options: List<BilingualText>,
    val correctIndex: Int,
    val explanation: BilingualText
)

data class GaushalaInfo(
    val id: String,
    val name: BilingualText,
    val city: BilingualText,
    val animalsCount: String,
    val sevaTimings: String,
    val needs: BilingualText,
    val searchQuery: String
)

data class DailyMantra(
    val title: BilingualText,
    val mantra: String,
    val meaning: BilingualText
)

data class UserPreferencesState(
    val onboardingDone: Boolean = false,
    val userName: String = "Sevak",
    val language: AppLanguage = AppLanguage.HINDI,
    val punyaPoints: Int = 50,
    val dailyStreak: Int = 1,
    val lastSankalpEpochDay: Long = -1L,
    val likedReelIds: Set<String> = emptySet(),
    val bookmarkedReelIds: Set<String> = emptySet(),
    val totalQuizzesPlayed: Int = 0,
    val totalCorrectAnswers: Int = 0
)
