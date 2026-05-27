package com.blackjack21

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.blackjack21.ui.Screen
import com.blackjack21.ui.screens.*
import com.blackjack21.ui.theme.BlackjackTheme
import com.blackjack21.ui.theme.ColorThemes
import com.blackjack21.ui.viewmodel.GameViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: GameViewModel = hiltViewModel()
            val settings by viewModel.settings.collectAsState()
            val gameState by viewModel.gameState.collectAsState()
            val results by viewModel.allResults.collectAsState(emptyList())
            val winCount by viewModel.winCount.collectAsState(0)
            val loseCount by viewModel.loseCount.collectAsState(0)
            val pushCount by viewModel.pushCount.collectAsState(0)

            val colorScheme = ColorThemes.fromString(settings.colorTheme)

            BlackjackTheme(colorScheme = colorScheme) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    val navController = rememberNavController()

                    NavHost(
                        navController = navController,
                        startDestination = Screen.Home.route
                    ) {
                        composable(Screen.Home.route) {
                            HomeScreen(
                                playerName = settings.playerName,
                                onPlayClick = {
                                    viewModel.startNewGame()
                                    navController.navigate(Screen.Game.route)
                                },
                                onScoreClick = { navController.navigate(Screen.Score.route) },
                                onInstructionsClick = { navController.navigate(Screen.Instructions.route) },
                                onSettingsClick = { navController.navigate(Screen.Settings.route) }
                            )
                        }

                        composable(Screen.Game.route) {
                            GameScreen(
                                gameState = gameState,
                                onHit = { viewModel.playerHit() },
                                onStand = { viewModel.playerStand() },
                                onNewGame = {
                                    viewModel.startNewGame()
                                },
                                onBack = {
                                    viewModel.resetGame()
                                    navController.popBackStack()
                                }
                            )
                        }

                        composable(Screen.Score.route) {
                            ScoreScreen(
                                results = results,
                                winCount = winCount,
                                loseCount = loseCount,
                                pushCount = pushCount,
                                onBack = { navController.popBackStack() },
                                onClearHistory = { viewModel.clearHistory() }
                            )
                        }

                        composable(Screen.Instructions.route) {
                            InstructionsScreen(
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(Screen.Settings.route) {
                            SettingsScreen(
                                settings = settings,
                                onBack = { navController.popBackStack() },
                                onSavePlayerName = { viewModel.savePlayerName(it) },
                                onSaveTargetScore = { viewModel.saveTargetScore(it) },
                                onSaveColorTheme = { viewModel.saveColorTheme(it) }
                            )
                        }
                    }
                }
            }
        }
    }
}
