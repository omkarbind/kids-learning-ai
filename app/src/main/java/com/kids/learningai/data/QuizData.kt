package com.kids.learningai.data

/**
 * Data class for a quiz question with multiple choice options.
 */
data class QuizQuestion(
    val question: String,           // The question text
    val questionHindi: String = "", // Hindi version of question
    val options: List<String>,      // Answer options (4 choices)
    val correctIndex: Int,          // Index of the correct answer (0-3)
    val emoji: String = "❓"        // Emoji to display with question
)

/**
 * Repository holding all quiz questions for kids.
 * Questions are designed for LKG to Class 1 (age 3-7).
 */
object QuizRepository {
    val questions = listOf(
        // Alphabet questions
        QuizQuestion("A is for __?", "A किसके लिए है?", listOf("Apple", "Ball", "Cat", "Dog"), 0, "🍎"),
        QuizQuestion("B is for __?", "B किसके लिए है?", listOf("Ant", "Ball", "Cat", "Dog"), 1, "⚽"),
        QuizQuestion("C is for __?", "C किसके लिए है?", listOf("Dog", "Egg", "Cat", "Fish"), 2, "🐱"),
        QuizQuestion("D is for __?", "D किसके लिए है?", listOf("Cat", "Dog", "Elephant", "Fish"), 1, "🐶"),
        QuizQuestion("E is for __?", "E किसके लिए है?", listOf("Fish", "Grapes", "Elephant", "Hen"), 2, "🐘"),
        QuizQuestion("F is for __?", "F किसके लिए है?", listOf("Fish", "Grapes", "House", "Ice"), 0, "🐟"),
        QuizQuestion("G is for __?", "G किसके लिए है?", listOf("Apple", "Ball", "Cat", "Grapes"), 3, "🍇"),
        QuizQuestion("M is for __?", "M किसके लिए है?", listOf("Lion", "Kite", "Mango", "Nest"), 2, "🥭"),
        QuizQuestion("S is for __?", "S किसके लिए है?", listOf("Rain", "Moon", "Tiger", "Sun"), 3, "☀️"),
        QuizQuestion("T is for __?", "T किसके लिए है?", listOf("Umbrella", "Tiger", "Violin", "Whale"), 1, "🐯"),
        QuizQuestion("R is for __?", "R किसके लिए है?", listOf("Queen", "Sun", "Rainbow", "Tiger"), 2, "🌈"),
        QuizQuestion("L is for __?", "L किसके लिए है?", listOf("Kite", "Lion", "Mango", "Nest"), 1, "🦁"),

        // Number questions
        QuizQuestion("How many fingers do you have on one hand?", "एक हाथ में कितनी उँगलियाँ हैं?", listOf("3", "4", "5", "6"), 2, "✋"),
        QuizQuestion("What comes after 5?", "5 के बाद क्या आता है?", listOf("4", "6", "7", "8"), 1, "🔢"),
        QuizQuestion("What is 2 + 2?", "2 + 2 = ?", listOf("2", "3", "4", "5"), 2, "➕"),
        QuizQuestion("What is 3 + 1?", "3 + 1 = ?", listOf("3", "4", "5", "6"), 1, "➕"),
        QuizQuestion("Which is the biggest number?", "सबसे बड़ा नंबर कौन सा है?", listOf("5", "9", "3", "1"), 1, "🔝"),
        QuizQuestion("How many days in a week?", "एक सप्ताह में कितने दिन हैं?", listOf("5", "6", "7", "8"), 2, "📅"),

        // Shapes and colors
        QuizQuestion("What color is the Sun?", "सूरज का रंग क्या है?", listOf("Blue", "Green", "Yellow", "Red"), 2, "☀️"),
        QuizQuestion("What shape is a ball?", "गेंद की आकृति क्या है?", listOf("Square", "Triangle", "Round", "Rectangle"), 2, "⚽"),
        QuizQuestion("What color is the sky?", "आसमान का रंग क्या है?", listOf("Green", "Blue", "Red", "Yellow"), 1, "🌤️"),
        QuizQuestion("What color is grass?", "घास का रंग क्या है?", listOf("Blue", "Red", "Yellow", "Green"), 3, "🌿"),

        // Animals
        QuizQuestion("Which animal says 'Moo'?", "कौन सा जानवर 'मू' बोलता है?", listOf("Dog", "Cat", "Cow", "Horse"), 2, "🐄"),
        QuizQuestion("Which animal can fly?", "कौन सा जानवर उड़ सकता है?", listOf("Dog", "Cat", "Fish", "Bird"), 3, "🐦"),
        QuizQuestion("Which is the king of the jungle?", "जंगल का राजा कौन है?", listOf("Tiger", "Lion", "Elephant", "Bear"), 1, "🦁"),
        QuizQuestion("Which animal has a long neck?", "किस जानवर की गर्दन लंबी होती है?", listOf("Horse", "Giraffe", "Elephant", "Zebra"), 1, "🦒")
    )
}
