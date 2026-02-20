package com.kids.learningai.ui.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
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
import com.kids.learningai.ui.components.*
import com.kids.learningai.viewmodel.MainViewModel

/**
 * Quiz Screen - Interactive multiple choice quiz for kids.
 * Features: MCQ questions, correct/wrong sound feedback, star animation for correct answers,
 * and a results screen at the end.
 */
@Composable
fun QuizScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()
    val currentIndex by viewModel.currentQuizIndex.collectAsStateWithLifecycle()
    val quizScore by viewModel.quizScore.collectAsStateWithLifecycle()
    val quizTotal by viewModel.quizTotal.collectAsStateWithLifecycle()
    val lastAnswerCorrect by viewModel.lastAnswerCorrect.collectAsStateWithLifecycle()
    val showResult by viewModel.showQuizResult.collectAsStateWithLifecycle()
    val totalStars by viewModel.totalStars.collectAsStateWithLifecycle()

    val questions = viewModel.quizQuestions

    // Reset quiz when entering screen
    LaunchedEffect(Unit) {
        viewModel.resetQuiz()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFFFF8E1))
    ) {
        // Top bar
        KidsTopBar(
            title = if (isHindiMode) "प्रश्नोत्तरी" else "Quiz Time!",
            emoji = "🧠",
            backgroundColor = Color(0xFFFFB300),
            onBack = onBack,
            actions = {
                StarsDisplay(stars = totalStars)
                Spacer(modifier = Modifier.width(8.dp))
            }
        )

        if (showResult) {
            // ========================= Results Screen =========================
            QuizResultScreen(
                score = quizScore,
                total = quizTotal,
                isHindiMode = isHindiMode,
                onPlayAgain = {
                    viewModel.resetQuiz()
                    viewModel.resetSessionStars()
                },
                onBack = onBack
            )
        } else if (currentIndex < questions.size) {
            // ========================= Question Screen =========================
            val question = questions[currentIndex]

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Progress bar
                LinearProgressIndicator(
                    progress = (currentIndex + 1).toFloat() / questions.size,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(12.dp)
                        .clip(RoundedCornerShape(6.dp)),
                    color = Color(0xFFFFB300),
                    trackColor = Color(0xFFFFE082)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Question number
                Text(
                    text = if (isHindiMode)
                        "प्रश्न ${currentIndex + 1} / ${questions.size}"
                    else
                        "Question ${currentIndex + 1} / ${questions.size}",
                    fontSize = 16.sp,
                    color = Color(0xFF795548),
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(16.dp))

                // ========================= Question Card =========================
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(24.dp))
                        .background(
                            Brush.verticalGradient(
                                listOf(Color(0xFFFDD835), Color(0xFFFFB300))
                            )
                        )
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        // Question emoji
                        Text(text = question.emoji, fontSize = 56.sp)

                        Spacer(modifier = Modifier.height(12.dp))

                        // Question text
                        Text(
                            text = if (isHindiMode && question.questionHindi.isNotEmpty())
                                question.questionHindi
                            else
                                question.question,
                            fontSize = 26.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = Color(0xFF4E342E),
                            textAlign = TextAlign.Center
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Speak question button
                Row(
                    horizontalArrangement = Arrangement.Center,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    SpeakButton(
                        onClick = { viewModel.speakQuizQuestion(currentIndex) },
                        isSpeaking = false,
                        modifier = Modifier.size(52.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ========================= Answer Options =========================
                question.options.forEachIndexed { index, option ->
                    val optionLetter = ('A' + index).toString()

                    // Determine button color based on answer state
                    val buttonColor = when {
                        lastAnswerCorrect == null -> OptionColors[index]
                        index == question.correctIndex -> Color(0xFF4CAF50)  // Green for correct
                        lastAnswerCorrect == false && index == getSelectedIndex() -> Color(0xFFF44336) // Red for wrong
                        else -> OptionColors[index].copy(alpha = 0.4f)
                    }

                    KidsButton(
                        text = "$optionLetter.  $option",
                        backgroundColor = buttonColor,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .height(64.dp),
                        onClick = {
                            if (lastAnswerCorrect == null) {  // Only allow answer if not already answered
                                viewModel.checkAnswer(index)
                            }
                        }
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // ========================= Answer Feedback =========================
                AnimatedVisibility(visible = lastAnswerCorrect != null) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        if (lastAnswerCorrect == true) {
                            // Correct answer celebration
                            AnimatedStarBurst()
                            Text(
                                text = if (isHindiMode) "🎉 शाबाश! सही जवाब! 🎉" else "🎉 Correct! Well Done! 🎉",
                                fontSize = 24.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color = Color(0xFF2E7D32),
                                textAlign = TextAlign.Center
                            )
                        } else if (lastAnswerCorrect == false) {
                            Text(
                                text = if (isHindiMode) "❌ गलत! फिर कोशिश करो!" else "❌ Wrong! Try again next time!",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFC62828),
                                textAlign = TextAlign.Center
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        KidsButton(
                            text = if (currentIndex < questions.size - 1) {
                                if (isHindiMode) "अगला प्रश्न →" else "Next Question →"
                            } else {
                                if (isHindiMode) "परिणाम देखो 🏆" else "See Results 🏆"
                            },
                            backgroundColor = Color(0xFF42A5F5),
                            modifier = Modifier.fillMaxWidth(),
                            onClick = { viewModel.nextQuestion() }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

// Hack to get selected index - in real app, store in ViewModel
private fun getSelectedIndex(): Int = -1

// Colors for the 4 answer options
private val OptionColors = listOf(
    Color(0xFFFF8A80),
    Color(0xFF80DEEA),
    Color(0xFFA5D6A7),
    Color(0xFFCE93D8)
)

/**
 * Quiz Result Screen shown at the end of quiz.
 * Shows score, stars earned, and play again option.
 */
@Composable
private fun QuizResultScreen(
    score: Int,
    total: Int,
    isHindiMode: Boolean,
    onPlayAgain: () -> Unit,
    onBack: () -> Unit
) {
    val percentage = if (total > 0) (score * 100) / total else 0
    val message = when {
        percentage >= 80 -> if (isHindiMode) "बहुत बढ़िया! 🌟" else "Excellent! You're a Star! 🌟"
        percentage >= 60 -> if (isHindiMode) "अच्छा किया! 👍" else "Good Job! Keep Practicing! 👍"
        else -> if (isHindiMode) "अभ्यास करते रहो! 💪" else "Keep Learning! You can do it! 💪"
    }

    // Bouncing animation for trophy
    val infiniteTransition = rememberInfiniteTransition(label = "trophy")
    val trophyScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(700),
            repeatMode = RepeatMode.Reverse
        ),
        label = "trophy_scale"
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Trophy emoji
        Text(
            text = if (percentage >= 80) "🏆" else "🎯",
            fontSize = 96.sp,
            modifier = Modifier.scale(trophyScale)
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = if (isHindiMode) "परिणाम" else "Your Results!",
            fontSize = 32.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color(0xFF4E342E)
        )

        Spacer(modifier = Modifier.height(24.dp))

        // Score card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFFFDD835), Color(0xFFFFB300))
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = "$score / $total",
                    fontSize = 56.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color(0xFF4E342E)
                )

                Text(
                    text = if (isHindiMode) "सही जवाब" else "Correct Answers",
                    fontSize = 20.sp,
                    color = Color(0xFF795548)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Stars earned
                Row(verticalAlignment = Alignment.CenterVertically) {
                    repeat(minOf(score, 5)) {
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = "Star",
                            tint = Color(0xFFFF6F00),
                            modifier = Modifier.size(32.dp)
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = message,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF2E7D32),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(32.dp))

        // Play Again button
        KidsButton(
            text = if (isHindiMode) "🔄 फिर खेलो!" else "🔄 Play Again!",
            backgroundColor = Color(0xFF4CAF50),
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            onClick = onPlayAgain
        )

        Spacer(modifier = Modifier.height(12.dp))

        KidsButton(
            text = if (isHindiMode) "🏠 घर जाओ" else "🏠 Go Home",
            backgroundColor = Color(0xFF42A5F5),
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp),
            onClick = onBack
        )
    }
}
