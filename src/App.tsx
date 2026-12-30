/**
 * @license
 * SPDX-License-Identifier: Apache-2.0
 */

import React, { useCallback, useEffect, useRef, useState } from 'react';
import { soundManager } from './game/audio';
import { checkWin, createEmptyBoard, isBoardFull, isValidMove, pickEasyAIMove } from './game/engine';
import {
  DEFAULT_STATS,
  loadPlayerNames,
  loadSettings,
  loadStats,
  savePlayerNames,
  saveSettings,
  saveStats,
} from './game/storage';
import {
  CellCoord,
  CellValue,
  GameMode,
  GameSettings,
  GameStats,
  GameStatus,
  Move,
  Player,
  PlayerNames,
  Screen,
} from './game/types';
import { GameScreen } from './components/GameScreen';
import {
  AboutScreen,
  GuideScreen,
  MenuScreen,
  ModeSelectScreen,
  SettingsScreen,
  SplashScreen,
  StatsScreen,
} from './components/Screens';

export default function App() {
  const [screen, setScreen] = useState<Screen>('splash');
  const [mode, setMode] = useState<GameMode>('PVP');
  const [settings, setSettings] = useState<GameSettings>(() => loadSettings());
  const [stats, setStats] = useState<GameStats>(() => loadStats());
  const [names, setNames] = useState<PlayerNames>(() => loadPlayerNames());

  // Active match state
  const [board, setBoard] = useState<CellValue[][]>(() => createEmptyBoard());
  const [history, setHistory] = useState<Move[]>([]);
  const [currentPlayer, setCurrentPlayer] = useState<Player>('X');
  const [status, setStatus] = useState<GameStatus>('playing');
  const [winner, setWinner] = useState<Player | null>(null);
  const [winningLine, setWinningLine] = useState<CellCoord[] | null>(null);
  const [paused, setPaused] = useState(false);
  const [aiThinking, setAiThinking] = useState(false);
  const [xSessionWins, setXSessionWins] = useState(0);
  const [oSessionWins, setOSessionWins] = useState(0);

  const aiTimerRef = useRef<number | null>(null);

  // Sync dark mode class on <html>
  useEffect(() => {
    const root = document.documentElement;
    if (settings.theme === 'dark') {
      root.classList.add('dark');
    } else {
      root.classList.remove('dark');
    }
    saveSettings(settings);
  }, [settings]);

  // Sync background music setting
  useEffect(() => {
    soundManager.setMusic(settings.musicEnabled && screen !== 'splash');
    return () => {
      soundManager.stopMusic();
    };
  }, [settings.musicEnabled, screen]);

  // Auto-transition splash screen -> menu
  useEffect(() => {
    if (screen !== 'splash') return;
    const t = window.setTimeout(() => {
      setScreen('menu');
    }, 2000);
    return () => window.clearTimeout(t);
  }, [screen]);

  // Clear AI timer on unmount
  useEffect(() => {
    return () => {
      if (aiTimerRef.current !== null) {
        window.clearTimeout(aiTimerRef.current);
      }
    };
  }, []);

  const clearAiTimer = () => {
    if (aiTimerRef.current !== null) {
      window.clearTimeout(aiTimerRef.current);
      aiTimerRef.current = null;
    }
  };

  const resetBoard = useCallback(() => {
    clearAiTimer();
    setBoard(createEmptyBoard());
    setHistory([]);
    setCurrentPlayer('X');
    setStatus('playing');
    setWinner(null);
    setWinningLine(null);
    setPaused(false);
    setAiThinking(false);
  }, []);

  const navigate = useCallback(
    (next: Screen) => {
      soundManager.playClick(settings.soundEnabled);
      setScreen(next);
    },
    [settings.soundEnabled]
  );

  const handleNamesChange = (next: PlayerNames) => {
    setNames(next);
    savePlayerNames(next);
  };

  const handleStartGame = () => {
    soundManager.playClick(settings.soundEnabled);
    setXSessionWins(0);
    setOSessionWins(0);
    resetBoard();
    setScreen('game');
  };

  const handleResetStats = () => {
    soundManager.playClick(settings.soundEnabled);
    setStats(DEFAULT_STATS);
    saveStats(DEFAULT_STATS);
  };

  const commitMove = useCallback(
    (row: number, col: number, player: Player, prevBoard: CellValue[][], prevHistory: Move[]) => {
      if (!isValidMove(prevBoard, row, col)) return;

      const nextBoard = prevBoard.map((r) => [...r]);
      nextBoard[row][col] = player;
      const nextHistory = [...prevHistory, { row, col, player }];

      soundManager.playMove(settings.soundEnabled, player);
      soundManager.vibrate(settings.vibrationEnabled, 18);

      setBoard(nextBoard);
      setHistory(nextHistory);

      const line = checkWin(nextBoard, row, col, player);
      if (line) {
        setStatus('won');
        setWinner(player);
        setWinningLine(line);
        soundManager.playWin(settings.soundEnabled);
        soundManager.vibrate(settings.vibrationEnabled, [35, 45, 70]);

        if (player === 'X') setXSessionWins((v) => v + 1);
        else setOSessionWins((v) => v + 1);

        setStats((prev) => {
          const next: GameStats = {
            totalGames: prev.totalGames + 1,
            xWins: prev.xWins + (player === 'X' ? 1 : 0),
            oWins: prev.oWins + (player === 'O' ? 1 : 0),
            draws: prev.draws,
          };
          saveStats(next);
          return next;
        });
        return;
      }

      if (isBoardFull(nextBoard)) {
        setStatus('draw');
        soundManager.playDraw(settings.soundEnabled);
        setStats((prev) => {
          const next: GameStats = {
            ...prev,
            totalGames: prev.totalGames + 1,
            draws: prev.draws + 1,
          };
          saveStats(next);
          return next;
        });
        return;
      }

      const nextPlayer: Player = player === 'X' ? 'O' : 'X';
      setCurrentPlayer(nextPlayer);

      // Schedule Easy AI turn when playing vs AI
      if (mode === 'AI' && nextPlayer === 'O') {
        setAiThinking(true);
        aiTimerRef.current = window.setTimeout(() => {
          aiTimerRef.current = null;
          setAiThinking(false);
          const aiMove = pickEasyAIMove(nextBoard, nextHistory, 'O');
          if (aiMove) {
            commitMove(aiMove.row, aiMove.col, 'O', nextBoard, nextHistory);
          }
        }, 420);
      }
    },
    [mode, settings.soundEnabled, settings.vibrationEnabled]
  );

  const handleCellClick = (row: number, col: number) => {
    if (status !== 'playing' || paused || aiThinking) return;
    if (mode === 'AI' && currentPlayer !== 'X') return;
    commitMove(row, col, currentPlayer, board, history);
  };

  const handleExitMenu = () => {
    clearAiTimer();
    setPaused(false);
    setAiThinking(false);
    navigate('menu');
  };

  const lastMove = history.length > 0 ? history[history.length - 1] : null;

  return (
    <main
      className={`min-h-full w-full transition-colors duration-300 ${
        settings.theme === 'dark'
          ? 'game-gradient-dark text-white'
          : 'game-gradient-light text-slate-900'
      }`}
    >
      {screen === 'splash' && <SplashScreen onSkip={() => navigate('menu')} />}

      {screen === 'menu' && <MenuScreen onNavigate={navigate} stats={stats} />}

      {screen === 'mode' && (
        <ModeSelectScreen
          mode={mode}
          names={names}
          onModeChange={(m) => {
            soundManager.playClick(settings.soundEnabled);
            setMode(m);
          }}
          onNamesChange={handleNamesChange}
          onStart={handleStartGame}
          onBack={() => navigate('menu')}
        />
      )}

      {screen === 'game' && (
        <GameScreen
          board={board}
          mode={mode}
          names={names}
          currentPlayer={currentPlayer}
          status={status}
          winner={winner}
          lastMove={lastMove}
          winningLine={winningLine}
          xSessionWins={xSessionWins}
          oSessionWins={oSessionWins}
          paused={paused}
          aiThinking={aiThinking}
          onCellClick={handleCellClick}
          onReplay={() => {
            soundManager.playClick(settings.soundEnabled);
            resetBoard();
          }}
          onTogglePause={() => {
            soundManager.playClick(settings.soundEnabled);
            setPaused((p) => !p);
          }}
          onExitMenu={handleExitMenu}
        />
      )}

      {screen === 'guide' && <GuideScreen onBack={() => navigate('menu')} />}

      {screen === 'stats' && (
        <StatsScreen
          stats={stats}
          onReset={handleResetStats}
          onBack={() => navigate('menu')}
        />
      )}

      {screen === 'settings' && (
        <SettingsScreen
          settings={settings}
          onUpdate={(next) => {
            soundManager.playClick(next.soundEnabled);
            setSettings(next);
          }}
          onResetStats={handleResetStats}
          onBack={() => navigate('menu')}
        />
      )}

      {screen === 'about' && <AboutScreen onBack={() => navigate('menu')} />}
    </main>
  );
}
