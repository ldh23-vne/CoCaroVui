import React, { useMemo } from 'react';
import { BOARD_SIZE, CellCoord, CellValue, Move } from '../game/types';
import { PieceO, PieceX } from './GameVisuals';

interface CaroBoardProps {
  board: CellValue[][];
  lastMove: Move | null;
  winningLine: CellCoord[] | null;
  disabled: boolean;
  onCellClick: (row: number, col: number) => void;
}

export function CaroBoard({
  board,
  lastMove,
  winningLine,
  disabled,
  onCellClick,
}: CaroBoardProps) {
  const winningSet = useMemo(() => {
    const s = new Set<string>();
    if (winningLine) {
      for (const c of winningLine) s.add(`${c.row},${c.col}`);
    }
    return s;
  }, [winningLine]);

  return (
    <div className="relative w-full max-w-[540px] aspect-square mx-auto p-2 sm:p-3 rounded-2xl bg-white/95 dark:bg-[#141738]/95 border border-slate-200/90 dark:border-white/12 shadow-[0_18px_46px_-16px_rgba(15,23,42,0.35)] dark:shadow-[0_22px_50px_-14px_rgba(0,0,0,0.65)]">
      <div
        className="grid w-full h-full border border-slate-300 dark:border-indigo-300/25 rounded-lg overflow-hidden bg-slate-50/70 dark:bg-[#1A1E47]/65"
        style={{
          gridTemplateColumns: `repeat(${BOARD_SIZE}, minmax(0, 1fr))`,
          gridTemplateRows: `repeat(${BOARD_SIZE}, minmax(0, 1fr))`,
        }}
        role="grid"
        aria-label="Bàn cờ Caro 15 x 15"
      >
        {board.map((rowArr, r) =>
          rowArr.map((cell, c) => {
            const isLast = lastMove !== null && lastMove.row === r && lastMove.col === c;
            const isWin = winningSet.has(`${r},${c}`);
            const canClick = !disabled && cell === null;

            return (
              <button
                key={`${r}-${c}`}
                type="button"
                role="gridcell"
                aria-label={`Hàng ${r + 1}, Cột ${c + 1}${cell ? `, quân ${cell}` : ', ô trống'}`}
                onClick={() => canClick && onCellClick(r, c)}
                disabled={!canClick}
                className={`relative flex items-center justify-center border-r border-b border-slate-200/90 dark:border-indigo-200/15 transition-colors focus:outline-none focus-visible:z-10 focus-visible:ring-2 focus-visible:ring-[#00D4FF] ${
                  isWin
                    ? cell === 'X'
                      ? 'bg-[#0284C7]/20 dark:bg-[#00D4FF]/25'
                      : 'bg-[#FF5A36]/22 dark:bg-[#FF5A36]/28'
                    : isLast
                    ? 'bg-amber-200/55 dark:bg-amber-400/20'
                    : canClick
                    ? 'hover:bg-sky-100/70 dark:hover:bg-white/10 active:bg-sky-200/70 dark:active:bg-white/15 cursor-pointer'
                    : 'cursor-default'
                }`}
              >
                {isLast && !isWin && (
                  <span
                    className="animate-last-move pointer-events-none absolute inset-[2px] rounded-[4px] border-2 border-amber-500 dark:border-amber-300"
                    aria-hidden="true"
                  />
                )}
                {isWin && (
                  <span
                    className={`pointer-events-none absolute inset-[1px] rounded-[4px] border-2 ${
                      cell === 'X'
                        ? 'border-[#0284C7] dark:border-[#00D4FF]'
                        : 'border-[#FF5A36]'
                    }`}
                    aria-hidden="true"
                  />
                )}
                {cell === 'X' && (
                  <span className="animate-pop-in w-[76%] h-[76%] flex items-center justify-center text-[#0284C7] dark:text-[#00D4FF] drop-shadow-[0_0_6px_rgba(0,212,255,0.45)]">
                    <PieceX className="w-full h-full" strokeWidth={3.8} />
                  </span>
                )}
                {cell === 'O' && (
                  <span className="animate-pop-in w-[74%] h-[74%] flex items-center justify-center text-[#EA4335] dark:text-[#FF5A36] drop-shadow-[0_0_6px_rgba(255,90,54,0.4)]">
                    <PieceO className="w-full h-full" strokeWidth={3.5} />
                  </span>
                )}
              </button>
            );
          })
        )}
      </div>
    </div>
  );
}
