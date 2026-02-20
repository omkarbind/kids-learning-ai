package com.kids.learningai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kids.learningai.data.AlphabetRepository
import com.kids.learningai.ui.components.*
import com.kids.learningai.ui.theme.AlphabetColors
import com.kids.learningai.viewmodel.MainViewModel

/**
 * Alphabets Screen - Shows A to Z in a colorful grid.
 * Children can tap any letter to see details and hear pronunciation.
 */
@Composable
fun AlphabetsScreen(
    viewModel: MainViewModel,
    onAlphabetClick: (Int) -> Unit,
    onBack: () -> Unit
) {
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF3E0))
    ) {
        // Top Bar
        KidsTopBar(
            title = if (isHindiMode) "अक्षर सीखो" else "Learn Alphabets",
            emoji = "🔤",
            backgroundColor = Color(0xFFFF7043),
            onBack = onBack
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Subtitle
        Text(
            text = if (isHindiMode) "किसी भी अक्षर पर टैप करो! 👆" else "Tap any letter to learn! 👆",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF5D4037),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Alphabet Grid - A to Z
        LazyVerticalGrid(
            columns = GridCells.Fixed(4),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            itemsIndexed(AlphabetRepository.alphabets) { index, alphabet ->
                AlphabetCard(
                    letter = alphabet.letter,
                    emoji = alphabet.emoji,
                    backgroundColor = AlphabetColors[index % AlphabetColors.size],
                    onClick = {
                        // Speak letter name when tapped
                        viewModel.ttsManager.speak(alphabet.letter)
                        onAlphabetClick(index)
                    },
                    modifier = Modifier
                        .aspectRatio(1f)
                )
            }
        }
    }
}

/**
 * Alphabet Detail Screen - Shows full information for a selected letter.
 * Includes: Large letter, "A for Apple", description, benefit, and TTS button.
 */
@Composable
fun AlphabetDetailScreen(
    viewModel: MainViewModel,
    alphabetIndex: Int,
    onBack: () -> Unit
) {
    val alphabet = AlphabetRepository.alphabets[alphabetIndex]
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsManager.isSpeaking.collectAsStateWithLifecycle()

    // Auto-speak when screen opens
    LaunchedEffect(alphabetIndex) {
        viewModel.speakAlphabet(
            letter = alphabet.letter,
            word = alphabet.word,
            description = alphabet.description,
            benefit = alphabet.benefit,
            wordHindi = alphabet.wordHindi,
            descHindi = alphabet.descriptionHindi
        )
    }

    // Bounce animation for the big letter
    val infiniteTransition = rememberInfiniteTransition(label = "letter_bounce")
    val letterScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.08f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "letter_scale"
    )

    val cardColor = AlphabetColors[alphabetIndex % AlphabetColors.size]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF9E6))
    ) {
        // Top bar
        KidsTopBar(
            title = "${alphabet.letter} ${if (isHindiMode) "के लिए" else "is for"} ${if (isHindiMode) alphabet.wordHindi else alphabet.word}",
            backgroundColor = cardColor,
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(16.dp))

            // ========================= Big Letter Card =========================
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .scale(letterScale)
                    .clip(CircleShape)
                    .background(cardColor),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = alphabet.letter,
                    fontSize = 100.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // ========================= Emoji =========================
            Text(
                text = alphabet.emoji,
                fontSize = 80.sp
            )

            Spacer(modifier = Modifier.height(16.dp))

            // ========================= "A for Apple" =========================
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(cardColor.copy(alpha = 0.2f))
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = if (isHindiMode && alphabet.wordHindi.isNotEmpty())
                        "${alphabet.letter} के लिए ${alphabet.wordHindi}"
                    else
                        "${alphabet.letter} for ${alphabet.word}",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF3E2723),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // ========================= Description Card =========================
            InfoCard(
                icon = "📖",
                title = if (isHindiMode) "जानकारी" else "Description",
                content = if (isHindiMode && alphabet.descriptionHindi.isNotEmpty())
                    alphabet.descriptionHindi
                else
                    alphabet.description,
                backgroundColor = Color(0xFFE3F2FD)
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ========================= Benefit Card =========================
            InfoCard(
                icon = "💪",
                title = if (isHindiMode) "फायदा" else "Did you know?",
                content = alphabet.benefit,
                backgroundColor = Color(0xFFE8F5E9)
            )

            Spacer(modifier = Modifier.height(24.dp))

            // ========================= Speak Button =========================
            SpeakButton(
                onClick = {
                    viewModel.speakAlphabet(
                        letter = alphabet.letter,
                        word = alphabet.word,
                        description = alphabet.description,
                        benefit = alphabet.benefit,
                        wordHindi = alphabet.wordHindi,
                        descHindi = alphabet.descriptionHindi
                    )
                },
                isSpeaking = isSpeaking,
                modifier = Modifier.size(80.dp)
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = if (isSpeaking) {
                    if (isHindiMode) "सुन रहे हैं... 🔊" else "Speaking... 🔊"
                } else {
                    if (isHindiMode) "सुनने के लिए दबाएँ" else "Tap to listen again"
                },
                fontSize = 16.sp,
                color = Color(0xFF757575)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ========================= Navigation buttons =========================
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                if (alphabetIndex > 0) {
                    val prevAlphabet = AlphabetRepository.alphabets[alphabetIndex - 1]
                    KidsButton(
                        text = "← ${prevAlphabet.letter}",
                        backgroundColor = AlphabetColors[(alphabetIndex - 1) % AlphabetColors.size],
                        modifier = Modifier.weight(1f),
                        onClick = { onBack() } // Go back and let navigation handle prev
                    )
                }
                Spacer(modifier = Modifier.width(8.dp))
                if (alphabetIndex < AlphabetRepository.alphabets.size - 1) {
                    val nextAlphabet = AlphabetRepository.alphabets[alphabetIndex + 1]
                    KidsButton(
                        text = "${nextAlphabet.letter} →",
                        backgroundColor = AlphabetColors[(alphabetIndex + 1) % AlphabetColors.size],
                        modifier = Modifier.weight(1f),
                        onClick = { onBack() }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

/**
 * Reusable info card component for displaying description/benefit.
 */
@Composable
private fun InfoCard(
    icon: String,
    title: String,
    content: String,
    backgroundColor: Color
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .padding(16.dp)
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(text = icon, fontSize = 24.sp)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF37474F)
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = content,
                fontSize = 20.sp,
                color = Color(0xFF455A64),
                fontWeight = FontWeight.Medium
            )
        }
    }
}
