package com.example.myapplication_chihebbahri.data

import com.example.myapplication_chihebbahri.R
import com.example.myapplication_chihebbahri.model.Question

/**
 * IslamicQuestions object containing a list of 10 Tunisia Islamic heritage quiz questions
 * Features real monuments, cities, and accurate historical information
 */
object IslamicQuestions {

    val questions: List<Question> = listOf(

        Question(
            id = 1,
            imageRes = R.drawable.el_jem,
            questionText = "Which city is home to the famous Al-Zaytuna Mosque, the oldest university in the Islamic world?",
            options = listOf(
                "Kairouan",
                "Tunis",
                "Sousse",
                "Sfax"
            ),
            correctAnswer = "Tunis",
            funFact = "Al-Zaytuna Mosque was founded in 737 CE and is one of the oldest and most prestigious Islamic learning centers.",
            difficulty = "Medium"
        ),

        Question(
            id = 2,
            imageRes = R.drawable.dougga,
            questionText = "What is the Ribat of Monastir known as in Islamic military architecture?",
            options = listOf(
                "A royal palace",
                "A fortress monastery for monks and soldiers",
                "An administrative center",
                "A marketplace for traders"
            ),
            correctAnswer = "A fortress monastery for monks and soldiers",
            funFact = "The Ribat of Monastir, built in 796 CE, served as a defense against sea raids and a place for spiritual retreat.",
            difficulty = "Hard"
        ),

        Question(
            id = 3,
            imageRes = R.drawable.carthage,
            questionText = "The Medina of Kairouan is known for containing which sacred structure?",
            options = listOf(
                "The Mosque of Sidi Sahbi",
                "The Kasbah of Kairouan",
                "The Fort of Kef",
                "The Palace of Bardo"
            ),
            correctAnswer = "The Mosque of Sidi Sahbi",
            funFact = "The Mosque of Sidi Sahbi in Kairouan contains a sacred shrine and is one of the most important pilgrimage sites in Tunisia.",
            difficulty = "Medium"
        ),

        Question(
            id = 4,
            imageRes = R.drawable.bulla_regia,
            questionText = "Which of the following is a characteristic feature of Islamic architecture found in Tunisian medinas?",
            options = listOf(
                "Large open courtyards with fountains",
                "Tall glass windows and balconies",
                "Wooden roofs and beams",
                "External decoration on outer walls"
            ),
            correctAnswer = "Large open courtyards with fountains",
            funFact = "Tunisian Islamic architecture emphasizes privacy and coolness, with beautiful intricate courtyards called 'riads'.",
            difficulty = "Easy"
        ),

        Question(
            id = 5,
            imageRes = R.drawable.sbeitla,
            questionText = "The Medina of Sfax is primarily known for its exceptional example of what Islamic feature?",
            options = listOf(
                "Historic city walls and ramparts",
                "Modern shopping centers",
                "Ancient libraries",
                "Royal tombs and mausoleums"
            ),
            correctAnswer = "Historic city walls and ramparts",
            funFact = "The Medina of Sfax retains some of the best-preserved Islamic city walls in North Africa, dating back centuries.",
            difficulty = "Medium"
        ),

        Question(
            id = 6,
            imageRes = R.drawable.el_jem,
            questionText = "In which century was the Great Mosque of Kairouan, one of Africa's oldest mosques, founded?",
            options = listOf(
                "6th century",
                "7th century",
                "8th century",
                "9th century"
            ),
            correctAnswer = "7th century",
            funFact = "The Great Mosque of Kairouan, founded in 670 CE, is the fourth holiest mosque in Islam and was built by the Arab general Uqba ibn Nafi.",
            difficulty = "Hard"
        ),

        Question(
            id = 7,
            imageRes = R.drawable.carthage,
            questionText = "What is the Kasbah of Djerba an example of in Tunisian Islamic heritage?",
            options = listOf(
                "A coastal fortress for defense",
                "A trading post",
                "A religious seminary",
                "An agricultural estate"
            ),
            correctAnswer = "A coastal fortress for defense",
            funFact = "The Kasbah of Djerba protected the island from pirate attacks and Barbary corsairs during the Ottoman period.",
            difficulty = "Medium"
        ),

        Question(
            id = 8,
            imageRes = R.drawable.dougga,
            questionText = "The city of Gafsa holds historical significance for Islamic civilization as a major center for what?",
            options = listOf(
                "Naval commerce and trade",
                "Copper mining and pottery",
                "Religious scholarship and science",
                "Military strategy and warfare"
            ),
            correctAnswer = "Copper mining and pottery",
            funFact = "Gafsa was an important economic hub in Islamic Tunisia, known for its rich mineral resources and craft production.",
            difficulty = "Hard"
        ),

        Question(
            id = 9,
            imageRes = R.drawable.sbeitla,
            questionText = "What is the primary purpose of a Ribat in Islamic military and spiritual tradition?",
            options = listOf(
                "A royal court for judges",
                "A fortified garrison for warriors devoted to Islamic defense",
                "A marketplace for merchants",
                "A university for scholars"
            ),
            correctAnswer = "A fortified garrison for warriors devoted to Islamic defense",
            funFact = "Ribats combined military defense with Islamic spirituality, and warriors called murabitun would defend coastal areas against raids.",
            difficulty = "Hard"
        ),

        Question(
            id = 10,
            imageRes = R.drawable.bulla_regia,
            questionText = "The medinas of Tunisia are UNESCO World Heritage sites primarily known for preserving which Islamic period's architecture?",
            options = listOf(
                "Early Islamic (7th-8th centuries)",
                "Medieval Islamic (10th-15th centuries)",
                "Ottoman Islamic (16th-18th centuries)",
                "Modern Islamic (20th century)"
            ),
            correctAnswer = "Medieval Islamic (10th-15th centuries)",
            funFact = "Tunisian medinas like Tunis, Kairouan, and Sfax preserve exceptional examples of medieval Islamic urban planning and architecture.",
            difficulty = "Medium"
        )

    )
}
