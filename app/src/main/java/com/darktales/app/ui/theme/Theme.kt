package com.darktales.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider

@Composable
fun DarkTalesTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val palette = if (darkTheme) DarkTalesPalette() else LightPalette
    val scheme = if (darkTheme) darkColorScheme(
        primary = palette.accent,
        secondary = palette.accentBright,
        background = palette.bg,
        surface = palette.surface,
        onBackground = palette.textPrimary,
        onSurface = palette.textPrimary
    ) else lightColorScheme(
        primary = palette.accent,
        secondary = palette.accentBright,
        background = palette.bg,
        surface = palette.surface,
        onBackground = palette.textPrimary,
        onSurface = palette.textPrimary
    )
    CompositionLocalProvider(LocalDarkTales provides palette) {
        MaterialTheme(
            colorScheme = scheme,
            typography = AppTypography,
            content = content
        )
    }
}
