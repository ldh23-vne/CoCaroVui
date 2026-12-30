package com.ludinhhung.caromaster.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Group
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.SmartToy
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ludinhhung.caromaster.model.GameMode
import com.ludinhhung.caromaster.model.PlayerNames
import com.ludinhhung.caromaster.ui.components.PrimaryGameButton
import com.ludinhhung.caromaster.ui.components.SubScreenHeader
import com.ludinhhung.caromaster.ui.theme.RedOrange

@Composable
fun ModeSelectScreen(
    mode: GameMode,
    names: PlayerNames,
    onModeChange: (GameMode) -> Unit,
    onNamesChange: (PlayerNames) -> Unit,
    onStart: () -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        SubScreenHeader(title = "Chọn chế độ chơi", onBack = onBack)

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            ModeCard(
                title = "Hai người chơi",
                description = "Chơi cùng bạn bè trên cùng một điện thoại.",
                icon = Icons.Rounded.Group,
                accentColor = MaterialTheme.colorScheme.primary,
                selected = mode == GameMode.PVP,
                onClick = { onModeChange(GameMode.PVP) }
            )

            ModeCard(
                title = "Chơi với máy (AI dễ)",
                description = "Bạn cầm quân X, máy tính tự tìm ô trống gần quân để đánh.",
                icon = Icons.Rounded.SmartToy,
                accentColor = RedOrange,
                selected = mode == GameMode.AI,
                onClick = { onModeChange(GameMode.AI) }
            )

            Spacer(Modifier.height(4.dp))

            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(1.dp, MaterialTheme.colorScheme.outline, RoundedCornerShape(18.dp))
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text(
                    text = "Tên người chơi",
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )

                OutlinedTextField(
                    value = names.playerX,
                    onValueChange = { onNamesChange(names.copy(playerX = it.take(20))) },
                    label = { Text("Người chơi X (đi trước)") },
                    singleLine = true,
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                )

                if (mode == GameMode.PVP) {
                    OutlinedTextField(
                        value = names.playerO,
                        onValueChange = { onNamesChange(names.copy(playerO = it.take(20))) },
                        label = { Text("Người chơi O") },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    )
                } else {
                    Text(
                        text = "Đối thủ O: Máy tính (AI dễ)",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            PrimaryGameButton(
                text = "BẮT ĐẦU VÁN ĐẤU",
                icon = Icons.Rounded.PlayArrow,
                onClick = onStart
            )
            Spacer(Modifier.height(20.dp))
        }
    }
}

@Composable
private fun ModeCard(
    title: String,
    description: String,
    icon: ImageVector,
    accentColor: Color,
    selected: Boolean,
    onClick: () -> Unit
) {
    val borderColor = if (selected) accentColor else MaterialTheme.colorScheme.outline
    val bgColor = if (selected) accentColor.copy(alpha = 0.12f) else MaterialTheme.colorScheme.surface

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(bgColor)
            .border(if (selected) 2.dp else 1.dp, borderColor, RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .padding(18.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = accentColor,
            modifier = Modifier.size(34.dp)
        )
        Spacer(Modifier.width(14.dp))
        Column {
            Text(
                text = title,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}
