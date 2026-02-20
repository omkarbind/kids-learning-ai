package com.kids.learningai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kids.learningai.ui.components.*
import com.kids.learningai.ui.theme.*
import com.kids.learningai.viewmodel.MainViewModel

/**
 * Home Screen - Main landing page with 4 big buttons.
 * Shows: Alphabets, Numbers, Tables, Quiz
 * Also shows star count and settings access.
 */
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onNavigateToAlphabets: () -> Unit,
    onNavigateToNumbers: () -> Unit,
    onNavigateToTables: () -> Unit,
    onNavigateToQuiz: () -> Unit,
    onNavigateToSettings: () -> Unit
) {
    val totalStars by viewModel.totalStars.collectAsStateWithLifecycle()
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()

    // Floating animation for the title emoji
    val infiniteTransition = rememberInfiniteTransition(label = "home_animation")
    val floatOffset by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 12f,
        animationSpec = infiniteRepeatable(
            animation = tween(1500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "float"
    )
    val starRotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "star_rotate"
    )

    // Background gradient
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFFFF9E6), Color(0xFFE3F2FD), Color(0xFFF3E5F5))
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ========================= Top Bar =========================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Stars display
                StarsDisplay(stars = totalStars)

                // Language toggle
                KidsButton(
                    text = if (isHindiMode) "हिं" else "EN",
                    backgroundColor = if (isHindiMode) Color(0xFFFF7043) else Color(0xFF42A5F5),
                    modifier = Modifier.size(56.dp),
                    onClick = { viewModel.toggleLanguage() }
                )

                // Settings button
                IconButton(
                    onClick = onNavigateToSettings,
                    modifier = Modifier
                        .size(56.dp)
                        .clip(CircleShape)
                        .background(SoftLavender)
                ) {
                    Icon(
                        imageVector = Icons.Default.Settings,
                        contentDescription = "Settings",
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ========================= App Title =========================
            Column(
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Animated emoji
                Text(
                    text = "🎓",
                    fontSize = 72.sp,
                    modifier = Modifier.offset(y = (-floatOffset).dp)
                )

                Text(
                    text = if (isHindiMode) "बच्चों की पाठशाला" else "Kids Learning AI",
                    fontSize = 30.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF5D4037),
                    textAlign = TextAlign.Center
                )

                Text(
                    text = if (isHindiMode) "सीखो, खेलो, बढ़ो! 🌟" else "Learn, Play & Grow! 🌟",
                    fontSize = 18.sp,
                    color = Color(0xFF8D6E63),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(top = 4.dp)
                )

                // Animated stars decoration
                Text(
                    text = "✨",
                    fontSize = 24.sp,
                    modifier = Modifier.rotate(starRotation)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ========================= Main Menu Buttons =========================
            // Row 1: Alphabets and Numbers
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HomeMenuButton(
                    title = if (isHindiMode) "अक्षर" else "Alphabets",
                    emoji = "🔤",
                    gradientColors = listOf(Color(0xFFFF8A80), Color(0xFFE53935)),
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp),
                    onClick = onNavigateToAlphabets
                )

                HomeMenuButton(
                    title = if (isHindiMode) "संख्याएँ" else "Numbers",
                    emoji = "🔢",
                    gradientColors = listOf(Color(0xFF80DEEA), Color(0xFF00ACC1)),
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp),
                    onClick = onNavigateToNumbers
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Row 2: Tables and Quiz
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                HomeMenuButton(
                    title = if (isHindiMode) "पहाड़े" else "Tables",
                    emoji = "📊",
                    gradientColors = listOf(Color(0xFFA5D6A7), Color(0xFF43A047)),
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp),
                    onClick = onNavigateToTables
                )

                HomeMenuButton(
                    title = if (isHindiMode) "प्रश्नोत्तरी" else "Quiz",
                    emoji = "🧠",
                    gradientColors = listOf(Color(0xFFFDD835), Color(0xFFFFB300)),
                    modifier = Modifier
                        .weight(1f)
                        .height(160.dp),
                    onClick = onNavigateToQuiz
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ========================= Fun Fact Strip =========================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(Color(0xFFCE93D8), Color(0xFF9C27B0))
                        )
                    )
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "💡", fontSize = 24.sp)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isHindiMode)
                            "हर दिन कुछ नया सीखो!"
                        else
                            "Learning is fun! Tap to explore! 🎉",
                        color = Color.White,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
