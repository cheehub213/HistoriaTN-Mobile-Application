package com.example.myapplication_chihebbahri.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.myapplication_chihebbahri.viewmodel.QuizViewModel

@Composable
fun QuizScreen(
    viewModel: QuizViewModel,
    category: String = "Roman",
    difficulty: String = "Medium",
    onQuizComplete: () -> Unit,
    onBackClick: () -> Unit
) {
    // Initialize quiz with selected category when screen loads
    androidx.compose.runtime.LaunchedEffect(category) {
        viewModel.initializeQuiz(category)
    }

    val currentQuestion = viewModel.currentQuestion
    val selectedAnswer = viewModel.selectedAnswer.value
    val quizFinished = viewModel.quizFinished.value
    val currentIndex = viewModel.currentQuestionIndex.value
    val score = viewModel.score.value
    val totalQuestions = viewModel.totalQuestions
    val progressPercentage = viewModel.progressPercentage
    val timer = viewModel.timer.value

    if (quizFinished) {
        onQuizComplete()
        return
    }

    if (currentQuestion == null) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator()
        }
        return
    }

    // Show answer feedback overlay when answer is selected
    if (selectedAnswer != null) {
        AnswerFeedbackOverlay(
            isCorrect = selectedAnswer == currentQuestion.correctAnswer,
            correctAnswer = currentQuestion.correctAnswer,
            funFact = currentQuestion.funFact,
            onNextQuestion = {
                viewModel.nextQuestion()
            },
            isLastQuestion = currentIndex + 1 >= totalQuestions
        )
    }

    val colorScheme = MaterialTheme.colorScheme

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        colorScheme.background,
                        colorScheme.surface
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            // Header
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onBackClick) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = colorScheme.onBackground
                    )
                }

                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Question ${currentIndex + 1}/$totalQuestions",
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.primary
                        )
                    )

                    Text(
                        text = "Score: $score",
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = colorScheme.onBackground.copy(alpha = 0.7f)
                        )
                    )
                }

                // Timer
                Box(
                    modifier = Modifier
                        .background(
                            colorScheme.primaryContainer,
                            shape = RoundedCornerShape(12.dp)
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "⏱️ ${timer}s",
                        style = TextStyle(
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (timer <= 5) colorScheme.error else colorScheme.onPrimaryContainer
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Progress bar
            LinearProgressIndicator(
                progress = { progressPercentage / 100f },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp),
                color = colorScheme.primary,
                trackColor = colorScheme.primary.copy(alpha = 0.1f),
                strokeCap = androidx.compose.ui.graphics.StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(16.dp))

            // SCROLLABLE CONTENT
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Image Card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(220.dp),
                    shape = RoundedCornerShape(20.dp),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
                ) {
                    Image(
                        painter = painterResource(id = currentQuestion.imageRes),
                        contentDescription = "Question Image",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = androidx.compose.ui.layout.ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Question text
                Text(
                    text = currentQuestion.questionText,
                    style = TextStyle(
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onBackground,
                        textAlign = TextAlign.Center
                    )
                )

                Spacer(modifier = Modifier.height(12.dp))

                // Difficulty Tag
                Surface(
                    color = colorScheme.secondaryContainer,
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = "Difficulty: ${currentQuestion.difficulty}",
                        style = TextStyle(
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorScheme.onSecondaryContainer
                        ),
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // Options
                currentQuestion.options.forEach { option ->
                    val isSelected = selectedAnswer == option
                    val isCorrect = option == currentQuestion.correctAnswer

                    Button(
                        onClick = {
                            if (selectedAnswer == null) {
                                viewModel.selectAnswer(option)
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .height(56.dp),
                        enabled = selectedAnswer == null,
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = when {
                                selectedAnswer != null && isCorrect -> Color(0xFF4CAF50)
                                isSelected -> colorScheme.error
                                else -> colorScheme.surfaceVariant
                            },
                            contentColor = when {
                                selectedAnswer != null && (isCorrect || isSelected) -> Color.White
                                else -> colorScheme.onSurfaceVariant
                            },
                            disabledContainerColor = when {
                                isCorrect -> Color(0xFF4CAF50)
                                isSelected -> colorScheme.error
                                else -> colorScheme.surfaceVariant.copy(alpha = 0.5f)
                            },
                            disabledContentColor = when {
                                isCorrect || isSelected -> Color.White
                                else -> colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                            }
                        ),
                        elevation = ButtonDefaults.buttonElevation(defaultElevation = 2.dp)
                    ) {
                        Text(
                            text = option,
                            style = TextStyle(
                                fontSize = 16.sp,
                                fontWeight = FontWeight.Medium
                            ),
                            textAlign = TextAlign.Center
                        )
                    }
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }
}

@Composable
private fun AnswerFeedbackOverlay(
    isCorrect: Boolean,
    correctAnswer: String,
    funFact: String,
    onNextQuestion: () -> Unit,
    isLastQuestion: Boolean
) {
    val colorScheme = MaterialTheme.colorScheme
    Dialog(
        onDismissRequest = {},
        properties = DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false
        )
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(28.dp),
            colors = CardDefaults.cardColors(
                containerColor = colorScheme.surface
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 10.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icon Header
                Surface(
                    modifier = Modifier.size(64.dp),
                    shape = RoundedCornerShape(32.dp),
                    color = if (isCorrect) Color(0xFF4CAF50).copy(alpha = 0.2f) else colorScheme.errorContainer
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = if (isCorrect) "✓" else "✗",
                            style = TextStyle(
                                fontSize = 32.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (isCorrect) Color(0xFF4CAF50) else colorScheme.onErrorContainer
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = if (isCorrect) "Correct!" else "Not quite",
                    style = TextStyle(
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onSurface
                    )
                )

                if (!isCorrect) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Correct answer: $correctAnswer",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = colorScheme.primary
                        ),
                        textAlign = TextAlign.Center
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // Fun Fact Section
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    color = colorScheme.secondaryContainer.copy(alpha = 0.5f)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(text = "💡", fontSize = 18.sp)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = "Did you know?",
                                style = TextStyle(
                                    fontSize = 14.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = colorScheme.onSecondaryContainer
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = funFact,
                            style = TextStyle(
                                fontSize = 14.sp,
                                color = colorScheme.onSecondaryContainer,
                                lineHeight = 20.sp
                            )
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = colorScheme.primary
                    ),
                    shape = RoundedCornerShape(26.dp)
                ) {
                    Text(
                        text = if (isLastQuestion) "View Results" else "Next Question",
                        style = TextStyle(
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }
        }
    }
}
