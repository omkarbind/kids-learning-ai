package com.kids.learningai.ui.screens

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kids.learningai.ui.components.KidsButton
import com.kids.learningai.ui.components.KidsTopBar
import com.kids.learningai.ui.components.SpeakButton
import com.kids.learningai.viewmodel.MainViewModel

/**
 * Tables Screen - Shows multiplication tables from 2 to 10.
 * Children select a table, see the full multiplication table, and can hear it spoken.
 */
@Composable
fun TablesScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.ttsManager.isSpeaking.collectAsStateWithLifecycle()

    // Currently selected table number (null = none selected)
    var selectedTable by remember { mutableStateOf<Int?>(2) }

    // Color for each table number
    val tableColors = listOf(
        Color(0xFFFF8A80), Color(0xFF80DEEA), Color(0xFFA5D6A7), Color(0xFFFDD835),
        Color(0xFFCE93D8), Color(0xFFFFCC80), Color(0xFF81D4FA), Color(0xFFEF9A9A),
        Color(0xFF80CBC4)
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFE8F5E9))
    ) {
        // Top bar
        KidsTopBar(
            title = if (isHindiMode) "पहाड़े सीखो" else "Learn Tables",
            emoji = "📊",
            backgroundColor = Color(0xFF43A047),
            onBack = onBack
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Table number selector (horizontal scroll)
        Text(
            text = if (isHindiMode) "पहाड़ा चुनो 👇" else "Choose a Table 👇",
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF1B5E20),
            modifier = Modifier.padding(horizontal = 16.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items((2..10).toList()) { tableNum ->
                val colorIndex = tableNum - 2
                val isSelected = selectedTable == tableNum

                Box(
                    modifier = Modifier
                        .shadow(if (isSelected) 8.dp else 4.dp, RoundedCornerShape(16.dp))
                        .clip(RoundedCornerShape(16.dp))
                        .background(
                            if (isSelected) tableColors[colorIndex]
                            else tableColors[colorIndex].copy(alpha = 0.5f)
                        )
                        .then(
                            if (isSelected) Modifier.padding(2.dp) else Modifier
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    KidsButton(
                        text = "$tableNum",
                        backgroundColor = if (isSelected) tableColors[colorIndex]
                                         else tableColors[colorIndex].copy(alpha = 0.4f),
                        modifier = Modifier.size(64.dp),
                        onClick = { selectedTable = tableNum }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Table display area
        AnimatedVisibility(
            visible = selectedTable != null,
            enter = fadeIn() + slideInVertically(),
            exit = fadeOut() + slideOutVertically()
        ) {
            selectedTable?.let { tableNum ->
                TableDisplay(
                    tableNumber = tableNum,
                    isHindiMode = isHindiMode,
                    isSpeaking = isSpeaking,
                    tableColor = tableColors[(tableNum - 2) % tableColors.size],
                    onSpeak = { viewModel.speakTable(tableNum) }
                )
            }
        }
    }
}

/**
 * Displays the full multiplication table for a given number.
 * Includes a "Speak Table" button to hear the full table.
 */
@Composable
private fun TableDisplay(
    tableNumber: Int,
    isHindiMode: Boolean,
    isSpeaking: Boolean,
    tableColor: Color,
    onSpeak: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        // Table header card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.horizontalGradient(listOf(tableColor, tableColor.copy(alpha = 0.6f)))
                )
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = if (isHindiMode) "$tableNumber का पहाड़ा" else "Table of $tableNumber",
                    fontSize = 26.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White
                )

                // Speak button
                SpeakButton(
                    onClick = onSpeak,
                    isSpeaking = isSpeaking,
                    modifier = Modifier.size(56.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Table rows (1-10)
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxHeight()
        ) {
            items((1..10).toList()) { multiplier ->
                val result = tableNumber * multiplier
                TableRow(
                    tableNumber = tableNumber,
                    multiplier = multiplier,
                    result = result,
                    isHindiMode = isHindiMode,
                    tableColor = tableColor,
                    isHighlighted = multiplier % 2 == 0
                )
            }

            item {
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

/**
 * A single row in the multiplication table.
 * E.g., "2 × 3 = 6"
 */
@Composable
private fun TableRow(
    tableNumber: Int,
    multiplier: Int,
    result: Int,
    isHindiMode: Boolean,
    tableColor: Color,
    isHighlighted: Boolean
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (isHighlighted) tableColor.copy(alpha = 0.15f)
                else Color.White
            )
            .padding(horizontal = 20.dp, vertical = 14.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Equation
            Text(
                text = "$tableNumber  ×  $multiplier  =  $result",
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF37474F)
            )

            // Fun marker for special rows
            if (multiplier == 5 || multiplier == 10) {
                Text(
                    text = if (multiplier == 5) "⭐" else "🌟",
                    fontSize = 24.sp
                )
            }
        }
    }
}
