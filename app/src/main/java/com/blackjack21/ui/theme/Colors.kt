package com.blackjack21.ui.theme

import androidx.compose.ui.graphics.Color

val CasinoRed = Color(0xFFCC0000)
val CasinoRedDark = Color(0xFF8B0000)
val CasinoRedLight = Color(0xFFFF3333)
val CasinoBlack = Color(0xFF0D0D0D)
val CasinoBlackSurface = Color(0xFF1A1A1A)
val CasinoBlackCard = Color(0xFF242424)
val CasinoGold = Color(0xFFD4AF37)
val CasinoWhite = Color(0xFFF5F0E8)
val CasinoGray = Color(0xFF888888)

val LuxuryGold = Color(0xFFD4AF37)
val LuxuryGoldLight = Color(0xFFFFD700)
val LuxuryGoldDark = Color(0xFF8B7A2E)
val LuxuryBlack = Color(0xFF0A0A0A)
val LuxuryBlackSurface = Color(0xFF151515)

val TableGreen = Color(0xFF1B5E20)
val TableGreenLight = Color(0xFF2E7D32)
val TableGreenDark = Color(0xFF0A3D0A)
val TableBlack = Color(0xFF101010)
val TableBlackSurface = Color(0xFF1C1C1C)

val CardWhite = Color(0xFFFFFAF0)
val CardRed = Color(0xFFCC0000)
val CardBlack = Color(0xFF1A1A1A)
val CardBack = Color(0xFF1A237E)
val CardBackPattern = Color(0xFF283593)

data class AppColorScheme(
    val primary: Color,
    val primaryDark: Color,
    val primaryLight: Color,
    val background: Color,
    val surface: Color,
    val cardSurface: Color,
    val onPrimary: Color = Color.White,
    val onBackground: Color = Color.White,
    val accent: Color = CasinoGold
)

object ColorThemes {
    val RED_BLACK = AppColorScheme(
        primary = CasinoRed,
        primaryDark = CasinoRedDark,
        primaryLight = CasinoRedLight,
        background = CasinoBlack,
        surface = CasinoBlackSurface,
        cardSurface = CasinoBlackCard,
        accent = CasinoGold
    )

    val GOLD_BLACK = AppColorScheme(
        primary = LuxuryGold,
        primaryDark = LuxuryGoldDark,
        primaryLight = LuxuryGoldLight,
        background = LuxuryBlack,
        surface = LuxuryBlackSurface,
        cardSurface = Color(0xFF1F1F1F),
        onPrimary = Color.Black,
        accent = Color(0xFFFFFFFF)
    )

    val GREEN_BLACK = AppColorScheme(
        primary = TableGreen,
        primaryDark = TableGreenDark,
        primaryLight = TableGreenLight,
        background = TableBlack,
        surface = TableBlackSurface,
        cardSurface = Color(0xFF1A2A1A),
        accent = CasinoGold
    )

    fun fromString(name: String): AppColorScheme = when (name) {
        "GOLD_BLACK" -> GOLD_BLACK
        "GREEN_BLACK" -> GREEN_BLACK
        else -> RED_BLACK
    }
}
