package com.blackjack21.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

val LocalAppColors = compositionLocalOf { ColorThemes.RED_BLACK }

@Composable
fun BlackjackTheme(
    colorScheme: AppColorScheme = ColorThemes.RED_BLACK,
    content: @Composable () -> Unit
) {
    val materialColors = darkColorScheme(
        primary = colorScheme.primary,
        onPrimary = colorScheme.onPrimary,
        background = colorScheme.background,
        surface = colorScheme.surface,
        onBackground = colorScheme.onBackground,
        onSurface = Color.White,
        secondary = colorScheme.accent,
        onSecondary = Color.Black,
        error = Color(0xFFFF5252)
    )

    CompositionLocalProvider(LocalAppColors provides colorScheme) {
        MaterialTheme(
            colorScheme = materialColors,
            content = content
        )
    }
}
