package com.kids.learningai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.kids.learningai.data.AlphabetRepository
import com.kids.learningai.data.NumberRepository
import com.kids.learningai.data.QuizRepository
import com.kids.learningai.tts.TTSManager
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/**
 * MainViewModel - Central ViewModel for the Kids Learning App.
 * Manages app state, user progress, settings, and TTS.
 * Follows MVVM (Model-View-ViewModel) architecture pattern.
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {

    // ========================= TTS Manager =========================

    /** Text-to-Speech manager instance */
    val ttsManager = TTSManager(application)

    // ========================= Language Settings =========================

    /** Toggle between English and Hindi mode */
    private val _isHindiMode = MutableStateFlow(false)
    val isHindiMode: StateFlow<Boolean> = _isHindiMode

    // ========================= Reward System =========================

    /** Total stars earned by the child */
    private val _totalStars = MutableStateFlow(0)
    val totalStars: StateFlow<Int> = _totalStars

    /** Stars earned in current session */
    private val _sessionStars = MutableStateFlow(0)
    val sessionStars: StateFlow<Int> = _sessionStars

    // ========================= Background Music =========================

    /** Whether background music is enabled */
    private val _isMusicEnabled = MutableStateFlow(true)
    val isMusicEnabled: StateFlow<Boolean> = _isMusicEnabled

    // ========================= Parental Lock =========================

    /** Whether parental lock is enabled */
    private val _isParentalLockEnabled = MutableStateFlow(false)
    val isParentalLockEnabled: StateFlow<Boolean> = _isParentalLockEnabled

    /** Parental PIN (default: 1234) */
    private val _parentPin = MutableStateFlow("1234")

    // ========================= Quiz State =========================

    /** Current question index in quiz */
    private val _currentQuizIndex = MutableStateFlow(0)
    val currentQuizIndex: StateFlow<Int> = _currentQuizIndex

    /** Score for current quiz session */
    private val _quizScore = MutableStateFlow(0)
    val quizScore: StateFlow<Int> = _quizScore

    /** Total questions answered */
    private val _quizTotal = MutableStateFlow(0)
    val quizTotal: StateFlow<Int> = _quizTotal

    /** Last answer result: null = not answered, true = correct, false = wrong */
    private val _lastAnswerCorrect = MutableStateFlow<Boolean?>(null)
    val lastAnswerCorrect: StateFlow<Boolean?> = _lastAnswerCorrect

    /** Whether quiz is showing results */
    private val _showQuizResult = MutableStateFlow(false)
    val showQuizResult: StateFlow<Boolean> = _showQuizResult

    /** Shuffled questions list */
    val quizQuestions = QuizRepository.questions.shuffled()

    // ========================= Data =========================

    /** All alphabet data */
    val alphabets = AlphabetRepository.alphabets

    // ========================= Language Toggle =========================

    /**
     * Toggle between English and Hindi mode.
     * Also updates TTS language setting.
     */
    fun toggleLanguage() {
        viewModelScope.launch {
            val newMode = !_isHindiMode.value
            _isHindiMode.value = newMode
            ttsManager.isHindiMode = newMode

            // Announce language change
            val announcement = if (newMode) "हिंदी मोड चालू" else "English mode on"
            ttsManager.speak(announcement)
        }
    }

    // ========================= Music Toggle =========================

    /**
     * Toggle background music on/off.
     */
    fun toggleMusic() {
        _isMusicEnabled.value = !_isMusicEnabled.value
    }

    // ========================= Parental Lock =========================

    /**
     * Verify parental PIN.
     * @return true if PIN is correct
     */
    fun verifyPin(enteredPin: String): Boolean {
        return enteredPin == _parentPin.value
    }

    /**
     * Change parental PIN.
     */
    fun changePin(oldPin: String, newPin: String): Boolean {
        return if (oldPin == _parentPin.value) {
            _parentPin.value = newPin
            true
        } else {
            false
        }
    }

    /**
     * Toggle parental lock.
     */
    fun toggleParentalLock() {
        _isParentalLockEnabled.value = !_isParentalLockEnabled.value
    }

    // ========================= Reward System =========================

    /**
     * Award stars to the child.
     * @param count Number of stars to award
     */
    fun awardStars(count: Int) {
        _totalStars.value += count
        _sessionStars.value += count
    }

    /**
     * Reset session stars (e.g., when starting new quiz).
     */
    fun resetSessionStars() {
        _sessionStars.value = 0
    }

    // ========================= Quiz Functions =========================

    /**
     * Check if the selected answer is correct.
     * Awards stars for correct answers.
     */
    fun checkAnswer(selectedIndex: Int) {
        val currentQuestion = quizQuestions[_currentQuizIndex.value]
        val isCorrect = selectedIndex == currentQuestion.correctIndex

        _lastAnswerCorrect.value = isCorrect
        _quizTotal.value++

        if (isCorrect) {
            _quizScore.value++
            awardStars(1) // Award 1 star per correct answer

            // Speak encouragement
            val encouragements = if (_isHindiMode.value) {
                listOf("शाबाश!", "बहुत अच्छे!", "वाह!", "बहुत बढ़िया!")
            } else {
                listOf("Correct! Well done!", "Great job!", "Excellent!", "You're a star!")
            }
            ttsManager.speak(encouragements.random())
        } else {
            // Speak the correct answer
            val correctAnswer = currentQuestion.options[currentQuestion.correctIndex]
            val message = if (_isHindiMode.value) {
                "गलत! सही जवाब है $correctAnswer"
            } else {
                "Wrong! The correct answer is $correctAnswer"
            }
            ttsManager.speak(message)
        }
    }

    /**
     * Move to next quiz question.
     */
    fun nextQuestion() {
        _lastAnswerCorrect.value = null
        if (_currentQuizIndex.value < quizQuestions.size - 1) {
            _currentQuizIndex.value++
        } else {
            _showQuizResult.value = true
        }
    }

    /**
     * Reset quiz to start from beginning.
     */
    fun resetQuiz() {
        _currentQuizIndex.value = 0
        _quizScore.value = 0
        _quizTotal.value = 0
        _lastAnswerCorrect.value = null
        _showQuizResult.value = false
    }

    // ========================= TTS Helper Functions =========================

    /**
     * Speak alphabet content.
     */
    fun speakAlphabet(letter: String, word: String, description: String, benefit: String,
                      wordHindi: String = "", descHindi: String = "") {
        if (_isHindiMode.value && wordHindi.isNotEmpty()) {
            ttsManager.speakAlphabet(letter, wordHindi, descHindi, "")
        } else {
            ttsManager.speakAlphabet(letter, word, description, benefit)
        }
    }

    /**
     * Speak a number.
     */
    fun speakNumber(number: Int) {
        val name = if (_isHindiMode.value) {
            NumberRepository.getHindiNumberName(number)
        } else {
            NumberRepository.getNumberName(number)
        }
        ttsManager.speakNumber(number, name)
    }

    /**
     * Speak multiplication table.
     */
    fun speakTable(number: Int) {
        ttsManager.speakTable(number)
    }

    /**
     * Speak a quiz question.
     */
    fun speakQuizQuestion(questionIndex: Int) {
        val question = quizQuestions[questionIndex]
        val questionText = if (_isHindiMode.value && question.questionHindi.isNotEmpty()) {
            question.questionHindi
        } else {
            question.question
        }
        ttsManager.speakQuestion(questionText, question.options)
    }

    // ========================= Lifecycle =========================

    /**
     * Clean up TTS resources when ViewModel is destroyed.
     */
    override fun onCleared() {
        super.onCleared()
        ttsManager.shutdown()
    }
}
