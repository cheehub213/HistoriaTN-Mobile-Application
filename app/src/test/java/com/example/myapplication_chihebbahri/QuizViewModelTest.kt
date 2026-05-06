package com.example.myapplication_chihebbahri

import com.example.myapplication_chihebbahri.viewmodel.QuizViewModel
import org.junit.Before
import org.junit.Test
import org.junit.Assert.*

/**
 * Unit tests for QuizViewModel
 */
class QuizViewModelTest {

    private lateinit var viewModel: QuizViewModel

    @Before
    fun setUp() {
        // Initialize ViewModel before each test
        viewModel = QuizViewModel()
    }

    @Test
    fun testScoreIncreasesWhenCorrectAnswerSelected() {
        // Arrange: Get the initial score and current question
        val initialScore = viewModel.score.value
        val currentQuestion = viewModel.currentQuestion

        // Verify we have a question
        assertNotNull(currentQuestion)

        // Act: Select the correct answer
        currentQuestion?.let {
            viewModel.selectAnswer(it.correctAnswer)
        }

        // Assert: Score should have increased by 1
        val newScore = viewModel.score.value
        assertEquals(initialScore + 1, newScore)
    }
}

