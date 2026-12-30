export const BOARD_SIZE = 15;
export const WIN_COUNT = 5;

export type Player = 'X' | 'O';
export type CellValue = Player | null;
export type GameMode = 'PVP' | 'AI';
export type ThemeMode = 'dark' | 'light';

export type Screen =
  | 'splash'
  | 'menu'
  | 'mode'
  | 'game'
  | 'guide'
  | 'stats'
  | 'settings'
  | 'about';

export interface CellCoord {
  row: number;
  col: number;
}

export interface Move extends CellCoord {
  player: Player;
}

export type GameStatus = 'playing' | 'won' | 'draw';

export interface GameStats {
  totalGames: number;
  xWins: number;
  oWins: number;
  draws: number;
}

export interface GameSettings {
  soundEnabled: boolean;
  musicEnabled: boolean;
  theme: ThemeMode;
  vibrationEnabled: boolean;
}

export interface PlayerNames {
  playerX: string;
  playerO: string;
}

export const AUTHOR_INFO = {
  fullName: 'Lù Đình Hưng',
  studentId: 'K235480106033',
  className: '59KMT',
  courseName: 'Phát triển ứng dụng trên thiết bị di động (Android)',
  courseCode: 'TEE0419',
  appName: 'CARO MASTER',
  version: '1.0',
};
