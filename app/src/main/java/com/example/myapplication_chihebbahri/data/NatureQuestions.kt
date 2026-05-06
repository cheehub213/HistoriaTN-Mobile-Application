package com.example.myapplication_chihebbahri.data

import com.example.myapplication_chihebbahri.R
import com.example.myapplication_chihebbahri.model.Question

/**
 * NatureQuestions object containing Tunisia natural heritage quiz questions
 */
object NatureQuestions {

    val questions: List<Question> = listOf(

        Question(
            id = 1,
            imageRes = R.drawable.el_jem,
            questionText = "What is the largest salt lake in Tunisia?",
            options = listOf(
                "Lake Bizerte",
                "Chott El Djerid",
                "Gafsa Salt Lake",
                "Lake Tunis"
            ),
            correctAnswer = "Chott El Djerid",
            funFact = "Chott El Djerid is the largest salt lake in the Sahara, creating a stunning mirage landscape.",
            difficulty = "Medium"
        ),

        Question(
            id = 2,
            imageRes = R.drawable.carthage,
            questionText = "Which desert covers a significant portion of southern Tunisia?",
            options = listOf(
                "The Libyan Desert",
                "The Sahara Desert",
                "The Arabian Desert",
                "The Kalahari Desert"
            ),
            correctAnswer = "The Sahara Desert",
            funFact = "The Sahara covers about 40% of Tunisia, featuring stunning sand dunes and oases.",
            difficulty = "Easy"
        ),

        Question(
            id = 3,
            imageRes = R.drawable.dougga,
            questionText = "What is the highest mountain in Tunisia?",
            options = listOf(
                "Jebel Chambi",
                "Mount Dorsum",
                "Jebel Zaghouan",
                "Jebel Bou Aouanet"
            ),
            correctAnswer = "Jebel Chambi",
            funFact = "Jebel Chambi (Dorsum Montes in Latin) stands at 1,049 meters and is Tunisia's highest peak.",
            difficulty = "Hard"
        ),

        Question(
            id = 4,
            imageRes = R.drawable.sbeitla,
            questionText = "What endangered sea animal frequently nests on Tunisian beaches?",
            options = listOf(
                "Loggerhead and Green sea turtles",
                "Sea lions",
                "Manatees",
                "Seals"
            ),
            correctAnswer = "Loggerhead and Green sea turtles",
            funFact = "Tunisia's beaches are important breeding grounds for endangered sea turtles.",
            difficulty = "Medium"
        ),

        Question(
            id = 5,
            imageRes = R.drawable.bulla_regia,
            questionText = "Which island is famous for its sponge diving tradition and beautiful beaches?",
            options = listOf(
                "Tabarka",
                "Djerba",
                "Kerkennah Islands",
                "Galite Islands"
            ),
            correctAnswer = "Djerba",
            funFact = "Djerba is Tunisia's largest island, famous for beautiful beaches and traditional sponge fishing.",
            difficulty = "Medium"
        )
    )
}
