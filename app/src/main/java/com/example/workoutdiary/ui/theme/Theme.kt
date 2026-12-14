package com.example.workoutdiary.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

// Набор цветов для светлой темы
private val LightColors = lightColorScheme(
    primary = Purple,
    onPrimary = SurfaceLight,
    primaryContainer = PurpleLight,
    onPrimaryContainer = Purple,
    secondary = Orange,
    background = BackgroundLight,
    surface = SurfaceLight,
    onBackground = TextDark,
    onSurface = TextDark
)

// Набор цветов для тёмной темы
private val DarkColors = darkColorScheme(
    primary = PurpleDark,
    onPrimary = BackgroundDark,
    primaryContainer = PurpleDarkContainer,
    onPrimaryContainer = PurpleDark,
    secondary = Orange,
    background = BackgroundDark,
    surface = SurfaceDark,
    onBackground = TextLight,
    onSurface = TextLight
)

// Тема приложения: оборачиваем в неё весь интерфейс
@Composable
fun WorkoutDiaryTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (isSystemInDarkTheme()) DarkColors else LightColors,
        typography = AppTypography,
        shapes = AppShapes,
        content = content
    )
}