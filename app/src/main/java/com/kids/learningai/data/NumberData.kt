package com.kids.learningai.data

/**
 * Utility object for number-related data and helper functions.
 */
object NumberRepository {

    /**
     * Convert number to English word name (1-100)
     */
    fun getNumberName(number: Int): String {
        val ones = listOf("", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen")
        val tens = listOf("", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety")

        return when {
            number == 100 -> "One Hundred"
            number < 20 -> ones[number]
            number % 10 == 0 -> tens[number / 10]
            else -> "${tens[number / 10]} ${ones[number % 10]}"
        }
    }

    /**
     * Get Hindi number name (1-20 common ones)
     */
    fun getHindiNumberName(number: Int): String {
        val hindiNumbers = mapOf(
            1 to "एक", 2 to "दो", 3 to "तीन", 4 to "चार", 5 to "पाँच",
            6 to "छह", 7 to "सात", 8 to "आठ", 9 to "नौ", 10 to "दस",
            11 to "ग्यारह", 12 to "बारह", 13 to "तेरह", 14 to "चौदह", 15 to "पंद्रह",
            16 to "सोलह", 17 to "सत्रह", 18 to "अठारह", 19 to "उन्नीस", 20 to "बीस",
            21 to "इक्कीस", 22 to "बाईस", 23 to "तेईस", 24 to "चौबीस", 25 to "पच्चीस",
            30 to "तीस", 40 to "चालीस", 50 to "पचास",
            60 to "साठ", 70 to "सत्तर", 80 to "अस्सी", 90 to "नब्बे", 100 to "सौ"
        )
        return hindiNumbers[number] ?: "${getHindiNumberName(number / 10 * 10)} ${hindiNumbers[number % 10] ?: ""}"
    }

    /**
     * Get fun emoji for numbers
     */
    fun getNumberEmoji(number: Int): String {
        return when (number % 5) {
            0 -> "⭐"
            1 -> "🌟"
            2 -> "💫"
            3 -> "✨"
            else -> "🌈"
        }
    }
}
