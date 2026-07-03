package com.altarih.simulator.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val ParchmentColorScheme = lightColorScheme(
    primary = BrownDark,
    secondary = Gold,
    tertiary = BrownMedium,
    background = ParchmentBackground,
    surface = ParchmentCard,
    onPrimary = ParchmentBackground,
    onSecondary = TextDark,
    onBackground = TextDark,
    onSurface = TextDark
)

@Composable
fun TarihSimulatoruTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ParchmentColorScheme,
        typography = Typography,
        content = content
    )
}
