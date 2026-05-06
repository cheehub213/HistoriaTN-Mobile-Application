package com.example.myapplication_chihebbahri.data

import com.example.myapplication_chihebbahri.R
import com.example.myapplication_chihebbahri.model.Question

object RomanQuestions {

    val questions: List<Question> = listOf(

        Question(
            id = 1,
            imageRes = R.drawable.el_jem,
            questionText = "What is the El Jem Amphitheater, one of the best-preserved Roman monuments in the world?",
            options = listOf(
                "A temple dedicated to Jupiter",
                "An amphitheater built in the 3rd century AD",
                "A Roman palace for the emperor",
                "A fortress built by the Carthaginians"
            ),
            correctAnswer = "An amphitheater built in the 3rd century AD",
            funFact = "El Jem Amphitheater is the third-largest amphitheater in the Roman world.",
            difficulty = "Medium"
        ),

        Question(
            id = 2,
            imageRes = R.drawable.dougga,
            questionText = "Dougga is famous for having which architectural structure that still stands today?",
            options = listOf(
                "The Mausoleum of Atebey",
                "The Capitol with six Corinthian columns",
                "The Temple of Venus",
                "The Roman Forum marketplace"
            ),
            correctAnswer = "The Capitol with six Corinthian columns",
            funFact = "Dougga is one of the best-preserved Roman towns in North Africa.",
            difficulty = "Hard"
        ),

        Question(
            id = 3,
            imageRes = R.drawable.carthage,
            questionText = "What ancient civilization did Rome famously fight during the Punic Wars, centered in Carthage?",
            options = listOf(
                "The Numidian Empire",
                "The Carthaginian Empire",
                "The Byzantine Empire",
                "The Greek City-States"
            ),
            correctAnswer = "The Carthaginian Empire",
            funFact = "Carthage was one of the greatest powers of the ancient Mediterranean.",
            difficulty = "Easy"
        ),

        Question(
            id = 4,
            imageRes = R.drawable.bulla_regia,
            questionText = "Bulla Regia is known for which unique architectural feature in its Roman houses?",
            options = listOf(
                "Underground rooms to escape the heat",
                "Multi-story towers",
                "Open-air gardens",
                "Intricate mosaics on walls"
            ),
            correctAnswer = "Underground rooms to escape the heat",
            funFact = "Bulla Regia had underground Roman homes designed for cooling.",
            difficulty = "Hard"
        ),

        Question(
            id = 5,
            imageRes = R.drawable.sbeitla,
            questionText = "How many temples are prominently displayed in the Roman forum of Sbeitla?",
            options = listOf(
                "One large temple",
                "Two temples side by side",
                "Three temples in a row",
                "Five temples surrounding the forum"
            ),
            correctAnswer = "Three temples in a row",
            funFact = "Sbeitla contains some of the best preserved Roman temples in Tunisia.",
            difficulty = "Medium"
        )
    )
}