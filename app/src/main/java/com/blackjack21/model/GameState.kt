package com.blackjack21.model

enum class GameStatus {
    WAITING,
    PLAYER_TURN,
    DEALER_TURN,
    PLAYER_WIN,
    DEALER_WIN,
    PUSH,
    PLAYER_BUST,
    DEALER_BUST,
    BLACKJACK
}

data class GameState(
    val deck: Deck = Deck(),
    val playerHand: List<Card> = emptyList(),
    val dealerHand: List<Card> = emptyList(),
    val status: GameStatus = GameStatus.WAITING,
    val targetScore: Int = 21,
    val playerName: String = "Jugador"
) {
    val playerScore: Int get() = calculateHandValue(playerHand, targetScore)
    val dealerScore: Int get() = calculateHandValue(dealerHand, targetScore)
    val dealerVisibleScore: Int
        get() = calculateHandValue(dealerHand.filter { it.isFaceUp }, targetScore)
    val isGameOver: Boolean
        get() = status in listOf(
            GameStatus.PLAYER_WIN,
            GameStatus.DEALER_WIN,
            GameStatus.PUSH,
            GameStatus.PLAYER_BUST,
            GameStatus.DEALER_BUST,
            GameStatus.BLACKJACK
        )
}
