package com.kids.learningai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ========================= Kid-Friendly Color Palette =========================
// Soft pastel colors that are easy on children's eyes

/** Primary brand color - warm yellow */
val SunshineYellow = Color(0xFFFDD835)

/** Light sky blue */
val SkyBlue = Color(0xFF81D4FA)

/** Soft mint green */
val MintGreen = Color(0xFFA5D6A7)

/** Light coral/pink */
val CandyPink = Color(0xFFFF8A80)

/** Soft lavender */
val SoftLavender = Color(0xFFCE93D8)

/** Light orange */
val PeachOrange = Color(0xFFFFCC80)

/** Light teal */
val AquaTeal = Color(0xFF80DEEA)

/** Background pastel - very light cream */
val PastelBackground = Color(0xFFFFF9E6)

/** White */
val White = Color(0xFFFFFFFF)

/** Dark text color */
val DarkText = Color(0xFF2C2C2C)

/** Medium gray for subtitles */
val SubtitleGray = Color(0xFF757575)

// ========================= Button Colors =========================

/** Alphabets button color */
val AlphabetButtonColor = Color(0xFFFF8A80)  // Light coral

/** Numbers button color */
val NumberButtonColor = Color(0xFF80DEEA)    // Light teal

/** Tables button color */
val TableButtonColor = Color(0xFFA5D6A7)     // Mint green

/** Quiz button color */
val QuizButtonColor = Color(0xFFFDD835)      // Sunshine yellow

/** Settings button color */
val SettingsButtonColor = Color(0xFFCE93D8)  // Soft lavender

// ========================= Gradient Colors =========================

/** Gradient start colors for cards */
val GradientColors = listOf(
    listOf(Color(0xFFFF8A80), Color(0xFFFF5252)),  // Red gradient
    listOf(Color(0xFF80DEEA), Color(0xFF00BCD4)),   // Teal gradient
    listOf(Color(0xFFA5D6A7), Color(0xFF4CAF50)),   // Green gradient
    listOf(Color(0xFFFDD835), Color(0xFFFFA000)),   // Yellow gradient
    listOf(Color(0xFFCE93D8), Color(0xFF9C27B0)),   // Purple gradient
    listOf(Color(0xFFFFCC80), Color(0xFFFF9800))    // Orange gradient
)

// ========================= Alphabet Card Colors =========================

/** 26 different pastel colors for alphabet cards */
val AlphabetColors = listOf(
    Color(0xFFFF8A80), Color(0xFF80DEEA), Color(0xFFA5D6A7), Color(0xFFFDD835),
    Color(0xFFCE93D8), Color(0xFFFFCC80), Color(0xFF81D4FA), Color(0xFFFF8A80),
    Color(0xFF80DEEA), Color(0xFFA5D6A7), Color(0xFFFDD835), Color(0xFFCE93D8),
    Color(0xFFFFCC80), Color(0xFF81D4FA), Color(0xFFFF8A80), Color(0xFF80DEEA),
    Color(0xFFA5D6A7), Color(0xFFFDD835), Color(0xFFCE93D8), Color(0xFFFFCC80),
    Color(0xFF81D4FA), Color(0xFFFF8A80), Color(0xFF80DEEA), Color(0xFFA5D6A7),
    Color(0xFFFDD835), Color(0xFFCE93D8)
)

// ========================= Typography =========================

/**
 * Typography styles for the Kids Learning App.
 * Uses large, readable fonts suitable for young children.
 */
object KidsTypography {
    val displayLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 72.sp
    )
    val titleLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 32.sp
    )
    val titleMedium = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp
    )
    val bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 20.sp
    )
    val labelLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp
    )
}

// ========================= Material Theme =========================

private val KidsColorScheme = lightColorScheme(
    primary = Color(0xFFFF8A80),
    onPrimary = Color.White,
    secondary = Color(0xFF80DEEA),
    onSecondary = Color.White,
    tertiary = Color(0xFFA5D6A7),
    background = Color(0xFFFFF9E6),
    surface = Color.White,
    onBackground = Color(0xFF2C2C2C),
    onSurface = Color(0xFF2C2C2C),
)

/**
 * KidsLearningAI Theme composable.
 * Apply this at the top level of your app.
 */
@Composable
fun KidsLearningAITheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = KidsColorScheme,
        content = content
    )
}
