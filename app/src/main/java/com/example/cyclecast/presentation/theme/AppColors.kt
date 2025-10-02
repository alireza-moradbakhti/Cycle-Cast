package com.example.cyclecast.presentation.theme

import androidx.compose.ui.graphics.Color

data class AppColors(
    val error : Color,
    val blackShades : BlackShades,
    val whiteShades : WhiteShades,
    val primaryColors : PrimaryColors
)


data class BlackShades(
    val blackShade1 : Color,
    val blackShade2 : Color,
    val blackShade3 : Color,
    val blackShade4 : Color,
    val blackShade5 : Color,
    val blackShade6 : Color,
    val blackShade7 : Color,
    val blackShade8 : Color,
    val blackShade9 : Color,
    val blackShade10 : Color
)

data class WhiteShades(
    val whiteShade1 : Color,
    val whiteShade2 : Color,
    val whiteShade3 : Color,
    val whiteShade4 : Color,
    val whiteShade5 : Color,
    val whiteShade6 : Color,
    val whiteShade7 : Color,
    val whiteShade8 : Color,
    val whiteShade9 : Color,
    val whiteShade10 : Color
)

data class PrimaryColors(
    val greenPrimary : Color,
    val yellowPrimary : Color,
    val redPrimary : Color,
    val bluePrimary : Color,
    val purplePrimary : Color,
    val orangePrimary : Color,
    val pinkPrimary : Color
)
