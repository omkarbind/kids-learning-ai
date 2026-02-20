# 🎓 Kids Learning AI - Android App

A colorful, interactive learning app for kids aged 3-7 (LKG to Class 1), built with **Kotlin + Jetpack Compose**.

---

## 📱 Features

| Section | Features |
|---|---|
| 🔤 **Alphabets** | A-Z grid, large animated letters, "A for Apple", TTS voice |
| 🔢 **Numbers** | 1-100 grid, tap to hear number name in English/Hindi |
| 📊 **Tables** | Tables 2-10, full display, Speak Table button |
| 🧠 **Quiz** | MCQ questions, star rewards, result screen |
| ⚙️ **Settings** | Language toggle, music toggle, parental lock (PIN) |

---

## 🏗️ Project Structure

```
app/src/main/
├── java/com/kids/learningai/
│   ├── MainActivity.kt                 ← App entry point
│   ├── data/
│   │   ├── AlphabetData.kt            ← A-Z data with descriptions
│   │   ├── NumberData.kt              ← Number helper functions
│   │   └── QuizData.kt               ← Quiz questions repository
│   ├── tts/
│   │   └── TTSManager.kt             ← TextToSpeech wrapper
│   ├── viewmodel/
│   │   └── MainViewModel.kt          ← Shared ViewModel (MVVM)
│   ├── navigation/
│   │   └── Navigation.kt             ← NavGraph & routes
│   └── ui/
│       ├── theme/
│       │   └── Theme.kt             ← Colors, Typography, Material Theme
│       ├── components/
│       │   └── CommonComponents.kt  ← Reusable Compose components
│       └── screens/
│           ├── HomeScreen.kt        ← Main menu with 4 buttons
│           ├── AlphabetsScreen.kt   ← A-Z grid + detail screen
│           ├── NumbersScreen.kt     ← 1-100 number grid
│           ├── TablesScreen.kt      ← Multiplication tables
│           ├── QuizScreen.kt        ← MCQ quiz with feedback
│           └── SettingsScreen.kt   ← Language, music, parental controls
├── AndroidManifest.xml
└── res/
    └── values/
        ├── strings.xml
        └── themes.xml
```

---

## 🚀 Setup Instructions

### Prerequisites
- Android Studio Hedgehog (2023.1.1) or newer
- Android SDK 34
- Kotlin 1.9.0+
- Minimum Android version: API 24 (Android 7.0)

### Steps to Run

1. **Clone or copy** all files into a new Android Studio project
2. Open **Android Studio** → File → New → New Project → Empty Activity
3. Replace/add all files as per the project structure above
4. Sync Gradle: `./gradlew build`
5. Run on emulator or physical device (API 24+)

### Gradle Dependencies (app/build.gradle)
```groovy
dependencies {
    implementation 'androidx.core:core-ktx:1.12.0'
    implementation 'androidx.lifecycle:lifecycle-runtime-ktx:2.7.0'
    implementation 'androidx.activity:activity-compose:1.8.2'
    implementation platform('androidx.compose:compose-bom:2024.02.00')
    implementation 'androidx.compose.ui:ui'
    implementation 'androidx.compose.material3:material3'
    implementation 'androidx.compose.material:material-icons-extended'
    implementation 'androidx.compose.animation:animation'
    implementation 'androidx.navigation:navigation-compose:2.7.7'
    implementation 'androidx.lifecycle:lifecycle-viewmodel-compose:2.7.0'
    implementation 'org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3'
}
```

---

## 🎨 Design Principles

- **Pastel color palette** - Soft on children's eyes
- **Large fonts (22-72sp)** - Easy to read for young children
- **Spring animations** - Bouncy button press effects
- **Emoji-rich UI** - Visual cues for non-readers
- **Big tap targets (64dp+ buttons)** - Designed for small fingers

---

## 🏛️ Architecture

```
MVVM Pattern:
├── Model      → data/ folder (AlphabetData, QuizData, NumberData)
├── ViewModel  → viewmodel/MainViewModel.kt (state + business logic)
└── View       → ui/screens/ (Compose UI, observes StateFlow)
```

**State Management:**
- Uses Kotlin `StateFlow` for reactive state
- `collectAsStateWithLifecycle()` in Compose for lifecycle-safe observation
- Shared ViewModel across all screens

---

## 🔊 Text-to-Speech

The `TTSManager` class wraps Android's `TextToSpeech` API:
- Auto-speaks when alphabet detail screen opens
- Adjustable speech rate (0.85x for slower, clearer pronunciation)
- Slightly higher pitch (1.1f) for friendlier voice
- Supports English (US) and Hindi (hi-IN) locales

---

## 🌐 Hindi/English Toggle

- Toggle button on Home Screen and Settings
- Updates TTS locale dynamically
- All UI text has Hindi translations
- Announcements played in the selected language

---

## 🔒 Parental Lock

- Default PIN: **1234**
- Protects Settings screen from children
- PIN can be changed via settings (requires old PIN)
- Lock state persists within app session

---

## ⭐ Reward System

- 1 ⭐ star per correct quiz answer
- Stars shown persistently in top bar
- Star burst animation on correct answers
- Results screen shows earned stars

---

## 📝 Notes & Customization

- Add more questions in `QuizData.kt`
- Add more alphabets or change descriptions in `AlphabetData.kt`  
- Modify color palette in `Theme.kt`
- For background music: add `.mp3` file in `res/raw/` and use `MediaPlayer` in ViewModel
- For sound effects: use `SoundPool` API for correct/wrong answer sounds

---

## 📄 License

Educational use. Made with ❤️ for little learners!
