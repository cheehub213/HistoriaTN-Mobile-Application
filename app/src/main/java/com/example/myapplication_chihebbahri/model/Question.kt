package com.example.myapplication_chihebbahri.model

/**
 * Data class representing a quiz question
 *
 * @param id Unique identifier for the question
 * @param imageRes Resource ID for the question image
 * @param questionText The question text to display
 * @param options List of possible answers
 * @param correctAnswer The correct answer string
 * @param funFact An interesting fact related to the question
 * @param difficulty Difficulty level (Easy, Medium, Hard)
 */
data class Question(
    val id: Int,
    val imageRes: Int,
    val questionText: String,
    val options: List<String>,
    val correctAnswer: String,
    val funFact: String,
    val difficulty: String
)
