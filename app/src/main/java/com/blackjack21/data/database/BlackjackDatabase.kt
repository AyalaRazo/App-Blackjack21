package com.blackjack21.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.blackjack21.data.dao.GameResultDao
import com.blackjack21.data.entities.GameResultEntity

@Database(
    entities = [GameResultEntity::class],
    version = 1,
    exportSchema = false
)
abstract class BlackjackDatabase : RoomDatabase() {
    abstract fun gameResultDao(): GameResultDao
}
