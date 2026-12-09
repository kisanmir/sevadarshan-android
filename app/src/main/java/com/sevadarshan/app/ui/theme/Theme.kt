package com.sevadarshan.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

val SaffronPrimary = Color(0xFFFF6F00)
val SaffronDark = Color(0xFFE65100)
val DeepMaroon = Color(0xFF7B1F1B)
val WarmCream = Color(0xFFFFF8F2)
val CardSurface = Color(0xFFFFFFFF)
val SoftPeach = Color(0xFFFFEDE0)
val GoldAccent = Color(0xFFFFB300)
val TextPrimary = Color(0xFF231815)
val TextSecondary = Color(0xFF6B5B53)
val BorderWarm = Color(0xFFF3DFD2)
val SuccessGreen = Color(0xFF2E7D32)
val ErrorRed = Color(0xFFC62828)

private val SevaColorScheme = lightColorScheme(
    primary = SaffronPrimary,
    onPrimary = Color.White,
    primaryContainer = SoftPeach,
    onPrimaryContainer = DeepMaroon,
    secondary = GoldAccent,
    onSecondary = TextPrimary,
    background = WarmCream,
    onBackground = TextPrimary,
    surface = CardSurface,
    onSurface = TextPrimary,
    surfaceVariant = SoftPeach,
    onSurfaceVariant = TextSecondary,
    outline = BorderWarm
)

private val SevaTypography = Typography(
    headlineMedium = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp,
        lineHeight = 30.sp,
        color = TextPrimary
    ),
    titleLarge = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = 20.sp,
        lineHeight = 26.sp,
        color = TextPrimary
    ),
    titleMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 22.sp,
        color = TextPrimary
    ),
    bodyMedium = TextStyle(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = TextSecondary
    ),
    labelMedium = TextStyle(
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

@Composable
fun SevaDarshanTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SevaColorScheme,
        typography = SevaTypography,
        content = content
    )
}
