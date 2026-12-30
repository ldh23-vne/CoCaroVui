package com.ludinhhung.caromaster.ui.screens

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ludinhhung.caromaster.ui.components.CaroLogoBadge
import com.ludinhhung.caromaster.ui.theme.LightBluePrimary
import com.ludinhhung.caromaster.ui.theme.NeonBlue
import com.ludinhhung.caromaster.ui.theme.RedOrange
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    darkTheme: Boolean,
    onFinished: () -> Unit
) {
    val logoScale = remember { Animatable(0.6f) }
    val logoAlpha = remember { Animatable(0f) }

    val transition = rememberInfiniteTransition(label = "splashFloat")
    val floatY by transition.animateFloat(
        initialValue = -14f,
        targetValue = 14f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "floatY"
    )

    LaunchedEffect(Unit) {
        logoScale.animateTo(1f, animationSpec = tween(600))
    }
    LaunchedEffect(Unit) {
        logoAlpha.animateTo(1f, animationSpec = tween(500))
        delay(1700)
        onFinished()
    }

    val xColor = if (darkTheme) NeonBlue.copy(alpha = 0.28f) else LightBluePrimary.copy(alpha = 0.22f)
    val oColor = RedOrange.copy(alpha = 0.25f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .clickable(
                indication = null,
                interactionSource = remember { MutableInteractionSource() },
                onClick = onFinished
            ),
        contentAlignment = Alignment.Center
    ) {
        // Biểu tượng X chuyển động
        Canvas(
            modifier = Modifier
                .align(Alignment.TopStart)
                .padding(start = 36.dp, top = 110.dp)
                .offset(y = floatY.dp)
                .size(68.dp)
        ) {
            drawLine(xColor, Offset(0f, 0f), Offset(size.width, size.height), 14f, StrokeCap.Round)
            drawLine(xColor, Offset(size.width, 0f), Offset(0f, size.height), 14f, StrokeCap.Round)
        }

        // Biểu tượng O chuyển động
        Canvas(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(end = 38.dp, bottom = 120.dp)
                .offset(y = (-floatY).dp)
                .size(72.dp)
        ) {
            drawCircle(oColor, radius = size.minDimension / 2.4f, style = Stroke(width = 14f))
        }

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .scale(logoScale.value)
                .alpha(logoAlpha.value)
        ) {
            CaroLogoBadge(darkTheme = darkTheme, size = 92.dp, titleSizeSp = 38)
            Spacer(Modifier.height(14.dp))
            Text(
                text = "Thử thách trí tuệ – Chinh phục mọi đối thủ",
                fontSize = 15.sp,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                textAlign = TextAlign.Center
            )
        }
    }
}
