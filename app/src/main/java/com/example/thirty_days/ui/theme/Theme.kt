package com.example.thirty_days.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// 🎨 Jeu de couleurs pour le mode sombre
private val DarkColorScheme = darkColorScheme(
    primary = Rose40,
    secondary = Lavande40,
    tertiary = Menthe40
)

// 🎨 Jeu de couleurs pour le mode clair
private val LightColorScheme = lightColorScheme(
    primary = Rose80,
    secondary = Lavande80,
    tertiary = Menthe80
)

@Composable
fun ThirtyDaysTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
