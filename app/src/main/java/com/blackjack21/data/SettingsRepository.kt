package com.blackjack21.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "blackjack_settings")

data class AppSettings(
    val playerName: String = "Jugador",
    val targetScore: Int = 21,
    val colorTheme: String = "RED_BLACK"
)

class SettingsRepository(private val context: Context) {

    private object Keys {
        val PLAYER_NAME = stringPreferencesKey("player_name")
        val TARGET_SCORE = intPreferencesKey("target_score")
        val COLOR_THEME = stringPreferencesKey("color_theme")
    }

    val settingsFlow: Flow<AppSettings> = context.dataStore.data
        .catch { exception ->
            if (exception is IOException) emit(emptyPreferences())
            else throw exception
        }
        .map { prefs ->
            AppSettings(
                playerName = prefs[Keys.PLAYER_NAME] ?: "Jugador",
                targetScore = prefs[Keys.TARGET_SCORE] ?: 21,
                colorTheme = prefs[Keys.COLOR_THEME] ?: "RED_BLACK"
            )
        }

    suspend fun savePlayerName(name: String) {
        context.dataStore.edit { it[Keys.PLAYER_NAME] = name }
    }

    suspend fun saveTargetScore(score: Int) {
        context.dataStore.edit { it[Keys.TARGET_SCORE] = score }
    }

    suspend fun saveColorTheme(theme: String) {
        context.dataStore.edit { it[Keys.COLOR_THEME] = theme }
    }
}
