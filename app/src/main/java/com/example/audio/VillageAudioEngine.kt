package com.example.audio

import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.PI
import kotlin.math.exp
import kotlin.math.sin
import kotlin.random.Random

/**
 * Procedural Kerala village tea-shop evening soundscape synthesizer.
 * Never autoplays; starts only when the user explicitly toggles sound ON.
 * Produces gentle boiling tea kettle simmer, soft wind/evening ambience,
 * occasional melodic village bird chirps, and on-demand tea pouring audio.
 */
class VillageAudioEngine {

    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
    private var ambientJob: Job? = null
    private var pourJob: Job? = null

    @Volatile
    private var isPlaying = false

    fun setEnabled(enabled: Boolean) {
        if (enabled && !isPlaying) {
            startAmbient()
        } else if (!enabled && isPlaying) {
            stopAmbient()
        }
    }

    private fun startAmbient() {
        isPlaying = true
        ambientJob?.cancel()
        ambientJob = scope.launch {
            val sampleRate = 22050
            val chunkSamples = 2048
            val bufferSizeBytes = maxOf(
                AudioTrack.getMinBufferSize(
                    sampleRate,
                    AudioFormat.CHANNEL_OUT_MONO,
                    AudioFormat.ENCODING_PCM_16BIT
                ),
                chunkSamples * 2
            )

            val track = runCatching {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
                            .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                            .build()
                    )
                    .setAudioFormat(
                        AudioFormat.Builder()
                            .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                            .setSampleRate(sampleRate)
                            .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                            .build()
                    )
                    .setBufferSizeInBytes(bufferSizeBytes)
                    .setTransferMode(AudioTrack.MODE_STREAM)
                    .build()
            }.getOrNull() ?: return@launch

            val samples = ShortArray(chunkSamples)
            var lpNoise = 0.0
            var kettleBubble = 0.0
            var chirpPhase = 0.0
            var chirpActiveSamples = 0
            var chirpTotalSamples = 1
            var chirpBaseFreq = 2200.0
            var samplesUntilNextChirp = sampleRate * 2
            var cricketPhase = 0.0
            var timeSec = 0.0
            val rng = Random(42)

            try {
                track.play()
                while (isActive && isPlaying) {
                    for (i in 0 until chunkSamples) {
                        timeSec += 1.0 / sampleRate

                        // 1. Soft tea kettle simmering (warm low-passed pink-ish noise + occasional soft bubble)
                        val white = rng.nextDouble(-1.0, 1.0)
                        lpNoise = lpNoise * 0.92 + white * 0.08
                        if (rng.nextInt(900) == 0) {
                            kettleBubble = 0.25
                        }
                        kettleBubble *= 0.985
                        val simmer = (lpNoise * 0.14 + kettleBubble * sin(2.0 * PI * 480.0 * timeSec) * 0.06)

                        // 2. Gentle evening breeze modulation
                        val breeze = sin(2.0 * PI * 0.18 * timeSec) * 0.5 + 0.5

                        // 3. Soft village bird chirp (periodic melodic FM whistle)
                        var bird = 0.0
                        if (chirpActiveSamples > 0) {
                            val progress = 1.0 - (chirpActiveSamples.toDouble() / chirpTotalSamples)
                            val env = sin(PI * progress)
                            val freq = chirpBaseFreq + sin(progress * PI * 2.5) * 480.0
                            chirpPhase += 2.0 * PI * freq / sampleRate
                            bird = sin(chirpPhase) * env * 0.09
                            chirpActiveSamples--
                        } else {
                            samplesUntilNextChirp--
                            if (samplesUntilNextChirp <= 0) {
                                chirpTotalSamples = (sampleRate * rng.nextDouble(0.14, 0.28)).toInt()
                                chirpActiveSamples = chirpTotalSamples
                                chirpBaseFreq = rng.nextDouble(1950.0, 2950.0)
                                chirpPhase = 0.0
                                // Sometimes double chirp quickly, sometimes pause 2-5 seconds
                                samplesUntilNextChirp = if (rng.nextInt(3) == 0) {
                                    (sampleRate * 0.22).toInt()
                                } else {
                                    (sampleRate * rng.nextDouble(2.2, 5.2)).toInt()
                                }
                            }
                        }

                        // 4. Subtle distant evening cricket shimmer
                        val cricketPulse = if ((timeSec % 2.4) < 0.7) {
                            0.5 + 0.5 * sin(2.0 * PI * 14.0 * timeSec)
                        } else 0.0
                        cricketPhase += 2.0 * PI * 4250.0 / sampleRate
                        val cricket = sin(cricketPhase) * cricketPulse * 0.015

                        val mixed = (simmer * (0.7 + 0.3 * breeze) + bird + cricket)
                        val clamped = mixed.coerceIn(-0.65, 0.65)
                        samples[i] = (clamped * Short.MAX_VALUE * 0.48).toInt().toShort()
                    }
                    track.write(samples, 0, chunkSamples)
                }
            } catch (_: Throwable) {
                // Ignore audio hardware interruptions gracefully
            } finally {
                runCatching {
                    track.stop()
                    track.release()
                }
            }
        }
    }

    private fun stopAmbient() {
        isPlaying = false
        ambientJob?.cancel()
        ambientJob = null
    }

    /**
     * Plays a crisp 1.5-second tea pouring into glass sound effect when triggered interactively.
     */
    fun playTeaPourEffect(forcePlay: Boolean = false) {
        if (!isPlaying && !forcePlay) return
        pourJob?.cancel()
        pourJob = scope.launch {
            val sampleRate = 22050
            val totalSamples = (sampleRate * 1.45).toInt()
            val samples = ShortArray(totalSamples)
            val rng = Random(System.currentTimeMillis())
            var lp = 0.0
            var bp = 0.0
            var resonantPhase = 0.0

            for (i in 0 until totalSamples) {
                val t = i.toDouble() / totalSamples
                val env = sin(PI * t) * exp(-t * 0.6)
                val white = rng.nextDouble(-1.0, 1.0)
                lp = lp * 0.78 + white * 0.22
                bp = (white - lp) * 0.55

                // Rising pitch resonance as the glass fills up!
                val fillFreq = 320.0 + t * 580.0
                resonantPhase += 2.0 * PI * fillFreq / sampleRate
                val glassResonance = sin(resonantPhase) * 0.14 * t

                val sample = ((lp * 0.25 + bp * 0.22 + glassResonance) * env).coerceIn(-0.8, 0.8)
                samples[i] = (sample * Short.MAX_VALUE * 0.65).toInt().toShort()
            }

            val track = runCatching {
                AudioTrack.Builder()
                    .setAudioAttributes(
                        AudioAttributes.Builder()
                            .setUsage(AudioAttributes.USAGE_MEDIA)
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
                    .setBufferSizeInBytes(totalSamples * 2)
                    .setTransferMode(AudioTrack.MODE_STATIC)
                    .build()
            }.getOrNull() ?: return@launch

            try {
                track.write(samples, 0, totalSamples)
                track.play()
                kotlinx.coroutines.delay(1500L)
            } catch (_: Throwable) {
                // Safe no-op on emulator/audio edge cases
            } finally {
                runCatching {
                    track.stop()
                    track.release()
                }
            }
        }
    }

    fun release() {
        stopAmbient()
        pourJob?.cancel()
    }
}
