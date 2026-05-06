package com.example.myapplication_chihebbahri.data

import com.example.myapplication_chihebbahri.R
import com.example.myapplication_chihebbahri.model.Question

/**
 * PunicQuestions object containing Punic era quiz questions
 */
object PunicQuestions {

    val questions: List<Question> = listOf(

        Question(
            id = 1,
            imageRes = R.drawable.carthage,
            questionText = "What was the primary language spoken in ancient Carthage?",
            options = listOf(
                "Punic/Phoenician",
                "Latin",
                "Greek",
                "Berber"
            ),
            correctAnswer = "Punic/Phoenician",
            funFact = "Punic was a Northwest Semitic language closely related to Phoenician, spoken by inhabitants of Carthage.",
            difficulty = "Medium"
        ),

        Question(
            id = 2,
            imageRes = R.drawable.carthage,
            questionText = "Who was the famous Carthaginian general who fought Rome during the Second Punic War?",
            options = listOf(
                "Scipio",
                "Hannibal",
                "Julius Caesar",
                "Marius"
            ),
            correctAnswer = "Hannibal",
            funFact = "Hannibal Barca is one of history's greatest military commanders, famous for crossing the Alps with elephants.",
            difficulty = "Easy"
        ),

        Question(
            id = 3,
            imageRes = R.drawable.carthage,
            questionText = "What were the Punic Wars primarily fought over?",
            options = listOf(
                "Religious conflicts",
                "Control of Mediterranean trade and dominance",
                "The Nile Delta territories",
                "Egyptian grain supplies"
            ),
            correctAnswer = "Control of Mediterranean trade and dominance",
            funFact = "The three Punic Wars (264-146 BCE) between Rome and Carthage determined who would dominate the ancient world.",
            difficulty = "Medium"
        ),

        Question(
            id = 4,
            imageRes = R.drawable.carthage,
            questionText = "What year did the Third Punic War end with the destruction of Carthage?",
            options = listOf(
                "216 BCE",
                "202 BCE",
                "146 BCE",
                "100 BCE"
            ),
            correctAnswer = "146 BCE",
            funFact = "Carthage was completely destroyed in 146 BCE, and its inhabitants were enslaved or killed.",
            difficulty = "Hard"
        ),

        Question(
            id = 5,
            imageRes = R.drawable.carthage,
            questionText = "Which Carthaginian deity was most prominently worshipped in ancient Carthage?",
            options = listOf(
                "Ba'al Hammon",
                "Jupiter",
                "Athena",
                "Osiris"
            ),
            correctAnswer = "Ba'al Hammon",
            funFact = "Ba'al Hammon was the supreme god of Carthage and was often depicted with horns symbolizing power.",
            difficulty = "Hard"
        )
    )
}
