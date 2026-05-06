package com.example.myapplication_chihebbahri.data

import com.example.myapplication_chihebbahri.R
import com.example.myapplication_chihebbahri.model.Question

/**
 * CitiesQuestions object containing Tunisian cities heritage quiz questions
 */
object CitiesQuestions {

    val questions: List<Question> = listOf(

        Question(
            id = 1,
            imageRes = R.drawable.carthage,
            questionText = "Which city is the capital and largest city of Tunisia?",
            options = listOf(
                "Sfax",
                "Tunis",
                "Sousse",
                "Kairouan"
            ),
            correctAnswer = "Tunis",
            funFact = "Tunis has been the capital since 1574 and is home to nearly 20% of Tunisia's population.",
            difficulty = "Easy"
        ),

        Question(
            id = 2,
            imageRes = R.drawable.el_jem,
            questionText = "El Jem, famous for its Roman amphitheater, is located in which region of Tunisia?",
            options = listOf(
                "North",
                "South",
                "East",
                "Center"
            ),
            correctAnswer = "Center",
            funFact = "El Jem is in central Tunisia and contains the third-largest Roman amphitheater in the world.",
            difficulty = "Medium"
        ),

        Question(
            id = 3,
            imageRes = R.drawable.dougga,
            questionText = "Kairouan is holy to Muslims as home to which sacred site?",
            options = listOf(
                "The Kasbah of Kairouan",
                "The Great Mosque of Kairouan",
                "The Medina of Kairouan",
                "The Fort of Kairouan"
            ),
            correctAnswer = "The Great Mosque of Kairouan",
            funFact = "Kairouan is the fourth holiest city in Islam, with the Great Mosque being one of the oldest in Africa.",
            difficulty = "Medium"
        ),

        Question(
            id = 4,
            imageRes = R.drawable.sbeitla,
            questionText = "Sfax is known as the economic heart of Tunisia, particularly for which industry?",
            options = listOf(
                "Tourism",
                "Olive oil and phosphate production",
                "Textile manufacturing",
                "Wine production"
            ),
            correctAnswer = "Olive oil and phosphate production",
            funFact = "Sfax is Tunisia's second-largest city and a major industrial and commercial center.",
            difficulty = "Medium"
        ),

        Question(
            id = 5,
            imageRes = R.drawable.bulla_regia,
            questionText = "Which coastal city is famous for its historic medina and beautiful beaches?",
            options = listOf(
                "Gafsa",
                "Sousse",
                "Tataouine",
                "Kasserine"
            ),
            correctAnswer = "Sousse",
            funFact = "Sousse is a major Mediterranean port city with a UNESCO World Heritage medina dating to medieval times.",
            difficulty = "Medium"
        )
    )
}
