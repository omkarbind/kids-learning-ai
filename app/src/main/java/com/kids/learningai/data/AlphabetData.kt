package com.kids.learningai.data

/**
 * Data class holding information about each alphabet letter.
 * Used to display and speak content on the Alphabet Screen.
 */
data class AlphabetData(
    val letter: String,           // The alphabet letter (e.g., "A")
    val word: String,             // The associated word (e.g., "Apple")
    val description: String,      // Simple description (e.g., "Apple is a red fruit.")
    val benefit: String,          // Benefit or fun fact (e.g., "Apple is good for health.")
    val emoji: String,            // Emoji representation
    val wordHindi: String = "",   // Hindi word (for Hindi mode)
    val descriptionHindi: String = "" // Hindi description
)

/**
 * Complete dataset for all 26 alphabets with kid-friendly content.
 */
object AlphabetRepository {
    val alphabets = listOf(
        AlphabetData("A", "Apple", "Apple is a red fruit.", "Apple is good for health.", "🍎", "सेब", "सेब एक लाल फल है।"),
        AlphabetData("B", "Ball", "Ball is round and bouncy.", "Playing with ball is fun.", "⚽", "गेंद", "गेंद गोल होती है।"),
        AlphabetData("C", "Cat", "Cat is a soft furry animal.", "Cats make great pets.", "🐱", "बिल्ली", "बिल्ली एक प्यारा जानवर है।"),
        AlphabetData("D", "Dog", "Dog is a loyal animal.", "Dogs are our best friends.", "🐶", "कुत्ता", "कुत्ता वफादार जानवर है।"),
        AlphabetData("E", "Elephant", "Elephant is the biggest land animal.", "Elephants have great memory.", "🐘", "हाथी", "हाथी सबसे बड़ा जानवर है।"),
        AlphabetData("F", "Fish", "Fish lives in water.", "Fish is very healthy to eat.", "🐟", "मछली", "मछली पानी में रहती है।"),
        AlphabetData("G", "Grapes", "Grapes are small and sweet fruits.", "Grapes give us energy.", "🍇", "अंगूर", "अंगूर मीठे होते हैं।"),
        AlphabetData("H", "House", "House is where we live.", "A clean house is a happy home.", "🏠", "घर", "घर में हम रहते हैं।"),
        AlphabetData("I", "Ice cream", "Ice cream is cold and sweet.", "Ice cream is a yummy treat.", "🍦", "आइसक्रीम", "आइसक्रीम ठंडी होती है।"),
        AlphabetData("J", "Jungle", "Jungle is a big green forest.", "Many animals live in the jungle.", "🌴", "जंगल", "जंगल में बहुत जानवर रहते हैं।"),
        AlphabetData("K", "Kite", "Kite flies high in the sky.", "Flying kites is a fun activity.", "🪁", "पतंग", "पतंग आसमान में उड़ती है।"),
        AlphabetData("L", "Lion", "Lion is the king of the jungle.", "Lions are very brave animals.", "🦁", "शेर", "शेर जंगल का राजा है।"),
        AlphabetData("M", "Mango", "Mango is the king of fruits.", "Mangoes are sweet and delicious.", "🥭", "आम", "आम फलों का राजा है।"),
        AlphabetData("N", "Nest", "Nest is a home for birds.", "Birds build nests with twigs.", "🪺", "घोंसला", "घोंसला पक्षियों का घर है।"),
        AlphabetData("O", "Orange", "Orange is a juicy citrus fruit.", "Oranges have lots of Vitamin C.", "🍊", "संतरा", "संतरा रसीला फल है।"),
        AlphabetData("P", "Parrot", "Parrot is a colorful bird.", "Parrots can talk like humans.", "🦜", "तोता", "तोता रंग-बिरंगा पक्षी है।"),
        AlphabetData("Q", "Queen", "Queen is a royal person.", "Queens wear beautiful crowns.", "👑", "रानी", "रानी एक शाही व्यक्ति होती है।"),
        AlphabetData("R", "Rainbow", "Rainbow has seven beautiful colors.", "Rainbow appears after rain.", "🌈", "इंद्रधनुष", "इंद्रधनुष में सात रंग होते हैं।"),
        AlphabetData("S", "Sun", "Sun gives us light and warmth.", "The sun rises every morning.", "☀️", "सूरज", "सूरज हमें रोशनी देता है।"),
        AlphabetData("T", "Tiger", "Tiger has beautiful orange stripes.", "Tigers are powerful animals.", "🐯", "बाघ", "बाघ के सुंदर धारियाँ होती हैं।"),
        AlphabetData("U", "Umbrella", "Umbrella protects us from rain.", "Always carry an umbrella on rainy days.", "☂️", "छाता", "छाता हमें बारिश से बचाता है।"),
        AlphabetData("V", "Violin", "Violin is a beautiful musical instrument.", "Violin music is very soothing.", "🎻", "वायलिन", "वायलिन एक सुंदर वाद्य यंत्र है।"),
        AlphabetData("W", "Watermelon", "Watermelon is red inside and green outside.", "Watermelon keeps us cool in summer.", "🍉", "तरबूज", "तरबूज गर्मी में ठंडक देता है।"),
        AlphabetData("X", "Xylophone", "Xylophone is a colorful musical toy.", "Xylophone makes beautiful sounds.", "🎵", "जाइलोफोन", "जाइलोफोन से सुंदर संगीत निकलता है।"),
        AlphabetData("Y", "Yak", "Yak is a big hairy animal.", "Yaks live in cold mountains.", "🦬", "याक", "याक पहाड़ों पर रहता है।"),
        AlphabetData("Z", "Zebra", "Zebra has black and white stripes.", "Zebras are fast runners.", "🦓", "ज़ेबरा", "ज़ेबरा की काली-सफेद धारियाँ होती हैं।")
    )
}
