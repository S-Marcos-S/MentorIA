package com.mentoria.app.data.remote

import com.mentoria.app.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit

/**
 * Fetches MentorIA content files directly from GitHub Raw with automatic
 * fallback from the configured branch to main.
 */
class GitHubContentClient(
    private val repoSlug: String = BuildConfig.GITHUB_REPO,
    private val primaryBranch: String = BuildConfig.CONTENT_BRANCH,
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

    suspend fun fetchText(relativePath: String): String = withContext(Dispatchers.IO) {
        val urls = buildCandidateUrls(relativePath)
        var lastError: IOException? = null
        for (url in urls) {
            val request = Request.Builder()
                .url(url)
                .header("Accept", "application/json, text/plain, */*")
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
        val urls = if (urlOrRelativePath.startsWith("http://") || urlOrRelativePath.startsWith("https://")) {
            listOf(urlOrRelativePath)
        } else {
            buildCandidateUrls(urlOrRelativePath)
        }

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
                    val tempFile = File(targetFile.parentFile, "${targetFile.name}.tmp")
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
                    if (targetFile.exists()) targetFile.delete()
                    if (!tempFile.renameTo(targetFile)) {
                        tempFile.copyTo(targetFile, overwrite = true)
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

    private fun buildCandidateUrls(relativePath: String): List<String> {
        val primary = buildRawUrl(relativePath, primaryBranch)
        return if (primaryBranch != "main") {
            listOf(primary, buildRawUrl(relativePath, "main"))
        } else {
            listOf(primary)
        }
    }
}
