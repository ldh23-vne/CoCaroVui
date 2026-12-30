package com.ludinhhung.caromaster

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.ludinhhung.caromaster.audio.HapticHelper
import com.ludinhhung.caromaster.audio.SoundManager
import com.ludinhhung.caromaster.data.GamePreferences
import com.ludinhhung.caromaster.logic.CaroEngine
import com.ludinhhung.caromaster.logic.EasyAI
import com.ludinhhung.caromaster.model.CellCoord
import com.ludinhhung.caromaster.model.GameMode
import com.ludinhhung.caromaster.model.GameStatus
import com.ludinhhung.caromaster.model.Move
import com.ludinhhung.caromaster.model.Player
import com.ludinhhung.caromaster.model.Screen
import com.ludinhhung.caromaster.ui.components.GradientBackground
import com.ludinhhung.caromaster.ui.screens.AboutScreen
import com.ludinhhung.caromaster.ui.screens.GameScreen
import com.ludinhhung.caromaster.ui.screens.GuideScreen
import com.ludinhhung.caromaster.ui.screens.MenuScreen
import com.ludinhhung.caromaster.ui.screens.ModeSelectScreen
import com.ludinhhung.caromaster.ui.screens.SettingsScreen
import com.ludinhhung.caromaster.ui.screens.SplashScreen
import com.ludinhhung.caromaster.ui.screens.StatsScreen
import com.ludinhhung.caromaster.ui.theme.CaroMasterTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CaroMasterApp()
        }
    }
}

@Composable
fun CaroMasterApp() {
    val context = LocalContext.current
    val prefs = remember { GamePreferences(context) }
    val soundManager = remember { SoundManager() }

    var currentScreen by remember { mutableStateOf(Screen.SPLASH) }
    var mode by remember { mutableStateOf(GameMode.PVP) }
    var settings by remember { mutableStateOf(prefs.loadSettings()) }
    var stats by remember { mutableStateOf(prefs.loadStats()) }
    var names by remember { mutableStateOf(prefs.loadPlayerNames()) }

    // Trạng thái ván đấu
    var board by remember { mutableStateOf(CaroEngine.createEmptyBoard()) }
    var history by remember { mutableStateOf(emptyList<Move>()) }
    var currentPlayer by remember { mutableStateOf(Player.X) }
    var status by remember { mutableStateOf(GameStatus.PLAYING) }
    var winner by remember { mutableStateOf<Player?>(null) }
    var winningLine by remember { mutableStateOf(emptyList<CellCoord>()) }
    var paused by remember { mutableStateOf(false) }
    var aiThinking by remember { mutableStateOf(false) }
    var xSessionWins by remember { mutableIntStateOf(0) }
    var oSessionWins by remember { mutableIntStateOf(0) }

    // Đồng bộ nhạc nền
    LaunchedEffect(settings.musicEnabled, currentScreen) {
        soundManager.setMusicEnabled(settings.musicEnabled && currentScreen != Screen.SPLASH)
    }
    DisposableEffect(Unit) {
        onDispose { soundManager.release() }
    }

    fun resetBoard() {
        board = CaroEngine.createEmptyBoard()
        history = emptyList()
        currentPlayer = Player.X
        status = GameStatus.PLAYING
        winner = null
        winningLine = emptyList()
        paused = false
        aiThinking = false
    }

    fun navigateTo(next: Screen) {
        soundManager.playClick(settings.soundEnabled)
        currentScreen = next
    }

    fun applyMove(row: Int, col: Int, player: Player) {
        if (!CaroEngine.isValidMove(board, row, col)) return
        val nextBoard = CaroEngine.copyBoard(board)
        nextBoard[row][col] = player
        val nextHistory = history + Move(row, col, player)

        soundManager.playMove(settings.soundEnabled, player)
        HapticHelper.vibrate(context, settings.vibrationEnabled, 20L)

        board = nextBoard
        history = nextHistory

        val winLine = CaroEngine.checkWin(nextBoard, row, col, player)
        if (winLine != null) {
            status = GameStatus.WON
            winner = player
            winningLine = winLine
            soundManager.playWin(settings.soundEnabled)
            HapticHelper.vibrate(context, settings.vibrationEnabled, 70L)

            if (player == Player.X) xSessionWins++ else oSessionWins++
            val updated = stats.copy(
                totalGames = stats.totalGames + 1,
                xWins = stats.xWins + if (player == Player.X) 1 else 0,
                oWins = stats.oWins + if (player == Player.O) 1 else 0
            )
            stats = updated
            prefs.saveStats(updated)
            return
        }

        if (CaroEngine.isBoardFull(nextBoard)) {
            status = GameStatus.DRAW
            soundManager.playDraw(settings.soundEnabled)
            val updated = stats.copy(
                totalGames = stats.totalGames + 1,
                draws = stats.draws + 1
            )
            stats = updated
            prefs.saveStats(updated)
            return
        }

        currentPlayer = if (player == Player.X) Player.O else Player.X
    }

    // Lượt đánh tự động của AI dễ
    LaunchedEffect(currentScreen, mode, currentPlayer, status, paused) {
        if (currentScreen == Screen.GAME &&
            mode == GameMode.AI &&
            currentPlayer == Player.O &&
            status == GameStatus.PLAYING &&
            !paused
        ) {
            aiThinking = true
            delay(420)
            val move = EasyAI.pickMove(board, history, Player.O)
            aiThinking = false
            if (move != null && status == GameStatus.PLAYING && !paused) {
                applyMove(move.row, move.col, Player.O)
            }
        }
    }

    CaroMasterTheme(darkTheme = settings.darkTheme) {
        GradientBackground(darkTheme = settings.darkTheme) {
            Crossfade(
                targetState = currentScreen,
                animationSpec = tween(durationMillis = 220),
                label = "screenFade"
            ) { screen ->
                when (screen) {
                    Screen.SPLASH -> SplashScreen(
                        darkTheme = settings.darkTheme,
                        onFinished = { currentScreen = Screen.MENU }
                    )

                    Screen.MENU -> MenuScreen(
                        darkTheme = settings.darkTheme,
                        stats = stats,
                        onNavigate = { navigateTo(it) }
                    )

                    Screen.MODE_SELECT -> ModeSelectScreen(
                        mode = mode,
                        names = names,
                        onModeChange = {
                            soundManager.playClick(settings.soundEnabled)
                            mode = it
                        },
                        onNamesChange = {
                            names = it
                            prefs.savePlayerNames(it)
                        },
                        onStart = {
                            soundManager.playClick(settings.soundEnabled)
                            xSessionWins = 0
                            oSessionWins = 0
                            resetBoard()
                            currentScreen = Screen.GAME
                        },
                        onBack = { navigateTo(Screen.MENU) }
                    )

                    Screen.GAME -> GameScreen(
                        board = board,
                        mode = mode,
                        names = names,
                        currentPlayer = currentPlayer,
                        status = status,
                        winner = winner,
                        lastMove = history.lastOrNull(),
                        winningLine = winningLine,
                        xSessionWins = xSessionWins,
                        oSessionWins = oSessionWins,
                        paused = paused,
                        aiThinking = aiThinking,
                        darkTheme = settings.darkTheme,
                        onCellTap = { r, c ->
                            if (status == GameStatus.PLAYING && !paused && !aiThinking) {
                                if (mode != GameMode.AI || currentPlayer == Player.X) {
                                    applyMove(r, c, currentPlayer)
                                }
                            }
                        },
                        onReplay = {
                            soundManager.playClick(settings.soundEnabled)
                            resetBoard()
                        },
                        onTogglePause = {
                            soundManager.playClick(settings.soundEnabled)
                            paused = !paused
                        },
                        onExitMenu = {
                            paused = false
                            aiThinking = false
                            navigateTo(Screen.MENU)
                        }
                    )

                    Screen.GUIDE -> GuideScreen(
                        darkTheme = settings.darkTheme,
                        onBack = { navigateTo(Screen.MENU) }
                    )

                    Screen.STATS -> StatsScreen(
                        stats = stats,
                        darkTheme = settings.darkTheme,
                        onResetStats = {
                            soundManager.playClick(settings.soundEnabled)
                            prefs.resetStats()
                            stats = prefs.loadStats()
                        },
                        onBack = { navigateTo(Screen.MENU) }
                    )

                    Screen.SETTINGS -> SettingsScreen(
                        settings = settings,
                        onSettingsChange = {
                            soundManager.playClick(it.soundEnabled)
                            settings = it
                            prefs.saveSettings(it)
                        },
                        onResetStats = {
                            soundManager.playClick(settings.soundEnabled)
                            prefs.resetStats()
                            stats = prefs.loadStats()
                        },
                        onBack = { navigateTo(Screen.MENU) }
                    )

                    Screen.ABOUT -> AboutScreen(
                        darkTheme = settings.darkTheme,
                        onBack = { navigateTo(Screen.MENU) }
                    )
                }
            }
        }
    }
}
