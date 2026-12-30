package com.ludinhhung.caromaster.logic

import com.ludinhhung.caromaster.model.BOARD_SIZE
import com.ludinhhung.caromaster.model.CellCoord
import com.ludinhhung.caromaster.model.Move
import com.ludinhhung.caromaster.model.Player
import kotlin.math.abs
import kotlin.math.max
import kotlin.random.Random

/**
 * AI mức độ dễ: ưu tiên các ô trống gần quân người chơi và quân của máy,
 * kết hợp chặn/thắng tức thời và yếu tố ngẫu nhiên để tạo trải nghiệm tự nhiên.
 */
object EasyAI {

    fun pickMove(
        board: Array<Array<Player?>>,
        history: List<Move>,
        aiPlayer: Player = Player.O
    ): CellCoord? {
        val humanPlayer = if (aiPlayer == Player.O) Player.X else Player.O

        if (history.isEmpty()) {
            return CellCoord(BOARD_SIZE / 2, BOARD_SIZE / 2)
        }

        val candidates = mutableSetOf<CellCoord>()
        for (r in 0 until BOARD_SIZE) {
            for (c in 0 until BOARD_SIZE) {
                if (board[r][c] != null) {
                    for (dr in -1..1) {
                        for (dc in -1..1) {
                            val nr = r + dr
                            val nc = c + dc
                            if (CaroEngine.isValidMove(board, nr, nc)) {
                                candidates.add(CellCoord(nr, nc))
                            }
                        }
                    }
                }
            }
        }

        if (candidates.isEmpty()) {
            for (r in 0 until BOARD_SIZE) {
                for (c in 0 until BOARD_SIZE) {
                    if (board[r][c] == null) return CellCoord(r, c)
                }
            }
            return null
        }

        val lastHuman = history.lastOrNull { it.player == humanPlayer }
        val temp = CaroEngine.copyBoard(board)

        var bestCoord: CellCoord? = null
        var bestScore = Double.NEGATIVE_INFINITY

        for (coord in candidates) {
            var score = 0.0

            // Kiểm tra nước thắng ngay của AI
            temp[coord.row][coord.col] = aiPlayer
            if (CaroEngine.checkWin(temp, coord.row, coord.col, aiPlayer) != null) {
                score += 1000.0
            }
            temp[coord.row][coord.col] = null

            // Chặn nước thắng ngay của người chơi
            temp[coord.row][coord.col] = humanPlayer
            if (CaroEngine.checkWin(temp, coord.row, coord.col, humanPlayer) != null) {
                score += 600.0
            }
            temp[coord.row][coord.col] = null

            // Ưu tiên gần quân xung quanh
            for (dr in -1..1) {
                for (dc in -1..1) {
                    if (dr == 0 && dc == 0) continue
                    val nr = coord.row + dr
                    val nc = coord.col + dc
                    if (nr in 0 until BOARD_SIZE && nc in 0 until BOARD_SIZE) {
                        if (board[nr][nc] == humanPlayer) score += 14.0
                        if (board[nr][nc] == aiPlayer) score += 10.0
                    }
                }
            }

            // Ưu tiên sát nước đi gần nhất của người chơi
            if (lastHuman != null) {
                val dist = max(abs(coord.row - lastHuman.row), abs(coord.col - lastHuman.col))
                if (dist == 1) score += 18.0
            }

            // Thêm ngẫu nhiên để AI dễ vừa sức
            score += Random.nextDouble(0.0, 22.0)

            if (score > bestScore) {
                bestScore = score
                bestCoord = coord
            }
        }

        return bestCoord
    }
}
