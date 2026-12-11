package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.shape.RoundedCornerShape

private val ThattukadaDarkScheme = darkColorScheme(
    primary = ChaiAmber,
    onPrimary = TeakNight,
    primaryContainer = TeakCard,
    onPrimaryContainer = TungstenGlow,
    secondary = MangoCanopyLight,
    onSecondary = TeakNight,
    secondaryContainer = MangoLeafDark,
    onSecondaryContainer = CreamParchment,
    tertiary = TerracottaSpice,
    onTertiary = CreamParchment,
    background = TeakNight,
    onBackground = CreamParchment,
    surface = TeakDeep,
    onSurface = CreamParchment,
    surfaceVariant = TeakSurface,
    onSurfaceVariant = WarmMutedText,
    outline = TeakBorder
)

val ThattukadaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun ThattukadaTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = ThattukadaDarkScheme,
        typography = ThattukadaTypography,
        shapes = ThattukadaShapes,
        content = content
    )
}
