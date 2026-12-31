package com.mss.mimesis.data.audio

import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.File
import java.util.Locale

enum class AudioEngineMode {
    MEDIA_FILE,
    TTS_VOICE,
}

data class AudioPlaybackState(
    val mode: AudioEngineMode = AudioEngineMode.TTS_VOICE,
    val isPlaying: Boolean = false,
    val isBuffering: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val speed: Float = 1.0f,
    val paragraphs: List<String> = emptyList(),
    val activeParagraphIndex: Int = 0,
    val isTtsReady: Boolean = false,
    val isOfflineAudio: Boolean = false,
)

/**
 * Unified lesson audio controller supporting both real Media3 ExoPlayer audio
 * files (.mp3/.m4a/.opus, online or offline) and automatic pt-BR Android TTS
 * narration with synchronized paragraph tracking when only a written script exists.
 */
class LessonAudioController(
    private val context: Context,
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)

    private val _state = MutableStateFlow(AudioPlaybackState())
    val state: StateFlow<AudioPlaybackState> = _state.asStateFlow()

    private var exoPlayer: ExoPlayer? = null
    private var tts: TextToSpeech? = null
    private var progressJob: Job? = null
    private var currentLessonId: String? = null
    private var paragraphStartFractions: List<Double> = emptyList()
    private var onLessonCompleted: (() -> Unit)? = null
    private var fallbackAudioUrl: String? = null
    private var fallbackTried = false

    fun loadLessonAudio(
        lessonId: String,
        localAudioPath: String?,
        remoteAudioUrl: String?,
        remoteAudioFallbackUrl: String? = null,
        transcriptText: String?,
        fallbackMarkdown: String?,
        paragraphStartSeconds: List<Double> = emptyList(),
        measuredDurationSeconds: Double? = null,
        onCompleted: () -> Unit = {},
    ) {
        if (currentLessonId == lessonId && _state.value.paragraphs.isNotEmpty()) return
        stopAll()
        currentLessonId = lessonId
        onLessonCompleted = onCompleted
        fallbackAudioUrl = remoteAudioFallbackUrl?.takeIf { it.isNotBlank() && it != remoteAudioUrl }
        fallbackTried = false

        val rawScript = transcriptText?.takeIf { it.isNotBlank() } ?: fallbackMarkdown.orEmpty()
        val paragraphs = extractCleanParagraphs(rawScript)
        // Measured paragraph starts (from aligning the real audio) win over
        // the text-weight estimate, which drifted seconds ahead of the voice.
        paragraphStartFractions = measuredStartFractions(paragraphStartSeconds, paragraphs.size, measuredDurationSeconds)
            ?: computeParagraphStartFractions(paragraphs)
        val hasLocalFile = !localAudioPath.isNullOrBlank() && File(localAudioPath).isFile
        val audioSource = when {
            hasLocalFile -> Uri.fromFile(File(localAudioPath!!)).toString()
            !remoteAudioUrl.isNullOrBlank() -> remoteAudioUrl
            else -> null
        }

        if (audioSource != null) {
            setupExoPlayer(audioSource, paragraphs, hasLocalFile)
        } else {
            setupTts(paragraphs)
        }
    }

    fun togglePlayPause() {
        val current = _state.value
        if (current.mode == AudioEngineMode.MEDIA_FILE) {
            val player = exoPlayer ?: return
            if (player.isPlaying) {
                player.pause()
            } else {
                if (player.playbackState == Player.STATE_ENDED) {
                    player.seekTo(0L)
                }
                player.play()
            }
        } else {
            if (current.isPlaying) {
                pauseTts()
            } else {
                speakFromParagraph(current.activeParagraphIndex)
            }
        }
    }

    fun seekBy(deltaMs: Long) {
        val current = _state.value
        if (current.mode == AudioEngineMode.MEDIA_FILE) {
            val player = exoPlayer ?: return
            val target = (player.currentPosition + deltaMs).coerceIn(0L, player.duration.coerceAtLeast(0L))
            player.seekTo(target)
            _state.update { it.copy(positionMs = target) }
        } else {
            val step = if (deltaMs >= 0) 1 else -1
            jumpToParagraph((current.activeParagraphIndex + step).coerceIn(0, (current.paragraphs.size - 1).coerceAtLeast(0)))
        }
    }

    fun seekToFraction(fraction: Float) {
        val clamped = fraction.coerceIn(0f, 1f)
        val current = _state.value
        if (current.mode == AudioEngineMode.MEDIA_FILE) {
            val player = exoPlayer ?: return
            val target = (player.duration.coerceAtLeast(0L) * clamped).toLong()
            player.seekTo(target)
            _state.update { it.copy(positionMs = target) }
        } else if (current.paragraphs.isNotEmpty()) {
            val idx = ((current.paragraphs.size - 1) * clamped).toInt().coerceIn(0, current.paragraphs.lastIndex)
            jumpToParagraph(idx)
        }
    }

    fun jumpToParagraph(index: Int) {
        val current = _state.value
        if (current.paragraphs.isEmpty()) return
        val safeIdx = index.coerceIn(0, current.paragraphs.lastIndex)
        if (current.mode == AudioEngineMode.TTS_VOICE) {
            val shouldPlay = current.isPlaying
            tts?.stop()
            _state.update { it.copy(activeParagraphIndex = safeIdx, isPlaying = false) }
            if (shouldPlay) {
                speakFromParagraph(safeIdx)
            }
        } else if (current.durationMs > 0L) {
            val fraction = (paragraphStartFractions.getOrNull(safeIdx) ?: 0.0).toFloat()
            seekToFraction(fraction)
            _state.update { it.copy(activeParagraphIndex = safeIdx) }
        }
    }

    fun cycleSpeed() {
        val speeds = listOf(0.75f, 1.0f, 1.25f, 1.5f, 2.0f)
        val currentSpeed = _state.value.speed
        val nextIndex = (speeds.indexOfFirst { kotlin.math.abs(it - currentSpeed) < 0.05f } + 1) % speeds.size
        val nextSpeed = speeds[nextIndex]
        _state.update { it.copy(speed = nextSpeed) }

        exoPlayer?.playbackParameters = PlaybackParameters(nextSpeed)
        tts?.setSpeechRate(nextSpeed)
        if (_state.value.mode == AudioEngineMode.TTS_VOICE && _state.value.isPlaying) {
            speakFromParagraph(_state.value.activeParagraphIndex)
        }
    }

    fun stopAll() {
        progressJob?.cancel()
        progressJob = null
        exoPlayer?.stop()
        exoPlayer?.release()
        exoPlayer = null
        tts?.stop()
        _state.update { it.copy(isPlaying = false, isBuffering = false) }
    }

    fun release() {
        stopAll()
        tts?.shutdown()
        tts = null
        currentLessonId = null
    }

    private fun setupExoPlayer(uri: String, paragraphs: List<String>, isOffline: Boolean) {
        val player = ExoPlayer.Builder(context).build().apply {
            setMediaItem(MediaItem.fromUri(uri))
            playbackParameters = PlaybackParameters(_state.value.speed)
            addListener(object : Player.Listener {
                override fun onPlayerError(error: PlaybackException) {
                    val fallback = fallbackAudioUrl
                    if (!fallbackTried && !fallback.isNullOrBlank()) {
                        // Primary R2 source failed: retry once from GitHub.
                        fallbackTried = true
                        val position = currentPosition.coerceAtLeast(0L)
                        val shouldPlay = playWhenReady
                        setMediaItem(MediaItem.fromUri(fallback))
                        prepare()
                        if (position > 0L) seekTo(position)
                        playWhenReady = shouldPlay
                    }
                }

                override fun onIsPlayingChanged(isPlaying: Boolean) {
                    _state.update { it.copy(isPlaying = isPlaying) }
                }

                override fun onPlaybackStateChanged(playbackState: Int) {
                    _state.update {
                        it.copy(
                            isBuffering = playbackState == Player.STATE_BUFFERING,
                            durationMs = duration.coerceAtLeast(0L),
                        )
                    }
                    if (playbackState == Player.STATE_ENDED) {
                        onLessonCompleted?.invoke()
                    }
                }
            })
            prepare()
        }
        exoPlayer = player
        _state.value = AudioPlaybackState(
            mode = AudioEngineMode.MEDIA_FILE,
            speed = _state.value.speed,
            paragraphs = paragraphs,
            isOfflineAudio = isOffline,
        )
        startProgressTicker()
    }

    private fun setupTts(paragraphs: List<String>) {
        val estimatedDurationMs = paragraphs.sumOf { p ->
            val words = p.split(Regex("\\s+")).size
            (words / 2.6 * 1000.0).toLong()
        }.coerceAtLeast(15_000L)

        _state.value = AudioPlaybackState(
            mode = AudioEngineMode.TTS_VOICE,
            speed = _state.value.speed,
            paragraphs = paragraphs,
            durationMs = estimatedDurationMs,
            isTtsReady = tts != null,
            isOfflineAudio = true,
        )

        if (tts == null) {
            tts = TextToSpeech(context.applicationContext) { status ->
                val ready = status == TextToSpeech.SUCCESS
                if (ready) {
                    tts?.language = Locale("pt", "BR")
                    tts?.setSpeechRate(_state.value.speed)
                    attachTtsListener()
                }
                scope.launch {
                    _state.update { it.copy(isTtsReady = ready) }
                }
            }
        } else {
            attachTtsListener()
            _state.update { it.copy(isTtsReady = true) }
        }
    }

    private fun attachTtsListener() {
        tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
            override fun onStart(utteranceId: String?) {
                val idx = utteranceId?.removePrefix("p_")?.toIntOrNull() ?: return
                scope.launch {
                    val approxPos = (_state.value.durationMs *
                        (paragraphStartFractions.getOrNull(idx) ?: 0.0)).toLong()
                    _state.update {
                        it.copy(
                            isPlaying = true,
                            activeParagraphIndex = idx,
                            positionMs = approxPos,
                        )
                    }
                }
            }

            override fun onDone(utteranceId: String?) {
                val idx = utteranceId?.removePrefix("p_")?.toIntOrNull() ?: return
                scope.launch {
                    val next = idx + 1
                    if (next < _state.value.paragraphs.size) {
                        if (_state.value.isPlaying) {
                            speakSingleParagraph(next)
                        }
                    } else {
                        _state.update {
                            it.copy(
                                isPlaying = false,
                                positionMs = it.durationMs,
                            )
                        }
                        onLessonCompleted?.invoke()
                    }
                }
            }

            @Deprecated("Deprecated in Android API")
            override fun onError(utteranceId: String?) {
                scope.launch {
                    _state.update { it.copy(isPlaying = false) }
                }
            }
        })
    }

    private fun speakFromParagraph(index: Int) {
        val paragraphs = _state.value.paragraphs
        if (paragraphs.isEmpty() || tts == null) return
        val safeIdx = index.coerceIn(0, paragraphs.lastIndex)
        _state.update { it.copy(isPlaying = true, activeParagraphIndex = safeIdx) }
        speakSingleParagraph(safeIdx)
    }

    private fun speakSingleParagraph(index: Int) {
        val rawText = _state.value.paragraphs.getOrNull(index) ?: return
        val spokenText = rawText.replace(Regex("^(Clara|Lucas)\\s*:\\s*", RegexOption.IGNORE_CASE), "")
        tts?.setSpeechRate(_state.value.speed)
        tts?.speak(spokenText, TextToSpeech.QUEUE_FLUSH, Bundle(), "p_$index")
    }

    private fun pauseTts() {
        tts?.stop()
        _state.update { it.copy(isPlaying = false) }
    }

    private fun startProgressTicker() {
        progressJob?.cancel()
        progressJob = scope.launch {
            while (isActive) {
                val player = exoPlayer
                if (player != null) {
                    val pos = player.currentPosition.coerceAtLeast(0L)
                    val dur = player.duration.coerceAtLeast(0L)
                    val totalP = _state.value.paragraphs.size
                    val activeP = if (dur > 0L && totalP > 0) {
                        activeParagraphForFraction(pos.toDouble() / dur.toDouble(), totalP)
                    } else 0
                    _state.update {
                        it.copy(
                            positionMs = pos,
                            durationMs = dur,
                            activeParagraphIndex = activeP,
                        )
                    }
                }
                delay(400L)
            }
        }
    }

    private fun extractCleanParagraphs(raw: String): List<String> {
        if (raw.isBlank()) return emptyList()
        // The narrated audio starts at the transcript heading. Everything above
        // it (title, subject, estimated duration and other metadata) is never
        // spoken; keeping it as a transcript paragraph shifted the highlight by
        // a full paragraph for the whole lesson.
        val scriptOnly = TRANSCRIPT_HEADING_REGEX.find(raw)
            ?.let { raw.substring(it.range.last + 1) }
            ?: raw
        return scriptOnly
            // Interactive block markers are placement hints for the written
            // lesson, never narrated or shown in the transcript.
            .replace(Regex("""^\[\[interactive:[^\]]*]]\s*$""", RegexOption.MULTILINE), "")
            .replace(Regex("^#.*$", RegexOption.MULTILINE), "")
            .replace(
                Regex(
                    "^-\\s*(Matéria|Tema|Duração[^:]*|Status|Voz|Formato|Apresentadores):.*$",
                    setOf(RegexOption.MULTILINE, RegexOption.IGNORE_CASE),
                ),
                "",
            )
            .replace("**", "")
            .replace("*", "")
            .split(Regex("\\n\\s*\\n+"))
            .map { it.replace(Regex("\\s+"), " ").trim().removePrefix("- ").trim() }
            .filter { it.length >= 12 }
    }

    /**
     * Start fraction (0.0..1.0) of each paragraph in the narration, weighted by
     * how long the paragraph actually takes to speak instead of giving every
     * paragraph an equal slice of the total duration. The weight mirrors the
     * narrated text: speaker labels are not spoken, sentence and comma pauses
     * and the pause between paragraphs add time, and digits are spoken as
     * words. Fractions are normalized by the real player duration, so no
     * per-lesson alignment data is required.
     */
    private fun computeParagraphStartFractions(paragraphs: List<String>): List<Double> {
        if (paragraphs.isEmpty()) return emptyList()
        val weights = paragraphs.map { paragraph ->
            val spoken = paragraph.replace(SPEAKER_PREFIX_REGEX, "")
            val sentencePauses = spoken.count { it == '.' || it == '!' || it == '?' || it == '…' }
            val commaPauses = spoken.count { it == ',' || it == ';' || it == ':' }
            val digits = spoken.count { it.isDigit() }
            // Character equivalents at roughly 15 spoken characters per second:
            // sentence pause ~0.3s, comma pause ~0.12s, paragraph pause ~0.7s,
            // each digit is spoken as a word.
            spoken.length + sentencePauses * 4.5 + commaPauses * 1.8 + digits * 4.0 + 10.5
        }
        val total = weights.sum().coerceAtLeast(1.0)
        var accumulated = 0.0
        return weights.map { weight ->
            val start = accumulated / total
            accumulated += weight
            start
        }
    }

    /**
     * Fractions from measured paragraph start seconds, when the timing data
     * matches the transcript paragraphs. The last fraction is scaled by the
     * measured audio duration stored after the starts; starts alone are
     * normalized by the final start plus a typical paragraph length when no
     * duration is present. Returns null to fall back to the estimate.
     */
    private fun measuredStartFractions(
        startSeconds: List<Double>,
        paragraphCount: Int,
        measuredDurationSeconds: Double?,
    ): List<Double>? {
        if (startSeconds.size != paragraphCount || paragraphCount == 0) return null
        if (startSeconds.any { it < 0.0 } ||
            startSeconds.zipWithNext().any { (a, b) -> b <= a }
        ) return null
        // The player duration is unknown here; fractions are relative to the
        // measured total, approximated by the last start plus the average
        // paragraph duration. The progress ticker multiplies by the real
        // duration, so a small total error shifts all starts proportionally
        // by well under a second.
        val avgParagraph = if (paragraphCount > 1) {
            (startSeconds.last() - startSeconds.first()) / (paragraphCount - 1)
        } else {
            15.0
        }
        val total = measuredDurationSeconds?.takeIf { it > startSeconds.last() }
            ?: (startSeconds.last() + avgParagraph)
        if (total <= 0.0) return null
        return startSeconds.map { (it / total).coerceIn(0.0, 0.999) }
    }

    private fun activeParagraphForFraction(fraction: Double, paragraphCount: Int): Int {
        if (paragraphStartFractions.size != paragraphCount) {
            return (fraction * paragraphCount).toInt().coerceIn(0, paragraphCount - 1)
        }
        var active = 0
        for (index in paragraphStartFractions.indices) {
            if (fraction >= paragraphStartFractions[index]) active = index else break
        }
        return active
    }

    private companion object {
        val TRANSCRIPT_HEADING_REGEX =
            Regex("^##\\s*Roteiro.*$", setOf(RegexOption.MULTILINE, RegexOption.IGNORE_CASE))
        val SPEAKER_PREFIX_REGEX =
            Regex("^(Clara|Lucas)\\s*:\\s*", RegexOption.IGNORE_CASE)
    }
}
