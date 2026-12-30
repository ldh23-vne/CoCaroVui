import React from 'react';
import {
  Handshake,
  Home,
  Pause,
  Play,
  RotateCcw,
  Trophy,
} from 'lucide-react';
import {
  CellCoord,
  CellValue,
  GameMode,
  GameStatus,
  Move,
  Player,
  PlayerNames,
} from '../game/types';
import { CaroBoard } from './CaroBoard';
import { ConfettiOverlay, PieceO, PieceX } from './GameVisuals';

interface GameScreenProps {
  board: CellValue[][];
  mode: GameMode;
  names: PlayerNames;
  currentPlayer: Player;
  status: GameStatus;
  winner: Player | null;
  lastMove: Move | null;
  winningLine: CellCoord[] | null;
  xSessionWins: number;
  oSessionWins: number;
  paused: boolean;
  aiThinking: boolean;
  onCellClick: (row: number, col: number) => void;
  onReplay: () => void;
  onTogglePause: () => void;
  onExitMenu: () => void;
}

export function GameScreen({
  board,
  mode,
  names,
  currentPlayer,
  status,
  winner,
  lastMove,
  winningLine,
  xSessionWins,
  oSessionWins,
  paused,
  aiThinking,
  onCellClick,
  onReplay,
  onTogglePause,
  onExitMenu,
}: GameScreenProps) {
  const playerXName = names.playerX.trim() || 'Người chơi X';
  const playerOName = mode === 'AI' ? 'Máy tính (AI)' : names.playerO.trim() || 'Người chơi O';
  const winnerName = winner === 'X' ? playerXName : winner === 'O' ? playerOName : '';
  const showVictory = status === 'won' && winner !== null;
  const showDraw = status === 'draw';

  const PlayerCard = ({
    player,
    name,
    wins,
    active,
  }: {
    player: Player;
    name: string;
    wins: number;
    active: boolean;
  }) => {
    const isX = player === 'X';
    return (
      <div
        className={`flex items-center justify-between gap-3 p-3.5 sm:p-4 rounded-2xl border transition-all duration-200 ${
          active
            ? isX
              ? 'bg-sky-50/95 dark:bg-[#00D4FF]/15 border-[#0284C7] dark:border-[#00D4FF] shadow-[0_8px_24px_-10px_rgba(0,212,255,0.5)] scale-[1.01]'
              : 'bg-orange-50/95 dark:bg-[#FF5A36]/15 border-[#FF5A36] shadow-[0_8px_24px_-10px_rgba(255,90,54,0.5)] scale-[1.01]'
            : 'bg-white/80 dark:bg-[#191D42]/80 border-slate-200 dark:border-white/10 opacity-85'
        }`}
      >
        <div className="flex items-center gap-3 min-w-0">
          <div
            className={`w-10 h-10 rounded-xl flex items-center justify-center shrink-0 ${
              isX
                ? 'bg-[#0284C7]/15 dark:bg-[#00D4FF]/20 text-[#0284C7] dark:text-[#00D4FF]'
                : 'bg-[#FF5A36]/15 text-[#EA4335] dark:text-[#FF5A36]'
            }`}
          >
            {isX ? <PieceX className="w-6 h-6" strokeWidth={3.8} /> : <PieceO className="w-6 h-6" strokeWidth={3.6} />}
          </div>
          <div className="min-w-0">
            <div className="text-sm font-bold text-slate-900 dark:text-white truncate">{name}</div>
            <div className="text-xs font-medium text-slate-500 dark:text-slate-300">
              {status === 'playing' && active
                ? player === 'O' && aiThinking
                  ? 'Đang suy nghĩ...'
                  : 'Lượt hiện tại'
                : `Quân ${player}`}
            </div>
          </div>
        </div>
        <div className="text-right shrink-0">
          <div className="text-xl font-display font-extrabold text-slate-900 dark:text-white tabular-nums leading-none">
            {wins}
          </div>
          <div className="text-[11px] text-slate-500 dark:text-slate-400 mt-0.5">Thắng</div>
        </div>
      </div>
    );
  };

  return (
    <div className="min-h-full w-full flex flex-col px-3 sm:px-6 py-3 sm:py-5 animate-screen-enter relative">
      <ConfettiOverlay active={showVictory} />

      {/* Top game action bar */}
      <header className="w-full max-w-5xl mx-auto flex items-center justify-between gap-2 pb-3">
        <button
          type="button"
          onClick={onExitMenu}
          className="min-h-[44px] px-3.5 rounded-xl bg-white/85 dark:bg-white/10 border border-slate-200 dark:border-white/10 text-slate-800 dark:text-white text-sm font-semibold flex items-center gap-2 hover:bg-white dark:hover:bg-white/15 active:scale-95 transition-all cursor-pointer whitespace-nowrap"
        >
          <Home className="w-4 h-4" />
          <span className="hidden sm:inline">Menu</span>
        </button>

        <div className="text-center min-w-0">
          <div className="text-base sm:text-lg font-display font-extrabold tracking-tight text-slate-900 dark:text-white whitespace-nowrap">
            CARO MASTER
          </div>
          <div className="text-xs text-slate-500 dark:text-slate-400 whitespace-nowrap">
            {mode === 'AI' ? 'Đấu với máy (AI dễ)' : 'Hai người chơi'} · 15×15
          </div>
        </div>

        <div className="flex items-center gap-2">
          <button
            type="button"
            onClick={onTogglePause}
            disabled={status !== 'playing'}
            className="min-w-[44px] min-h-[44px] rounded-xl bg-white/85 dark:bg-white/10 border border-slate-200 dark:border-white/10 text-slate-800 dark:text-white flex items-center justify-center hover:bg-white dark:hover:bg-white/15 active:scale-95 disabled:opacity-45 transition-all cursor-pointer"
            aria-label={paused ? 'Tiếp tục' : 'Tạm dừng'}
          >
            {paused ? <Play className="w-4 h-4 fill-current" /> : <Pause className="w-4 h-4" />}
          </button>
          <button
            type="button"
            onClick={onReplay}
            className="min-w-[44px] min-h-[44px] rounded-xl bg-white/85 dark:bg-white/10 border border-slate-200 dark:border-white/10 text-slate-800 dark:text-white flex items-center justify-center hover:bg-white dark:hover:bg-white/15 active:scale-95 transition-all cursor-pointer"
            aria-label="Chơi lại"
          >
            <RotateCcw className="w-4 h-4" />
          </button>
        </div>
      </header>

      {/* Main game layout: stacked on mobile, side-by-side player cards on wide desktop */}
      <div className="flex-1 w-full max-w-5xl mx-auto flex flex-col lg:flex-row lg:items-center justify-center gap-4 lg:gap-6">
        {/* Mobile/Tablet player strip */}
        <div className="grid grid-cols-2 gap-2.5 lg:hidden w-full max-w-[540px] mx-auto">
          <PlayerCard
            player="X"
            name={playerXName}
            wins={xSessionWins}
            active={status === 'playing' && currentPlayer === 'X'}
          />
          <PlayerCard
            player="O"
            name={playerOName}
            wins={oSessionWins}
            active={status === 'playing' && currentPlayer === 'O'}
          />
        </div>

        {/* Desktop left player card */}
        <div className="hidden lg:flex flex-col gap-3 w-56 shrink-0">
          <PlayerCard
            player="X"
            name={playerXName}
            wins={xSessionWins}
            active={status === 'playing' && currentPlayer === 'X'}
          />
        </div>

        {/* 15x15 Board */}
        <div className="w-full max-w-[540px] mx-auto">
          <CaroBoard
            board={board}
            lastMove={lastMove}
            winningLine={winningLine}
            disabled={status !== 'playing' || paused || aiThinking}
            onCellClick={onCellClick}
          />
        </div>

        {/* Desktop right player card */}
        <div className="hidden lg:flex flex-col gap-3 w-56 shrink-0">
          <PlayerCard
            player="O"
            name={playerOName}
            wins={oSessionWins}
            active={status === 'playing' && currentPlayer === 'O'}
          />
        </div>
      </div>

      {/* Bottom quick controls */}
      <div className="w-full max-w-[540px] mx-auto flex items-center justify-center gap-3 pt-4 pb-1">
        <button
          type="button"
          onClick={onReplay}
          className="flex-1 min-h-[46px] px-4 rounded-xl bg-white/85 dark:bg-white/10 border border-slate-200 dark:border-white/10 text-slate-800 dark:text-white text-sm font-semibold flex items-center justify-center gap-2 hover:bg-white dark:hover:bg-white/15 active:scale-[0.98] transition-all cursor-pointer"
        >
          <RotateCcw className="w-4 h-4" />
          Chơi lại
        </button>
        <button
          type="button"
          onClick={onTogglePause}
          disabled={status !== 'playing'}
          className="flex-1 min-h-[46px] px-4 rounded-xl bg-white/85 dark:bg-white/10 border border-slate-200 dark:border-white/10 text-slate-800 dark:text-white text-sm font-semibold flex items-center justify-center gap-2 hover:bg-white dark:hover:bg-white/15 disabled:opacity-45 active:scale-[0.98] transition-all cursor-pointer"
        >
          <Pause className="w-4 h-4" />
          Tạm dừng
        </button>
      </div>

      {/* Pause modal */}
      {paused && status === 'playing' && (
        <div className="fixed inset-0 z-40 bg-slate-950/60 backdrop-blur-sm flex items-center justify-center p-5">
          <div className="w-full max-w-xs p-6 rounded-3xl bg-white dark:bg-[#191D42] border border-slate-200 dark:border-white/15 shadow-2xl flex flex-col items-center gap-4 text-center animate-pop-in">
            <div className="w-14 h-14 rounded-2xl bg-[#0284C7]/12 dark:bg-[#00D4FF]/18 text-[#0284C7] dark:text-[#00D4FF] flex items-center justify-center">
              <Pause className="w-7 h-7" />
            </div>
            <h2 className="text-xl font-display font-bold text-slate-900 dark:text-white">
              Tạm dừng
            </h2>
            <p className="text-sm text-slate-500 dark:text-slate-300">
              Ván đấu đang được giữ nguyên.
            </p>
            <div className="flex flex-col gap-2.5 w-full pt-1">
              <button
                type="button"
                onClick={onTogglePause}
                className="w-full min-h-[48px] rounded-xl bg-[#0284C7] dark:bg-[#00B8E6] text-white font-semibold text-sm flex items-center justify-center gap-2 hover:brightness-105 cursor-pointer"
              >
                <Play className="w-4 h-4 fill-current" />
                TIẾP TỤC
              </button>
              <button
                type="button"
                onClick={onReplay}
                className="w-full min-h-[48px] rounded-xl bg-slate-100 dark:bg-white/10 text-slate-800 dark:text-white font-semibold text-sm flex items-center justify-center gap-2 cursor-pointer"
              >
                <RotateCcw className="w-4 h-4" />
                CHƠI VÁN MỚI
              </button>
              <button
                type="button"
                onClick={onExitMenu}
                className="w-full min-h-[48px] rounded-xl text-slate-600 dark:text-slate-300 font-semibold text-sm flex items-center justify-center gap-2 hover:bg-slate-100 dark:hover:bg-white/5 cursor-pointer"
              >
                <Home className="w-4 h-4" />
                VỀ MENU
              </button>
            </div>
          </div>
        </div>
      )}

      {/* Result modal (Win / Draw) */}
      {(showVictory || showDraw) && (
        <div className="fixed inset-0 z-40 bg-slate-950/55 backdrop-blur-sm flex items-center justify-center p-5">
          <div className="w-full max-w-sm p-6 sm:p-7 rounded-3xl bg-white dark:bg-[#191D42] border border-slate-200 dark:border-white/15 shadow-2xl flex flex-col items-center gap-4 text-center animate-pop-in">
            {showVictory ? (
              <>
                <div className="w-16 h-16 rounded-2xl bg-amber-100 dark:bg-amber-400/20 text-amber-500 flex items-center justify-center shadow-inner">
                  <Trophy className="w-9 h-9" />
                </div>
                <div className="space-y-1">
                  <h2 className="text-2xl font-display font-extrabold text-slate-900 dark:text-white tracking-tight">
                    CHIẾN THẮNG!
                  </h2>
                  <p
                    className={`text-lg font-bold ${
                      winner === 'X'
                        ? 'text-[#0284C7] dark:text-[#00D4FF]'
                        : 'text-[#EA4335] dark:text-[#FF5A36]'
                    }`}
                  >
                    {winnerName} (Quân {winner})
                  </p>
                  <p className="text-xs text-slate-500 dark:text-slate-300">
                    Chúc mừng bạn đã xếp đủ 5 quân liên tiếp!
                  </p>
                </div>
              </>
            ) : (
              <>
                <div className="w-16 h-16 rounded-2xl bg-slate-100 dark:bg-white/10 text-slate-600 dark:text-slate-200 flex items-center justify-center">
                  <Handshake className="w-9 h-9" />
                </div>
                <div className="space-y-1">
                  <h2 className="text-2xl font-display font-extrabold text-slate-900 dark:text-white">
                    HÒA
                  </h2>
                  <p className="text-sm text-slate-500 dark:text-slate-300">
                    Bàn cờ đã đầy nhưng chưa có người chiến thắng.
                  </p>
                </div>
              </>
            )}

            <div className="flex flex-col gap-2.5 w-full pt-2">
              <button
                type="button"
                onClick={onReplay}
                className="w-full min-h-[50px] rounded-xl bg-gradient-to-r from-[#0284C7] to-[#2563EB] dark:from-[#00B8E6] dark:to-[#3B82F6] text-white font-display font-bold text-sm tracking-wide flex items-center justify-center gap-2 shadow-lg hover:brightness-105 cursor-pointer"
              >
                <RotateCcw className="w-4 h-4" />
                CHƠI VÁN MỚI
              </button>
              <button
                type="button"
                onClick={onExitMenu}
                className="w-full min-h-[48px] rounded-xl bg-slate-100 dark:bg-white/10 text-slate-800 dark:text-white font-semibold text-sm flex items-center justify-center gap-2 hover:bg-slate-200/80 dark:hover:bg-white/15 cursor-pointer"
              >
                <Home className="w-4 h-4" />
                VỀ MENU
              </button>
            </div>
          </div>
        </div>
      )}
    </div>
  );
}
