package com.ludinhhung.caromaster.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColors = darkColorScheme(
    primary = NeonBlue,
    onPrimary = Color(0xFF071324),
    secondary = RedOrange,
    onSecondary = Color.White,
    background = IndigoDeep,
    onBackground = Color.White,
    surface = IndigoSurface,
    onSurface = Color.White,
    surfaceVariant = IndigoMid,
    onSurfaceVariant = TextMutedDark,
    outline = IndigoCardBorder
)

private val LightColors = lightColorScheme(
    primary = LightBluePrimary,
    onPrimary = Color.White,
    secondary = RedOrange,
    onSecondary = Color.White,
    background = LightBgTop,
    onBackground = TextDark,
    surface = LightSurface,
    onSurface = TextDark,
    surfaceVariant = LightBgBottom,
    onSurfaceVariant = TextMutedLight,
    outline = LightBorder
)

@Composable
fun CaroMasterTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = CaroTypography,
        content = content
    )
}
