package com.sevadarshan.app.ui.screens

import android.content.Intent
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bookmark
import androidx.compose.material.icons.rounded.Edit
import androidx.compose.material.icons.rounded.Language
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.sevadarshan.app.ads.BannerAdBar
import com.sevadarshan.app.data.AppLanguage
import com.sevadarshan.app.data.ContentRepository
import com.sevadarshan.app.data.UserPreferencesState
import com.sevadarshan.app.ui.theme.BorderWarm
import com.sevadarshan.app.ui.theme.DeepMaroon
import com.sevadarshan.app.ui.theme.SaffronDark
import com.sevadarshan.app.ui.theme.SaffronPrimary
import com.sevadarshan.app.ui.theme.SoftPeach
import com.sevadarshan.app.ui.theme.TextPrimary
import com.sevadarshan.app.ui.theme.TextSecondary
import com.sevadarshan.app.ui.theme.WarmCream

@Composable
fun ProfileScreen(
    userState: UserPreferencesState,
    onUpdateName: (String) -> Unit,
    onSetLanguage: (AppLanguage) -> Unit
) {
    val lang = userState.language
    val context = LocalContext.current
    var showEditNameDialog by remember { mutableStateOf(false) }
    var showPrivacyDialog by remember { mutableStateOf(false) }
    val savedReels = ContentRepository.reels.filter { userState.bookmarkedReelIds.contains(it.id) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(WarmCream),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Profile Banner Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .background(Brush.linearGradient(listOf(DeepMaroon, SaffronPrimary)))
                    .padding(20.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(58.dp)
                            .clip(CircleShape)
                            .background(Color.White.copy(alpha = 0.22f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userState.userName.firstOrNull()?.uppercase() ?: "S",
                            color = Color.White,
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = userState.userName,
                            color = Color.White,
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = if (lang == AppLanguage.HINDI) "सेवादर्शन सदस्य" else "SevaDarshan Member",
                            color = Color.White.copy(alpha = 0.85f),
                            fontSize = 13.sp
                        )
                    }
                    IconButton(onClick = { showEditNameDialog = true }) {
                        Icon(
                            imageVector = Icons.Rounded.Edit,
                            contentDescription = "Edit Name",
                            tint = Color.White
                        )
                    }
                }
            }
        }

        // Stats Row
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                StatCard(
                    label = if (lang == AppLanguage.HINDI) "पुण्य कॉइन्स" else "Punya Coins",
                    value = "${userState.punyaPoints}",
                    emoji = "🪙",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = if (lang == AppLanguage.HINDI) "लगातार दिन" else "Day Streak",
                    value = "${userState.dailyStreak}",
                    emoji = "🔥",
                    modifier = Modifier.weight(1f)
                )
                StatCard(
                    label = if (lang == AppLanguage.HINDI) "क्विज़ खेले" else "Quizzes",
                    value = "${userState.totalQuizzesPlayed}",
                    emoji = "🎯",
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Settings & Info Card
        item {
            Card(
                shape = RoundedCornerShape(18.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, BorderWarm)
            ) {
                Column(modifier = Modifier.padding(vertical = 6.dp)) {
                    ProfileActionRow(
                        icon = Icons.Rounded.Language,
                        title = if (lang == AppLanguage.HINDI) "ऐप की भाषा" else "App Language",
                        subtitle = if (lang == AppLanguage.HINDI) "हिंदी (टैप करके English करें)" else "English (Tap for हिंदी)",
                        onClick = {
                            onSetLanguage(
                                if (lang == AppLanguage.HINDI) AppLanguage.ENGLISH else AppLanguage.HINDI
                            )
                        }
                    )
                    ProfileActionRow(
                        icon = Icons.Rounded.Share,
                        title = if (lang == AppLanguage.HINDI) "ऐप शेयर करें" else "Share SevaDarshan",
                        subtitle = if (lang == AppLanguage.HINDI) "परिवार और मित्रों के साथ साझा करें" else "Invite family & friends",
                        onClick = {
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(
                                    Intent.EXTRA_TEXT,
                                    "SevaDarshan — Daily Bhakti, Gau-Seva Reels & Quiz App! 🪷"
                                )
                            }
                            context.startActivity(Intent.createChooser(sendIntent, "Share App"))
                        }
                    )
                    ProfileActionRow(
                        icon = Icons.Rounded.Policy,
                        title = if (lang == AppLanguage.HINDI) "गोपनीयता नीति & जानकारी" else "Privacy Policy & About",
                        subtitle = if (lang == AppLanguage.HINDI) "डेटा और नियमों की जानकारी" else "Data safety & app info",
                        onClick = { showPrivacyDialog = true }
                    )
                }
            }
        }

        // Saved Reels Section
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Rounded.Bookmark,
                    contentDescription = null,
                    tint = SaffronDark,
                    modifier = Modifier.size(20.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (lang == AppLanguage.HINDI) {
                        "सेव किए गए श्लोक & रील्स (${savedReels.size})"
                    } else {
                        "Saved Reels & Quotes (${savedReels.size})"
                    },
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp,
                    color = TextPrimary
                )
            }
        }

        if (savedReels.isEmpty()) {
            item {
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White,
                    border = BorderStroke(1.dp, BorderWarm),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = if (lang == AppLanguage.HINDI) {
                            "अभी कोई रील सेव नहीं है। रील्स टैब में जाकर बुकमार्क (🔖) दबाएं।"
                        } else {
                            "No saved reels yet. Tap the bookmark icon (🔖) in the Reels tab."
                        },
                        color = TextSecondary,
                        fontSize = 13.sp,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        } else {
            items(savedReels, key = { it.id }) { reel ->
                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    border = BorderStroke(1.dp, BorderWarm)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = reel.title.get(lang),
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            color = DeepMaroon
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "“${reel.sanskritOrQuote}”",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 13.sp,
                            color = SaffronDark
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = reel.meaning.get(lang),
                            fontSize = 12.sp,
                            color = TextSecondary
                        )
                    }
                }
            }
        }

        item {
            BannerAdBar()
        }
    }

    if (showEditNameDialog) {
        var tempName by remember { mutableStateOf(userState.userName) }
        AlertDialog(
            onDismissRequest = { showEditNameDialog = false },
            title = {
                Text(if (lang == AppLanguage.HINDI) "नाम बदलें" else "Edit Name")
            },
            text = {
                OutlinedTextField(
                    value = tempName,
                    onValueChange = { tempName = it },
                    singleLine = true
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onUpdateName(tempName)
                        showEditNameDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = SaffronPrimary)
                ) {
                    Text(if (lang == AppLanguage.HINDI) "सेव करें" else "Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditNameDialog = false }) {
                    Text(if (lang == AppLanguage.HINDI) "रद्द करें" else "Cancel")
                }
            }
        )
    }

    if (showPrivacyDialog) {
        AlertDialog(
            onDismissRequest = { showPrivacyDialog = false },
            title = {
                Text(if (lang == AppLanguage.HINDI) "गोपनीयता नीति (Privacy Policy)" else "Privacy Policy")
            },
            text = {
                Text(
                    text = if (lang == AppLanguage.HINDI) {
                        "SevaDarshan आपका नाम, भाषा, बुकमार्क और पुण्य अंक केवल आपके अपने फ़ोन में सुरक्षित रखता है। हम कोई व्यक्तिगत फ़ोन नंबर, बैंकिंग जानकारी या लोकेशन एकत्र नहीं करते। ऐप में विज्ञापन दिखाने के लिए Google AdMob का उपयोग होता है।"
                    } else {
                        "SevaDarshan stores your display name, language preference, bookmarks, and Punya points locally on your device. We do not collect phone numbers, banking details, or precise location. Google AdMob may be used to display ads."
                    },
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )
            },
            confirmButton = {
                TextButton(onClick = { showPrivacyDialog = false }) {
                    Text(if (lang == AppLanguage.HINDI) "ठीक है" else "OK", color = SaffronDark)
                }
            }
        )
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    emoji: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        border = BorderStroke(1.dp, BorderWarm)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(text = emoji, fontSize = 20.sp)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = value,
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp,
                color = DeepMaroon
            )
            Text(
                text = label,
                fontSize = 11.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun ProfileActionRow(
    icon: ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(38.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(SoftPeach),
            contentAlignment = Alignment.Center
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = SaffronDark, modifier = Modifier.size(20.dp))
        }
        Spacer(modifier = Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(text = title, fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = TextPrimary)
            Text(text = subtitle, fontSize = 12.sp, color = TextSecondary)
        }
    }
}
