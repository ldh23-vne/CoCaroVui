import { GameSettings, GameStats, PlayerNames } from './types';

const STATS_KEY = 'caro_master_stats_v1';
const SETTINGS_KEY = 'caro_master_settings_v1';
const NAMES_KEY = 'caro_master_names_v1';

export const DEFAULT_STATS: GameStats = {
  totalGames: 0,
  xWins: 0,
  oWins: 0,
  draws: 0,
};

export const DEFAULT_SETTINGS: GameSettings = {
  soundEnabled: true,
  musicEnabled: false,
  theme: 'dark',
  vibrationEnabled: true,
};

export const DEFAULT_NAMES: PlayerNames = {
  playerX: 'Người chơi X',
  playerO: 'Người chơi O',
};

export function loadStats(): GameStats {
  try {
    const raw = localStorage.getItem(STATS_KEY);
    if (!raw) return DEFAULT_STATS;
    const parsed = JSON.parse(raw) as Partial<GameStats>;
    return {
      totalGames: Number(parsed.totalGames) || 0,
      xWins: Number(parsed.xWins) || 0,
      oWins: Number(parsed.oWins) || 0,
      draws: Number(parsed.draws) || 0,
    };
  } catch {
    return DEFAULT_STATS;
  }
}

export function saveStats(stats: GameStats): void {
  try {
    localStorage.setItem(STATS_KEY, JSON.stringify(stats));
  } catch {
    // Ignore storage quota errors
  }
}

export function loadSettings(): GameSettings {
  try {
    const raw = localStorage.getItem(SETTINGS_KEY);
    if (!raw) return DEFAULT_SETTINGS;
    const parsed = JSON.parse(raw) as Partial<GameSettings>;
    return {
      soundEnabled: parsed.soundEnabled ?? DEFAULT_SETTINGS.soundEnabled,
      musicEnabled: parsed.musicEnabled ?? DEFAULT_SETTINGS.musicEnabled,
      theme: parsed.theme === 'light' ? 'light' : 'dark',
      vibrationEnabled: parsed.vibrationEnabled ?? DEFAULT_SETTINGS.vibrationEnabled,
    };
  } catch {
    return DEFAULT_SETTINGS;
  }
}

export function saveSettings(settings: GameSettings): void {
  try {
    localStorage.setItem(SETTINGS_KEY, JSON.stringify(settings));
  } catch {
    // Ignore storage errors
  }
}

export function loadPlayerNames(): PlayerNames {
  try {
    const raw = localStorage.getItem(NAMES_KEY);
    if (!raw) return DEFAULT_NAMES;
    const parsed = JSON.parse(raw) as Partial<PlayerNames>;
    return {
      playerX: (parsed.playerX || DEFAULT_NAMES.playerX).trim().slice(0, 20),
      playerO: (parsed.playerO || DEFAULT_NAMES.playerO).trim().slice(0, 20),
    };
  } catch {
    return DEFAULT_NAMES;
  }
}

export function savePlayerNames(names: PlayerNames): void {
  try {
    localStorage.setItem(NAMES_KEY, JSON.stringify(names));
  } catch {
    // Ignore storage errors
  }
}
