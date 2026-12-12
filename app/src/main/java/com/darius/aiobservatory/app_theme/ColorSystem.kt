package com.darius.aiobservatory.app_theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** Raw palette. Never reference these directly from UI; use semantic tokens. */
internal object Palette {
    val Indigo10 = Color(0xFF0E1033)
    val Indigo20 = Color(0xFF1F2366)
    val Indigo40 = Color(0xFF3F46B8)
    val Indigo80 = Color(0xFFBEC2FF)
    val Indigo90 = Color(0xFFE0E0FF)

    val Teal40 = Color(0xFF006A6A)
    val Teal80 = Color(0xFF4CDADA)

    val Amber40 = Color(0xFF8A5100)
    val Amber80 = Color(0xFFFFB86E)

    val Green40 = Color(0xFF2E7D32)
    val Green80 = Color(0xFF8BD68F)

    val Red40 = Color(0xFFBA1A1A)
    val Red80 = Color(0xFFFFB4AB)

    val Neutral10 = Color(0xFF1B1B21)
    val Neutral20 = Color(0xFF303036)
    val Neutral90 = Color(0xFFE4E1E9)
    val Neutral95 = Color(0xFFF3EFF7)
    val Neutral99 = Color(0xFFFFFBFF)
}

/** App-specific semantic colors that Material's [ColorScheme] does not cover. */
@Immutable
data class ExtendedColors(
    val success: Color,
    val onSuccess: Color,
    val warning: Color,
    val onWarning: Color
)

internal val LightColorScheme: ColorScheme = lightColorScheme(
    primary = Palette.Indigo40,
    onPrimary = Color.White,
    primaryContainer = Palette.Indigo90,
    onPrimaryContainer = Palette.Indigo10,
    secondary = Palette.Teal40,
    onSecondary = Color.White,
    tertiary = Palette.Amber40,
    onTertiary = Color.White,
    error = Palette.Red40,
    onError = Color.White,
    background = Palette.Neutral99,
    onBackground = Palette.Neutral10,
    surface = Palette.Neutral99,
    onSurface = Palette.Neutral10,
    surfaceVariant = Palette.Neutral95
)

internal val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = Palette.Indigo80,
    onPrimary = Palette.Indigo20,
    primaryContainer = Palette.Indigo40,
    onPrimaryContainer = Palette.Indigo90,
    secondary = Palette.Teal80,
    onSecondary = Palette.Neutral10,
    tertiary = Palette.Amber80,
    onTertiary = Palette.Neutral10,
    error = Palette.Red80,
    onError = Palette.Neutral10,
    background = Palette.Neutral10,
    onBackground = Palette.Neutral90,
    surface = Palette.Neutral10,
    onSurface = Palette.Neutral90,
    surfaceVariant = Palette.Neutral20
)

internal val LightExtendedColors = ExtendedColors(
    success = Palette.Green40,
    onSuccess = Color.White,
    warning = Palette.Amber40,
    onWarning = Color.White
)

internal val DarkExtendedColors = ExtendedColors(
    success = Palette.Green80,
    onSuccess = Palette.Neutral10,
    warning = Palette.Amber80,
    onWarning = Palette.Neutral10
)
