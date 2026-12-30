package com.ludinhhung.caromaster.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ludinhhung.caromaster.model.GameStats
import com.ludinhhung.caromaster.ui.components.SubScreenHeader
import com.ludinhhung.caromaster.ui.theme.LightBluePrimary
import com.ludinhhung.caromaster.ui.theme.NeonBlue
import com.ludinhhung.caromaster.ui.theme.RedOrange

@Composable
fun StatsScreen(
    stats: GameStats,
    darkTheme: Boolean,
    onResetStats: () -> Unit,
    onBack: () -> Unit
) {
    var showConfirm by remember { mutableStateOf(false) }

    val xRate = if (stats.totalGames > 0) (stats.xWins * 100f / stats.totalGames).toInt() else 0
    val oRate = if (stats.totalGames > 0) (stats.oWins * 100f / stats.totalGames).toInt() else 0
    val drawRate = if (stats.totalGames > 0) (stats.draws * 100f / stats.totalGames).toInt() else 0
    val xColor = if (darkTheme) NeonBlue else LightBluePrimary

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        SubScreenHeader(title = "Thống kê trận đấu", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Tổng số trận", "${stats.totalGames}", MaterialTheme.colorScheme.onSurface, Modifier.weight(1f))
                StatCard("Tỷ lệ thắng X", "$xRate%", xColor, Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                StatCard("Số trận thắng X", "${stats.xWins}", xColor, Modifier.weight(1f))
                StatCard("Số trận thắng O", "${stats.oWins}", RedOrange, Modifier.weight(1f))
            }

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Số trận hòa", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                    Text("${stats.draws} ($drawRate%)", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurface)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(14.dp)
                        .clip(RoundedCornerShape(7.dp))
                        .background(MaterialTheme.colorScheme.outline)
                ) {
                    if (stats.totalGames > 0) {
                        if (xRate > 0) Box(Modifier.fillMaxHeight().weight(xRate.toFloat()).background(xColor))
                        if (oRate > 0) Box(Modifier.fillMaxHeight().weight(oRate.toFloat()).background(RedOrange))
                        if (drawRate > 0) Box(Modifier.fillMaxHeight().weight(drawRate.toFloat()).background(Color.Gray))
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("X thắng: $xRate%", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("O thắng: $oRate%", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text("Hòa: $drawRate%", fontSize = 12.sp, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            OutlinedButton(
                onClick = { showConfirm = true },
                enabled = stats.totalGames > 0,
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(50.dp)
            ) {
                Icon(Icons.Rounded.DeleteOutline, contentDescription = null)
                Spacer(Modifier.width(8.dp))
                Text("Đặt lại thống kê", fontWeight = FontWeight.SemiBold)
            }
        }
    }

    if (showConfirm) {
        AlertDialog(
            onDismissRequest = { showConfirm = false },
            title = { Text("Xóa dữ liệu thống kê?") },
            text = { Text("Toàn bộ số trận thắng, thua và hòa đã lưu sẽ được đặt về 0.") },
            confirmButton = {
                TextButton(onClick = {
                    onResetStats()
                    showConfirm = false
                }) {
                    Text("Xác nhận xóa", color = RedOrange, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showConfirm = false }) {
                    Text("Hủy")
                }
            }
        )
    }
}

@Composable
private fun StatCard(
    label: String,
    value: String,
    accent: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp))
            .padding(18.dp)
    ) {
        Text(
            text = label,
            fontSize = 12.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(6.dp))
        Text(
            text = value,
            fontSize = 30.sp,
            fontWeight = FontWeight.ExtraBold,
            color = accent
        )
    }
}
