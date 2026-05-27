package com.blackjack21.data.repository

import com.blackjack21.data.dao.GameResultDao
import com.blackjack21.data.entities.GameResultEntity
import com.blackjack21.model.Card
import com.blackjack21.model.GameStatus
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

data class CardDto(val rank: String, val suit: String)

@Singleton
class GameRepository @Inject constructor(
    private val dao: GameResultDao
) {
    private val gson = Gson()

    val allResults: Flow<List<GameResultEntity>> = dao.getAllResults()
    val winCount: Flow<Int> = dao.getWinCount()
    val loseCount: Flow<Int> = dao.getLoseCount()
    val pushCount: Flow<Int> = dao.getPushCount()

    suspend fun saveGameResult(
        playerName: String,
        playerCards: List<Card>,
        dealerCards: List<Card>,
        playerScore: Int,
        dealerScore: Int,
        status: GameStatus,
        targetScore: Int
    ) {
        val result = when (status) {
            GameStatus.PLAYER_WIN, GameStatus.DEALER_BUST, GameStatus.BLACKJACK -> "WIN"
            GameStatus.DEALER_WIN, GameStatus.PLAYER_BUST -> "LOSE"
            GameStatus.PUSH -> "PUSH"
            else -> return
        }

        val playerCardsJson = gson.toJson(playerCards.map { CardDto(it.rank.name, it.suit.name) })
        val dealerCardsJson = gson.toJson(dealerCards.map { CardDto(it.rank.name, it.suit.name) })

        dao.insertResult(
            GameResultEntity(
                playerName = playerName,
                playerScore = playerScore,
                dealerScore = dealerScore,
                result = result,
                playerCards = playerCardsJson,
                dealerCards = dealerCardsJson,
                targetScore = targetScore
            )
        )
    }

    suspend fun clearHistory() = dao.clearAll()
}
