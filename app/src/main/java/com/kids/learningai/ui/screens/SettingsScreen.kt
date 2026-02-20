package com.kids.learningai.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.kids.learningai.ui.components.KidsButton
import com.kids.learningai.ui.components.KidsTopBar
import com.kids.learningai.ui.components.StarsDisplay
import com.kids.learningai.viewmodel.MainViewModel

/**
 * Settings Screen with parental controls.
 * Includes: Language toggle, music toggle, parental lock, PIN management, and star stats.
 */
@Composable
fun SettingsScreen(
    viewModel: MainViewModel,
    onBack: () -> Unit
) {
    val isHindiMode by viewModel.isHindiMode.collectAsStateWithLifecycle()
    val isMusicEnabled by viewModel.isMusicEnabled.collectAsStateWithLifecycle()
    val isParentalLock by viewModel.isParentalLockEnabled.collectAsStateWithLifecycle()
    val totalStars by viewModel.totalStars.collectAsStateWithLifecycle()

    // Parental lock state
    var showPinDialog by remember { mutableStateOf(false) }
    var showChangePinDialog by remember { mutableStateOf(false) }
    var isParentalUnlocked by remember { mutableStateOf(false) }
    var pinError by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF3E5F5))
    ) {
        // Top bar
        KidsTopBar(
            title = if (isHindiMode) "सेटिंग्स" else "Settings",
            emoji = "⚙️",
            backgroundColor = Color(0xFF9C27B0),
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            // ========================= Stars Summary =========================
            SettingsCard(
                title = if (isHindiMode) "🌟 कुल सितारे" else "🌟 Total Stars Earned",
                backgroundColor = Color(0xFFFFF9C4)
            ) {
                StarsDisplay(stars = totalStars)
            }

            // ========================= Language Toggle =========================
            SettingsCard(
                title = if (isHindiMode) "🌐 भाषा" else "🌐 Language",
                backgroundColor = Color(0xFFE3F2FD)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isHindiMode) "हिंदी मोड चालू है" else "English Mode is ON",
                        fontSize = 18.sp,
                        color = Color(0xFF1565C0)
                    )
                    Switch(
                        checked = isHindiMode,
                        onCheckedChange = { viewModel.toggleLanguage() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color(0xFF9C27B0),
                            checkedTrackColor = Color(0xFFCE93D8)
                        )
                    )
                }
                Text(
                    text = if (isHindiMode) "EN ↔ हिं" else "Toggle Hindi / English",
                    fontSize = 14.sp,
                    color = Color(0xFF1976D2)
                )
            }

            // ========================= Music Toggle =========================
            SettingsCard(
                title = if (isHindiMode) "🎵 संगीत" else "🎵 Background Music",
                backgroundColor = Color(0xFFE8F5E9)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isMusicEnabled) {
                            if (isHindiMode) "संगीत चालू है 🔊" else "Music is ON 🔊"
                        } else {
                            if (isHindiMode) "संगीत बंद है 🔇" else "Music is OFF 🔇"
                        },
                        fontSize = 18.sp,
                        color = Color(0xFF2E7D32)
                    )
                    Switch(
                        checked = isMusicEnabled,
                        onCheckedChange = { viewModel.toggleMusic() },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = Color(0xFF4CAF50),
                            checkedTrackColor = Color(0xFFA5D6A7)
                        )
                    )
                }
            }

            // ========================= Parental Lock =========================
            SettingsCard(
                title = if (isHindiMode) "🔒 माता-पिता की सुरक्षा" else "🔒 Parental Lock",
                backgroundColor = Color(0xFFFFEBEE)
            ) {
                Column {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (isHindiMode) "पैरेंटल लॉक" else "Enable Parental Lock",
                            fontSize = 18.sp,
                            color = Color(0xFFB71C1C)
                        )
                        Switch(
                            checked = isParentalLock,
                            onCheckedChange = {
                                if (isParentalUnlocked || !isParentalLock) {
                                    viewModel.toggleParentalLock()
                                } else {
                                    showPinDialog = true
                                }
                            },
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = Color(0xFFF44336),
                                checkedTrackColor = Color(0xFFEF9A9A)
                            )
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    // Unlock/Change PIN buttons
                    if (isParentalLock) {
                        if (!isParentalUnlocked) {
                            KidsButton(
                                text = if (isHindiMode) "🔓 लॉक खोलो" else "🔓 Unlock Settings",
                                backgroundColor = Color(0xFFE53935),
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { showPinDialog = true }
                            )
                        } else {
                            Text(
                                text = if (isHindiMode) "✅ सेटिंग्स खुली हैं" else "✅ Settings Unlocked",
                                fontSize = 16.sp,
                                color = Color(0xFF2E7D32),
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            KidsButton(
                                text = if (isHindiMode) "🔑 PIN बदलो" else "🔑 Change PIN",
                                backgroundColor = Color(0xFF757575),
                                modifier = Modifier.fillMaxWidth(),
                                onClick = { showChangePinDialog = true }
                            )
                        }
                    }

                    Text(
                        text = if (isHindiMode) "डिफ़ॉल्ट PIN: 1234" else "Default PIN: 1234",
                        fontSize = 12.sp,
                        color = Color(0xFF757575),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }

            // ========================= About Section =========================
            SettingsCard(
                title = if (isHindiMode) "ℹ️ ऐप के बारे में" else "ℹ️ About App",
                backgroundColor = Color(0xFFF3E5F5)
            ) {
                Column {
                    InfoRow(icon = "🎓", label = "Kids Learning AI", value = "v1.0")
                    InfoRow(icon = "👶", label = if (isHindiMode) "उम्र" else "Age Group", value = "3-7 Years")
                    InfoRow(icon = "📚", label = if (isHindiMode) "विषय" else "Subjects", value = "A-Z, 1-100, Tables, Quiz")
                    InfoRow(icon = "🌐", label = if (isHindiMode) "भाषाएँ" else "Languages", value = "English & Hindi")
                }
            }
        }
    }

    // ========================= PIN Dialog =========================
    if (showPinDialog) {
        PinInputDialog(
            title = if (isHindiMode) "PIN दर्ज करें" else "Enter Parental PIN",
            error = pinError,
            onConfirm = { pin ->
                if (viewModel.verifyPin(pin)) {
                    isParentalUnlocked = true
                    pinError = ""
                    showPinDialog = false
                } else {
                    pinError = if (isHindiMode) "गलत PIN!" else "Wrong PIN! Try again."
                }
            },
            onDismiss = {
                showPinDialog = false
                pinError = ""
            }
        )
    }

    // ========================= Change PIN Dialog =========================
    if (showChangePinDialog) {
        ChangePinDialog(
            isHindiMode = isHindiMode,
            onConfirm = { oldPin, newPin ->
                if (viewModel.changePin(oldPin, newPin)) {
                    showChangePinDialog = false
                }
            },
            onDismiss = { showChangePinDialog = false }
        )
    }
}

/**
 * Reusable settings card container.
 */
@Composable
private fun SettingsCard(
    title: String,
    backgroundColor: Color,
    content: @Composable () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(backgroundColor)
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = title,
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF2C2C2C)
            )
            Spacer(modifier = Modifier.height(8.dp))
            content()
        }
    }
}

/**
 * Info row for about section.
 */
@Composable
private fun InfoRow(icon: String, label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = icon, fontSize = 18.sp)
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = label, fontSize = 16.sp, color = Color(0xFF5D4037))
        }
        Text(text = value, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF9C27B0))
    }
}

/**
 * Dialog for entering parental PIN.
 */
@Composable
private fun PinInputDialog(
    title: String,
    error: String,
    onConfirm: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var pin by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(text = title, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        },
        text = {
            Column {
                OutlinedTextField(
                    value = pin,
                    onValueChange = { if (it.length <= 4) pin = it },
                    label = { Text("PIN") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                if (error.isNotEmpty()) {
                    Text(text = error, color = Color.Red, fontSize = 14.sp)
                }
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(pin) }) {
                Text("OK", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", fontSize = 16.sp)
            }
        }
    )
}

/**
 * Dialog for changing parental PIN.
 */
@Composable
private fun ChangePinDialog(
    isHindiMode: Boolean,
    onConfirm: (String, String) -> Unit,
    onDismiss: () -> Unit
) {
    var oldPin by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(text = if (isHindiMode) "PIN बदलो" else "Change PIN") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = oldPin,
                    onValueChange = { if (it.length <= 4) oldPin = it },
                    label = { Text(if (isHindiMode) "पुराना PIN" else "Old PIN") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
                OutlinedTextField(
                    value = newPin,
                    onValueChange = { if (it.length <= 4) newPin = it },
                    label = { Text(if (isHindiMode) "नया PIN" else "New PIN") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true
                )
            }
        },
        confirmButton = {
            TextButton(onClick = { onConfirm(oldPin, newPin) }) {
                Text(if (isHindiMode) "बदलो" else "Change", fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (isHindiMode) "रद्द करो" else "Cancel")
            }
        }
    )
}
