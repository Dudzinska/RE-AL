package com.real.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val RealGreen = Color(0xFF2E6F5E)
val RealGreenLight = Color(0xFFD3EBDF)
val RealAmber = Color(0xFFE9A23B)
val RealAmberLight = Color(0xFFFDF0D9)
val RealBackground = Color(0xFFF5F8F5)
val RealSurface = Color(0xFFFFFFFF)
val RealTextDark = Color(0xFF1C2B26)
val RealTextMuted = Color(0xFF5F716A)

private val RealColors = lightColorScheme(
    primary = RealGreen,
    onPrimary = Color.White,
    primaryContainer = RealGreenLight,
    onPrimaryContainer = RealTextDark,
    secondary = RealAmber,
    onSecondary = Color(0xFF3A2600),
    secondaryContainer = RealAmberLight,
    onSecondaryContainer = RealTextDark,
    background = RealBackground,
    onBackground = RealTextDark,
    surface = RealSurface,
    onSurface = RealTextDark,
    surfaceVariant = Color(0xFFE7EFEA),
    onSurfaceVariant = RealTextMuted,
)

@Composable
fun RealTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = RealColors,
        content = content,
    )
}
