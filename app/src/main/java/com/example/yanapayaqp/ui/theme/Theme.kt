package com.example.yanapayaqp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.yanapayaqp.data.ThemeMode

private val LightColors = lightColorScheme(
    primary = SillarBlue,
    onPrimary = SillarPaper,
    primaryContainer = SillarBlueLight,
    onPrimaryContainer = SillarBlueDark,
    secondary = Terracotta,
    onSecondary = SillarPaper,
    secondaryContainer = TerracottaLight,
    onSecondaryContainer = TerracottaDark,
    tertiary = Sol,
    onTertiary = SolDark,
    background = SillarPaper,
    onBackground = SillarInk,
    surface = SillarPaper,
    onSurface = SillarInk,
    surfaceVariant = SillarStone,
    onSurfaceVariant = SillarStoneDark,
    surfaceContainer = Color(0xFFF7F2E9),
    surfaceContainerHigh = Color(0xFFFEF9F1),
    outline = Color(0xFF7A776F),
    outlineVariant = Color(0xFFDCD4C6)
)

private val DarkColors = darkColorScheme(
    primary = SkyBlueSoft,
    onPrimary = SillarBlueDark,
    primaryContainer = SkyBlueContainer,
    onPrimaryContainer = SillarBlueLight,
    secondary = PeachSoft,
    onSecondary = TerracottaDark,
    secondaryContainer = PeachContainer,
    onSecondaryContainer = TerracottaLight,
    tertiary = Sol,
    onTertiary = SolDark,
    background = NightBackground,
    onBackground = NightInk,
    surface = NightSurface,
    onSurface = NightInk,
    surfaceVariant = NightSurfaceHigh,
    onSurfaceVariant = NightMuted,
    surfaceContainer = NightSurface,
    surfaceContainerHigh = NightSurfaceHigh,
    outline = Color(0xFF8E8F94),
    outlineVariant = Color(0xFF3A3D42)
)

private val YanapayShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(34.dp)
)

@Composable
fun YanapayTheme(
    themeMode: ThemeMode = ThemeMode.SYSTEM,
    content: @Composable () -> Unit
) {
    val dark = when (themeMode) {
        ThemeMode.LIGHT -> false
        ThemeMode.DARK -> true
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    MaterialTheme(
        colorScheme = if (dark) DarkColors else LightColors,
        typography = YanapayTypography,
        shapes = YanapayShapes,
        content = content
    )
}
