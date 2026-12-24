package com.mentoria.app.data.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import com.mentoria.app.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import okhttp3.OkHttpClient
import okhttp3.Request
import java.io.File
import java.io.IOException
import java.util.concurrent.TimeUnit

@Serializable
data class GitHubReleaseDto(
    @SerialName("tag_name") val tagName: String = "",
    val name: String = "",
    val body: String = "",
    val prerelease: Boolean = false,
    val draft: Boolean = false,
    @SerialName("html_url") val htmlUrl: String = "",
    val assets: List<GitHubReleaseAssetDto> = emptyList(),
)

@Serializable
data class GitHubReleaseAssetDto(
    val name: String = "",
    @SerialName("browser_download_url") val downloadUrl: String = "",
    val size: Long = 0L,
)

data class UpdateInfo(
    val versionName: String,
    val tagName: String,
    val isBeta: Boolean,
    val changelog: String,
    val apkDownloadUrl: String,
    val apkSizeBytes: Long,
    val releaseUrl: String,
)

sealed interface UpdateUiState {
    data object Idle : UpdateUiState
    data object Checking : UpdateUiState
    data object UpToDate : UpdateUiState
    data class Available(val info: UpdateInfo) : UpdateUiState
    data class Downloading(val info: UpdateInfo, val progress: Float) : UpdateUiState
    data class ReadyToInstall(val info: UpdateInfo, val apkFile: File) : UpdateUiState
    data class Error(val message: String) : UpdateUiState
}

/**
 * Checks GitHub Releases for newer MentorIA APK versions, supports opting into
 * beta pre-releases, downloads the APK with progress reporting, and launches
 * Android's native package installer via FileProvider.
 */
class AppUpdateManager(
    private val context: Context,
    private val json: Json,
    private val repoSlug: String = BuildConfig.GITHUB_REPO,
) {
    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(15, TimeUnit.SECONDS)
        .readTimeout(60, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    private val _state = MutableStateFlow<UpdateUiState>(UpdateUiState.Idle)
    val state: StateFlow<UpdateUiState> = _state.asStateFlow()

    suspend fun checkForUpdates(includeBeta: Boolean): UpdateUiState = withContext(Dispatchers.IO) {
        _state.value = UpdateUiState.Checking
        val url = "https://api.github.com/repos/$repoSlug/releases?per_page=15"
        val request = Request.Builder()
            .url(url)
            .header("Accept", "application/vnd.github+json")
            .header("User-Agent", "MentorIA-Android/${BuildConfig.VERSION_NAME}")
            .build()

        val resultState = try {
            httpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    throw IOException("HTTP ${response.code}")
                }
                val raw = response.body?.string().orEmpty()
                val releases = json.decodeFromString<List<GitHubReleaseDto>>(raw)
                val best = selectLatestUpdate(
                    releases = releases,
                    currentVersion = BuildConfig.VERSION_NAME,
                    includeBeta = includeBeta,
                )
                if (best != null) UpdateUiState.Available(best) else UpdateUiState.UpToDate
            }
        } catch (_: Exception) {
            UpdateUiState.Error("Não foi possível verificar atualizações agora.")
        }

        _state.value = resultState
        resultState
    }

    suspend fun downloadAndPrepareApk(info: UpdateInfo): Result<File> = withContext(Dispatchers.IO) {
        _state.value = UpdateUiState.Downloading(info, 0.02f)
        return@withContext try {
            val updatesDir = File(context.cacheDir, "updates").apply { mkdirs() }
            // Remove older cached APKs before downloading a new release.
            updatesDir.listFiles()?.forEach { it.delete() }
            val targetFile = File(updatesDir, "mentoria-${info.versionName}.apk")
            val tempFile = File(updatesDir, "mentoria-${info.versionName}.apk.tmp")

            val request = Request.Builder()
                .url(info.apkDownloadUrl)
                .header("User-Agent", "MentorIA-Android/${BuildConfig.VERSION_NAME}")
                .build()

            httpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    throw IOException("HTTP ${response.code}")
                }
                val body = response.body ?: throw IOException("Empty APK response")
                val total = body.contentLength().takeIf { it > 0L } ?: info.apkSizeBytes
                body.byteStream().use { input ->
                    tempFile.outputStream().use { output ->
                        val buffer = ByteArray(16 * 1024)
                        var copied = 0L
                        var read = input.read(buffer)
                        while (read >= 0) {
                            output.write(buffer, 0, read)
                            copied += read
                            if (total > 0L) {
                                val pct = (copied.toFloat() / total.toFloat()).coerceIn(0.02f, 0.99f)
                                _state.value = UpdateUiState.Downloading(info, pct)
                            }
                            read = input.read(buffer)
                        }
                    }
                }
            }

            if (targetFile.exists()) targetFile.delete()
            if (!tempFile.renameTo(targetFile)) {
                tempFile.copyTo(targetFile, overwrite = true)
                tempFile.delete()
            }

            _state.value = UpdateUiState.ReadyToInstall(info, targetFile)
            Result.success(targetFile)
        } catch (_: Exception) {
            _state.value = UpdateUiState.Error("Falha ao baixar a atualização.")
            Result.failure(IOException("APK download failed"))
        }
    }

    fun launchApkInstaller(activityContext: Context, apkFile: File): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O &&
            !activityContext.packageManager.canRequestPackageInstalls()
        ) {
            val settingsIntent = Intent(
                Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                Uri.parse("package:${activityContext.packageName}"),
            ).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            activityContext.startActivity(settingsIntent)
            return false
        }

        val apkUri = FileProvider.getUriForFile(
            activityContext,
            "${activityContext.packageName}.fileprovider",
            apkFile,
        )
        val installIntent = Intent(Intent.ACTION_VIEW).apply {
            setDataAndType(apkUri, "application/vnd.android.package-archive")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        activityContext.startActivity(installIntent)
        return true
    }

    companion object {
        private val SEMVER_REGEX = Regex("""v?(\d+)\.(\d+)\.(\d+)""")

        fun selectLatestUpdate(
            releases: List<GitHubReleaseDto>,
            currentVersion: String,
            includeBeta: Boolean,
        ): UpdateInfo? {
            val candidates = releases
                .filter { !it.draft }
                .filter { !it.tagName.equals("latest", ignoreCase = true) }
                .mapNotNull { release ->
                    val isBeta = release.prerelease || release.tagName.contains("beta", ignoreCase = true)
                    if (isBeta && !includeBeta) return@mapNotNull null

                    val apkAsset = release.assets.firstOrNull {
                        it.name.endsWith(".apk", ignoreCase = true) && it.downloadUrl.isNotBlank()
                    } ?: return@mapNotNull null

                    val versionStr = extractCleanVersion(release.tagName) ?: return@mapNotNull null
                    if (compareSemanticVersions(versionStr, currentVersion) <= 0) return@mapNotNull null

                    UpdateInfo(
                        versionName = versionStr,
                        tagName = release.tagName,
                        isBeta = isBeta,
                        changelog = cleanReleaseNotes(release.body),
                        apkDownloadUrl = apkAsset.downloadUrl,
                        apkSizeBytes = apkAsset.size,
                        releaseUrl = release.htmlUrl,
                    )
                }

            return candidates.maxWithOrNull { a, b ->
                compareSemanticVersions(a.versionName, b.versionName)
            }
        }

        fun extractCleanVersion(raw: String): String? {
            val match = SEMVER_REGEX.find(raw) ?: return null
            return "${match.groupValues[1]}.${match.groupValues[2]}.${match.groupValues[3]}"
        }

        fun compareSemanticVersions(a: String, b: String): Int {
            val partsA = parseSemverParts(a)
            val partsB = parseSemverParts(b)
            for (i in 0..2) {
                if (partsA[i] != partsB[i]) return partsA[i].compareTo(partsB[i])
            }
            return 0
        }

        private fun parseSemverParts(raw: String): List<Int> {
            val match = SEMVER_REGEX.find(raw) ?: return listOf(0, 0, 0)
            return listOf(
                match.groupValues[1].toIntOrNull() ?: 0,
                match.groupValues[2].toIntOrNull() ?: 0,
                match.groupValues[3].toIntOrNull() ?: 0,
            )
        }

        private fun cleanReleaseNotes(rawBody: String): String {
            return rawBody
                .substringBefore("### Direct APK Download")
                .trim()
                .ifBlank { "Melhorias de desempenho e estabilidade." }
        }
    }
}
