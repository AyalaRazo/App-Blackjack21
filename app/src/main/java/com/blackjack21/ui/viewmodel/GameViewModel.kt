package com.blackjack21.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.blackjack21.data.SettingsRepository
import com.blackjack21.data.repository.GameRepository
import com.blackjack21.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class GameViewModel @Inject constructor(
    private val gameRepository: GameRepository,
    private val settingsRepository: SettingsRepository
) : ViewModel() {

    private val _gameState = MutableStateFlow(GameState())
    val gameState: StateFlow<GameState> = _gameState.asStateFlow()

    private val _settings = settingsRepository.settingsFlow
        .stateIn(viewModelScope, SharingStarted.Eagerly, com.blackjack21.data.AppSettings())
    val settings = _settings

    val allResults = gameRepository.allResults
    val winCount = gameRepository.winCount
    val loseCount = gameRepository.loseCount
    val pushCount = gameRepository.pushCount

    fun startNewGame() {
        val currentSettings = _settings.value
        val deck = Deck()
        val playerHand = mutableListOf<Card>()
        val dealerHand = mutableListOf<Card>()

        playerHand.add(deck.drawCard()!!)
        dealerHand.add(deck.drawCard()!!.copy(isFaceUp = false))
        playerHand.add(deck.drawCard()!!)
        dealerHand.add(deck.drawCard()!!)

        val initialState = GameState(
            deck = deck,
            playerHand = playerHand,
            dealerHand = dealerHand,
            status = GameStatus.PLAYER_TURN,
            targetScore = currentSettings.targetScore,
            playerName = currentSettings.playerName
        )

        if (isBlackjack(playerHand, currentSettings.targetScore)) {
            val revealedDealerHand = dealerHand.map { it.copy(isFaceUp = true) }
            val dealerScore = calculateHandValue(revealedDealerHand, currentSettings.targetScore)
            val playerScore = calculateHandValue(playerHand, currentSettings.targetScore)

            val finalStatus = if (isBlackjack(revealedDealerHand, currentSettings.targetScore))
                GameStatus.PUSH else GameStatus.BLACKJACK

            _gameState.value = initialState.copy(
                dealerHand = revealedDealerHand,
                status = finalStatus
            )
            saveResult(finalStatus, playerScore, dealerScore, playerHand, revealedDealerHand)
        } else {
            _gameState.value = initialState
        }
    }

    fun playerHit() {
        val state = _gameState.value
        if (state.status != GameStatus.PLAYER_TURN) return

        val newCard = state.deck.drawCard() ?: return
        val newHand = state.playerHand + newCard
        val score = calculateHandValue(newHand, state.targetScore)

        val newStatus = when {
            score > state.targetScore -> GameStatus.PLAYER_BUST
            else -> GameStatus.PLAYER_TURN
        }

        _gameState.value = state.copy(playerHand = newHand, status = newStatus)

        if (newStatus == GameStatus.PLAYER_BUST) {
            revealDealerAndFinish(GameStatus.PLAYER_BUST)
        }
    }

    fun playerStand() {
        val state = _gameState.value
        if (state.status != GameStatus.PLAYER_TURN) return

        val revealedDealerHand = state.dealerHand.map { it.copy(isFaceUp = true) }
        _gameState.value = state.copy(
            dealerHand = revealedDealerHand,
            status = GameStatus.DEALER_TURN
        )

        dealerPlay()
    }

    private fun dealerPlay() {
        viewModelScope.launch {
            var currentState = _gameState.value
            var dealerHand = currentState.dealerHand.toMutableList()
            val target = currentState.targetScore

            val dealerThreshold = target - 4
            while (calculateHandValue(dealerHand, target) < dealerThreshold) {
                delay(800)
                val newCard = currentState.deck.drawCard() ?: break
                dealerHand.add(newCard)
                _gameState.value = currentState.copy(dealerHand = dealerHand.toList())
                currentState = _gameState.value
            }

            delay(500)
            val dealerScore = calculateHandValue(dealerHand, target)
            val playerScore = currentState.playerScore

            val finalStatus = when {
                dealerScore > target -> GameStatus.DEALER_BUST
                dealerScore == playerScore -> GameStatus.PUSH
                playerScore > target -> GameStatus.DEALER_WIN
                dealerScore > playerScore -> GameStatus.DEALER_WIN
                else -> GameStatus.PLAYER_WIN
            }

            _gameState.value = currentState.copy(status = finalStatus)
            saveResult(finalStatus, playerScore, dealerScore, currentState.playerHand, dealerHand)
        }
    }

    private fun revealDealerAndFinish(status: GameStatus) {
        val state = _gameState.value
        val revealedDealerHand = state.dealerHand.map { it.copy(isFaceUp = true) }
        _gameState.value = state.copy(dealerHand = revealedDealerHand, status = status)
        saveResult(status, state.playerScore, calculateHandValue(revealedDealerHand, state.targetScore),
            state.playerHand, revealedDealerHand)
    }

    private fun saveResult(
        status: GameStatus,
        playerScore: Int,
        dealerScore: Int,
        playerHand: List<Card>,
        dealerHand: List<Card>
    ) {
        viewModelScope.launch {
            gameRepository.saveGameResult(
                playerName = _settings.value.playerName,
                playerCards = playerHand,
                dealerCards = dealerHand,
                playerScore = playerScore,
                dealerScore = dealerScore,
                status = status,
                targetScore = _settings.value.targetScore
            )
        }
    }

    fun resetGame() {
        _gameState.value = GameState()
    }

    fun savePlayerName(name: String) {
        viewModelScope.launch { settingsRepository.savePlayerName(name) }
    }

    fun saveTargetScore(score: Int) {
        viewModelScope.launch { settingsRepository.saveTargetScore(score) }
    }

    fun saveColorTheme(theme: String) {
        viewModelScope.launch { settingsRepository.saveColorTheme(theme) }
    }

    fun clearHistory() {
        viewModelScope.launch { gameRepository.clearHistory() }
    }
}
