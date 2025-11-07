package com.example.baigiuaky.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    background = md_theme_light_background,
    surface = Color.White,
    onSurface = Color.Black
)

private val DarkColors = darkColorScheme(
    primary = md_theme_dark_primary,
    background = md_theme_dark_background,
    surface = Color.Black,
    onSurface = Color.White
)

@Composable
fun BaiGiuaKyTheme(
    darkTheme: Boolean = false,
    content: @Composable() () -> Unit
) {
    val colors = if (!darkTheme) LightColors else DarkColors

    MaterialTheme(
        colorScheme = colors,
        typography = Typography(),
        shapes = Shapes(),
        content = content
    )
}
