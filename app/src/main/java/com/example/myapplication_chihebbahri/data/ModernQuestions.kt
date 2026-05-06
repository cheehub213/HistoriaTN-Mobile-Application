package com.example.myapplication_chihebbahri.data

import com.example.myapplication_chihebbahri.R
import com.example.myapplication_chihebbahri.model.Question

/**
 * ModernQuestions object containing Modern Tunisia heritage quiz questions
 */
object ModernQuestions {

    val questions: List<Question> = listOf(

        Question(
            id = 1,
            imageRes = R.drawable.el_jem,
            questionText = "In what year did Tunisia gain independence from France?",
            options = listOf(
                "1950",
                "1956",
                "1960",
                "1963"
            ),
            correctAnswer = "1956",
            funFact = "Tunisia achieved independence on March 20, 1956, after 75 years of French protectorate rule.",
            difficulty = "Medium"
        ),

        Question(
            id = 2,
            imageRes = R.drawable.dougga,
            questionText = "Who was the first President of independent Tunisia?",
            options = listOf(
                "Habib Bourguiba",
                "Zine El Abidine Ben Ali",
                "Ayed Jrad",
                "Mohamed Mzali"
            ),
            correctAnswer = "Habib Bourguiba",
            funFact = "Habib Bourguiba led Tunisia to independence and served as president for 31 years.",
            difficulty = "Easy"
        ),

        Question(
            id = 3,
            imageRes = R.drawable.carthage,
            questionText = "Which event is celebrated in Tunisia on March 20th?",
            options = listOf(
                "The Jasmine Revolution",
                "Independence Day",
                "Constitution Day",
                "Revolution and Youth Day"
            ),
            correctAnswer = "Independence Day",
            funFact = "March 20 celebrates Tunisia's independence declaration, a major national holiday.",
            difficulty = "Medium"
        ),

        Question(
            id = 4,
            imageRes = R.drawable.sbeitla,
            questionText = "What major political movement occurred in Tunisia in 2011?",
            options = listOf(
                "The Maghreb Union",
                "The Arab Spring/Jasmine Revolution",
                "The National Dialogue",
                "The Mediterranean Initiative"
            ),
            correctAnswer = "The Arab Spring/Jasmine Revolution",
            funFact = "Tunisia's Jasmine Revolution in 2011 was the first successful popular uprising in the Arab world.",
            difficulty = "Medium"
        ),

        Question(
            id = 5,
            imageRes = R.drawable.bulla_regia,
            questionText = "Tunisia is a member of which international organization focused on African unity?",
            options = listOf(
                "The European Union",
                "The African Union",
                "The League of Arab States",
                "The Mediterranean Union"
            ),
            correctAnswer = "The African Union",
            funFact = "Tunisia is an active member of the African Union and plays an important role in continental affairs.",
            difficulty = "Easy"
        )
    )
}
