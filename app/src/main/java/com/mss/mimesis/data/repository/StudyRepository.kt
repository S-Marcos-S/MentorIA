package com.mss.mimesis.data.repository

import android.content.Context
import com.mss.mimesis.data.local.OfflineStorageManager
import com.mss.mimesis.data.model.ConceptWikiEntry
import com.mss.mimesis.data.model.ConceptWikiNormalizer
import com.mss.mimesis.data.model.ContentManifest
import com.mss.mimesis.data.model.DownloadState
import com.mss.mimesis.data.model.ExamEssay
import com.mss.mimesis.data.model.ExamIndex
import com.mss.mimesis.data.model.ExamQuestion
import com.mss.mimesis.data.model.FlashcardItem
import com.mss.mimesis.data.model.LessonBundle
import com.mss.mimesis.data.model.LessonItem
import com.mss.mimesis.data.model.TimingsData
import com.mss.mimesis.data.model.MindMapData
import com.mss.mimesis.data.model.OfflineIndex
import com.mss.mimesis.data.model.QuestionItem
import com.mss.mimesis.data.model.SubjectItem
import com.mss.mimesis.data.model.VideoItem
import com.mss.mimesis.data.remote.GitHubContentClient
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.io.File
import java.util.Locale

/**
 * Single source of truth for Mimesis study content.
 * Loads instantly from local cache or bundled seed manifest, syncs new AI
 * lessons from Cloudflare R2 with GitHub fallback, and downloads complete per-lesson offline bundles.
 */
class StudyRepository(
    private val context: Context,
    private val remote: GitHubContentClient,
    private val storage: OfflineStorageManager,
    private val json: Json,
) {
    private val _manifest = MutableStateFlow(ContentManifest())
    val manifest: StateFlow<ContentManifest> = _manifest.asStateFlow()

    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    private val _syncError = MutableStateFlow<String?>(null)
    val syncError: StateFlow<String?> = _syncError.asStateFlow()

    private val _downloadStates = MutableStateFlow<Map<String, DownloadState>>(emptyMap())
    val downloadStates: StateFlow<Map<String, DownloadState>> = _downloadStates.asStateFlow()

    val offlineIndex: StateFlow<OfflineIndex> = storage.index

    private val memoryCache = mutableMapOf<String, LessonBundle>()
    private var conceptIndex: Map<String, ConceptWikiEntry> = emptyMap()

    suspend fun loadLocalCatalog(): ContentManifest? {
        val initial = loadLocalOrSeedManifest()
        if (initial != null) {
            _manifest.value = initial
        }
        rebuildDownloadStatesFromIndex()
        loadConceptIndex()
        return initial
    }

    suspend fun initialize() {
        loadLocalCatalog()
        syncManifest()
    }

    suspend fun syncManifest(): Result<ContentManifest> {
        if (_isSyncing.value) return Result.success(_manifest.value)
        _isSyncing.value = true
        _syncError.value = null
        return try {
            val raw = remote.fetchText("content/manifest.json")
            val parsed = json.decodeFromString<ContentManifest>(raw)
            storage.saveCachedManifest(raw)
            _manifest.value = parsed
            Result.success(parsed)
        } catch (e: Exception) {
            _syncError.value = "Modo offline ativo"
            Result.failure(e)
        } finally {
            _isSyncing.value = false
        }
    }

    fun findLesson(lessonId: String): LessonItem? {
        for (subject in _manifest.value.subjects) {
            val found = subject.lessons.firstOrNull { it.id == lessonId }
            if (found != null) return found
        }
        return null
    }

    fun findSubject(subjectId: String) = _manifest.value.subjects.firstOrNull { it.id == subjectId }

    suspend fun loadConceptIndex(): Map<String, ConceptWikiEntry> = withContext(Dispatchers.IO) {
        if (conceptIndex.isNotEmpty()) return@withContext conceptIndex
        val loaded = runCatching {
            val jsonText = context.assets.open("seed_concept_wiki_index.json").bufferedReader().use { it.readText() }
            json.decodeFromString<Map<String, ConceptWikiEntry>>(jsonText)
        }.getOrNull() ?: emptyMap()
        conceptIndex = loaded
        loaded
    }

    fun findConceptEntry(rawTerm: String): ConceptWikiEntry? {
        val norm = ConceptWikiNormalizer.normalize(rawTerm)
        if (norm.length < 3) return null

        // 1. Direct exact match
        conceptIndex[norm]?.let { return it }

        // 2. Portuguese inflections (plural / singular)
        if (norm.endsWith("s")) {
            val withoutS = norm.removeSuffix("s")
            conceptIndex[withoutS]?.let { return it }
            if (norm.endsWith("es")) {
                conceptIndex[norm.removeSuffix("es")]?.let { return it }
            }
            if (norm.endsWith("coes")) {
                conceptIndex[norm.removeSuffix("coes") + "cao"]?.let { return it }
            }
        } else {
            conceptIndex[norm + "s"]?.let { return it }
            if (norm.endsWith("cao")) {
                conceptIndex[norm.removeSuffix("cao") + "coes"]?.let { return it }
            }
        }

        // 3. Multi-word phrase matching with strict word boundaries (never partial substrings of words!)
        val normWords = norm.split(" ").filter { it.isNotBlank() }
        if (normWords.size >= 2) {
            val paddedNorm = " $norm "
            for ((k, entry) in conceptIndex) {
                if (k.length >= 4) {
                    val kWords = k.split(" ").filter { it.isNotBlank() }
                    // If concept key is multi-word (e.g. "ciclo celular") and exists as an exact phrase inside the term
                    if (kWords.size >= 2 && paddedNorm.contains(" $k ")) {
                        return entry
                    }
                    // Or if a key is an exact standalone whole word in normWords (e.g. term = "força de atrito estático", k = "atrito")
                    if (kWords.size == 1 && normWords.contains(k)) {
                        return entry
                    }
                }
            }
        }

        return null
    }

    fun resolveConcept(
        rawTerm: String,
        currentSubjectId: String? = null,
        currentLessonId: String? = null,
    ): ConceptWikiEntry {
        val matched = findConceptEntry(rawTerm)
        if (matched != null) {
            return matched
        }

        val subject = _manifest.value.subjects.firstOrNull { it.id == currentSubjectId }
        return ConceptWikiEntry(
            term = rawTerm.trim(),
            subjectId = currentSubjectId ?: "geral",
            subjectName = subject?.name ?: "Conceito ENEM",
            accentColor = subject?.accentColor ?: "#748FFC",
            lessonId = "",
            lessonTitle = "Conceito em Catalogação",
            lessonSummary = "O conceito \"${rawTerm.trim()}\" está sendo estruturado pelo cronograma editorial do Mimesis.",
            definition = "Conceito em processo de catalogação para os estudos do ENEM.",
            durationMinutes = 0,
            hasLesson = false,
        )
    }

    fun hasConceptEntry(rawTerm: String): Boolean {
        val entry = findConceptEntry(rawTerm) ?: return false
        return (entry.hasLesson && entry.lessonId.isNotBlank()) ||
            entry.definition.isNotBlank() ||
            entry.lessonSummary.isNotBlank()
    }

    fun hasConceptLesson(rawTerm: String): Boolean = hasConceptEntry(rawTerm)

    fun getDownloadState(lessonId: String): DownloadState {
        return _downloadStates.value[lessonId] ?: run {
            val rec = storage.getRecord(lessonId)
            if (rec != null) DownloadState.Downloaded(rec.bytes, rec.downloadedAtMillis)
            else DownloadState.NotDownloaded
        }
    }

    /**
     * Loads only the questions of a lesson, for the onboarding placement test.
     */
    suspend fun loadQuestions(lesson: LessonItem): List<QuestionItem> = withContext(Dispatchers.IO) {
        val isOffline = storage.isDownloaded(lesson.id)
        val raw = loadTextAsset(lesson.id, "questions.json", lesson.questionsFile, isOffline)
        raw?.let {
            runCatching { json.decodeFromString<List<QuestionItem>>(it) }.getOrDefault(emptyList())
        } ?: emptyList()
    }

    /** Official past ENEM exams index; new years arrive as content only. */
    suspend fun loadExamIndex(): ExamIndex? = withContext(Dispatchers.IO) {
        runCatching {
            json.decodeFromString<ExamIndex>(remote.fetchText("content/exams/enem/index.json"))
        }.getOrNull()
    }

    suspend fun loadExamQuestions(file: String): List<ExamQuestion> = withContext(Dispatchers.IO) {
        runCatching {
            json.decodeFromString<List<ExamQuestion>>(remote.fetchText(file))
        }.getOrDefault(emptyList())
    }

    suspend fun loadExamEssay(file: String): ExamEssay? = withContext(Dispatchers.IO) {
        runCatching { json.decodeFromString<ExamEssay>(remote.fetchText(file)) }.getOrNull()
    }

    fun examImageUrls(path: String): Pair<String, String?> =
        remote.primaryUrlFor(path) to remote.fallbackUrlFor(path)

    suspend fun loadFlashcards(lesson: LessonItem): List<FlashcardItem> = withContext(Dispatchers.IO) {
        val isOffline = storage.isDownloaded(lesson.id)
        val raw = loadTextAsset(lesson.id, "flashcards.json", lesson.flashcardsFile, isOffline)
        raw?.let {
            runCatching { json.decodeFromString<List<FlashcardItem>>(it) }.getOrDefault(emptyList())
        } ?: emptyList()
    }

    suspend fun loadLessonBundle(lesson: LessonItem): Result<LessonBundle> = withContext(Dispatchers.IO) {
        val isOffline = storage.isDownloaded(lesson.id)
        if (!isOffline) {
            memoryCache[lesson.id]?.let { return@withContext Result.success(it) }
        }

        return@withContext runCatching {
            val textMd = loadTextAsset(lesson.id, "lesson.md", lesson.textFile, isOffline)
            val voiceMd = loadTextAsset(lesson.id, "voice.md", lesson.voiceFile, isOffline)
            val mindMapRaw = loadTextAsset(lesson.id, "mindmap.json", lesson.mindMapFile, isOffline)
            val flashcardsRaw = loadTextAsset(lesson.id, "flashcards.json", lesson.flashcardsFile, isOffline)
            val questionsRaw = loadTextAsset(lesson.id, "questions.json", lesson.questionsFile, isOffline)
            val videosRaw = loadTextAsset(lesson.id, "videos.json", lesson.videosFile, isOffline)
            val timingsRaw = loadTextAsset(lesson.id, "timings.json", lesson.timingsFile, isOffline)
            val paragraphStartSeconds = timingsRaw?.let {
                runCatching {
                    json.decodeFromString<TimingsData>(it).paragraphStartSeconds
                }.getOrDefault(emptyList())
            } ?: emptyList()

            val mindMap = mindMapRaw?.let {
                runCatching { json.decodeFromString<MindMapData>(it) }.getOrNull()
            }
            val flashcards = flashcardsRaw?.let {
                runCatching { json.decodeFromString<List<FlashcardItem>>(it) }.getOrDefault(emptyList())
            } ?: emptyList()
            val questions = questionsRaw?.let {
                runCatching { json.decodeFromString<List<QuestionItem>>(it) }.getOrDefault(emptyList())
            } ?: emptyList()
            val videos = videosRaw?.let {
                runCatching { json.decodeFromString<List<VideoItem>>(it) }.getOrDefault(emptyList())
            } ?: emptyList()

            val localAudio = storage.getLocalAudioFile(lesson.id)?.absolutePath
            val audioSource = lesson.audioUrl?.takeIf { it.isNotBlank() }
                ?: lesson.audioFile?.takeIf { it.isNotBlank() }
            val remoteAudio = audioSource?.let { remote.primaryUrlFor(it) }
            val remoteAudioFallback = audioSource?.let { remote.fallbackUrlFor(it) }

            val imageModels = mutableMapOf<String, Any>()
            val imageFallbackModels = mutableMapOf<String, Any>()
            val lessonLocalDir = storage.lessonDir(lesson.id)
            for (remoteImgPath in lesson.imageFiles) {
                val fileName = remoteImgPath.substringAfterLast('/')
                val relativeKey = "images/$fileName"
                val localImg = File(lessonLocalDir, relativeKey)
                val resolved: Any = if (isOffline && localImg.isFile) {
                    localImg
                } else {
                    remote.buildContentUrl(remoteImgPath)
                }
                imageModels[relativeKey] = resolved
                imageModels[fileName] = resolved
                if (!(isOffline && localImg.isFile)) {
                    val fallback = remote.buildRawUrl(remoteImgPath)
                    imageFallbackModels[relativeKey] = fallback
                    imageFallbackModels[fileName] = fallback
                }
            }

            val bundle = LessonBundle(
                lesson = lesson,
                writtenMarkdown = textMd,
                voiceTranscript = voiceMd,
                paragraphStartSeconds = paragraphStartSeconds,
                localAudioPath = localAudio,
                remoteAudioUrl = remoteAudio,
                remoteAudioFallbackUrl = remoteAudioFallback,
                mindMap = mindMap,
                flashcards = flashcards,
                questions = questions,
                videos = videos,
                imageModels = imageModels,
                imageFallbackModels = imageFallbackModels,
                isOffline = isOffline,
            )
            memoryCache[lesson.id] = bundle
            bundle
        }
    }

    suspend fun downloadLesson(lesson: LessonItem): Result<Unit> = withContext(Dispatchers.IO) {
        setDownloadState(lesson.id, DownloadState.Downloading(0.05f))
        return@withContext try {
            val textTasks = buildList<Pair<String, String>> {
                lesson.textFile?.let { add("lesson.md" to it) }
                lesson.voiceFile?.let { add("voice.md" to it) }
                lesson.mindMapFile?.let { add("mindmap.json" to it) }
                lesson.flashcardsFile?.let { add("flashcards.json" to it) }
                lesson.questionsFile?.let { add("questions.json" to it) }
                lesson.videosFile?.let { add("videos.json" to it) }
                lesson.timingsFile?.let { add("timings.json" to it) }
            }
            val audioSource = lesson.audioUrl?.takeIf { it.isNotBlank() } ?: lesson.audioFile?.takeIf { it.isNotBlank() }
            val totalSteps = (textTasks.size + lesson.imageFiles.size + if (audioSource != null) 1 else 0).coerceAtLeast(1)
            var completed = 0

            for ((localName, remotePath) in textTasks) {
                val content = remote.fetchText(remotePath)
                storage.writeTextFile(lesson.id, localName, content)
                completed++
                setDownloadState(
                    lesson.id,
                    DownloadState.Downloading((completed.toFloat() / totalSteps.toFloat()).coerceIn(0.1f, 0.95f)),
                )
            }

            for (remoteImgPath in lesson.imageFiles) {
                val fileName = remoteImgPath.substringAfterLast('/')
                val targetImg = File(storage.lessonDir(lesson.id), "images/$fileName")
                remote.downloadToFile(remoteImgPath, targetImg)
                completed++
                setDownloadState(
                    lesson.id,
                    DownloadState.Downloading((completed.toFloat() / totalSteps.toFloat()).coerceIn(0.1f, 0.95f)),
                )
            }

            var savedAudioName: String? = null
            if (audioSource != null) {
                val ext = audioSource.substringAfterLast('.', "mp3").substringBefore('?').take(6)
                savedAudioName = "audio.$ext"
                val targetAudio = File(storage.lessonDir(lesson.id), savedAudioName)
                remote.downloadToFile(audioSource, targetAudio) { copied, total ->
                    if (total > 0) {
                        val stepFraction = copied.toFloat() / total.toFloat()
                        val overall = (completed + stepFraction) / totalSteps.toFloat()
                        setDownloadState(lesson.id, DownloadState.Downloading(overall.coerceIn(0.1f, 0.98f)))
                    }
                }
            }

            storage.markLessonDownloaded(
                lessonId = lesson.id,
                subjectId = lesson.subjectId,
                audioFileName = savedAudioName,
            )
            memoryCache.remove(lesson.id)
            val record = storage.getRecord(lesson.id)
            setDownloadState(
                lesson.id,
                DownloadState.Downloaded(
                    bytes = record?.bytes ?: lesson.totalBytes,
                    downloadedAtMillis = record?.downloadedAtMillis ?: System.currentTimeMillis(),
                ),
            )
            Result.success(Unit)
        } catch (e: Exception) {
            setDownloadState(lesson.id, DownloadState.Error("Falha ao baixar"))
            Result.failure(e)
        }
    }

    suspend fun removeOfflineLesson(lessonId: String) {
        storage.deleteLesson(lessonId)
        memoryCache.remove(lessonId)
        setDownloadState(lessonId, DownloadState.NotDownloaded)
    }

    suspend fun removeAllDownloads() {
        storage.deleteAllDownloads()
        memoryCache.clear()
        _downloadStates.value = emptyMap()
    }

    fun totalOfflineBytes(): Long = storage.totalOfflineBytes()

    private suspend fun loadTextAsset(
        lessonId: String,
        localFileName: String,
        remotePath: String?,
        isOffline: Boolean,
    ): String? {
        if (remotePath.isNullOrBlank()) return null
        if (isOffline) {
            val local = storage.readTextFile(lessonId, localFileName)
            if (local != null) return local
        }
        return remote.fetchText(remotePath)
    }

    private suspend fun loadLocalOrSeedManifest(): ContentManifest? = withContext(Dispatchers.IO) {
        val cached = storage.readCachedManifest()
        if (cached != null) {
            runCatching { json.decodeFromString<ContentManifest>(cached) }.getOrNull()?.let { return@withContext it }
        }
        runCatching {
            val seed = context.assets.open("seed_manifest.json").bufferedReader().use { it.readText() }
            json.decodeFromString<ContentManifest>(seed)
        }.getOrNull()
    }

    private fun rebuildDownloadStatesFromIndex() {
        val states = storage.index.value.lessons.mapValues { (_, record) ->
            DownloadState.Downloaded(record.bytes, record.downloadedAtMillis)
        }
        _downloadStates.value = states
    }

    private fun setDownloadState(lessonId: String, state: DownloadState) {
        _downloadStates.update { it + (lessonId to state) }
    }
}
