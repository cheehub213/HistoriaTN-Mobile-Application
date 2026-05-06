package com.example.myapplication_chihebbahri.ui.theme

import android.app.Activity
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFFE6BE8A), // Lighter Sand Gold
    onPrimary = Color(0xFF3E2D13),
    primaryContainer = Color(0xFF5A452D),
    onPrimaryContainer = Color(0xFFF5E6D2),
    secondary = Color(0xFF7FB1E3), // Lighter Mediterranean Blue
    onSecondary = Color(0xFF00315D),
    secondaryContainer = Color(0xFF004882),
    onSecondaryContainer = Color(0xFFD1E4FF),
    tertiary = Color(0xFFA6D3B6), // Light Sage/Olive
    onTertiary = Color(0xFF123723),
    background = Color(0xFF121C2B), // Deep Dark Navy
    onBackground = Color(0xFFE0E2E7),
    surface = Color(0xFF1A2638),
    onSurface = Color(0xFFE0E2E7),
    surfaceVariant = Color(0xFF404856),
    onSurfaceVariant = Color(0xFFC1C7D1),
    outline = Color(0xFF8B919D),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFFD4A373), // Sand Gold
    onPrimary = Color.White,
    primaryContainer = Color(0xFFF5E6D2),
    onPrimaryContainer = Color(0xFF2A1B00),
    secondary = Color(0xFF0057B8), // Mediterranean Blue
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFD1E4FF),
    onSecondaryContainer = Color(0xFF001D36),
    tertiary = Color(0xFF5AAE7A), // Tunisian Green
    onTertiary = Color.White,
    background = Color(0xFFFDFBF6), // Soft Cream
    onBackground = Color(0xFF1A1C1E),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1A1C1E),
    surfaceVariant = Color(0xFFE0E2E7),
    onSurfaceVariant = Color(0xFF43474E),
    outline = Color(0xFF73777F),
    error = Color(0xFFBA1A1A),
    onError = Color.White
)

@Composable
fun HistoriaTNTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
