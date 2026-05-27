package com.blackjack21.di

import android.content.Context
import androidx.room.Room
import com.blackjack21.data.SettingsRepository
import com.blackjack21.data.dao.GameResultDao
import com.blackjack21.data.database.BlackjackDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): BlackjackDatabase {
        return Room.databaseBuilder(
            context,
            BlackjackDatabase::class.java,
            "blackjack_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideGameResultDao(db: BlackjackDatabase): GameResultDao = db.gameResultDao()

    @Provides
    @Singleton
    fun provideSettingsRepository(@ApplicationContext context: Context): SettingsRepository {
        return SettingsRepository(context)
    }
}
