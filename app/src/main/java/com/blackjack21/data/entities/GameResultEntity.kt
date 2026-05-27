package com.blackjack21.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_results")
data class GameResultEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val playerName: String,
    val dealerName: String = "Crupier",
    val playerScore: Int,
    val dealerScore: Int,
    val result: String,
    val playerCards: String,
    val dealerCards: String,
    val timestamp: Long = System.currentTimeMillis(),
    val targetScore: Int = 21
)
