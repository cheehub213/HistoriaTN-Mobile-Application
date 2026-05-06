package com.example.myapplication_chihebbahri.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication_chihebbahri.data.CitiesQuestions
import com.example.myapplication_chihebbahri.data.IslamicQuestions
import com.example.myapplication_chihebbahri.data.ModernQuestions
import com.example.myapplication_chihebbahri.data.NatureQuestions
import com.example.myapplication_chihebbahri.data.PunicQuestions
import com.example.myapplication_chihebbahri.data.RomanQuestions
import com.example.myapplication_chihebbahri.model.Question
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

/**
 * ViewModel for managing quiz state and logic
 * Handles question progression, score tracking, and answer selection
 * Supports multiple quiz categories
 */
class QuizViewModel : ViewModel() {

    // State properties
    private val _currentQuestionIndex = mutableIntStateOf(0)
    val currentQuestionIndex: State<Int> = _currentQuestionIndex

    private val _score = mutableIntStateOf(0)
    val score: State<Int> = _score

    private val _selectedAnswer = mutableStateOf<String?>(null)
    val selectedAnswer: State<String?> = _selectedAnswer

    private val _quizFinished = mutableStateOf(false)
    val quizFinished: State<Boolean> = _quizFinished

    // Current category
    private val _currentCategory = mutableStateOf("Roman")
    val currentCategory: State<String> = _currentCategory

    // Timer state (15 seconds per question)
    private val _timer = mutableIntStateOf(15)
    val timer: State<Int> = _timer

    // Timer job for coroutine management
    private var timerJob: Job? = null

    // Quiz questions loaded from data - mutable so it can be updated per category
    private val _questions = mutableStateOf<List<Question>>(RomanQuestions.questions)
    private val questions: List<Question>
        get() = _questions.value

    /**
     * Gets the current question
     */
    val currentQuestion: Question?
        get() = if (_currentQuestionIndex.intValue < questions.size) {
            questions[_currentQuestionIndex.intValue]
        } else {
            null
        }

    /**
     * Gets the total number of questions
     */
    val totalQuestions: Int
        get() = questions.size

    /**
     * Gets the progress percentage
     */
    val progressPercentage: Float
        get() = if (totalQuestions > 0) {
            (_currentQuestionIndex.intValue.toFloat() / totalQuestions) * 100f
        } else {
            0f
        }

    /**
     * Initialize the ViewModel with a specific category
     * @param category The quiz category to load questions for
     */
    fun initializeQuiz(category: String) {
        // Cancel any existing timer
        timerJob?.cancel()

        // Set the category
        _currentCategory.value = category

        // Load questions based on category
        _questions.value = when (category.lowercase()) {
            "roman" -> RomanQuestions.questions
            "islamic" -> IslamicQuestions.questions
            "punic" -> PunicQuestions.questions
            "modern" -> ModernQuestions.questions
            "nature" -> NatureQuestions.questions
            "cities" -> CitiesQuestions.questions
            else -> RomanQuestions.questions // Default to Roman
        }

        // Reset quiz state
        _currentQuestionIndex.intValue = 0
        _score.intValue = 0
        _selectedAnswer.value = null
        _quizFinished.value = false

        // Start timer for the first question
        startTimer()
    }

    /**
     * Selects an answer and checks if it's correct
     * @param answer The selected answer string
     */
    fun selectAnswer(answer: String) {
        _selectedAnswer.value = answer

        // Check if answer is correct and update score
        currentQuestion?.let { question ->
            if (answer == question.correctAnswer) {
                _score.intValue += 1
            }
        }
    }

    /**
     * Starts a 15-second countdown timer for the current question
     */
    private fun startTimer() {
        // Cancel previous timer job if it exists
        timerJob?.cancel()

        // Reset timer to 15 seconds
        _timer.intValue = 15

        // Start new timer coroutine
        timerJob = viewModelScope.launch {
            while (_timer.intValue > 0) {
                delay(1000) // Wait 1 second
                _timer.intValue -= 1
            }

            // When timer reaches 0, automatically move to next question
            if (_timer.intValue == 0 && _selectedAnswer.value == null) {
                nextQuestion()
            }
        }
    }

    /**
     * Moves to the next question or finishes the quiz
     */
    fun nextQuestion() {
        // Clear selected answer for next question
        _selectedAnswer.value = null

        // Check if there are more questions
        if (_currentQuestionIndex.intValue < questions.size - 1) {
            _currentQuestionIndex.intValue += 1
            // Start timer for the next question
            startTimer()
        } else {
            // Quiz is finished
            _quizFinished.value = true
            // Cancel timer when quiz is finished
            timerJob?.cancel()
        }
    }

    /**
     * Resets the quiz to start over with the current category
     */
    fun resetQuiz() {
        _currentQuestionIndex.intValue = 0
        _score.intValue = 0
        _selectedAnswer.value = null
        _quizFinished.value = false
        startTimer()
    }

    /**
     * Called when the ViewModel is being destroyed
     * Cancels the timer job to prevent memory leaks
     */
    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}


