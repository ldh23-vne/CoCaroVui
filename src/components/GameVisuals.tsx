import React, { useEffect, useRef } from 'react';

export function PieceX({ className = 'w-6 h-6', strokeWidth = 3.2 }: { className?: string; strokeWidth?: number }) {
  return (
    <svg viewBox="0 0 36 36" fill="none" className={className} aria-hidden="true">
      <path
        d="M8 8L28 28M28 8L8 28"
        stroke="currentColor"
        strokeWidth={strokeWidth}
        strokeLinecap="round"
      />
    </svg>
  );
}

export function PieceO({ className = 'w-6 h-6', strokeWidth = 3.2 }: { className?: string; strokeWidth?: number }) {
  return (
    <svg viewBox="0 0 36 36" fill="none" className={className} aria-hidden="true">
      <circle
        cx="18"
        cy="18"
        r="10.5"
        stroke="currentColor"
        strokeWidth={strokeWidth}
      />
    </svg>
  );
}

export function CaroLogo({ size = 'md' }: { size?: 'sm' | 'md' | 'lg' }) {
  const iconBox =
    size === 'lg' ? 'w-20 h-20 rounded-3xl' : size === 'sm' ? 'w-11 h-11 rounded-2xl' : 'w-16 h-16 rounded-2xl';
  const titleSize =
    size === 'lg'
      ? 'text-4xl sm:text-5xl tracking-tight'
      : size === 'sm'
      ? 'text-xl tracking-tight'
      : 'text-3xl sm:text-4xl tracking-tight';

  return (
    <div className="flex flex-col items-center gap-3 select-none">
      <div
        className={`${iconBox} relative flex items-center justify-center bg-gradient-to-br from-[#1C2152] to-[#121536] border border-white/15 shadow-[0_14px_34px_-10px_rgba(0,212,255,0.45)]`}
      >
        <div className="grid grid-cols-2 gap-1 p-2 w-full h-full items-center justify-items-center">
          <PieceX className="w-full h-full text-[#00D4FF]" strokeWidth={3.6} />
          <PieceO className="w-full h-full text-[#FF5A36]" strokeWidth={3.4} />
          <PieceO className="w-full h-full text-[#FF5A36]/85" strokeWidth={3.4} />
          <PieceX className="w-full h-full text-[#00D4FF]/85" strokeWidth={3.6} />
        </div>
      </div>
      <div className="text-center">
        <div className={`${titleSize} font-display font-extrabold leading-none`}>
          <span className="text-[#0284C7] dark:text-[#00D4FF]">CARO</span>{' '}
          <span className="text-slate-900 dark:text-white">MASTER</span>
        </div>
      </div>
    </div>
  );
}

interface ConfettiPiece {
  x: number;
  y: number;
  vx: number;
  vy: number;
  size: number;
  rotation: number;
  vRot: number;
  color: string;
}

const CONFETTI_COLORS = ['#00D4FF', '#FF5A36', '#FFD166', '#FFFFFF', '#6366F1', '#38BDF8'];

export function ConfettiOverlay({ active }: { active: boolean }) {
  const canvasRef = useRef<HTMLCanvasElement | null>(null);

  useEffect(() => {
    if (!active) return;
    const canvas = canvasRef.current;
    if (!canvas) return;
    const ctx = canvas.getContext('2d');
    if (!ctx) return;

    const resize = () => {
      canvas.width = window.innerWidth;
      canvas.height = window.innerHeight;
    };
    resize();
    window.addEventListener('resize', resize);

    const pieces: ConfettiPiece[] = Array.from({ length: 110 }, () => ({
      x: Math.random() * canvas.width,
      y: -Math.random() * canvas.height * 0.6 - 20,
      vx: (Math.random() - 0.5) * 3.2,
      vy: 2.2 + Math.random() * 3.8,
      size: 6 + Math.random() * 7,
      rotation: Math.random() * Math.PI * 2,
      vRot: (Math.random() - 0.5) * 0.16,
      color: CONFETTI_COLORS[Math.floor(Math.random() * CONFETTI_COLORS.length)],
    }));

    let rafId = 0;
    const render = () => {
      ctx.clearRect(0, 0, canvas.width, canvas.height);
      for (const p of pieces) {
        p.x += p.vx;
        p.y += p.vy;
        p.rotation += p.vRot;
        if (p.y > canvas.height + 24) {
          p.y = -18;
          p.x = Math.random() * canvas.width;
        }
        ctx.save();
        ctx.translate(p.x, p.y);
        ctx.rotate(p.rotation);
        ctx.fillStyle = p.color;
        ctx.fillRect(-p.size / 2, -p.size * 0.35, p.size, p.size * 0.7);
        ctx.restore();
      }
      rafId = window.requestAnimationFrame(render);
    };
    rafId = window.requestAnimationFrame(render);

    return () => {
      window.cancelAnimationFrame(rafId);
      window.removeEventListener('resize', resize);
    };
  }, [active]);

  if (!active) return null;
  return (
    <canvas
      ref={canvasRef}
      className="fixed inset-0 z-50 pointer-events-none"
      aria-hidden="true"
    />
  );
}

export function WinPatternCard({
  title,
  pattern,
  player,
}: {
  title: string;
  pattern: 'horizontal' | 'vertical' | 'diag-main' | 'diag-anti';
  player: 'X' | 'O';
}) {
  const size = 5;
  const isWinning = (r: number, c: number) => {
    if (pattern === 'horizontal') return r === 2;
    if (pattern === 'vertical') return c === 2;
    if (pattern === 'diag-main') return r === c;
    return r + c === 4;
  };

  return (
    <div className="flex flex-col items-center gap-2.5 p-3.5 rounded-2xl bg-white/85 dark:bg-[#191D42]/85 border border-slate-200 dark:border-white/10 shadow-sm">
      <div className="grid grid-cols-5 gap-1">
        {Array.from({ length: size * size }).map((_, idx) => {
          const r = Math.floor(idx / size);
          const c = idx % size;
          const active = isWinning(r, c);
          return (
            <div
              key={idx}
              className={`w-6 h-6 sm:w-7 sm:h-7 rounded-md flex items-center justify-center border ${
                active
                  ? player === 'X'
                    ? 'bg-[#0284C7]/15 dark:bg-[#00D4FF]/20 border-[#0284C7] dark:border-[#00D4FF]'
                    : 'bg-[#FF5A36]/15 border-[#FF5A36]'
                  : 'bg-slate-100/80 dark:bg-white/5 border-slate-200/80 dark:border-white/10'
              }`}
            >
              {active &&
                (player === 'X' ? (
                  <PieceX className="w-4 h-4 text-[#0284C7] dark:text-[#00D4FF]" strokeWidth={3.8} />
                ) : (
                  <PieceO className="w-4 h-4 text-[#FF5A36]" strokeWidth={3.6} />
                ))}
            </div>
          );
        })}
      </div>
      <span className="text-xs font-semibold text-slate-700 dark:text-slate-200 whitespace-nowrap">
        {title}
      </span>
    </div>
  );
}
