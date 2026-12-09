package com.sevadarshan.app.ui.screens

import android.app.Activity
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.VideoLibrary
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sevadarshan.app.ads.AdManager
import com.sevadarshan.app.ads.BannerAdBar
import com.sevadarshan.app.data.AppLanguage
import com.sevadarshan.app.data.ContentRepository
import com.sevadarshan.app.data.QuizCategory
import com.sevadarshan.app.ui.QuizSessionState
import com.sevadarshan.app.ui.theme.BorderWarm
import com.sevadarshan.app.ui.theme.DeepMaroon
import com.sevadarshan.app.ui.theme.ErrorRed
import com.sevadarshan.app.ui.theme.SaffronDark
import com.sevadarshan.app.ui.theme.SaffronPrimary
import com.sevadarshan.app.ui.theme.SoftPeach
import com.sevadarshan.app.ui.theme.SuccessGreen
import com.sevadarshan.app.ui.theme.TextPrimary
import com.sevadarshan.app.ui.theme.TextSecondary
import com.sevadarshan.app.ui.theme.WarmCream

@Composable
fun QuizScreen(
    language: AppLanguage,
    session: QuizSessionState,
    adManager: AdManager,
    onSelectCategory: (QuizCategory) -> Unit,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onExitQuiz: () -> Unit,
    onClaimRewardedBonus: () -> Unit
) {
    val context = LocalContext.current
    val activity = context as? Activity

    when {
        session.category == null -> {
            QuizCategoryMenu(
                language = language,
                onSelectCategory = onSelectCategory
            )
        }
        session.isFinished -> {
            QuizFinishedView(
                language = language,
                session = session,
                onWatchRewardedAd = {
                    adManager.showRewarded(
                        activity = activity,
                        onRewardEarned = {
                            onClaimRewardedBonus()
                            Toast.makeText(
                                context,
                                if (language == AppLanguage.HINDI) "+25 बोनस पुण्य कॉइन्स मिले!" else "+25 Bonus Punya Coins added!",
                                Toast.LENGTH_SHORT
                            ).show()
                        },
                        onUnavailable = {
                            Toast.makeText(
                                context,
                                if (language == AppLanguage.HINDI) "विज्ञापन अभी लोड नहीं हुआ, कृपया इंटरनेट जांचें" else "Ad not ready right now, please check connection",
                                Toast.LENGTH_SHORT
                            ).show()
                        }
                    )
                },
                onPlayAgain = {
                    val cat = session.category
                    adManager.showInterstitial(activity) {
                        onSelectCategory(cat)
                    }
                },
                onBackToCategories = {
                    adManager.showInterstitial(activity) {
                        onExitQuiz()
                    }
                }
            )
        }
        else -> {
            ActiveQuizView(
                language = language,
                session = session,
                onSelectOption = onSelectOption,
                onNextQuestion = onNextQuestion,
                onExitQuiz = onExitQuiz
            )
        }
    }
}

@Composable
private fun QuizCategoryMenu(
    language: AppLanguage,
    onSelectCategory: (QuizCategory) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(listOf(DeepMaroon, SaffronPrimary))
                    )
                    .padding(18.dp)
            ) {
                Column {
                    Text(
                        text = if (language == AppLanguage.HINDI) "संस्कृति & गौ-सेवा क्विज़ 🎯" else "Culture & Seva Quiz 🎯",
                        color = Color.White,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (language == AppLanguage.HINDI) {
                            "हर सही उत्तर पर +10 पुण्य कॉइन्स जीतें और अपना ज्ञान बढ़ाएं।"
                        } else {
                            "Earn +10 Punya Coins for every correct answer and grow your wisdom."
                        },
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 13.sp
                    )
                }
            }
        }

        items(QuizCategory.entries) { category ->
            val count = ContentRepository.questionsFor(category).size
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .clickable { onSelectCategory(category) },
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderWarm)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(52.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(SoftPeach),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(text = category.emoji, fontSize = 26.sp)
                    }

                    Spacer(modifier = Modifier.width(14.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = category.title.get(language),
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = TextPrimary
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = category.subtitle.get(language),
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            shape = RoundedCornerShape(50),
                            color = SoftPeach
                        ) {
                            Text(
                                text = if (language == AppLanguage.HINDI) "$count प्रश्न" else "$count Questions",
                                color = SaffronDark,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .size(38.dp)
                            .clip(CircleShape)
                            .background(SaffronPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.PlayArrow,
                            contentDescription = "Play",
                            tint = Color.White
                        )
                    }
                }
            }
        }

        item {
            BannerAdBar()
        }
    }
}

@Composable
private fun ActiveQuizView(
    language: AppLanguage,
    session: QuizSessionState,
    onSelectOption: (Int) -> Unit,
    onNextQuestion: () -> Unit,
    onExitQuiz: () -> Unit
) {
    val question = session.questions.getOrNull(session.currentIndex) ?: return
    val progress = (session.currentIndex + 1).toFloat() / session.questions.size.coerceAtLeast(1)
    val answered = session.selectedOptionIndex != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            IconButton(onClick = onExitQuiz) {
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                    contentDescription = "Back",
                    tint = TextPrimary
                )
            }
            Text(
                text = "${session.category?.title?.get(language).orEmpty()} (${session.currentIndex + 1}/${session.questions.size})",
                fontWeight = FontWeight.Bold,
                fontSize = 15.sp,
                color = DeepMaroon
            )
            Spacer(modifier = Modifier.width(40.dp))
        }

        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(8.dp)
                .clip(RoundedCornerShape(50)),
            color = SaffronPrimary,
            trackColor = SoftPeach
        )

        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            border = BorderStroke(1.dp, BorderWarm)
        ) {
            Text(
                text = question.question.get(language),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 25.sp,
                color = TextPrimary,
                modifier = Modifier.padding(18.dp)
            )
        }

        question.options.forEachIndexed { index, option ->
            val isSelected = session.selectedOptionIndex == index
            val isCorrect = index == question.correctIndex

            val containerColor = when {
                !answered -> Color.White
                isCorrect -> Color(0xFFE8F5E9)
                isSelected && !isCorrect -> Color(0xFFFFEBEE)
                else -> Color.White
            }
            val borderColor = when {
                !answered -> BorderWarm
                isCorrect -> SuccessGreen
                isSelected && !isCorrect -> ErrorRed
                else -> BorderWarm
            }

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable(enabled = !answered) { onSelectOption(index) },
                shape = RoundedCornerShape(16.dp),
                color = containerColor,
                border = BorderStroke(if (answered && (isCorrect || isSelected)) 2.dp else 1.dp, borderColor)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = option.get(language),
                        fontSize = 15.sp,
                        fontWeight = if (isSelected || (answered && isCorrect)) FontWeight.SemiBold else FontWeight.Normal,
                        color = TextPrimary,
                        modifier = Modifier.weight(1f)
                    )
                    if (answered) {
                        if (isCorrect) {
                            Icon(Icons.Rounded.CheckCircle, contentDescription = null, tint = SuccessGreen)
                        } else if (isSelected) {
                            Icon(Icons.Rounded.Close, contentDescription = null, tint = ErrorRed)
                        }
                    }
                }
            }
        }

        if (answered) {
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = SoftPeach)
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Text(
                        text = if (session.selectedOptionIndex == question.correctIndex) {
                            if (language == AppLanguage.HINDI) "सही उत्तर! +10 पुण्य अंक ✨" else "Correct! +10 Punya Points ✨"
                        } else {
                            if (language == AppLanguage.HINDI) "जानकारी:" else "Did you know?"
                        },
                        fontWeight = FontWeight.Bold,
                        color = DeepMaroon,
                        fontSize = 14.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = question.explanation.get(language),
                        fontSize = 13.sp,
                        color = TextPrimary,
                        lineHeight = 19.sp
                    )
                }
            }

            Button(
                onClick = onNextQuestion,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)
            ) {
                val isLast = session.currentIndex == session.questions.lastIndex
                Text(
                    text = if (isLast) {
                        if (language == AppLanguage.HINDI) "परिणाम देखें" else "See Results"
                    } else {
                        if (language == AppLanguage.HINDI) "अगला प्रश्न →" else "Next Question →"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp
                )
            }
        }
    }
}

@Composable
private fun QuizFinishedView(
    language: AppLanguage,
    session: QuizSessionState,
    onWatchRewardedAd: () -> Unit,
    onPlayAgain: () -> Unit,
    onBackToCategories: () -> Unit
) {
    val total = session.questions.size
    val earned = session.correctCount * 10

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box(
            modifier = Modifier
                .size(86.dp)
                .clip(CircleShape)
                .background(Color(0xFFFFF3CD)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = Icons.Rounded.EmojiEvents,
                contentDescription = null,
                tint = SaffronPrimary,
                modifier = Modifier.size(46.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (language == AppLanguage.HINDI) "क्विज़ पूर्ण! साधुवाद 🙏" else "Quiz Completed! 🙏",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = DeepMaroon
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (language == AppLanguage.HINDI) {
                "आपने $total में से ${session.correctCount} सही उत्तर दिए और +$earned पुण्य कॉइन्स अर्जित किए।"
            } else {
                "You scored ${session.correctCount}/$total and earned +$earned Punya Coins."
            },
            fontSize = 15.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(20.dp))

        if (!session.bonusClaimed) {
            Button(
                onClick = onWatchRewardedAd,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DeepMaroon)
            ) {
                Icon(Icons.Rounded.VideoLibrary, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = if (language == AppLanguage.HINDI) {
                        "बोनस +25 कॉइन्स (विज्ञापन देखें)"
                    } else {
                        "Watch Ad for +25 Bonus Coins"
                    },
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
        }

        Button(
            onClick = onPlayAgain,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(14.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)
        ) {
            Text(
                text = if (language == AppLanguage.HINDI) "दोबारा खेलें" else "Play Again",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        OutlinedButton(
            onClick = onBackToCategories,
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.dp, SaffronPrimary),
            colors = ButtonDefaults.outlinedButtonColors(contentColor = SaffronDark)
        ) {
            Text(
                text = if (language == AppLanguage.HINDI) "अन्य विषय चुनें" else "All Categories",
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
