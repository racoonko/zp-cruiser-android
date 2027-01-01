package com.racoonko.zpcruiser.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LakeBlue = Color(0xFF0B6E8A)
private val DeepLake = Color(0xFF084E63)
private val Sand = Color(0xFFF7F1E3)
private val Ink = Color(0xFF1C2B33)

private val BeachColorScheme = lightColorScheme(
    primary = LakeBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD3EEF5),
    onPrimaryContainer = DeepLake,
    secondary = Color(0xFFC9842A),
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFFFE2B8),
    onSecondaryContainer = Color(0xFF4A2E08),
    background = Sand,
    onBackground = Ink,
    surface = Color.White,
    onSurface = Ink,
    surfaceVariant = Color(0xFFE7F3F6),
    onSurfaceVariant = Color(0xFF3D525C),
    error = Color(0xFFB3261E),
    onError = Color.White,
)

@Composable
fun ZlatePieskyTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = BeachColorScheme,
        content = content,
    )
}
