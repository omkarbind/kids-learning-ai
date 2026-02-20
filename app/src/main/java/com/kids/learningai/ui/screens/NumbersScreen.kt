package com.kids.learningai.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kids.learningai.data.NumberRepository
import com.kids.learningai.ui.components.KidsTopBar
import com.kids.learningai.ui.components.SpeakButton
import com.kids.learningai.viewmodel.MainViewModel
import kotlinx.coroutines.launch

/**
 * Numbers Screen - Shows numbers 1 to 100 in a colorful grid.
 * Children tap a number to hear it spoken and see its name.
 */
@Composable
fun NumbersScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsManager.isSpeaking.collectAsStateWithLifecycle()

    // State for showing number detail popup
    var selectedNumber by remember { mutableStateOf<Int?>(null) }

    // Color palette cycling for number cards
    val cardColors = listOf(
        Color(0xFFFF8A80), Color(0xFF80DEEA), Color(0xFFA5D6A7), Color(0xFFFDD835),
        Color(0xFFCE93D8), Color(0xFFFFCC80), Color(0xFF81D4FA), Color(0xFFEF9A9A),
        Color(0xFF80CBC4), Color(0xFFA5D6A7)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE3F2FD))
    ) {
        // Top bar
        KidsTopBar(
            title = if (isHindiMode) "संख्याएँ सीखो" else "Learn Numbers",
            emoji = "🔢",
            backgroundColor = Color(0xFF00ACC1),
            onBack = onBack
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = if (isHindiMode) "किसी भी संख्या पर टैप करो! 👆" else "Tap any number! 👆",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF006064),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Numbers 1-100 grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(5),
            contentPadding = PaddingValues(16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items((1..100).toList()) { number ->
                val colorIndex = (number - 1) % cardColors.size
                NumberCard(
                    number = number,
                    backgroundColor = cardColors[colorIndex],
                    onClick = {
                        selectedNumber = number
                        viewModel.speakNumber(number)
                    }
                )
            }
        }
    }

    // Number detail popup dialog
    selectedNumber?.let { number ->
        NumberDetailDialog(
            number = number,
            isHindiMode = isHindiMode,
            isSpeaking = isSpeaking,
            onSpeak = { viewModel.speakNumber(number) },
            onDismiss = { selectedNumber = null }
        )
    }
}

/**
 * Individual number card in the grid.
 */
@Composable
private fun NumberCard(
    number: Int,
    backgroundColor: Color,
    onClick: () -> Unit
) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.88f else 1f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessMedium
        ),
        label = "number_scale"
    )
    val scope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .scale(scale)
            .aspectRatio(1f)
            .shadow(4.dp, RoundedCornerShape(12.dp))
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) {
                scope.launch {
                    isPressed = true
                    kotlinx.coroutines.delay(100)
                    isPressed = false
                }
                onClick()
            },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = number.toString(),
            fontSize = if (number < 10) 28.sp else 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
            textAlign = TextAlign.Center
        )
    }
}

/**
 * Popup dialog showing number detail with TTS.
 */
@Composable
private fun NumberDetailDialog(
    number: Int,
    isHindiMode: Boolean,
    isSpeaking: Boolean,
    onSpeak: () -> Unit,
    onDismiss: () -> Unit
) {
    val numberName = if (isHindiMode) {
        NumberRepository.getHindiNumberName(number)
    } else {
        NumberRepository.getNumberName(number)
    }

    // Bounce animation for the big number
    val infiniteTransition = rememberInfiniteTransition(label = "number_bounce")
    val numberScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(800, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "num_scale"
    )

    Dialog(onDismissRequest = onDismiss) {
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(28.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(Color(0xFF80DEEA), Color(0xFF006064))
                    )
                )
                .padding(28.dp)
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                // Big animated number
                Text(
                    text = number.toString(),
                    fontSize = 96.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                    modifier = Modifier.scale(numberScale)
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Number name
                Text(
                    text = numberName,
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.9f),
                    textAlign = TextAlign.Center
                )

                Spacer(modifier = Modifier.height(8.dp))

                // Fun emoji
                Text(
                    text = NumberRepository.getNumberEmoji(number),
                    fontSize = 36.sp
                )

                Spacer(modifier = Modifier.height(20.dp))

                // Speak button
                SpeakButton(
                    onClick = onSpeak,
                    isSpeaking = isSpeaking,
                    modifier = Modifier.size(70.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Close button
                TextButton(onClick = onDismiss) {
                    Text(
                        text = if (isHindiMode) "बंद करो ✕" else "Close ✕",
                        color = Color.White,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}
