package com.ludinhhung.caromaster.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Handshake
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ludinhhung.caromaster.model.CellCoord
import com.ludinhhung.caromaster.model.GameMode
import com.ludinhhung.caromaster.model.GameStatus
import com.ludinhhung.caromaster.model.Move
import com.ludinhhung.caromaster.model.Player
import com.ludinhhung.caromaster.model.PlayerNames
import com.ludinhhung.caromaster.ui.components.CaroBoardCanvas
import com.ludinhhung.caromaster.ui.components.ConfettiOverlay
import com.ludinhhung.caromaster.ui.theme.AmberHighlight
import com.ludinhhung.caromaster.ui.theme.LightBluePrimary
import com.ludinhhung.caromaster.ui.theme.NeonBlue
import com.ludinhhung.caromaster.ui.theme.RedOrange

@Composable
fun GameScreen(
    board: Array<Array<Player?>>,
    mode: GameMode,
    names: PlayerNames,
    currentPlayer: Player,
    status: GameStatus,
    winner: Player?,
    lastMove: Move?,
    winningLine: List<CellCoord>,
    xSessionWins: Int,
    oSessionWins: Int,
    paused: Boolean,
    aiThinking: Boolean,
    darkTheme: Boolean,
    onCellTap: (row: Int, col: Int) -> Unit,
    onReplay: () -> Unit,
    onTogglePause: () -> Unit,
    onExitMenu: () -> Unit
) {
    val playerXName = names.playerX.trim().ifEmpty { "Người chơi X" }
    val playerOName = if (mode == GameMode.AI) "Máy tính (AI)" else names.playerO.trim().ifEmpty { "Người chơi O" }
    val winnerName = if (winner == Player.X) playerXName else playerOName

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            // Thanh điều khiển trên cùng
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                IconButton(
                    onClick = onExitMenu,
                    modifier = Modifier
                        .size(44.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.surface)
                        .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                ) {
                    Icon(Icons.Rounded.Home, contentDescription = "Về Menu", tint = MaterialTheme.colorScheme.onSurface)
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = "CARO MASTER",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Text(
                        text = if (mode == GameMode.AI) "Đấu với máy · 15×15" else "Hai người chơi · 15×15",
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                        onClick = onTogglePause,
                        enabled = status == GameStatus.PLAYING,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                    ) {
                        Icon(
                            if (paused) Icons.Rounded.PlayArrow else Icons.Rounded.Pause,
                            contentDescription = "Tạm dừng",
                            tint = MaterialTheme.colorScheme.onSurface
                        )
                    }
                    IconButton(
                        onClick = onReplay,
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(12.dp))
                    ) {
                        Icon(Icons.Rounded.Refresh, contentDescription = "Chơi lại", tint = MaterialTheme.colorScheme.onSurface)
                    }
                }
            }

            // Thẻ thông tin người chơi và lượt hiện tại
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PlayerScoreCard(
                    label = "X",
                    name = playerXName,
                    wins = xSessionWins,
                    accentColor = if (darkTheme) NeonBlue else LightBluePrimary,
                    isActive = status == GameStatus.PLAYING && currentPlayer == Player.X,
                    statusText = if (status == GameStatus.PLAYING && currentPlayer == Player.X) "Lượt hiện tại" else "Quân X",
                    modifier = Modifier.weight(1f)
                )
                PlayerScoreCard(
                    label = "O",
                    name = playerOName,
                    wins = oSessionWins,
                    accentColor = RedOrange,
                    isActive = status == GameStatus.PLAYING && currentPlayer == Player.O,
                    statusText = when {
                        status == GameStatus.PLAYING && currentPlayer == Player.O && aiThinking -> "Đang suy nghĩ..."
                        status == GameStatus.PLAYING && currentPlayer == Player.O -> "Lượt hiện tại"
                        else -> "Quân O"
                    },
                    modifier = Modifier.weight(1f)
                )
            }

            // Bàn cờ 15x15
            CaroBoardCanvas(
                board = board,
                lastMove = lastMove,
                winningLine = winningLine,
                darkTheme = darkTheme,
                enabled = status == GameStatus.PLAYING && !paused && !aiThinking,
                onCellTap = onCellTap
            )

            // Nút thao tác dưới cùng
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = onReplay,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Chơi lại", fontWeight = FontWeight.SemiBold)
                }
                OutlinedButton(
                    onClick = onTogglePause,
                    enabled = status == GameStatus.PLAYING,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.weight(1f).height(48.dp)
                ) {
                    Icon(Icons.Rounded.Pause, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Tạm dừng", fontWeight = FontWeight.SemiBold)
                }
            }
        }

        // Hiệu ứng pháo giấy khi chiến thắng
        ConfettiOverlay(active = status == GameStatus.WON)

        // Hộp thoại tạm dừng
        if (paused && status == GameStatus.PLAYING) {
            OverlayDialogCard(
                icon = {
                    Icon(
                        Icons.Rounded.Pause,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(44.dp)
                    )
                },
                title = "Tạm dừng",
                subtitle = "Ván đấu đang được giữ nguyên.",
                primaryText = "TIẾP TỤC",
                onPrimary = onTogglePause,
                secondaryText = "CHƠI VÁN MỚI",
                onSecondary = onReplay,
                tertiaryText = "VỀ MENU",
                onTertiary = onExitMenu
            )
        }

        // Hộp thoại kết quả
        if (status == GameStatus.WON && winner != null) {
            OverlayDialogCard(
                icon = {
                    Icon(
                        Icons.Rounded.EmojiEvents,
                        contentDescription = null,
                        tint = AmberHighlight,
                        modifier = Modifier.size(56.dp)
                    )
                },
                title = "CHIẾN THẮNG!",
                subtitle = "$winnerName (Quân $winner) đã xếp đủ 5 quân liên tiếp!",
                primaryText = "CHƠI VÁN MỚI",
                onPrimary = onReplay,
                secondaryText = "VỀ MENU",
                onSecondary = onExitMenu
            )
        } else if (status == GameStatus.DRAW) {
            OverlayDialogCard(
                icon = {
                    Icon(
                        Icons.Rounded.Handshake,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.size(52.dp)
                    )
                },
                title = "HÒA",
                subtitle = "Bàn cờ đã đầy nhưng chưa có người chiến thắng.",
                primaryText = "CHƠI LẠI",
                onPrimary = onReplay,
                secondaryText = "VỀ MENU",
                onSecondary = onExitMenu
            )
        }
    }
}

@Composable
private fun PlayerScoreCard(
    label: String,
    name: String,
    wins: Int,
    accentColor: Color,
    isActive: Boolean,
    statusText: String,
    modifier: Modifier = Modifier
) {
    val bg by animateColorAsState(
        targetValue = if (isActive) accentColor.copy(alpha = 0.16f) else MaterialTheme.colorScheme.surface,
        label = "cardBg"
    )
    val borderColor by animateColorAsState(
        targetValue = if (isActive) accentColor else MaterialTheme.colorScheme.outline,
        label = "cardBorder"
    )

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .border(if (isActive) 2.dp else 1.dp, borderColor, RoundedCornerShape(16.dp))
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
            Text(
                text = label,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = accentColor
            )
            Spacer(Modifier.width(8.dp))
            Column {
                Text(
                    text = name,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = statusText,
                    fontSize = 11.sp,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    maxLines = 1
                )
            }
        }
        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "$wins",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = "Thắng",
                fontSize = 10.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun OverlayDialogCard(
    icon: @Composable () -> Unit,
    title: String,
    subtitle: String,
    primaryText: String,
    onPrimary: () -> Unit,
    secondaryText: String,
    onSecondary: () -> Unit,
    tertiaryText: String? = null,
    onTertiary: (() -> Unit)? = null
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.58f)),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 28.dp)
                .clip(RoundedCornerShape(26.dp))
                .background(MaterialTheme.colorScheme.surface)
                .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(26.dp))
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            icon()
            Text(
                text = title,
                fontSize = 24.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
            Spacer(Modifier.height(4.dp))
            Button(
                onClick = onPrimary,
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(containerColor = LightBluePrimary),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Text(primaryText, fontWeight = FontWeight.Bold, color = Color.White)
            }
            OutlinedButton(
                onClick = onSecondary,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp)
            ) {
                Text(secondaryText, fontWeight = FontWeight.SemiBold)
            }
            if (tertiaryText != null && onTertiary != null) {
                OutlinedButton(
                    onClick = onTertiary,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().height(48.dp)
                ) {
                    Text(tertiaryText, fontWeight = FontWeight.SemiBold)
                }
            }
        }
    }
}
