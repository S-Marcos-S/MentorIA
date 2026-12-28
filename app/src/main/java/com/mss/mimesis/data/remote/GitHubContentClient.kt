package com.mss.mimesis.data.remote

import com.mss.mimesis.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.supervisorScope
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit

/**
 * Fetches Mimesis content from the Cloudflare R2 public bucket first, with
 * automatic fallback to GitHub Raw (configured branch, then main) and to the
 * original GitHub media release URL for lesson audio.
 */
class GitHubContentClient(
    private val repoSlug: String = BuildConfig.GITHUB_REPO,
    private val primaryBranch: String = BuildConfig.CONTENT_BRANCH,
    private val r2BaseUrl: String = BuildConfig.R2_CONTENT_BASE_URL,
) {
    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    fun buildRawUrl(relativePath: String, branch: String = primaryBranch): String {
        val cleanPath = relativePath.trimStart('/')
        return "https://raw.githubusercontent.com/$repoSlug/$branch/$cleanPath"
    }

    /** Primary public R2 URL for a repository-relative content path. */
    fun buildContentUrl(relativePath: String): String {
        val cleanPath = relativePath.trimStart('/')
        return "${r2BaseUrl.trimEnd('/')}/$cleanPath"
    }

    /** Primary R2 URL for a relative path or a known GitHub content/audio URL. */
    fun primaryUrlFor(urlOrRelativePath: String): String =
        buildCandidateUrls(urlOrRelativePath).first()

    /** GitHub fallback URL for a relative path or a known GitHub URL, if any. */
    fun fallbackUrlFor(urlOrRelativePath: String): String? =
        buildCandidateUrls(urlOrRelativePath).getOrNull(1)

    /**
     * Fetches the same file from every source in parallel and returns each
     * successful body. Callers that must never show stale content (the
     * English trail) compare the copies and keep the most complete one, so
     * one rate-limited or edge-cached source cannot hide new content while
     * another source already has it.
     */
    suspend fun fetchTextFromAllSources(relativePath: String): List<String> =
        supervisorScope {
            buildCandidateUrls(relativePath).map { url ->
                async(Dispatchers.IO) {
                    runCatching { fetchTextFromUrl(url, relativePath) }.getOrNull()
                }
            }.awaitAll().filterNotNull()
        }

    private fun fetchTextFromUrl(url: String, relativePath: String): String {
        val freshUrl = if (relativePath.endsWith(".json")) {
            url + (if (url.contains('?')) "&" else "?") +
                "t=" + System.currentTimeMillis()
        } else {
            url
        }
        val request = Request.Builder()
            .url(freshUrl)
            .header("Accept", "application/json, text/plain, */*")
            .header("Cache-Control", "no-cache")
            .build()
        httpClient.newCall(request).execute().use { response ->
            val body = response.body?.string()
            if (response.isSuccessful && body != null) return body
            throw IOException("HTTP ${response.code} for $url")
        }
    }

    suspend fun fetchText(relativePath: String): String = withContext(Dispatchers.IO) {
        val urls = buildCandidateUrls(relativePath)
        var lastError: IOException? = null
        for (url in urls) {
            // Cache-busting query on JSON: an edge-cached course.json hid
            // newly published trail nodes even with no-cache headers.
            val freshUrl = if (relativePath.endsWith(".json")) {
                url + (if (url.contains('?')) "&" else "?") +
                    "t=" + System.currentTimeMillis()
            } else {
                url
            }
            val request = Request.Builder()
                .url(freshUrl)
                .header("Accept", "application/json, text/plain, */*")
                // Content JSON must always be fresh: a stale edge-cached
                // copy would hide newly published lessons from the trail.
                .header("Cache-Control", "no-cache")
                .build()
            try {
                httpClient.newCall(request).execute().use { response ->
                    if (response.isSuccessful) {
                        val body = response.body?.string()
                        if (body != null) return@withContext body
                    } else if (response.code != 404) {
                        lastError = IOException("HTTP ${response.code} for $url")
                    }
                }
            } catch (e: IOException) {
                lastError = e
            }
        }
        throw lastError ?: IOException("Resource not found: $relativePath")
    }

    suspend fun downloadToFile(
        urlOrRelativePath: String,
        targetFile: File,
        onProgress: (Long, Long) -> Unit = { _, _ -> },
    ) = withContext(Dispatchers.IO) {
        val urls = buildCandidateUrls(urlOrRelativePath)

        var lastError: IOException? = null
        for (url in urls) {
            val request = Request.Builder().url(url).build()
            try {
                httpClient.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        if (response.code != 404) {
                            lastError = IOException("HTTP ${response.code} downloading $url")
                        }
                        return@use
                    }
                    val body = response.body ?: return@use
                    val totalBytes = body.contentLength()
                    targetFile.parentFile?.mkdirs()
                    // Unique temp per download: parallel downloads of the
                    // same target must not consume each other's .tmp file.
                    val tempFile = File.createTempFile(
                        targetFile.name, ".tmp", targetFile.parentFile,
                    )
                    body.byteStream().use { input ->
                        tempFile.outputStream().use { output ->
                            val buffer = ByteArray(16 * 1024)
                            var copied = 0L
                            var read = input.read(buffer)
                            while (read >= 0) {
                                output.write(buffer, 0, read)
                                copied += read
                                onProgress(copied, totalBytes)
                                read = input.read(buffer)
                            }
                        }
                    }
                    try {
                        if (!tempFile.renameTo(targetFile)) {
                            tempFile.copyTo(targetFile, overwrite = true)
                        }
                    } finally {
                        tempFile.delete()
                    }
                    return@withContext
                }
            } catch (e: IOException) {
                lastError = e
            }
        }
        throw lastError ?: IOException("Failed to download $urlOrRelativePath")
    }

    private fun buildCandidateUrls(urlOrRelativePath: String): List<String> {
        val value = urlOrRelativePath.trim()
        if (value.startsWith("http://") || value.startsWith("https://")) {
            // Lesson audio lives in the bucket as audio/<file>, mirroring the
            // GitHub media release asset name recorded in the manifest.
            val releaseMarker = "/releases/download/"
            if (value.contains(releaseMarker) && value.substringBefore('?').endsWith(".mp3")) {
                val fileName = value.substringBefore('?').substringAfterLast('/')
                return listOf(buildContentUrl("audio/$fileName"), value)
            }
            val rawPrefix = "https://raw.githubusercontent.com/$repoSlug/"
            if (value.startsWith(rawPrefix)) {
                val afterRepo = value.removePrefix(rawPrefix)
                val relativePath = afterRepo.substringAfter('/', "")
                if (relativePath.isNotBlank()) return buildCandidateUrls(relativePath)
            }
            return listOf(value)
        }
        val candidates = mutableListOf(buildContentUrl(value), buildRawUrl(value, primaryBranch))
        if (primaryBranch != "main") candidates += buildRawUrl(value, "main")
        return candidates.distinct()
    }
}
