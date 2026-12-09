package com.sevadarshan.app.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "sevadarshan_prefs")

class UserPrefsRepository(private val context: Context) {

    private object Keys {
        val ONBOARDING_DONE = booleanPreferencesKey("onboarding_done")
        val USER_NAME = stringPreferencesKey("user_name")
        val LANGUAGE = stringPreferencesKey("language")
        val PUNYA_POINTS = intPreferencesKey("punya_points")
        val DAILY_STREAK = intPreferencesKey("daily_streak")
        val LAST_SANKALP_DAY = longPreferencesKey("last_sankalp_day")
        val LIKED_REELS = stringSetPreferencesKey("liked_reels")
        val BOOKMARKED_REELS = stringSetPreferencesKey("bookmarked_reels")
        val QUIZZES_PLAYED = intPreferencesKey("quizzes_played")
        val CORRECT_ANSWERS = intPreferencesKey("correct_answers")
    }

    val stateFlow: Flow<UserPreferencesState> = context.dataStore.data.map { prefs ->
        val langName = prefs[Keys.LANGUAGE] ?: AppLanguage.HINDI.name
        val language = runCatching { AppLanguage.valueOf(langName) }.getOrDefault(AppLanguage.HINDI)

        UserPreferencesState(
            onboardingDone = prefs[Keys.ONBOARDING_DONE] ?: false,
            userName = prefs[Keys.USER_NAME] ?: "Sevak",
            language = language,
            punyaPoints = prefs[Keys.PUNYA_POINTS] ?: 50,
            dailyStreak = prefs[Keys.DAILY_STREAK] ?: 1,
            lastSankalpEpochDay = prefs[Keys.LAST_SANKALP_DAY] ?: -1L,
            likedReelIds = prefs[Keys.LIKED_REELS] ?: emptySet(),
            bookmarkedReelIds = prefs[Keys.BOOKMARKED_REELS] ?: emptySet(),
            totalQuizzesPlayed = prefs[Keys.QUIZZES_PLAYED] ?: 0,
            totalCorrectAnswers = prefs[Keys.CORRECT_ANSWERS] ?: 0
        )
    }

    suspend fun completeOnboarding(name: String, language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ONBOARDING_DONE] = true
            prefs[Keys.USER_NAME] = name.trim().ifEmpty { "Sevak" }
            prefs[Keys.LANGUAGE] = language.name
            if (!prefs.contains(Keys.PUNYA_POINTS)) {
                prefs[Keys.PUNYA_POINTS] = 50
            }
        }
    }

    suspend fun setLanguage(language: AppLanguage) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.name
        }
    }

    suspend fun updateUserName(name: String) {
        context.dataStore.edit { prefs ->
            prefs[Keys.USER_NAME] = name.trim().ifEmpty { "Sevak" }
        }
    }

    suspend fun addPunyaPoints(delta: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.PUNYA_POINTS] ?: 50
            prefs[Keys.PUNYA_POINTS] = (current + delta).coerceAtLeast(0)
        }
    }

    suspend fun completeDailySankalp(todayEpochDay: Long): Boolean {
        var awarded = false
        context.dataStore.edit { prefs ->
            val lastDay = prefs[Keys.LAST_SANKALP_DAY] ?: -1L
            if (lastDay != todayEpochDay) {
                val prevStreak = prefs[Keys.DAILY_STREAK] ?: 0
                val newStreak = if (lastDay == todayEpochDay - 1L) prevStreak + 1 else 1
                prefs[Keys.DAILY_STREAK] = newStreak
                prefs[Keys.LAST_SANKALP_DAY] = todayEpochDay
                val currentPoints = prefs[Keys.PUNYA_POINTS] ?: 50
                prefs[Keys.PUNYA_POINTS] = currentPoints + 20
                awarded = true
            }
        }
        return awarded
    }

    suspend fun toggleLikeReel(reelId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.LIKED_REELS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(reelId)) {
                current.remove(reelId)
            }
            prefs[Keys.LIKED_REELS] = current
        }
    }

    suspend fun toggleBookmarkReel(reelId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_REELS]?.toMutableSet() ?: mutableSetOf()
            if (!current.add(reelId)) {
                current.remove(reelId)
            }
            prefs[Keys.BOOKMARKED_REELS] = current
        }
    }

    suspend fun recordQuizCompletion(correctCount: Int, earnedPoints: Int) {
        context.dataStore.edit { prefs ->
            prefs[Keys.QUIZZES_PLAYED] = (prefs[Keys.QUIZZES_PLAYED] ?: 0) + 1
            prefs[Keys.CORRECT_ANSWERS] = (prefs[Keys.CORRECT_ANSWERS] ?: 0) + correctCount
            prefs[Keys.PUNYA_POINTS] = (prefs[Keys.PUNYA_POINTS] ?: 50) + earnedPoints
        }
    }
}
