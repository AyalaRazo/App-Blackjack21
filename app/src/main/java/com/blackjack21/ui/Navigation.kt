package com.blackjack21.ui

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Game : Screen("game")
    object Score : Screen("score")
    object Instructions : Screen("instructions")
    object Settings : Screen("settings")
}
