package com.ludinhhung.caromaster.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.ludinhhung.caromaster.model.BOARD_SIZE
import com.ludinhhung.caromaster.model.CellCoord
import com.ludinhhung.caromaster.model.Move
import com.ludinhhung.caromaster.model.Player
import com.ludinhhung.caromaster.ui.theme.AmberHighlight
import com.ludinhhung.caromaster.ui.theme.LightBluePrimary
import com.ludinhhung.caromaster.ui.theme.NeonBlue
import com.ludinhhung.caromaster.ui.theme.RedOrange

@Composable
fun CaroBoardCanvas(
    board: Array<Array<Player?>>,
    lastMove: Move?,
    winningLine: List<CellCoord>,
    darkTheme: Boolean,
    enabled: Boolean,
    onCellTap: (row: Int, col: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val boardBg = if (darkTheme) Color(0xFF14183B) else Color.White
    val gridColor = if (darkTheme) Color(0x36A5B4FC) else Color(0xFFCBD5E1)
    val xColor = if (darkTheme) NeonBlue else LightBluePrimary
    val oColor = RedOrange
    val winningSet = winningLine.toSet()

    // Hiệu ứng nảy nhẹ cho quân đi mới nhất
    val popProgress by animateFloatAsState(
        targetValue = if (lastMove != null) 1f else 0f,
        animationSpec = tween(durationMillis = 180),
        label = "piecePop"
    )

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(1f)
            .shadow(12.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .background(boardBg)
            .border(
                width = 1.dp,
                color = if (darkTheme) Color.White.copy(alpha = 0.14f) else Color(0xFFE2E8F0),
                shape = RoundedCornerShape(18.dp)
            )
            .padding(8.dp)
    ) {
        Canvas(
            modifier = Modifier
                .fillMaxSize()
                .pointerInput(enabled) {
                    if (!enabled) return@pointerInput
                    detectTapGestures { offset ->
                        val cellSize = size.width / BOARD_SIZE.toFloat()
                        val col = (offset.x / cellSize).toInt().coerceIn(0, BOARD_SIZE - 1)
                        val row = (offset.y / cellSize).toInt().coerceIn(0, BOARD_SIZE - 1)
                        onCellTap(row, col)
                    }
                }
        ) {
            val cellSize = size.width / BOARD_SIZE.toFloat()

            // Highlight ô thắng và nước đi cuối cùng
            for (r in 0 until BOARD_SIZE) {
                for (c in 0 until BOARD_SIZE) {
                    val coord = CellCoord(r, c)
                    val topLeft = Offset(c * cellSize, r * cellSize)
                    val isWinCell = coord in winningSet
                    val isLastCell = lastMove?.row == r && lastMove.col == c

                    if (isWinCell) {
                        val color = if (board[r][c] == Player.X) xColor else oColor
                        drawRoundRect(
                            color = color.copy(alpha = 0.22f),
                            topLeft = topLeft,
                            size = Size(cellSize, cellSize),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                    } else if (isLastCell) {
                        drawRoundRect(
                            color = AmberHighlight.copy(alpha = 0.24f),
                            topLeft = topLeft,
                            size = Size(cellSize, cellSize),
                            cornerRadius = CornerRadius(4f, 4f)
                        )
                    }
                }
            }

            // Vẽ lưới 15x15
            for (i in 0..BOARD_SIZE) {
                val pos = i * cellSize
                drawLine(gridColor, Offset(pos, 0f), Offset(pos, size.height), strokeWidth = 1.5f)
                drawLine(gridColor, Offset(0f, pos), Offset(size.width, pos), strokeWidth = 1.5f)
            }

            // Vẽ viền đánh dấu nước đi cuối
            if (lastMove != null && winningLine.isEmpty()) {
                drawRoundRect(
                    color = AmberHighlight,
                    topLeft = Offset(lastMove.col * cellSize + 2f, lastMove.row * cellSize + 2f),
                    size = Size(cellSize - 4f, cellSize - 4f),
                    cornerRadius = CornerRadius(4f, 4f),
                    style = Stroke(width = 3f)
                )
            }

            // Vẽ các quân X và O
            for (r in 0 until BOARD_SIZE) {
                for (c in 0 until BOARD_SIZE) {
                    val piece = board[r][c] ?: continue
                    val centerX = c * cellSize + cellSize / 2f
                    val centerY = r * cellSize + cellSize / 2f
                    val isLast = lastMove?.row == r && lastMove.col == c
                    val scaleFactor = if (isLast) (0.7f + 0.3f * popProgress) else 1f
                    val radius = cellSize * 0.31f * scaleFactor
                    val strokeWidth = (cellSize * 0.12f).coerceAtLeast(3f)

                    if (piece == Player.X) {
                        drawLine(
                            color = xColor,
                            start = Offset(centerX - radius, centerY - radius),
                            end = Offset(centerX + radius, centerY + radius),
                            strokeWidth = strokeWidth,
                            cap = StrokeCap.Round
                        )
                        drawLine(
                            color = xColor,
                            start = Offset(centerX + radius, centerY - radius),
                            end = Offset(centerX - radius, centerY + radius),
                            strokeWidth = strokeWidth,
                            cap = StrokeCap.Round
                        )
                    } else {
                        drawCircle(
                            color = oColor,
                            radius = radius,
                            center = Offset(centerX, centerY),
                            style = Stroke(width = strokeWidth)
                        )
                    }
                }
            }
        }
    }
}
