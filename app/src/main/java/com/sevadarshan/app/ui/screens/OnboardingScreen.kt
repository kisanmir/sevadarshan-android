package com.sevadarshan.app.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sevadarshan.app.data.AppLanguage
import com.sevadarshan.app.ui.theme.BorderWarm
import com.sevadarshan.app.ui.theme.DeepMaroon
import com.sevadarshan.app.ui.theme.GoldAccent
import com.sevadarshan.app.ui.theme.SaffronDark
import com.sevadarshan.app.ui.theme.SaffronPrimary
import com.sevadarshan.app.ui.theme.SoftPeach
import com.sevadarshan.app.ui.theme.TextPrimary
import com.sevadarshan.app.ui.theme.TextSecondary
import com.sevadarshan.app.ui.theme.WarmCream

@Composable
fun OnboardingScreen(
    onStart: (name: String, language: AppLanguage) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var selectedLang by remember { mutableStateOf(AppLanguage.HINDI) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream)
            .verticalScroll(rememberScrollState())
    ) {
        // Saffron gradient header
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(DeepMaroon, SaffronPrimary, Color(0xFFFF8F00))
                    )
                )
                .padding(horizontal = 24.dp, vertical = 40.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Box(
                    modifier = Modifier
                        .size(84.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.18f)),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = "🪷", fontSize = 42.sp)
                }
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "SevaDarshan",
                    color = Color.White,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (selectedLang == AppLanguage.HINDI) {
                        "दैनिक भक्ति, गौ-सेवा ज्ञान और प्रेरणादायक रील्स"
                    } else {
                        "Daily Bhakti, Gau-Seva Wisdom & Inspiring Reels"
                    },
                    color = Color.White.copy(alpha = 0.92f),
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Welcome gift card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderWarm),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(Color(0xFFFFF3CD)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFF59E0B)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(
                            text = if (selectedLang == AppLanguage.HINDI) {
                                "स्वागत उपहार: 50 पुण्य कॉइन्स ✨"
                            } else {
                                "Welcome Gift: 50 Punya Coins ✨"
                            },
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = DeepMaroon
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = if (selectedLang == AppLanguage.HINDI) {
                                "दैनिक संकल्प और क्विज़ खेलकर अपने पुण्य अंक बढ़ाएं।"
                            } else {
                                "Complete daily pledges & quizzes to grow your Punya score."
                            },
                            fontSize = 13.sp,
                            color = TextSecondary
                        )
                    }
                }
            }

            // Language selection
            Text(
                text = if (selectedLang == AppLanguage.HINDI) "भाषा चुनें / Choose Language" else "Choose Language / भाषा चुनें",
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                color = TextPrimary
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LanguageOptionCard(
                    title = "हिंदी",
                    subtitle = "Hindi",
                    selected = selectedLang == AppLanguage.HINDI,
                    onClick = { selectedLang = AppLanguage.HINDI },
                    modifier = Modifier.weight(1f)
                )
                LanguageOptionCard(
                    title = "English",
                    subtitle = "अंग्रेजी",
                    selected = selectedLang == AppLanguage.ENGLISH,
                    onClick = { selectedLang = AppLanguage.ENGLISH },
                    modifier = Modifier.weight(1f)
                )
            }

            // Optional name input
            Text(
                text = if (selectedLang == AppLanguage.HINDI) "आपका नाम" else "Your Name",
                fontWeight = FontWeight.SemiBold,
                fontSize = 15.sp,
                color = TextPrimary
            )
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                placeholder = {
                    Text(
                        if (selectedLang == AppLanguage.HINDI) "उदा. भारत भाई (वैकल्पिक)" else "e.g. Bharat (Optional)"
                    )
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = SaffronPrimary,
                    unfocusedBorderColor = BorderWarm,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White
                )
            )

            Spacer(modifier = Modifier.height(6.dp))

            Button(
                onClick = { onStart(name, selectedLang) },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)
            ) {
                Text(
                    text = if (selectedLang == AppLanguage.HINDI) "दर्शन आरंभ करें →" else "Start Exploring →",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }

            Text(
                text = if (selectedLang == AppLanguage.HINDI) {
                    "नोट: इस ऐप में पुण्य कॉइन्स केवल ज्ञान और प्रेरणा के लिए हैं (कोई वास्तविक धन लेन-देन नहीं)।"
                } else {
                    "Note: Punya Coins are non-monetary points for learning and daily inspiration."
                },
                fontSize = 12.sp,
                color = TextSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun LanguageOptionCard(
    title: String,
    subtitle: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(16.dp),
        color = if (selected) SoftPeach else Color.White,
        border = BorderStroke(
            width = if (selected) 2.dp else 1.dp,
            color = if (selected) SaffronPrimary else BorderWarm
        )
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(
                    text = title,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = if (selected) SaffronDark else TextPrimary
                )
                Text(
                    text = subtitle,
                    fontSize = 12.sp,
                    color = TextSecondary
                )
            }
            if (selected) {
                Icon(
                    imageVector = Icons.Rounded.CheckCircle,
                    contentDescription = null,
                    tint = SaffronPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
    }
}
