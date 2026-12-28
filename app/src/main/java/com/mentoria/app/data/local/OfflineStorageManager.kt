package com.mentoria.app.data.local

import android.content.Context
import com.mentoria.app.data.model.OfflineIndex
import com.mentoria.app.data.model.OfflineLessonRecord
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

/**
 * Manages atomic local storage for cached manifests and fully downloaded
 * offline lesson bundles (written markdown, voice script, audio, mind map,
 * flashcards, and questions).
 */
class OfflineStorageManager(
    context: Context,
    private val json: Json,
) {
    private val rootDir: File = File(context.filesDir, "offline_lessons").apply { mkdirs() }
    private val indexFile: File = File(context.filesDir, "offline_index.json")
    private val cachedManifestFile: File = File(context.filesDir, "cached_manifest.json")

    private val _index = MutableStateFlow(loadIndexSync())
    val index: StateFlow<OfflineIndex> = _index.asStateFlow()

    fun lessonDir(lessonId: String): File {
        val safeId = lessonId.replace(Regex("[^a-zA-Z0-9._-]"), "_")
        return File(rootDir, safeId)
    }

    fun isDownloaded(lessonId: String): Boolean {
        val record = _index.value.lessons[lessonId] ?: return false
        return lessonDir(record.lessonId).isDirectory
    }

    fun getRecord(lessonId: String): OfflineLessonRecord? = _index.value.lessons[lessonId]

    fun totalOfflineBytes(): Long = _index.value.lessons.values.sumOf { it.bytes }

    suspend fun saveCachedManifest(rawJson: String) = withContext(Dispatchers.IO) {
        writeAtomically(cachedManifestFile, rawJson)
    }

    suspend fun readCachedManifest(): String? = withContext(Dispatchers.IO) {
        if (cachedManifestFile.isFile) cachedManifestFile.readText(Charsets.UTF_8) else null
    }

    suspend fun readTextFile(lessonId: String, fileName: String): String? = withContext(Dispatchers.IO) {
        val file = File(lessonDir(lessonId), fileName)
        if (file.isFile) file.readText(Charsets.UTF_8) else null
    }

    suspend fun writeTextFile(lessonId: String, fileName: String, content: String): Long = withContext(Dispatchers.IO) {
        val dir = lessonDir(lessonId).apply { mkdirs() }
        val file = File(dir, fileName)
        writeAtomically(file, content)
        file.length()
    }

    fun getLocalAudioFile(lessonId: String): File? {
        val record = _index.value.lessons[lessonId] ?: return null
        val audioName = record.audioFileName ?: return null
        val file = File(lessonDir(lessonId), audioName)
        return if (file.isFile) file else null
    }

    suspend fun markLessonDownloaded(
        lessonId: String,
        subjectId: String,
        audioFileName: String?,
    ) = withContext(Dispatchers.IO) {
        val dir = lessonDir(lessonId)
        val totalBytes = dir.walkTopDown().filter { it.isFile }.sumOf { it.length() }
        val updated = _index.value.lessons.toMutableMap().apply {
            put(
                lessonId,
                OfflineLessonRecord(
                    lessonId = lessonId,
                    subjectId = subjectId,
                    bytes = totalBytes,
                    downloadedAtMillis = System.currentTimeMillis(),
                    audioFileName = audioFileName,
                ),
            )
        }
        val next = OfflineIndex(lessons = updated)
        persistIndex(next)
    }

    suspend fun deleteLesson(lessonId: String) = withContext(Dispatchers.IO) {
        lessonDir(lessonId).deleteRecursively()
        val updated = _index.value.lessons.toMutableMap().apply { remove(lessonId) }
        persistIndex(OfflineIndex(lessons = updated))
    }

    suspend fun deleteAllDownloads() = withContext(Dispatchers.IO) {
        rootDir.listFiles()?.forEach { it.deleteRecursively() }
        persistIndex(OfflineIndex())
    }

    private fun loadIndexSync(): OfflineIndex {
        if (!indexFile.isFile) return OfflineIndex()
        return runCatching {
            json.decodeFromString<OfflineIndex>(indexFile.readText(Charsets.UTF_8))
        }.getOrDefault(OfflineIndex())
    }

    private fun persistIndex(next: OfflineIndex) {
        writeAtomically(indexFile, json.encodeToString(next))
        _index.value = next
    }

    // Unique temp file per write: concurrent writers sharing one .tmp
    // crashed the app when a rename consumed it before another copy.
    @Synchronized
    private fun writeAtomically(target: File, text: String) {
        runCatching {
            target.parentFile?.mkdirs()
            val temp = File.createTempFile(target.name, ".tmp", target.parentFile)
            try {
                temp.writeText(text, Charsets.UTF_8)
                if (!temp.renameTo(target)) {
                    temp.copyTo(target, overwrite = true)
                }
            } finally {
                temp.delete()
            }
        }.onFailure { error ->
            android.util.Log.e("OfflineStorage", "Failed to write ${target.name}", error)
        }
    }
}
