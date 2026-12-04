package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val CinemoraDarkColorScheme = darkColorScheme(
    primary = CinemoraRed,
    onPrimary = CinemoraTextPrimary,
    primaryContainer = CinemoraRedDark,
    onPrimaryContainer = CinemoraTextPrimary,
    secondary = CinemoraPurple,
    onSecondary = CinemoraTextPrimary,
    secondaryContainer = CinemoraPurpleDeep,
    onSecondaryContainer = CinemoraPurpleBright,
    tertiary = CinemoraGold,
    onTertiary = CinemoraBlack,
    background = CinemoraBlack,
    onBackground = CinemoraTextPrimary,
    surface = CinemoraSurface,
    onSurface = CinemoraTextPrimary,
    surfaceVariant = CinemoraSurfaceElevated,
    onSurfaceVariant = CinemoraTextSecondary,
    outline = CinemoraOutline,
    outlineVariant = CinemoraSurfaceHighlight,
    error = CinemoraRedBright,
    onError = CinemoraTextPrimary
)

val CinemoraShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun CinemoraTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CinemoraDarkColorScheme,
        typography = CinemoraTypography,
        shapes = CinemoraShapes,
        content = content
    )
}
