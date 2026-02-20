package com.kids.learningai.tts

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.Locale

/**
 * TTSManager handles all Text-to-Speech functionality for the Kids Learning App.
 * It wraps Android's TextToSpeech API with a clean, easy-to-use interface.
 *
 * Usage:
 *   val tts = TTSManager(context)
 *   tts.speak("Hello, welcome to Kids Learning!")
 */
class TTSManager(private val context: Context) {

    private var textToSpeech: TextToSpeech? = null

    // State to track if TTS is ready
    private val _isReady = MutableStateFlow(false)
    val isReady: StateFlow<Boolean> = _isReady

    // State to track if TTS is currently speaking
    private val _isSpeaking = MutableStateFlow(false)
    val isSpeaking: StateFlow<Boolean> = _isSpeaking

    // Current language mode (English or Hindi)
    var isHindiMode = false

    init {
        initializeTTS()
    }

    /**
     * Initialize the TextToSpeech engine.
     * Sets up English as default with child-friendly speech parameters.
     */
    private fun initializeTTS() {
        textToSpeech = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                // Set English language
                val result = textToSpeech?.setLanguage(Locale.US)
                if (result == TextToSpeech.LANG_MISSING_DATA || result == TextToSpeech.LANG_NOT_SUPPORTED) {
                    Log.e("TTSManager", "English language not supported")
                } else {
                    // Set speech parameters for child-friendly voice
                    textToSpeech?.setSpeechRate(0.85f)  // Slightly slower for kids
                    textToSpeech?.setPitch(1.1f)          // Slightly higher pitch = friendlier
                    _isReady.value = true
                    Log.d("TTSManager", "TTS initialized successfully")
                }

                // Set up listener to track speaking state
                textToSpeech?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        _isSpeaking.value = true
                    }

                    override fun onDone(utteranceId: String?) {
                        _isSpeaking.value = false
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        _isSpeaking.value = false
                        Log.e("TTSManager", "TTS Error for utterance: $utteranceId")
                    }
                })
            } else {
                Log.e("TTSManager", "TTS Initialization failed with status: $status")
            }
        }
    }

    /**
     * Speak the provided text.
     * @param text The text to be spoken
     * @param utteranceId Optional ID to track this utterance
     */
    fun speak(text: String, utteranceId: String = "kids_tts_${System.currentTimeMillis()}") {
        if (!_isReady.value) {
            Log.w("TTSManager", "TTS not ready yet")
            return
        }

        // Set language based on current mode
        if (isHindiMode) {
            textToSpeech?.setLanguage(Locale("hi", "IN"))
            textToSpeech?.setSpeechRate(0.8f)
        } else {
            textToSpeech?.setLanguage(Locale.US)
            textToSpeech?.setSpeechRate(0.85f)
        }

        // Stop any ongoing speech
        textToSpeech?.stop()

        // Speak the text (QUEUE_FLUSH replaces any pending speech)
        textToSpeech?.speak(
            text,
            TextToSpeech.QUEUE_FLUSH,
            null,
            utteranceId
        )
    }

    /**
     * Speak alphabet content: "A for Apple. Apple is a red fruit. Apple is good for health."
     */
    fun speakAlphabet(letter: String, word: String, description: String, benefit: String) {
        val text = if (isHindiMode) {
            "$letter के लिए $word. $description $benefit"
        } else {
            "$letter for $word. $description $benefit"
        }
        speak(text)
    }

    /**
     * Speak a number with its name: "Five. The number is Five."
     */
    fun speakNumber(number: Int, name: String) {
        val text = if (isHindiMode) {
            "यह नंबर $number है। इसे $name कहते हैं।"
        } else {
            "The number is $number. $name."
        }
        speak(text)
    }

    /**
     * Speak multiplication table for a given number.
     * E.g., "Two times One is Two. Two times Two is Four..."
     */
    fun speakTable(number: Int) {
        val tableText = StringBuilder()
        if (isHindiMode) {
            for (i in 1..10) {
                tableText.append("$number गुना $i बराबर ${number * i}। ")
            }
        } else {
            for (i in 1..10) {
                tableText.append("$number times $i equals ${number * i}. ")
            }
        }
        speak(tableText.toString())
    }

    /**
     * Speak a quiz question and its options.
     */
    fun speakQuestion(question: String, options: List<String>) {
        val optionText = options.mapIndexed { index, option ->
            val letter = ('A' + index).toString()
            "$letter. $option"
        }.joinToString(". ")
        val text = "$question $optionText"
        speak(text)
    }

    /**
     * Stop any ongoing speech.
     */
    fun stop() {
        textToSpeech?.stop()
        _isSpeaking.value = false
    }

    /**
     * Release TTS resources. Call this in onDestroy() of Activity/ViewModel.
     */
    fun shutdown() {
        textToSpeech?.stop()
        textToSpeech?.shutdown()
        textToSpeech = null
        _isReady.value = false
        _isSpeaking.value = false
    }
}
