package com.darius.aiobservatory.app_theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** Raw monochrome black-and-white palette. Never reference directly from UI; use semantic tokens. */
internal object Palette {
    // Neutral grayscale ramp (true achromatic)
    val Black = Color(0xFF000000)
    val Gray05 = Color(0xFF0D0D0D)
    val Gray07 = Color(0xFF111111)
    val Gray08 = Color(0xFF141414)
    val Gray10 = Color(0xFF1A1A1A)
    val Gray14 = Color(0xFF242424)
    val Gray17 = Color(0xFF2C2C2C)
    val Gray18 = Color(0xFF2E2E2E)
    val Gray20 = Color(0xFF333333)
    val Gray30 = Color(0xFF4D4D4D)
    val Gray36 = Color(0xFF5C5C5C)
    val Gray43 = Color(0xFF6E6E6E)
    val Gray46 = Color(0xFF757575)
    val Gray64 = Color(0xFFA3A3A3)
    val Gray74 = Color(0xFFBDBDBD)
    val Gray85 = Color(0xFFD9D9D9)
    val Gray88 = Color(0xFFE0E0E0)
    val Gray90 = Color(0xFFE6E6E6)
    val Gray91 = Color(0xFFE8E8E8)
    val Gray92 = Color(0xFFEAEAEA)
    val Gray95 = Color(0xFFF2F2F2)
    val Gray96 = Color(0xFFF5F5F5)
    val Gray97 = Color(0xFFF7F7F7)
    val White = Color(0xFFFFFFFF)

    // Semantic error
    val Red10 = Color(0xFF410002)
    val Red20 = Color(0xFF690005)
    val Red30 = Color(0xFF93000A)
    val Red40 = Color(0xFFBA1A1A)
    val Red80 = Color(0xFFFFB4AB)
    val Red90 = Color(0xFFFFDAD6)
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
    primary = Palette.Gray07,
    onPrimary = Palette.White,
    primaryContainer = Palette.Gray90,
    onPrimaryContainer = Palette.Gray07,
    secondary = Palette.Gray18,
    onSecondary = Palette.White,
    secondaryContainer = Palette.Gray91,
    onSecondaryContainer = Palette.Gray07,
    tertiary = Palette.Gray30,
    onTertiary = Palette.White,
    tertiaryContainer = Palette.Gray92,
    onTertiaryContainer = Palette.Gray10,
    error = Palette.Red40,
    onError = Palette.White,
    errorContainer = Palette.Red90,
    onErrorContainer = Palette.Red10,
    background = Palette.White,
    onBackground = Palette.Gray07,
    surface = Palette.White,
    onSurface = Palette.Gray07,
    surfaceVariant = Palette.Gray88,
    onSurfaceVariant = Palette.Gray36,
    surfaceContainerLowest = Palette.White,
    surfaceContainerLow = Palette.Gray97,
    surfaceContainer = Palette.Gray95,
    surfaceContainerHigh = Palette.Gray92,
    surfaceContainerHighest = Palette.Gray88,
    outline = Palette.Gray46,
    outlineVariant = Palette.Gray85
)

internal val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = Palette.White,
    onPrimary = Palette.Gray07,
    primaryContainer = Palette.Gray17,
    onPrimaryContainer = Palette.White,
    secondary = Palette.Gray88,
    onSecondary = Palette.Gray07,
    secondaryContainer = Palette.Gray18,
    onSecondaryContainer = Palette.White,
    tertiary = Palette.Gray74,
    onTertiary = Palette.Gray07,
    tertiaryContainer = Palette.Gray20,
    onTertiaryContainer = Palette.Gray95,
    error = Palette.Red80,
    onError = Palette.Red20,
    errorContainer = Palette.Red30,
    onErrorContainer = Palette.Red90,
    background = Palette.Gray05,
    onBackground = Palette.Gray96,
    surface = Palette.Gray05,
    onSurface = Palette.Gray96,
    surfaceVariant = Palette.Gray18,
    onSurfaceVariant = Palette.Gray64,
    surfaceContainerLowest = Palette.Black,
    surfaceContainerLow = Palette.Gray08,
    surfaceContainer = Palette.Gray10,
    surfaceContainerHigh = Palette.Gray14,
    surfaceContainerHighest = Palette.Gray18,
    outline = Palette.Gray43,
    outlineVariant = Palette.Gray20
)

internal val LightExtendedColors = ExtendedColors(
    success = Palette.Gray07,
    onSuccess = Palette.White,
    warning = Palette.Gray30,
    onWarning = Palette.White
)

internal val DarkExtendedColors = ExtendedColors(
    success = Palette.White,
    onSuccess = Palette.Gray07,
    warning = Palette.Gray74,
    onWarning = Palette.Gray07
)
