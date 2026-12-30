package com.ludinhhung.caromaster.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ludinhhung.caromaster.ui.components.SubScreenHeader
import com.ludinhhung.caromaster.ui.theme.LightBluePrimary
import com.ludinhhung.caromaster.ui.theme.NeonBlue
import com.ludinhhung.caromaster.ui.theme.RedOrange

private enum class WinPattern { HORIZONTAL, VERTICAL, DIAG_MAIN, DIAG_ANTI }

@Composable
fun GuideScreen(
    darkTheme: Boolean,
    onBack: () -> Unit
) {
    val rules = listOf(
        "Bàn cờ có kích thước tiêu chuẩn 15 × 15 ô vuông.",
        "Người chơi X (xanh dương) luôn đi trước.",
        "Hai người thay phiên nhau đánh, mỗi lượt chọn đúng 1 ô trống.",
        "Không được đánh vào ô đã có quân.",
        "Người đầu tiên có 5 quân liên tiếp theo hàng ngang, dọc hoặc chéo sẽ giành chiến thắng.",
        "Khi bàn cờ đầy mà chưa ai thắng thì ván đấu kết thúc HÒA."
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        SubScreenHeader(title = "Hướng dẫn chơi", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Luật chơi Caro cơ bản",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                rules.forEachIndexed { idx, text ->
                    Row(verticalAlignment = Alignment.Top) {
                        Text(
                            text = "${idx + 1}.",
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.width(24.dp)
                        )
                        Text(
                            text = text,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }

            Text(
                text = "Minh họa 4 trường hợp chiến thắng",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PatternIllustrationCard("Hàng ngang", WinPattern.HORIZONTAL, isX = true, darkTheme = darkTheme, modifier = Modifier.weight(1f))
                PatternIllustrationCard("Hàng dọc", WinPattern.VERTICAL, isX = false, darkTheme = darkTheme, modifier = Modifier.weight(1f))
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                PatternIllustrationCard("Chéo chính", WinPattern.DIAG_MAIN, isX = true, darkTheme = darkTheme, modifier = Modifier.weight(1f))
                PatternIllustrationCard("Chéo phụ", WinPattern.DIAG_ANTI, isX = false, darkTheme = darkTheme, modifier = Modifier.weight(1f))
            }

            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun PatternIllustrationCard(
    title: String,
    pattern: WinPattern,
    isX: Boolean,
    darkTheme: Boolean,
    modifier: Modifier = Modifier
) {
    val pieceColor = if (isX) (if (darkTheme) NeonBlue else LightBluePrimary) else RedOrange
    val gridColor = if (darkTheme) Color(0x40A5B4FC) else Color(0xFFCBD5E1)

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(16.dp))
            .padding(14.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Canvas(
            modifier = Modifier
                .size(110.dp)
                .aspectRatio(1f)
        ) {
            val cell = size.width / 5f
            for (i in 0..5) {
                drawLine(gridColor, Offset(i * cell, 0f), Offset(i * cell, size.height), 1.5f)
                drawLine(gridColor, Offset(0f, i * cell), Offset(size.width, i * cell), 1.5f)
            }
            for (r in 0..4) {
                for (c in 0..4) {
                    val active = when (pattern) {
                        WinPattern.HORIZONTAL -> r == 2
                        WinPattern.VERTICAL -> c == 2
                        WinPattern.DIAG_MAIN -> r == c
                        WinPattern.DIAG_ANTI -> r + c == 4
                    }
                    if (!active) continue
                    val cx = c * cell + cell / 2f
                    val cy = r * cell + cell / 2f
                    val rad = cell * 0.28f
                    if (isX) {
                        drawLine(pieceColor, Offset(cx - rad, cy - rad), Offset(cx + rad, cy + rad), 4f, StrokeCap.Round)
                        drawLine(pieceColor, Offset(cx + rad, cy - rad), Offset(cx - rad, cy + rad), 4f, StrokeCap.Round)
                    } else {
                        drawCircle(pieceColor, radius = rad, center = Offset(cx, cy), style = Stroke(width = 4f))
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = title,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}
