package com.ludinhhung.caromaster.data

import android.content.Context
import com.ludinhhung.caromaster.model.GameSettings
import com.ludinhhung.caromaster.model.GameStats
import com.ludinhhung.caromaster.model.PlayerNames

class GamePreferences(context: Context) {

    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadStats(): GameStats = GameStats(
        totalGames = prefs.getInt(KEY_TOTAL, 0),
        xWins = prefs.getInt(KEY_X_WINS, 0),
        oWins = prefs.getInt(KEY_O_WINS, 0),
        draws = prefs.getInt(KEY_DRAWS, 0)
    )

    fun saveStats(stats: GameStats) {
        prefs.edit()
            .putInt(KEY_TOTAL, stats.totalGames)
            .putInt(KEY_X_WINS, stats.xWins)
            .putInt(KEY_O_WINS, stats.oWins)
            .putInt(KEY_DRAWS, stats.draws)
            .apply()
    }

    fun resetStats() {
        saveStats(GameStats())
    }

    fun loadSettings(): GameSettings = GameSettings(
        soundEnabled = prefs.getBoolean(KEY_SOUND, true),
        musicEnabled = prefs.getBoolean(KEY_MUSIC, false),
        darkTheme = prefs.getBoolean(KEY_DARK_THEME, true),
        vibrationEnabled = prefs.getBoolean(KEY_VIBRATION, true)
    )

    fun saveSettings(settings: GameSettings) {
        prefs.edit()
            .putBoolean(KEY_SOUND, settings.soundEnabled)
            .putBoolean(KEY_MUSIC, settings.musicEnabled)
            .putBoolean(KEY_DARK_THEME, settings.darkTheme)
            .putBoolean(KEY_VIBRATION, settings.vibrationEnabled)
            .apply()
    }

    fun loadPlayerNames(): PlayerNames = PlayerNames(
        playerX = prefs.getString(KEY_NAME_X, "Người chơi X") ?: "Người chơi X",
        playerO = prefs.getString(KEY_NAME_O, "Người chơi O") ?: "Người chơi O"
    )

    fun savePlayerNames(names: PlayerNames) {
        prefs.edit()
            .putString(KEY_NAME_X, names.playerX.trim().ifEmpty { "Người chơi X" })
            .putString(KEY_NAME_O, names.playerO.trim().ifEmpty { "Người chơi O" })
            .apply()
    }

    private companion object {
        const val PREFS_NAME = "caro_master_prefs"
        const val KEY_TOTAL = "total_games"
        const val KEY_X_WINS = "x_wins"
        const val KEY_O_WINS = "o_wins"
        const val KEY_DRAWS = "draws"
        const val KEY_SOUND = "sound_enabled"
        const val KEY_MUSIC = "music_enabled"
        const val KEY_DARK_THEME = "dark_theme"
        const val KEY_VIBRATION = "vibration_enabled"
        const val KEY_NAME_X = "player_x_name"
        const val KEY_NAME_O = "player_o_name"
    }
}
