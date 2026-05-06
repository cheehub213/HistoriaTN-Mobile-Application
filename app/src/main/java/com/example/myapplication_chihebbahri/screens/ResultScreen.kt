package com.example.myapplication_chihebbahri.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication_chihebbahri.viewmodel.QuizViewModel

@Composable
fun ResultScreen(
    onReturnToMenu: () -> Unit,
    onRestartQuiz: () -> Unit = {},
    viewModel: QuizViewModel
) {
    val score = viewModel.score.value
    val totalQuestions = viewModel.totalQuestions

    val percentage = if (totalQuestions > 0) {
        (score * 100) / totalQuestions
    } else {
        0
    }

    val colorScheme = MaterialTheme.colorScheme

    val (performanceMessage, messageColor) = when {
        percentage >= 90 -> "🏆 Heritage Master!" to Color(0xFF4CAF50)
        percentage >= 70 -> "🌍 Great Explorer!" to colorScheme.primary
        percentage >= 50 -> "👏 Good Effort!" to Color(0xFFFFC107)
        else -> "📚 Keep Discovering Tunisia!" to Color(0xFFFF9800)
    }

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
            ),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Quiz Complete! 🎉",
                style = TextStyle(
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold,
                    color = colorScheme.primary
                )
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Score Circle
            Surface(
                modifier = Modifier.size(180.dp),
                shape = CircleShape,
                color = colorScheme.primaryContainer.copy(alpha = 0.4f),
                border = androidx.compose.foundation.BorderStroke(4.dp, colorScheme.primary.copy(alpha = 0.5f))
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "$score",
                        style = TextStyle(
                            fontSize = 64.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onPrimaryContainer
                        )
                    )

                    Text(
                        text = "out of $totalQuestions",
                        style = TextStyle(
                            fontSize = 16.sp,
                            color = colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Percentage
            Text(
                text = "$percentage%",
                style = TextStyle(
                    fontSize = 48.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = colorScheme.primary
                )
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Performance message
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = messageColor.copy(alpha = 0.15f)
                )
            ) {
                Text(
                    text = performanceMessage,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = messageColor
                    ),
                    modifier = Modifier.padding(horizontal = 24.dp, vertical = 12.dp),
                    textAlign = TextAlign.Center
                )
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Restart button
            Button(
                onClick = {
                    viewModel.resetQuiz()
                    onRestartQuiz()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4CAF50),
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "🔄 Try Another Quiz",
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Return to menu button
            OutlinedButton(
                onClick = {
                    viewModel.resetQuiz()
                    onReturnToMenu()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(2.dp, colorScheme.primary)
            ) {
                Text(
                    text = "🏠 Return to Menu",
                    style = TextStyle(
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.primary
                    )
                )
            }
        }
    }
}
