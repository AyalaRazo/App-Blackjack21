package com.blackjack21.data.dao

import androidx.room.*
import com.blackjack21.data.entities.GameResultEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface GameResultDao {

    @Query("SELECT * FROM game_results ORDER BY timestamp DESC")
    fun getAllResults(): Flow<List<GameResultEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertResult(result: GameResultEntity): Long

    @Query("DELETE FROM game_results")
    suspend fun clearAll()

    @Query("SELECT COUNT(*) FROM game_results WHERE result = 'WIN'")
    fun getWinCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM game_results WHERE result = 'LOSE'")
    fun getLoseCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM game_results WHERE result = 'PUSH'")
    fun getPushCount(): Flow<Int>
}
