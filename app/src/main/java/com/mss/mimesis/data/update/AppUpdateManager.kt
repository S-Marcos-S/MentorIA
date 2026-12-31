package com.mss.mimesis.data.update

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build
import android.provider.Settings
import androidx.core.content.FileProvider
import com.mss.mimesis.BuildConfig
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
    /** Server-marked mandatory update: prompt has no close/"Depois" escape. */
    val isMandatory: Boolean = false,
    /** Short novelty lines shown as the check list in the update prompt. */
    val highlights: List<String> = emptyList(),
)

sealed interface UpdateUiState {
    data object Idle : UpdateUiState
    data object Checking : UpdateUiState
    data object UpToDate : UpdateUiState
    data class Available(val info: UpdateInfo) : UpdateUiState
    data class Downloading(val info: UpdateInfo, val progress: Float) : UpdateUiState
    data class ReadyToInstall(val info: UpdateInfo, val apkFile: File) : UpdateUiState
    /** [info] is set when a download failed, so the prompt can offer a retry. */
    data class Error(val message: String, val info: UpdateInfo? = null) : UpdateUiState
}

/**
 * Checks GitHub Releases for newer Mimesis APK versions, supports opting into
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
            .header("User-Agent", "Mimesis-Android/${BuildConfig.VERSION_NAME}")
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
                .header("User-Agent", "Mimesis-Android/${BuildConfig.VERSION_NAME}")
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
            _state.value = UpdateUiState.Error("Falha ao baixar a atualização.", info)
            Result.failure(IOException("APK download failed"))
        }
    }

    private val promptPrefs by lazy {
        context.getSharedPreferences(PROMPT_PREFS_NAME, Context.MODE_PRIVATE)
    }

    /**
     * Whether the floating update prompt may appear for [info] right now.
     * Mandatory updates always show. Optional ones the user postponed with
     * "Depois" stay hidden for [PROMPT_SNOOZE_MILLIS], and a newer version
     * than the postponed one shows immediately.
     */
    fun shouldShowPrompt(info: UpdateInfo, nowMillis: Long = System.currentTimeMillis()): Boolean =
        shouldShowPrompt(
            isMandatory = info.isMandatory,
            versionName = info.versionName,
            dismissedVersion = promptPrefs.getString(KEY_DISMISSED_VERSION, null),
            dismissedAtMillis = promptPrefs.getLong(KEY_DISMISSED_AT, 0L),
            nowMillis = nowMillis,
        )

    /** Persists a "Depois" postponement for [info]'s version. */
    fun dismissPrompt(info: UpdateInfo, nowMillis: Long = System.currentTimeMillis()) {
        promptPrefs.edit()
            .putString(KEY_DISMISSED_VERSION, info.versionName)
            .putLong(KEY_DISMISSED_AT, nowMillis)
            .apply()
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
        private const val PROMPT_PREFS_NAME = "app_update_prompt"
        private const val KEY_DISMISSED_VERSION = "dismissed_version"
        private const val KEY_DISMISSED_AT = "dismissed_at_millis"

        /** How long "Depois" silences the prompt for that same version. */
        const val PROMPT_SNOOZE_MILLIS: Long = 3L * 24 * 60 * 60 * 1000

        private val MANDATORY_REGEX = Regex(
            """(\[\s*obrigat[óo]ria\s*]|<!--\s*obrigat[óo]ria\s*-->|^\s*obrigat[óo]ria\s*:\s*(sim|true)\s*$)""",
            setOf(RegexOption.IGNORE_CASE, RegexOption.MULTILINE),
        )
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
                        isMandatory = isMandatoryRelease(release.body),
                        highlights = extractHighlights(release.body),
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

        fun shouldShowPrompt(
            isMandatory: Boolean,
            versionName: String,
            dismissedVersion: String?,
            dismissedAtMillis: Long,
            nowMillis: Long,
            snoozeMillis: Long = PROMPT_SNOOZE_MILLIS,
        ): Boolean {
            if (isMandatory) return true
            if (dismissedVersion == null || dismissedVersion != versionName) return true
            return nowMillis - dismissedAtMillis >= snoozeMillis
        }

        /**
         * A release is mandatory when its notes carry an explicit marker:
         * `[obrigatoria]`, `<!-- obrigatoria -->` or a line
         * `obrigatoria: sim` (accents/case optional). Put it in
         * CHANGELOG_LATEST.md so it lands in the GitHub release body.
         */
        fun isMandatoryRelease(rawBody: String): Boolean =
            MANDATORY_REGEX.containsMatchIn(rawBody.substringBefore("### Direct APK Download"))

        /**
         * Novelty lines for the prompt: the markdown bullets of the release
         * notes, capped at 5. A long "Title: description" bullet shows just
         * its title, like the approved design's short novelty lines.
         */
        fun extractHighlights(rawBody: String): List<String> {
            val notes = rawBody.substringBefore("### Direct APK Download")
            val bullets = notes.lineSequence()
                .map { it.trim() }
                .filter { it.startsWith("- ") || it.startsWith("* ") }
                .map { cleanHighlight(it.drop(2)) }
                .filter { it.isNotBlank() && !MANDATORY_REGEX.containsMatchIn(it) }
                .take(5)
                .toList()
            if (bullets.isNotEmpty()) return bullets
            val firstLine = notes.lineSequence()
                .map { it.trim().trim('#', ' ', '*') }
                .firstOrNull { it.isNotBlank() && !MANDATORY_REGEX.containsMatchIn(it) }
            return listOf(
                firstLine?.takeIf { it.isNotBlank() }
                    ?: "Melhorias de desempenho e estabilidade.",
            )
        }

        private fun cleanHighlight(raw: String): String {
            var text = raw
                .replace(Regex("""\[([^]]+)]\([^)]*\)"""), "$1")
                .replace("**", "")
                .replace("`", "")
                .trim()
            val colon = text.indexOf(": ")
            if (colon in 3..60 && text.length > 70) text = text.substring(0, colon)
            return text.trim().trimEnd('.')
        }

        private fun cleanReleaseNotes(rawBody: String): String {
            return rawBody
                .substringBefore("### Direct APK Download")
                .trim()
                .ifBlank { "Melhorias de desempenho e estabilidade." }
        }
    }
}
