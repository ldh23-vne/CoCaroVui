import React from 'react';
import {
  ArrowLeft,
  BarChart3,
  BookOpen,
  Bot,
  GraduationCap,
  Info,
  Moon,
  Music,
  Play,
  RotateCcw,
  Settings as SettingsIcon,
  Sun,
  User,
  Users,
  Vibrate,
  Volume2,
  VolumeX,
} from 'lucide-react';
import {
  AUTHOR_INFO,
  GameMode,
  GameSettings,
  GameStats,
  PlayerNames,
  Screen,
} from '../game/types';
import { CaroLogo, PieceO, PieceX, WinPatternCard } from './GameVisuals';

/* Reusable header bar for sub-screens */
function SubScreenHeader({ title, onBack }: { title: string; onBack: () => void }) {
  return (
    <header className="flex items-center gap-3 w-full max-w-2xl mx-auto pb-4">
      <button
        type="button"
        onClick={onBack}
        className="min-w-[44px] min-h-[44px] flex items-center justify-center rounded-xl bg-white/85 dark:bg-white/10 text-slate-800 dark:text-white border border-slate-200 dark:border-white/10 hover:bg-white dark:hover:bg-white/15 active:scale-95 transition-all cursor-pointer"
        aria-label="Quay lại"
      >
        <ArrowLeft className="w-5 h-5" />
      </button>
      <h1 className="text-xl sm:text-2xl font-display font-bold text-slate-900 dark:text-white truncate">
        {title}
      </h1>
    </header>
  );
}

/* 1. Màn hình chào */
export function SplashScreen({ onSkip }: { onSkip: () => void }) {
  return (
    <div
      onClick={onSkip}
      className="min-h-full w-full flex flex-col items-center justify-center px-6 py-12 relative overflow-hidden cursor-pointer select-none"
    >
      {/* Animated floating X and O */}
      <div className="absolute top-[14%] left-[12%] sm:left-[20%] text-[#0284C7]/25 dark:text-[#00D4FF]/30 animate-float-x pointer-events-none">
        <PieceX className="w-16 h-16 sm:w-24 sm:h-24" strokeWidth={3.2} />
      </div>
      <div className="absolute bottom-[16%] right-[10%] sm:right-[20%] text-[#FF5A36]/25 dark:text-[#FF5A36]/30 animate-float-o pointer-events-none">
        <PieceO className="w-16 h-16 sm:w-24 sm:h-24" strokeWidth={3.2} />
      </div>
      <div className="absolute top-[22%] right-[14%] text-[#FF5A36]/18 dark:text-[#FF5A36]/22 animate-float-o pointer-events-none">
        <PieceO className="w-10 h-10 sm:w-14 sm:h-14" strokeWidth={3.4} />
      </div>
      <div className="absolute bottom-[24%] left-[14%] text-[#0284C7]/18 dark:text-[#00D4FF]/22 animate-float-x pointer-events-none">
        <PieceX className="w-10 h-10 sm:w-14 sm:h-14" strokeWidth={3.4} />
      </div>

      <div className="animate-screen-enter flex flex-col items-center gap-6 z-10 text-center max-w-md">
        <CaroLogo size="lg" />
        <p className="text-base sm:text-lg font-medium text-slate-600 dark:text-indigo-100/85 leading-relaxed">
          Thử thách trí tuệ – Chinh phục mọi đối thủ
        </p>
        <div className="w-40 h-1.5 rounded-full bg-slate-200 dark:bg-white/10 overflow-hidden mt-2">
          <div className="h-full w-full bg-gradient-to-r from-[#0284C7] via-[#00D4FF] to-[#FF5A36] origin-left animate-[screenEnter_1.8s_ease-out_forwards]" />
        </div>
        <button
          type="button"
          onClick={(e) => {
            e.stopPropagation();
            onSkip();
          }}
          className="mt-2 px-5 py-2.5 text-sm font-semibold text-slate-600 dark:text-slate-300 hover:text-slate-900 dark:hover:text-white transition-colors cursor-pointer"
        >
          Chạm để bắt đầu
        </button>
      </div>
    </div>
  );
}

/* 2. Màn hình Menu chính */
export function MenuScreen({
  onNavigate,
  stats,
}: {
  onNavigate: (screen: Screen) => void;
  stats: GameStats;
}) {
  const secondaryButtons: Array<{
    screen: Screen;
    label: string;
    icon: React.ReactNode;
  }> = [
    { screen: 'guide', label: 'HƯỚNG DẪN', icon: <BookOpen className="w-5 h-5" /> },
    { screen: 'stats', label: 'THỐNG KÊ', icon: <BarChart3 className="w-5 h-5" /> },
    { screen: 'settings', label: 'CÀI ĐẶT', icon: <SettingsIcon className="w-5 h-5" /> },
    { screen: 'about', label: 'GIỚI THIỆU', icon: <Info className="w-5 h-5" /> },
  ];

  return (
    <div className="min-h-full w-full flex flex-col items-center justify-center px-5 py-10 animate-screen-enter">
      <div className="w-full max-w-md flex flex-col items-center gap-7">
        <div className="flex flex-col items-center gap-3 text-center">
          <CaroLogo size="md" />
          <p className="text-sm sm:text-base text-slate-600 dark:text-indigo-100/75">
            Thử thách trí tuệ – Chinh phục mọi đối thủ
          </p>
        </div>

        {/* Primary Play Button */}
        <button
          type="button"
          onClick={() => onNavigate('mode')}
          className="w-full min-h-[58px] px-6 py-4 rounded-2xl bg-gradient-to-r from-[#0284C7] via-[#0EA5E9] to-[#2563EB] dark:from-[#00B8E6] dark:to-[#3B82F6] text-white font-display font-bold text-lg tracking-wide flex items-center justify-center gap-3 shadow-[0_14px_30px_-8px_rgba(2,132,199,0.55)] hover:brightness-105 active:scale-[0.98] transition-all cursor-pointer"
        >
          <Play className="w-5 h-5 fill-current" />
          CHƠI NGAY
        </button>

        {/* Secondary menu grid */}
        <div className="grid grid-cols-2 gap-3 w-full">
          {secondaryButtons.map((btn) => (
            <button
              key={btn.screen}
              type="button"
              onClick={() => onNavigate(btn.screen)}
              className="min-h-[58px] px-4 py-3.5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200/90 dark:border-white/10 text-slate-800 dark:text-white font-semibold text-sm flex items-center justify-center gap-2.5 shadow-sm hover:border-[#0284C7]/50 dark:hover:border-[#00D4FF]/50 hover:bg-white dark:hover:bg-[#1F2450] active:scale-[0.97] transition-all cursor-pointer whitespace-nowrap"
            >
              <span className="text-[#0284C7] dark:text-[#00D4FF]">{btn.icon}</span>
              {btn.label}
            </button>
          ))}
        </div>

        {/* Quiet summary footer */}
        <div className="flex items-center gap-3 text-xs text-slate-500 dark:text-slate-400 tabular-nums pt-1">
          <span>Bàn cờ 15×15</span>
          <span aria-hidden="true">·</span>
          <span>{stats.totalGames} trận đã chơi</span>
          <span aria-hidden="true">·</span>
          <span>{AUTHOR_INFO.fullName}</span>
        </div>
      </div>
    </div>
  );
}

/* 3. Màn hình Chọn chế độ */
export function ModeSelectScreen({
  mode,
  names,
  onModeChange,
  onNamesChange,
  onStart,
  onBack,
}: {
  mode: GameMode;
  names: PlayerNames;
  onModeChange: (mode: GameMode) => void;
  onNamesChange: (names: PlayerNames) => void;
  onStart: () => void;
  onBack: () => void;
}) {
  return (
    <div className="min-h-full w-full flex flex-col px-5 py-6 sm:py-10 animate-screen-enter">
      <SubScreenHeader title="Chọn chế độ chơi" onBack={onBack} />

      <div className="w-full max-w-2xl mx-auto flex flex-col gap-6 mt-2">
        <div className="grid grid-cols-1 sm:grid-cols-2 gap-4">
          <button
            type="button"
            onClick={() => onModeChange('PVP')}
            className={`text-left p-5 rounded-2xl border transition-all cursor-pointer active:scale-[0.99] ${
              mode === 'PVP'
                ? 'bg-sky-50/90 dark:bg-[#00D4FF]/12 border-[#0284C7] dark:border-[#00D4FF] shadow-md'
                : 'bg-white/85 dark:bg-[#191D42]/85 border-slate-200 dark:border-white/10 hover:border-slate-300 dark:hover:border-white/25'
            }`}
          >
            <div className="w-12 h-12 rounded-xl bg-[#0284C7]/12 dark:bg-[#00D4FF]/18 text-[#0284C7] dark:text-[#00D4FF] flex items-center justify-center mb-3">
              <Users className="w-6 h-6" />
            </div>
            <h2 className="text-lg font-display font-bold text-slate-900 dark:text-white">
              Hai người chơi
            </h2>
            <p className="text-sm text-slate-600 dark:text-slate-300 mt-1 leading-relaxed">
              Thi đấu trực tiếp trên cùng một điện thoại, lần lượt đánh X và O.
            </p>
          </button>

          <button
            type="button"
            onClick={() => onModeChange('AI')}
            className={`text-left p-5 rounded-2xl border transition-all cursor-pointer active:scale-[0.99] ${
              mode === 'AI'
                ? 'bg-orange-50/90 dark:bg-[#FF5A36]/14 border-[#FF5A36] shadow-md'
                : 'bg-white/85 dark:bg-[#191D42]/85 border-slate-200 dark:border-white/10 hover:border-slate-300 dark:hover:border-white/25'
            }`}
          >
            <div className="w-12 h-12 rounded-xl bg-[#FF5A36]/12 text-[#FF5A36] flex items-center justify-center mb-3">
              <Bot className="w-6 h-6" />
            </div>
            <h2 className="text-lg font-display font-bold text-slate-900 dark:text-white">
              Chơi với máy (AI dễ)
            </h2>
            <p className="text-sm text-slate-600 dark:text-slate-300 mt-1 leading-relaxed">
              Bạn cầm quân X đi trước, máy tính tự động tìm ô trống gần quân để đáp trả.
            </p>
          </button>
        </div>

        {/* Player names */}
        <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm flex flex-col gap-4">
          <h3 className="text-sm font-semibold text-slate-700 dark:text-slate-200">
            Tên người chơi
          </h3>

          <label className="flex flex-col gap-1.5">
            <span className="flex items-center gap-2 text-sm font-medium text-[#0284C7] dark:text-[#00D4FF]">
              <PieceX className="w-4 h-4" strokeWidth={4} />
              Người chơi X (đi trước)
            </span>
            <input
              type="text"
              maxLength={20}
              value={names.playerX}
              onChange={(e) => onNamesChange({ ...names, playerX: e.target.value })}
              placeholder="Nhập tên người chơi X"
              className="w-full min-h-[46px] px-4 rounded-xl bg-slate-50 dark:bg-[#111430] border border-slate-200 dark:border-white/15 text-slate-900 dark:text-white text-sm focus:outline-none focus:ring-2 focus:ring-[#0284C7] dark:focus:ring-[#00D4FF]"
            />
          </label>

          {mode === 'PVP' ? (
            <label className="flex flex-col gap-1.5">
              <span className="flex items-center gap-2 text-sm font-medium text-[#EA4335] dark:text-[#FF5A36]">
                <PieceO className="w-4 h-4" strokeWidth={3.8} />
                Người chơi O
              </span>
              <input
                type="text"
                maxLength={20}
                value={names.playerO}
                onChange={(e) => onNamesChange({ ...names, playerO: e.target.value })}
                placeholder="Nhập tên người chơi O"
                className="w-full min-h-[46px] px-4 rounded-xl bg-slate-50 dark:bg-[#111430] border border-slate-200 dark:border-white/15 text-slate-900 dark:text-white text-sm focus:outline-none focus:ring-2 focus:ring-[#FF5A36]"
              />
            </label>
          ) : (
            <div className="flex items-center gap-3 px-4 py-3 rounded-xl bg-slate-50 dark:bg-[#111430] border border-slate-200 dark:border-white/10">
              <PieceO className="w-4 h-4 text-[#FF5A36] shrink-0" strokeWidth={3.8} />
              <span className="text-sm text-slate-600 dark:text-slate-300">
                Đối thủ O: <strong className="text-slate-900 dark:text-white">Máy tính (AI dễ)</strong>
              </span>
            </div>
          )}
        </div>

        <button
          type="button"
          onClick={onStart}
          className="w-full min-h-[56px] px-6 py-4 rounded-2xl bg-gradient-to-r from-[#0284C7] to-[#2563EB] dark:from-[#00B8E6] dark:to-[#3B82F6] text-white font-display font-bold text-base tracking-wide flex items-center justify-center gap-2.5 shadow-[0_12px_28px_-8px_rgba(2,132,199,0.5)] hover:brightness-105 active:scale-[0.98] transition-all cursor-pointer"
        >
          <Play className="w-5 h-5 fill-current" />
          BẮT ĐẦU VÁN ĐẤU
        </button>
      </div>
    </div>
  );
}

/* 6. Màn hình Hướng dẫn */
export function GuideScreen({ onBack }: { onBack: () => void }) {
  const rules = [
    'Bàn cờ tiêu chuẩn kích thước 15 × 15 ô vuông.',
    'Người chơi cầm quân X (xanh dương) luôn đi trước.',
    'Hai người chơi X và O thay phiên nhau đánh, mỗi lượt chỉ đặt đúng 1 quân.',
    'Không được đánh đè vào ô đã có quân trước đó.',
    'Người đầu tiên xếp được 5 quân liên tiếp theo hàng ngang, hàng dọc hoặc đường chéo sẽ giành chiến thắng.',
    'Nếu toàn bộ 225 ô đã kín mà chưa ai có 5 quân liên tiếp thì ván đấu kết thúc HÒA.',
  ];

  return (
    <div className="min-h-full w-full flex flex-col px-5 py-6 sm:py-10 animate-screen-enter">
      <SubScreenHeader title="Hướng dẫn chơi" onBack={onBack} />

      <div className="w-full max-w-2xl mx-auto flex flex-col gap-6 mt-2 pb-6">
        <div className="p-5 sm:p-6 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm">
          <h2 className="text-base font-display font-bold text-slate-900 dark:text-white mb-4">
            Luật chơi Caro cơ bản
          </h2>
          <ol className="flex flex-col gap-3">
            {rules.map((rule, idx) => (
              <li
                key={idx}
                className="flex items-start gap-3 text-sm sm:text-[15px] text-slate-700 dark:text-slate-200 leading-relaxed"
              >
                <span className="min-w-[26px] h-[26px] rounded-lg bg-[#0284C7]/12 dark:bg-[#00D4FF]/15 text-[#0284C7] dark:text-[#00D4FF] font-bold text-xs flex items-center justify-center shrink-0 mt-0.5 tabular-nums">
                  {idx + 1}
                </span>
                <span>{rule}</span>
              </li>
            ))}
          </ol>
        </div>

        <div className="flex flex-col gap-3">
          <h2 className="text-base font-display font-bold text-slate-900 dark:text-white">
            4 trường hợp chiến thắng (5 quân liên tiếp)
          </h2>
          <div className="grid grid-cols-2 sm:grid-cols-4 gap-3">
            <WinPatternCard title="Hàng ngang" pattern="horizontal" player="X" />
            <WinPatternCard title="Hàng dọc" pattern="vertical" player="O" />
            <WinPatternCard title="Chéo chính" pattern="diag-main" player="X" />
            <WinPatternCard title="Chéo phụ" pattern="diag-anti" player="O" />
          </div>
        </div>
      </div>
    </div>
  );
}

/* 7. Màn hình Thống kê */
export function StatsScreen({
  stats,
  onReset,
  onBack,
}: {
  stats: GameStats;
  onReset: () => void;
  onBack: () => void;
}) {
  const [confirming, setConfirming] = React.useState(false);
  const xRate = stats.totalGames > 0 ? Math.round((stats.xWins / stats.totalGames) * 100) : 0;
  const oRate = stats.totalGames > 0 ? Math.round((stats.oWins / stats.totalGames) * 100) : 0;
  const drawRate = stats.totalGames > 0 ? Math.round((stats.draws / stats.totalGames) * 100) : 0;

  return (
    <div className="min-h-full w-full flex flex-col px-5 py-6 sm:py-10 animate-screen-enter">
      <SubScreenHeader title="Thống kê trận đấu" onBack={onBack} />

      <div className="w-full max-w-2xl mx-auto flex flex-col gap-5 mt-2 pb-6">
        <div className="grid grid-cols-2 gap-3 sm:gap-4">
          <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm">
            <p className="text-xs font-medium text-slate-500 dark:text-slate-400">Tổng số trận</p>
            <p className="text-3xl font-display font-extrabold text-slate-900 dark:text-white mt-1 tabular-nums">
              {stats.totalGames}
            </p>
          </div>
          <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm">
            <p className="text-xs font-medium text-slate-500 dark:text-slate-400">Tỷ lệ thắng X</p>
            <p className="text-3xl font-display font-extrabold text-[#0284C7] dark:text-[#00D4FF] mt-1 tabular-nums">
              {xRate}%
            </p>
          </div>
          <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm">
            <p className="text-xs font-medium text-[#0284C7] dark:text-[#00D4FF]">Số trận thắng X</p>
            <p className="text-3xl font-display font-extrabold text-slate-900 dark:text-white mt-1 tabular-nums">
              {stats.xWins}
            </p>
          </div>
          <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm">
            <p className="text-xs font-medium text-[#EA4335] dark:text-[#FF5A36]">Số trận thắng O</p>
            <p className="text-3xl font-display font-extrabold text-slate-900 dark:text-white mt-1 tabular-nums">
              {stats.oWins}
            </p>
          </div>
        </div>

        <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm flex flex-col gap-4">
          <div className="flex items-center justify-between text-sm">
            <span className="font-semibold text-slate-700 dark:text-slate-200">Số trận hòa</span>
            <span className="font-bold text-slate-900 dark:text-white tabular-nums">
              {stats.draws} ({drawRate}%)
            </span>
          </div>

          {/* Distribution bar */}
          <div className="flex flex-col gap-2">
            <div className="h-3.5 w-full rounded-full overflow-hidden bg-slate-200 dark:bg-white/10 flex">
              {stats.totalGames > 0 ? (
                <>
                  <div
                    className="h-full bg-[#0284C7] dark:bg-[#00D4FF] transition-all"
                    style={{ width: `${xRate}%` }}
                  />
                  <div
                    className="h-full bg-[#FF5A36] transition-all"
                    style={{ width: `${oRate}%` }}
                  />
                  <div
                    className="h-full bg-slate-400 dark:bg-slate-500 transition-all"
                    style={{ width: `${drawRate}%` }}
                  />
                </>
              ) : null}
            </div>
            <div className="flex items-center justify-between text-xs text-slate-500 dark:text-slate-400 tabular-nums">
              <span>X thắng: {xRate}%</span>
              <span>O thắng: {oRate}%</span>
              <span>Hòa: {drawRate}%</span>
            </div>
          </div>
        </div>

        {!confirming ? (
          <button
            type="button"
            onClick={() => setConfirming(true)}
            disabled={stats.totalGames === 0}
            className="min-h-[48px] px-5 py-3 rounded-xl bg-white/85 dark:bg-white/10 border border-slate-200 dark:border-white/10 text-slate-700 dark:text-slate-200 font-semibold text-sm flex items-center justify-center gap-2 hover:bg-red-50 hover:text-red-600 hover:border-red-200 dark:hover:bg-red-500/15 dark:hover:text-red-300 disabled:opacity-45 disabled:pointer-events-none transition-colors cursor-pointer"
          >
            <RotateCcw className="w-4 h-4" />
            Đặt lại thống kê
          </button>
        ) : (
          <div className="p-4 rounded-2xl bg-red-50 dark:bg-red-500/12 border border-red-200 dark:border-red-400/30 flex flex-col sm:flex-row sm:items-center justify-between gap-3">
            <span className="text-sm font-medium text-red-700 dark:text-red-200">
              Xóa toàn bộ dữ liệu thống kê?
            </span>
            <div className="flex items-center gap-2">
              <button
                type="button"
                onClick={() => setConfirming(false)}
                className="min-h-[44px] px-4 rounded-xl bg-white dark:bg-white/10 text-slate-700 dark:text-slate-200 text-sm font-semibold cursor-pointer"
              >
                Hủy
              </button>
              <button
                type="button"
                onClick={() => {
                  onReset();
                  setConfirming(false);
                }}
                className="min-h-[44px] px-4 rounded-xl bg-red-600 text-white text-sm font-semibold hover:bg-red-700 cursor-pointer"
              >
                Xác nhận xóa
              </button>
            </div>
          </div>
        )}
      </div>
    </div>
  );
}

/* 8. Màn hình Cài đặt */
export function SettingsScreen({
  settings,
  onUpdate,
  onResetStats,
  onBack,
}: {
  settings: GameSettings;
  onUpdate: (next: GameSettings) => void;
  onResetStats: () => void;
  onBack: () => void;
}) {
  const [resetDone, setResetDone] = React.useState(false);

  const ToggleRow = ({
    icon,
    title,
    subtitle,
    checked,
    onToggle,
  }: {
    icon: React.ReactNode;
    title: string;
    subtitle: string;
    checked: boolean;
    onToggle: () => void;
  }) => (
    <button
      type="button"
      onClick={onToggle}
      role="switch"
      aria-checked={checked}
      className="w-full flex items-center justify-between gap-4 py-4 px-5 text-left hover:bg-slate-50 dark:hover:bg-white/5 transition-colors cursor-pointer"
    >
      <div className="flex items-center gap-3.5 min-w-0">
        <span className="w-10 h-10 rounded-xl bg-[#0284C7]/10 dark:bg-[#00D4FF]/15 text-[#0284C7] dark:text-[#00D4FF] flex items-center justify-center shrink-0">
          {icon}
        </span>
        <div className="min-w-0">
          <div className="text-sm font-semibold text-slate-900 dark:text-white">{title}</div>
          <div className="text-xs text-slate-500 dark:text-slate-400 truncate">{subtitle}</div>
        </div>
      </div>
      <span
        className={`relative inline-flex h-7 w-12 shrink-0 rounded-full p-0.5 transition-colors ${
          checked ? 'bg-[#0284C7] dark:bg-[#00D4FF]' : 'bg-slate-300 dark:bg-slate-600'
        }`}
      >
        <span
          className={`h-6 w-6 rounded-full bg-white shadow transition-transform ${
            checked ? 'translate-x-5' : 'translate-x-0'
          }`}
        />
      </span>
    </button>
  );

  return (
    <div className="min-h-full w-full flex flex-col px-5 py-6 sm:py-10 animate-screen-enter">
      <SubScreenHeader title="Cài đặt" onBack={onBack} />

      <div className="w-full max-w-2xl mx-auto flex flex-col gap-5 mt-2 pb-6">
        <div className="rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm divide-y divide-slate-100 dark:divide-white/10 overflow-hidden">
          <ToggleRow
            icon={settings.soundEnabled ? <Volume2 className="w-5 h-5" /> : <VolumeX className="w-5 h-5" />}
            title="Âm thanh hiệu ứng"
            subtitle="Tiếng nhấn nút, đánh quân và chiến thắng"
            checked={settings.soundEnabled}
            onToggle={() => onUpdate({ ...settings, soundEnabled: !settings.soundEnabled })}
          />
          <ToggleRow
            icon={<Music className="w-5 h-5" />}
            title="Nhạc nền"
            subtitle="Giai điệu nhẹ nhàng khi chơi game"
            checked={settings.musicEnabled}
            onToggle={() => onUpdate({ ...settings, musicEnabled: !settings.musicEnabled })}
          />
          <ToggleRow
            icon={<Vibrate className="w-5 h-5" />}
            title="Rung khi đánh quân"
            subtitle="Phản hồi rung nhẹ trên thiết bị hỗ trợ"
            checked={settings.vibrationEnabled}
            onToggle={() =>
              onUpdate({ ...settings, vibrationEnabled: !settings.vibrationEnabled })
            }
          />
        </div>

        {/* Theme selector */}
        <div className="p-5 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm flex flex-col gap-3">
          <span className="text-sm font-semibold text-slate-900 dark:text-white">
            Giao diện hiển thị
          </span>
          <div className="grid grid-cols-2 gap-2.5">
            <button
              type="button"
              onClick={() => onUpdate({ ...settings, theme: 'light' })}
              className={`min-h-[48px] px-4 rounded-xl border font-semibold text-sm flex items-center justify-center gap-2 transition-all cursor-pointer ${
                settings.theme === 'light'
                  ? 'bg-sky-50 border-[#0284C7] text-[#0284C7]'
                  : 'bg-slate-50 dark:bg-white/5 border-slate-200 dark:border-white/10 text-slate-600 dark:text-slate-300'
              }`}
            >
              <Sun className="w-4 h-4" />
              Sáng
            </button>
            <button
              type="button"
              onClick={() => onUpdate({ ...settings, theme: 'dark' })}
              className={`min-h-[48px] px-4 rounded-xl border font-semibold text-sm flex items-center justify-center gap-2 transition-all cursor-pointer ${
                settings.theme === 'dark'
                  ? 'bg-[#00D4FF]/15 border-[#00D4FF] text-[#00D4FF]'
                  : 'bg-slate-50 dark:bg-white/5 border-slate-200 dark:border-white/10 text-slate-600 dark:text-slate-300'
              }`}
            >
              <Moon className="w-4 h-4" />
              Tối
            </button>
          </div>
        </div>

        {/* Reset stats action */}
        <button
          type="button"
          onClick={() => {
            onResetStats();
            setResetDone(true);
            window.setTimeout(() => setResetDone(false), 2200);
          }}
          className="min-h-[50px] px-5 py-3 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 text-red-600 dark:text-red-300 font-semibold text-sm flex items-center justify-center gap-2 hover:bg-red-50 dark:hover:bg-red-500/15 transition-colors cursor-pointer"
        >
          <RotateCcw className="w-4 h-4" />
          {resetDone ? 'Đã đặt lại thống kê!' : 'Đặt lại thống kê'}
        </button>
      </div>
    </div>
  );
}

/* 9. Màn hình Giới thiệu */
export function AboutScreen({ onBack }: { onBack: () => void }) {
  const details = [
    { label: 'Tác giả', value: AUTHOR_INFO.fullName },
    { label: 'Mã sinh viên', value: AUTHOR_INFO.studentId },
    { label: 'Lớp', value: AUTHOR_INFO.className },
    { label: 'Học phần', value: AUTHOR_INFO.courseName },
    { label: 'Mã học phần', value: AUTHOR_INFO.courseCode },
    { label: 'Phiên bản', value: AUTHOR_INFO.version },
  ];

  return (
    <div className="min-h-full w-full flex flex-col px-5 py-6 sm:py-10 animate-screen-enter">
      <SubScreenHeader title="Giới thiệu ứng dụng" onBack={onBack} />

      <div className="w-full max-w-2xl mx-auto flex flex-col gap-5 mt-2 pb-6">
        <div className="p-6 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm flex flex-col items-center text-center gap-3">
          <CaroLogo size="sm" />
          <p className="text-sm sm:text-[15px] text-slate-600 dark:text-slate-300 max-w-md leading-relaxed">
            Trò chơi cờ Caro 15×15 được thiết kế theo phong cách game mobile hiện đại,
            phục vụ học tập học phần Phát triển ứng dụng trên thiết bị di động Android.
          </p>
        </div>

        <div className="p-5 sm:p-6 rounded-2xl bg-white/90 dark:bg-[#191D42]/90 border border-slate-200 dark:border-white/10 shadow-sm">
          <div className="flex items-center gap-2.5 mb-4">
            <GraduationCap className="w-5 h-5 text-[#0284C7] dark:text-[#00D4FF]" />
            <h2 className="text-base font-display font-bold text-slate-900 dark:text-white">
              Thông tin sinh viên thực hiện
            </h2>
          </div>
          <div className="divide-y divide-slate-100 dark:divide-white/10">
            {details.map((row) => (
              <div
                key={row.label}
                className="flex flex-col sm:flex-row sm:items-center justify-between gap-1 py-3 text-sm"
              >
                <span className="text-slate-500 dark:text-slate-400 flex items-center gap-2">
                  {row.label === 'Tác giả' && <User className="w-4 h-4" />}
                  {row.label}
                </span>
                <span className="font-semibold text-slate-900 dark:text-white sm:text-right">
                  {row.value}
                </span>
              </div>
            ))}
          </div>
        </div>
      </div>
    </div>
  );
}
