import { BOARD_SIZE, CellCoord, CellValue, Move, Player, WIN_COUNT } from './types';

export function createEmptyBoard(): CellValue[][] {
  return Array.from({ length: BOARD_SIZE }, () =>
    Array.from({ length: BOARD_SIZE }, () => null)
  );
}

export function isValidMove(board: CellValue[][], row: number, col: number): boolean {
  return (
    row >= 0 &&
    row < BOARD_SIZE &&
    col >= 0 &&
    col < BOARD_SIZE &&
    board[row][col] === null
  );
}

const DIRECTIONS: ReadonlyArray<[number, number]> = [
  [0, 1],  // Ngang
  [1, 0],  // Dọc
  [1, 1],  // Chéo chính
  [1, -1], // Chéo phụ
];

/**
 * Checks whether placing `player` at `(row, col)` produces at least 5 consecutive
 * stones along horizontal, vertical, main diagonal, or anti-diagonal axes.
 * Returns the winning cell coordinates if won, otherwise null.
 */
export function checkWin(
  board: CellValue[][],
  row: number,
  col: number,
  player: Player
): CellCoord[] | null {
  for (const [dr, dc] of DIRECTIONS) {
    const line: CellCoord[] = [{ row, col }];

    // Expand positive direction
    let r = row + dr;
    let c = col + dc;
    while (
      r >= 0 &&
      r < BOARD_SIZE &&
      c >= 0 &&
      c < BOARD_SIZE &&
      board[r][c] === player
    ) {
      line.push({ row: r, col: c });
      r += dr;
      c += dc;
    }

    // Expand negative direction
    r = row - dr;
    c = col - dc;
    while (
      r >= 0 &&
      r < BOARD_SIZE &&
      c >= 0 &&
      c < BOARD_SIZE &&
      board[r][c] === player
    ) {
      line.unshift({ row: r, col: c });
      r -= dr;
      c -= dc;
    }

    if (line.length >= WIN_COUNT) {
      return line;
    }
  }
  return null;
}

export function isBoardFull(board: CellValue[][]): boolean {
  for (let r = 0; r < BOARD_SIZE; r++) {
    for (let c = 0; c < BOARD_SIZE; c++) {
      if (board[r][c] === null) return false;
    }
  }
  return true;
}

/**
 * Easy AI: prioritizes empty cells adjacent to existing stones (especially the player's
 * recent moves), occasionally blocking immediate threats or extending its own lines,
 * with a small randomness factor so it remains approachable and fun.
 */
export function pickEasyAIMove(
  board: CellValue[][],
  history: Move[],
  aiPlayer: Player = 'O'
): CellCoord | null {
  const humanPlayer: Player = aiPlayer === 'O' ? 'X' : 'O';
  const candidates = new Set<string>();

  if (history.length === 0) {
    return { row: Math.floor(BOARD_SIZE / 2), col: Math.floor(BOARD_SIZE / 2) };
  }

  for (let r = 0; r < BOARD_SIZE; r++) {
    for (let c = 0; c < BOARD_SIZE; c++) {
      if (board[r][c] !== null) {
        for (let dr = -1; dr <= 1; dr++) {
          for (let dc = -1; dc <= 1; dc++) {
            const nr = r + dr;
            const nc = c + dc;
            if (isValidMove(board, nr, nc)) {
              candidates.add(`${nr},${nc}`);
            }
          }
        }
      }
    }
  }

  if (candidates.size === 0) {
    for (let r = 0; r < BOARD_SIZE; r++) {
      for (let c = 0; c < BOARD_SIZE; c++) {
        if (board[r][c] === null) return { row: r, col: c };
      }
    }
    return null;
  }

  const lastHuman = [...history].reverse().find((m) => m.player === humanPlayer);

  let bestScore = -Infinity;
  const scored: Array<{ coord: CellCoord; score: number }> = [];

  for (const key of candidates) {
    const [rStr, cStr] = key.split(',');
    const r = Number(rStr);
    const c = Number(cStr);

    // Light heuristic: immediate win/block gets priority, then proximity to pieces
    let score = 0;

    // Simulate AI win
    board[r][c] = aiPlayer;
    if (checkWin(board, r, c, aiPlayer)) score += 1000;
    board[r][c] = null;

    // Simulate blocking human win
    board[r][c] = humanPlayer;
    if (checkWin(board, r, c, humanPlayer)) score += 600;
    board[r][c] = null;

    // Count nearby stones (prefers clustering near player & own pieces)
    for (let dr = -1; dr <= 1; dr++) {
      for (let dc = -1; dc <= 1; dc++) {
        if (dr === 0 && dc === 0) continue;
        const nr = r + dr;
        const nc = c + dc;
        if (nr >= 0 && nr < BOARD_SIZE && nc >= 0 && nc < BOARD_SIZE) {
          if (board[nr][nc] === humanPlayer) score += 14;
          if (board[nr][nc] === aiPlayer) score += 10;
        }
      }
    }

    // Prefer staying close to the player's latest move
    if (lastHuman) {
      const dist = Math.max(Math.abs(r - lastHuman.row), Math.abs(c - lastHuman.col));
      if (dist === 1) score += 18;
    }

    // Add randomness so Easy AI feels natural and beatable
    score += Math.random() * 22;

    if (score > bestScore) bestScore = score;
    scored.push({ coord: { row: r, col: c }, score });
  }

  // Pick among top candidates
  scored.sort((a, b) => b.score - a.score);
  return scored[0]?.coord ?? null;
}
