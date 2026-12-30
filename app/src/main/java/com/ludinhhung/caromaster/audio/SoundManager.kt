package com.ludinhhung.caromaster.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import com.ludinhhung.caromaster.model.Player
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin

/**
 * Bộ phát âm thanh tự tổng hợp bằng AudioTrack (không phụ thuộc file âm thanh ngoài).
 */
class SoundManager {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.IO)
    private var musicJob: Job? = null
    private val sampleRate = 22050

    fun playClick(enabled: Boolean) {
        if (!enabled) return
        playTone(frequency = 560.0, durationMs = 55, volume = 0.25)
    }

    fun playMove(enabled: Boolean, player: Player) {
        if (!enabled) return
        val freq = if (player == Player.X) 460.0 else 360.0
        playTone(frequency = freq, durationMs = 95, volume = 0.35)
    }

    fun playWin(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            val notes = listOf(523.25, 659.25, 783.99, 1046.5)
            for (note in notes) {
                playToneBlocking(note, durationMs = 150, volume = 0.38)
                delay(15)
            }
        }
    }

    fun playDraw(enabled: Boolean) {
        if (!enabled) return
        scope.launch {
            val notes = listOf(392.0, 349.23, 329.63)
            for (note in notes) {
                playToneBlocking(note, durationMs = 170, volume = 0.28)
                delay(20)
            }
        }
    }

    fun setMusicEnabled(enabled: Boolean) {
        if (!enabled) {
            stopMusic()
            return
        }
        if (musicJob?.isActive == true) return
        val scale = listOf(261.63, 329.63, 392.0, 493.88, 392.0, 329.63, 293.66, 392.0)
        musicJob = scope.launch {
            var idx = 0
            while (isActive) {
                playToneBlocking(scale[idx % scale.size], durationMs = 520, volume = 0.08)
                idx++
                delay(320)
            }
        }
    }

    fun stopMusic() {
        musicJob?.cancel()
        musicJob = null
    }

    fun release() {
        stopMusic()
    }

    private fun playTone(frequency: Double, durationMs: Int, volume: Double) {
        scope.launch {
            playToneBlocking(frequency, durationMs, volume)
        }
    }

    private fun playToneBlocking(frequency: Double, durationMs: Int, volume: Double) {
        try {
            val numSamples = (sampleRate * (durationMs / 1000.0)).toInt().coerceAtLeast(1)
            val buffer = ShortArray(numSamples)
            for (i in 0 until numSamples) {
                val t = i.toDouble() / sampleRate
                val envelope = exp(-4.0 * i / numSamples)
                val wave = sin(2.0 * PI * frequency * t)
                buffer[i] = (wave * envelope * volume * Short.MAX_VALUE).toInt().toShort()
            }

            val track = AudioTrack.Builder()
                .setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_GAME)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SONIFICATION)
                        .build()
                )
                .setAudioFormat(
                    AudioFormat.Builder()
                        .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                        .setSampleRate(sampleRate)
                        .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                        .build()
                )
                .setBufferSizeInBytes(buffer.size * 2)
                .setTransferMode(AudioTrack.MODE_STATIC)
                .build()

            track.write(buffer, 0, buffer.size)
            track.play()
            Thread.sleep(durationMs.toLong() + 25L)
            track.stop()
            track.release()
        } catch (_: Throwable) {
            // Tránh crash nếu thiết bị không hỗ trợ AudioTrack
        }
    }
}
