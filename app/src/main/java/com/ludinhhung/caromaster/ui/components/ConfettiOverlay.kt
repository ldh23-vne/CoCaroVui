package com.ludinhhung.caromaster.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class ConfettiParticle(
    val xFraction: Float,
    val initialY: Float,
    val speed: Float,
    val drift: Float,
    val size: Float,
    val rotationSpeed: Float,
    val color: Color
)

@Composable
fun ConfettiOverlay(
    active: Boolean,
    modifier: Modifier = Modifier
) {
    if (!active) return

    val colors = remember {
        listOf(
            Color(0xFF00D4FF),
            Color(0xFFFF5A36),
            Color(0xFFFFD166),
            Color.White,
            Color(0xFF6366F1)
        )
    }

    val particles = remember {
        List(75) {
            ConfettiParticle(
                xFraction = Random.nextFloat(),
                initialY = -Random.nextFloat() * 1.2f,
                speed = 0.25f + Random.nextFloat() * 0.45f,
                drift = (Random.nextFloat() - 0.5f) * 0.08f,
                size = 10f + Random.nextFloat() * 12f,
                rotationSpeed = (Random.nextFloat() - 0.5f) * 240f,
                color = colors[it % colors.size]
            )
        }
    }

    val tick = remember { mutableLongStateOf(0L) }
    LaunchedEffect(active) {
        val start = System.currentTimeMillis()
        while (active) {
            tick.longValue = System.currentTimeMillis() - start
            delay(16)
        }
    }

    Canvas(modifier = modifier.fillMaxSize()) {
        val elapsedSec = tick.longValue / 1000f
        for (p in particles) {
            val yFrac = ((p.initialY + elapsedSec * p.speed) % 1.25f)
            val xFrac = (p.xFraction + elapsedSec * p.drift + 2f) % 1f
            val x = xFrac * size.width
            val y = yFrac * size.height
            rotate(degrees = elapsedSec * p.rotationSpeed, pivot = Offset(x, y)) {
                drawRect(
                    color = p.color,
                    topLeft = Offset(x - p.size / 2f, y - p.size * 0.35f),
                    size = Size(p.size, p.size * 0.7f)
                )
            }
        }
    }
}
