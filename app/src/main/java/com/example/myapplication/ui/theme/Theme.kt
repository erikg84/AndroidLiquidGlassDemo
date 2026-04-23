package com.example.myapplication.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val WWLightColorScheme = lightColorScheme(
    primary = WW.Primary,
    onPrimary = Color.White,
    primaryContainer = WW.PrimarySoft,
    onPrimaryContainer = Color.White,
    secondary = WW.Muted,
    onSecondary = Color.White,
    background = WW.Bg,
    onBackground = WW.Ink,
    surface = WW.Paper,
    onSurface = WW.Ink,
    surfaceVariant = WW.Bg,
    onSurfaceVariant = WW.InkSoft,
    outline = WW.Line,
    outlineVariant = WW.Line,
    tertiary = WW.Sale,
    onTertiary = Color.White,
)

private val WWDarkColorScheme = darkColorScheme(
    primary = WW.PrimarySoft,
    onPrimary = Color.White,
    primaryContainer = WW.Primary,
    onPrimaryContainer = Color.White,
    secondary = Color(0xFF9E918A),
    onSecondary = Color.White,
    background = Color(0xFF1A1614),
    onBackground = Color(0xFFE8E0D4),
    surface = Color(0xFF2A2420),
    onSurface = Color(0xFFE8E0D4),
    surfaceVariant = Color(0xFF1A1614),
    onSurfaceVariant = Color(0xFFB0A59C),
    outline = Color(0x33E8E0D4),
    outlineVariant = Color(0x1AE8E0D4),
    tertiary = Color(0xFF6BAF6D),
    onTertiary = Color.White,
)

@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) WWDarkColorScheme else WWLightColorScheme,
        typography = Typography,
        content = content,
    )
}
