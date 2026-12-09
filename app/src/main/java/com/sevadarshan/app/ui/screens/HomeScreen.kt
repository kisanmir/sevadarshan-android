package com.sevadarshan.app.ui.screens

import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.PlayCircleFilled
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sevadarshan.app.ads.BannerAdBar
import com.sevadarshan.app.data.AppLanguage
import com.sevadarshan.app.data.ContentRepository
import com.sevadarshan.app.data.DailyMantra
import com.sevadarshan.app.data.GaushalaInfo
import com.sevadarshan.app.data.ReelItem
import com.sevadarshan.app.data.UserPreferencesState
import com.sevadarshan.app.ui.theme.BorderWarm
import com.sevadarshan.app.ui.theme.DeepMaroon
import com.sevadarshan.app.ui.theme.SaffronDark
import com.sevadarshan.app.ui.theme.SaffronPrimary
import com.sevadarshan.app.ui.theme.SoftPeach
import com.sevadarshan.app.ui.theme.SuccessGreen
import com.sevadarshan.app.ui.theme.TextPrimary
import com.sevadarshan.app.ui.theme.TextSecondary
import com.sevadarshan.app.ui.theme.WarmCream

@Composable
fun HomeScreen(
    userState: UserPreferencesState,
    dailyMantra: DailyMantra,
    todayEpochDay: Long,
    onCompleteSankalp: () -> Unit,
    onOpenReels: () -> Unit,
    onOpenQuiz: () -> Unit
) {
    val lang = userState.language
    val sankalpCompletedToday = userState.lastSankalpEpochDay == todayEpochDay
    val context = LocalContext.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Greeting & Daily Mantra Hero Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(DeepMaroon, SaffronPrimary, Color(0xFFFF8F00))
                        )
                    )
                    .padding(20.dp)
            ) {
                Column {
                    Text(
                        text = if (lang == AppLanguage.HINDI) {
                            "नमस्ते ${userState.userName} 🙏"
                        } else {
                            "Namaste, ${userState.userName} 🙏"
                        },
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = dailyMantra.title.get(lang),
                        color = Color(0xFFFFE082),
                        fontSize = 12.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = dailyMantra.mantra,
                        color = Color.White,
                        fontSize = 19.sp,
                        fontWeight = FontWeight.Bold,
                        lineHeight = 26.sp
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = dailyMantra.meaning.get(lang),
                        color = Color.White.copy(alpha = 0.92f),
                        fontSize = 13.sp,
                        lineHeight = 19.sp
                    )
                }
            }
        }

        // Daily Seva Sankalp Check-in
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderWarm)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(SoftPeach),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.VolunteerActivism,
                                    contentDescription = null,
                                    tint = SaffronDark
                                )
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = if (lang == AppLanguage.HINDI) "आज का सेवा संकल्प" else "Today's Seva Sankalp",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 16.sp,
                                    color = TextPrimary
                                )
                                Text(
                                    text = if (lang == AppLanguage.HINDI) {
                                        "पशु-पक्षियों को जल/भोजन या किसी की सहायता करें"
                                    } else {
                                        "Offer water/food to strays or do one kind act today"
                                    },
                                    fontSize = 12.sp,
                                    color = TextSecondary
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    if (sankalpCompletedToday) {
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = Color(0xFFE8F5E9),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = SuccessGreen,
                                    modifier = Modifier.size(18.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (lang == AppLanguage.HINDI) {
                                        "आज का संकल्प पूर्ण हो चुका है (+20 कॉइन्स)"
                                    } else {
                                        "Completed for today (+20 Punya Coins earned)"
                                    },
                                    color = SuccessGreen,
                                    fontWeight = FontWeight.SemiBold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    } else {
                        Button(
                            onClick = onCompleteSankalp,
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)
                        ) {
                            Text(
                                text = if (lang == AppLanguage.HINDI) {
                                    "संकल्प पूर्ण करें (+20 पुण्य कॉइन्स)"
                                } else {
                                    "Mark Seva Complete (+20 Coins)"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }
        }

        // Quick Action Tiles: Reels & Quiz
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                QuickActionCard(
                    title = if (lang == AppLanguage.HINDI) "भक्ति रील्स" else "Bhakti Reels",
                    subtitle = if (lang == AppLanguage.HINDI) "श्लोक और सेवा कार्ड" else "Swipe short wisdom",
                    icon = Icons.Rounded.PlayCircleFilled,
                    accent = SaffronPrimary,
                    onClick = onOpenReels,
                    modifier = Modifier.weight(1f)
                )
                QuickActionCard(
                    title = if (lang == AppLanguage.HINDI) "ज्ञान क्विज़" else "Seva Quiz",
                    subtitle = if (lang == AppLanguage.HINDI) "खेलें और कॉइन्स पाएं" else "Play & earn coins",
                    icon = Icons.Rounded.Quiz,
                    accent = DeepMaroon,
                    onClick = onOpenQuiz,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Featured Reels Preview
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (lang == AppLanguage.HINDI) "प्रेरक श्लोक & गौ-सेवा" else "Featured Seva Shorts",
                    fontWeight = FontWeight.Bold,
                    fontSize = 17.sp,
                    color = TextPrimary
                )
                Text(
                    text = if (lang == AppLanguage.HINDI) "सभी देखें →" else "See All →",
                    color = SaffronDark,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp,
                    modifier = Modifier.clickable { onOpenReels() }
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(ContentRepository.reels.take(4), key = { it.id }) { reel ->
                    ReelPreviewCard(
                        reel = reel,
                        language = lang,
                        onClick = onOpenReels
                    )
                }
            }
        }

        // AdMob Banner
        item {
            BannerAdBar()
        }

        // Gaushala Directory Header
        item {
            Text(
                text = if (lang == AppLanguage.HINDI) "प्रमुख गौशाला एवं जीव आश्रय" else "Gaushala & Shelter Directory",
                fontWeight = FontWeight.Bold,
                fontSize = 17.sp,
                color = TextPrimary
            )
            Text(
                text = if (lang == AppLanguage.HINDI) {
                    "भ्रमण, चारा सेवा या स्वयंसेवा के लिए स्थानीय आश्रय जानें"
                } else {
                    "Discover shelters to visit, volunteer, or offer fodder"
                },
                fontSize = 12.sp,
                color = TextSecondary
            )
        }

        items(ContentRepository.gaushalas, key = { it.id }) { gaushala ->
            GaushalaCard(
                gaushala = gaushala,
                language = lang,
                onOpenMap = {
                    val uri = Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(gaushala.searchQuery)}")
                    context.startActivity(Intent(Intent.ACTION_VIEW, uri))
                }
            )
        }

        item {
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun QuickActionCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable { onClick() },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderWarm)
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(accent.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(imageVector = icon, contentDescription = null, tint = accent)
            }
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text(text = title, fontWeight = FontWeight.Bold, fontSize = 14.sp, color = TextPrimary)
                Text(text = subtitle, fontSize = 11.sp, color = TextSecondary, maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
        }
    }
}

@Composable
private fun ReelPreviewCard(
    reel: ReelItem,
    language: AppLanguage,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .width(190.dp)
            .height(145.dp)
            .clip(RoundedCornerShape(18.dp))
            .background(
                Brush.verticalGradient(
                    listOf(Color(reel.gradientStartHex), Color(reel.gradientEndHex))
                )
            )
            .clickable { onClick() }
            .padding(14.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.White.copy(alpha = 0.22f)
            ) {
                Text(
                    text = reel.badge.get(language),
                    color = Color.White,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }

            Column {
                Text(
                    text = reel.title.get(language),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = reel.sanskritOrQuote,
                    color = Color(0xFFFFE082),
                    fontSize = 11.sp,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
private fun GaushalaCard(
    gaushala: GaushalaInfo,
    language: AppLanguage,
    onOpenMap: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderWarm)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = gaushala.name.get(language),
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f)
                )
                Surface(
                    shape = RoundedCornerShape(50),
                    color = SoftPeach
                ) {
                    Text(
                        text = gaushala.animalsCount,
                        color = SaffronDark,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.LocationOn,
                    contentDescription = null,
                    tint = SaffronPrimary,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = gaushala.city.get(language), fontSize = 13.sp, color = TextSecondary)
            }

            Spacer(modifier = Modifier.height(4.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Schedule,
                    contentDescription = null,
                    tint = TextSecondary,
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = gaushala.sevaTimings, fontSize = 12.sp, color = TextSecondary)
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (language == AppLanguage.HINDI) {
                    "सेवा आवश्यकता: ${gaushala.needs.get(language)}"
                } else {
                    "Needs: ${gaushala.needs.get(language)}"
                },
                fontSize = 13.sp,
                color = TextPrimary
            )

            Spacer(modifier = Modifier.height(10.dp))

            OutlinedButton(
                onClick = onOpenMap,
                shape = RoundedCornerShape(12.dp),
                border = BorderStroke(1.dp, SaffronPrimary),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = SaffronDark),
                modifier = Modifier.fillMaxWidth()
            ) {
                Icon(
                    imageVector = Icons.Rounded.LocationOn,
                    contentDescription = null,
                    modifier = Modifier.size(16.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (language == AppLanguage.HINDI) "मैप पर देखें" else "View on Maps",
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}
