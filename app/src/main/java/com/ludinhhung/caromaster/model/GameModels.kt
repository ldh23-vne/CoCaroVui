package com.ludinhhung.caromaster.model

const val BOARD_SIZE = 15
const val WIN_COUNT = 5

enum class Player { X, O }

enum class GameMode { PVP, AI }

enum class GameStatus { PLAYING, WON, DRAW }

enum class Screen {
    SPLASH,
    MENU,
    MODE_SELECT,
    GAME,
    GUIDE,
    STATS,
    SETTINGS,
    ABOUT
}

data class CellCoord(val row: Int, val col: Int)

data class Move(val row: Int, val col: Int, val player: Player)

data class GameStats(
    val totalGames: Int = 0,
    val xWins: Int = 0,
    val oWins: Int = 0,
    val draws: Int = 0
)

data class GameSettings(
    val soundEnabled: Boolean = true,
    val musicEnabled: Boolean = false,
    val darkTheme: Boolean = true,
    val vibrationEnabled: Boolean = true
)

data class PlayerNames(
    val playerX: String = "Người chơi X",
    val playerO: String = "Người chơi O"
)

object AuthorInfo {
    const val FULL_NAME = "Lù Đình Hưng"
    const val STUDENT_ID = "K235480106033"
    const val CLASS_NAME = "59KMT"
    const val COURSE_NAME = "Phát triển ứng dụng trên thiết bị di động (Android)"
    const val COURSE_CODE = "TEE0419"
    const val APP_NAME = "CARO MASTER"
    const val VERSION = "1.0"
}
