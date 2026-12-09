package com.sevadarshan.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.PlayCircle
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import com.sevadarshan.app.ads.AdManager
import com.sevadarshan.app.data.AppLanguage
import com.sevadarshan.app.ui.SevaViewModel
import com.sevadarshan.app.ui.components.SevaTopBar
import com.sevadarshan.app.ui.screens.HomeScreen
import com.sevadarshan.app.ui.screens.OnboardingScreen
import com.sevadarshan.app.ui.screens.ProfileScreen
import com.sevadarshan.app.ui.screens.QuizScreen
import com.sevadarshan.app.ui.screens.ReelsScreen
import com.sevadarshan.app.ui.theme.SaffronPrimary
import com.sevadarshan.app.ui.theme.SevaDarshanTheme
import com.sevadarshan.app.ui.theme.SoftPeach
import com.sevadarshan.app.ui.theme.TextSecondary

enum class MainTab(
    val labelHi: String,
    val labelEn: String,
    val icon: ImageVector
) {
    HOME("होम", "Home", Icons.Rounded.Home),
    REELS("रील्स", "Reels", Icons.Rounded.PlayCircle),
    QUIZ("क्विज़", "Quiz", Icons.Rounded.Quiz),
    PROFILE("प्रोफ़ाइल", "Profile", Icons.Rounded.Person)
}

class MainActivity : ComponentActivity() {

    private lateinit var adManager: AdManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        adManager = AdManager(this).apply { preloadAds() }

        setContent {
            SevaDarshanTheme {
                SevaDarshanRoot(adManager = adManager)
            }
        }
    }
}

@Composable
fun SevaDarshanRoot(
    adManager: AdManager,
    viewModel: SevaViewModel = viewModel()
) {
    val userState by viewModel.userState.collectAsState()
    val selectedReelCategory by viewModel.selectedReelCategory.collectAsState()
    val quizSession by viewModel.quizSession.collectAsState()
    val statusBanner by viewModel.statusBanner.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (msg != null) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusBanner()
        }
    }

    if (!userState.onboardingDone) {
        Box(modifier = Modifier.fillMaxSize().statusBarsPadding()) {
            OnboardingScreen(
                onStart = { name, language ->
                    viewModel.completeOnboarding(name, language)
                }
            )
        }
        return
    }

    var currentTab by rememberSaveable { mutableStateOf(MainTab.HOME) }
    val lang = userState.language

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        topBar = {
            Column(modifier = Modifier.statusBarsPadding()) {
                SevaTopBar(
                    punyaPoints = userState.punyaPoints,
                    streakDays = userState.dailyStreak,
                    language = lang,
                    onToggleLanguage = { viewModel.toggleLanguage() }
                )
            }
        },
        bottomBar = {
            NavigationBar(containerColor = Color.White) {
                MainTab.entries.forEach { tab ->
                    val selected = currentTab == tab
                    NavigationBarItem(
                        selected = selected,
                        onClick = { currentTab = tab },
                        icon = {
                            Icon(imageVector = tab.icon, contentDescription = tab.labelEn)
                        },
                        label = {
                            Text(if (lang == AppLanguage.HINDI) tab.labelHi else tab.labelEn)
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = SaffronPrimary,
                            selectedTextColor = SaffronPrimary,
                            indicatorColor = SoftPeach,
                            unselectedIconColor = TextSecondary,
                            unselectedTextColor = TextSecondary
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                MainTab.HOME -> HomeScreen(
                    userState = userState,
                    dailyMantra = viewModel.dailyMantra(),
                    todayEpochDay = viewModel.todayEpochDay(),
                    onCompleteSankalp = { viewModel.completeDailySankalp() },
                    onOpenReels = { currentTab = MainTab.REELS },
                    onOpenQuiz = { currentTab = MainTab.QUIZ }
                )

                MainTab.REELS -> ReelsScreen(
                    userState = userState,
                    selectedCategory = selectedReelCategory,
                    reels = viewModel.filteredReels(selectedReelCategory),
                    onSelectCategory = { viewModel.selectReelCategory(it) },
                    onToggleLike = { viewModel.toggleLikeReel(it) },
                    onToggleBookmark = { viewModel.toggleBookmarkReel(it) }
                )

                MainTab.QUIZ -> QuizScreen(
                    language = lang,
                    session = quizSession,
                    adManager = adManager,
                    onSelectCategory = { viewModel.startQuiz(it) },
                    onSelectOption = { viewModel.answerQuizQuestion(it) },
                    onNextQuestion = { viewModel.nextQuizQuestion() },
                    onExitQuiz = { viewModel.exitQuiz() },
                    onClaimRewardedBonus = { viewModel.claimQuizRewardedBonus() }
                )

                MainTab.PROFILE -> ProfileScreen(
                    userState = userState,
                    onUpdateName = { viewModel.updateUserName(it) },
                    onSetLanguage = { viewModel.setLanguage(it) }
                )
            }
        }
    }
}
