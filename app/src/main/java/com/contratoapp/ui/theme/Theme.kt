package com.contratoapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = WinePrimary,
    onPrimary = CardBackground,
    primaryContainer = WineLight,
    onPrimaryContainer = CardBackground,
    secondary = PurpleGrey80,
    onSecondary = CardBackground,
    secondaryContainer = PurpleGrey40,
    onSecondaryContainer = CardBackground,
    tertiary = Pink80,
    onTertiary = CardBackground,
    background = SurfaceLight,
    onBackground = TextPrimary,
    surface = CardBackground,
    onSurface = TextPrimary,
    surfaceVariant = DividerColor,
    onSurfaceVariant = TextSecondary
)

@Composable
fun ContratoAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
