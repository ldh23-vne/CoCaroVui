package com.ludinhhung.caromaster.logic

import com.ludinhhung.caromaster.model.BOARD_SIZE
import com.ludinhhung.caromaster.model.CellCoord
import com.ludinhhung.caromaster.model.Player
import com.ludinhhung.caromaster.model.WIN_COUNT

object CaroEngine {

    private val directions = listOf(
        0 to 1,   // Ngang
        1 to 0,   // Dọc
        1 to 1,   // Chéo chính
        1 to -1   // Chéo phụ
    )

    fun createEmptyBoard(): Array<Array<Player?>> =
        Array(BOARD_SIZE) { Array<Player?>(BOARD_SIZE) { null } }

    fun copyBoard(board: Array<Array<Player?>>): Array<Array<Player?>> =
        Array(BOARD_SIZE) { r -> board[r].copyOf() }

    fun isValidMove(board: Array<Array<Player?>>, row: Int, col: Int): Boolean =
        row in 0 until BOARD_SIZE && col in 0 until BOARD_SIZE && board[row][col] == null

    /**
     * Kiểm tra 5 quân liên tiếp theo 4 hướng: Ngang, Dọc, Chéo chính, Chéo phụ.
     * Trả về danh sách các ô chiến thắng nếu thắng, ngược lại trả về null.
     */
    fun checkWin(
        board: Array<Array<Player?>>,
        row: Int,
        col: Int,
        player: Player
    ): List<CellCoord>? {
        for ((dr, dc) in directions) {
            val line = mutableListOf(CellCoord(row, col))

            var r = row + dr
            var c = col + dc
            while (r in 0 until BOARD_SIZE && c in 0 until BOARD_SIZE && board[r][c] == player) {
                line.add(CellCoord(r, c))
                r += dr
                c += dc
            }

            r = row - dr
            c = col - dc
            while (r in 0 until BOARD_SIZE && c in 0 until BOARD_SIZE && board[r][c] == player) {
                line.add(0, CellCoord(r, c))
                r -= dr
                c -= dc
            }

            if (line.size >= WIN_COUNT) {
                return line
            }
        }
        return null
    }

    fun isBoardFull(board: Array<Array<Player?>>): Boolean {
        for (r in 0 until BOARD_SIZE) {
            for (c in 0 until BOARD_SIZE) {
                if (board[r][c] == null) return false
            }
        }
        return true
    }
}
