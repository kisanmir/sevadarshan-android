package com.sevadarshan.app.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.sevadarshan.app.data.AppLanguage
import com.sevadarshan.app.data.ContentRepository
import com.sevadarshan.app.data.DailyMantra
import com.sevadarshan.app.data.QuizCategory
import com.sevadarshan.app.data.QuizQuestion
import com.sevadarshan.app.data.ReelCategory
import com.sevadarshan.app.data.ReelItem
import com.sevadarshan.app.data.UserPreferencesState
import com.sevadarshan.app.data.UserPrefsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

data class QuizSessionState(
    val category: QuizCategory? = null,
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val correctCount: Int = 0,
    val isFinished: Boolean = false,
    val bonusClaimed: Boolean = false
)

class SevaViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPrefsRepository(application)

    val userState: StateFlow<UserPreferencesState> = prefsRepo.stateFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserPreferencesState()
    )

    private val _selectedReelCategory = MutableStateFlow(ReelCategory.ALL)
    val selectedReelCategory: StateFlow<ReelCategory> = _selectedReelCategory.asStateFlow()

    private val _quizSession = MutableStateFlow(QuizSessionState())
    val quizSession: StateFlow<QuizSessionState> = _quizSession.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    fun todayEpochDay(): Long = TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis())

    fun dailyMantra(): DailyMantra {
        val index = (todayEpochDay() % ContentRepository.dailyMantras.size).toInt().coerceAtLeast(0)
        return ContentRepository.dailyMantras[index]
    }

    fun filteredReels(category: ReelCategory): List<ReelItem> {
        return if (category == ReelCategory.ALL) {
            ContentRepository.reels
        } else {
            ContentRepository.reels.filter { it.category == category }
        }
    }

    fun selectReelCategory(category: ReelCategory) {
        _selectedReelCategory.value = category
    }

    fun completeOnboarding(name: String, language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.completeOnboarding(name, language)
        }
    }

    fun toggleLanguage() {
        val next = if (userState.value.language == AppLanguage.HINDI) {
            AppLanguage.ENGLISH
        } else {
            AppLanguage.HINDI
        }
        viewModelScope.launch {
            prefsRepo.setLanguage(next)
        }
    }

    fun setLanguage(language: AppLanguage) {
        viewModelScope.launch {
            prefsRepo.setLanguage(language)
        }
    }

    fun updateUserName(name: String) {
        viewModelScope.launch {
            prefsRepo.updateUserName(name)
        }
    }

    fun completeDailySankalp() {
        viewModelScope.launch {
            val awarded = prefsRepo.completeDailySankalp(todayEpochDay())
            if (awarded) {
                val lang = userState.value.language
                _statusBanner.value = if (lang == AppLanguage.HINDI) {
                    "साधुवाद! आज का सेवा संकल्प पूर्ण — +20 पुण्य कॉइन्स मिले"
                } else {
                    "Wonderful! Today's Seva Sankalp complete — +20 Punya Coins earned"
                }
            }
        }
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun toggleLikeReel(reelId: String) {
        viewModelScope.launch {
            prefsRepo.toggleLikeReel(reelId)
        }
    }

    fun toggleBookmarkReel(reelId: String) {
        viewModelScope.launch {
            prefsRepo.toggleBookmarkReel(reelId)
        }
    }

    fun startQuiz(category: QuizCategory) {
        val questions = ContentRepository.questionsFor(category)
        _quizSession.value = QuizSessionState(
            category = category,
            questions = questions,
            currentIndex = 0,
            selectedOptionIndex = null,
            correctCount = 0,
            isFinished = false,
            bonusClaimed = false
        )
    }

    fun answerQuizQuestion(optionIndex: Int) {
        val current = _quizSession.value
        if (current.selectedOptionIndex != null || current.isFinished) return
        val question = current.questions.getOrNull(current.currentIndex) ?: return
        val isCorrect = optionIndex == question.correctIndex
        _quizSession.value = current.copy(
            selectedOptionIndex = optionIndex,
            correctCount = if (isCorrect) current.correctCount + 1 else current.correctCount
        )
    }

    fun nextQuizQuestion() {
        val current = _quizSession.value
        val nextIndex = current.currentIndex + 1
        if (nextIndex >= current.questions.size) {
            val earned = current.correctCount * 10
            _quizSession.value = current.copy(isFinished = true)
            viewModelScope.launch {
                prefsRepo.recordQuizCompletion(current.correctCount, earned)
            }
        } else {
            _quizSession.value = current.copy(
                currentIndex = nextIndex,
                selectedOptionIndex = null
            )
        }
    }

    fun exitQuiz() {
        _quizSession.value = QuizSessionState()
    }

    fun claimQuizRewardedBonus() {
        val current = _quizSession.value
        if (current.bonusClaimed) return
        _quizSession.value = current.copy(bonusClaimed = true)
        viewModelScope.launch {
            prefsRepo.addPunyaPoints(25)
        }
    }
}
