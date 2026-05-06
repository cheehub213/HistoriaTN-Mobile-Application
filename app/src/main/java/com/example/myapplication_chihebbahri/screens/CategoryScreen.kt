package com.example.myapplication_chihebbahri.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.myapplication_chihebbahri.data.*
import com.example.myapplication_chihebbahri.ui.theme.HistoriaTNTheme

@Composable
fun CategoryScreen(
    onCategorySelected: (String) -> Unit,
    onBackClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    
    // Category data
    val categories = listOf(
        CategoryInfo("Roman", "🏛️", RomanQuestions.questions.size),
        CategoryInfo("Islamic", "🕌", IslamicQuestions.questions.size),
        CategoryInfo("Punic", "⚔️", PunicQuestions.questions.size),
        CategoryInfo("Modern", "🎓", ModernQuestions.questions.size),
        CategoryInfo("Nature", "🌿", NatureQuestions.questions.size),
        CategoryInfo("Cities", "🏙️", CitiesQuestions.questions.size)
    )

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
                .padding(horizontal = 24.dp, vertical = 20.dp)
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = onBackClick,
                    modifier = Modifier.background(colorScheme.surfaceVariant, RoundedCornerShape(12.dp))
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back",
                        tint = colorScheme.onSurfaceVariant
                    )
                }
                
                Spacer(modifier = Modifier.width(16.dp))
                
                Column {
                    Text(
                        text = "Choose Realm",
                        style = TextStyle(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.Bold,
                            color = colorScheme.onBackground
                        )
                    )
                    Text(
                        text = "Explore Tunisian History",
                        style = TextStyle(
                            fontSize = 14.sp,
                            color = colorScheme.onBackground.copy(alpha = 0.6f)
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth(),
                contentPadding = PaddingValues(bottom = 24.dp)
            ) {
                items(categories.size) { index ->
                    val category = categories[index]
                    CategoryCard(
                        icon = category.icon,
                        title = category.name,
                        count = category.questionCount,
                        accent = getAccentForCategory(category.name),
                        onClick = { onCategorySelected(category.name) }
                    )
                }
            }
        }
    }
}

@Composable
private fun getAccentForCategory(name: String): Color {
    val colorScheme = MaterialTheme.colorScheme
    return when (name) {
        "Roman" -> colorScheme.primary
        "Islamic" -> colorScheme.secondary
        "Punic" -> colorScheme.tertiary
        "Modern" -> Color(0xFF9C27B0)
        "Nature" -> Color(0xFF4CAF50)
        "Cities" -> Color(0xFF00BCD4)
        else -> colorScheme.primary
    }
}

@Composable
private fun CategoryCard(
    icon: String,
    title: String,
    count: Int,
    accent: Color,
    onClick: () -> Unit
) {
    val colorScheme = MaterialTheme.colorScheme
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(if (isPressed) 0.97f else 1f, label = "")

    Card(
        onClick = onClick,
        interactionSource = interactionSource,
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer(scaleX = scale, scaleY = scale),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorScheme.surfaceVariant.copy(alpha = 0.5f)
        ),
        border = BorderStroke(1.dp, colorScheme.outline.copy(alpha = 0.1f))
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                modifier = Modifier.size(56.dp),
                shape = RoundedCornerShape(16.dp),
                color = accent.copy(alpha = 0.15f)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Text(text = icon, fontSize = 28.sp)
                }
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = TextStyle(
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = colorScheme.onSurfaceVariant
                    )
                )
                Text(
                    text = "$count Questions",
                    style = TextStyle(
                        fontSize = 14.sp,
                        color = colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                )
            }

            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = null,
                modifier = Modifier.graphicsLayer(rotationZ = 180f),
                tint = accent
            )
        }
    }
}

data class CategoryInfo(val name: String, val icon: String, val questionCount: Int)

@Preview(showBackground = true)
@Composable
fun CategoryScreenPreview() {
    HistoriaTNTheme(darkTheme = false) {
        CategoryScreen({}, {})
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryScreenDarkPreview() {
    HistoriaTNTheme(darkTheme = true) {
        CategoryScreen({}, {})
    }
}
