package com.mentoria.app.ui.screens

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.content.Intent
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebSettings
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.OpenInNew
import androidx.compose.material.icons.rounded.OndemandVideo
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Search
import androidx.compose.material.icons.rounded.WifiOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.activity.compose.BackHandler
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import coil.compose.AsyncImage
import com.mentoria.app.data.model.VideoItem
import com.mentoria.app.ui.components.EditorialCard
import com.mentoria.app.ui.components.SingleLinePill
import com.mentoria.app.ui.theme.MentorIaThemeDefaults

private val VALID_YOUTUBE_ID_REGEX = Regex("^[A-Za-z0-9_-]{11}$")

/**
 * Curated YouTube video lessons tab using the official YouTube IFrame Player
 * (without ad blocking) and direct fallback links to the YouTube app.
 */
@Composable
fun LessonVideosTab(
    subjectName: String,
    lessonTitle: String,
    videos: List<VideoItem>,
    onStartVideoPlayback: () -> Unit,
) {
    val context = LocalContext.current
    val extended = MentorIaThemeDefaults.extended
    val isOnline = remember(context) { isNetworkAvailable(context) }

    var selectedIndex by rememberSaveable(lessonTitle) { mutableIntStateOf(0) }
    var isEmbedActive by rememberSaveable(lessonTitle) { mutableStateOf(false) }

    val safeIndex = selectedIndex.coerceIn(0, (videos.size - 1).coerceAtLeast(0))
    val activeVideo = videos.getOrNull(safeIndex)

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        if (!isOnline) {
            item(key = "offline_notice") {
                EditorialCard(
                    modifier = Modifier.fillMaxWidth(),
                    containerColor = extended.subtleSurface,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.WifiOff,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(18.dp),
                        )
                        Text(
                            text = "Vídeos do YouTube precisam de internet. Os outros modos continuam disponíveis offline.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }
        }

        if (activeVideo == null) {
            item(key = "empty_videos") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(CircleShape)
                                    .background(extended.subtleSurface),
                                contentAlignment = Alignment.Center,
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.OndemandVideo,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(20.dp),
                                )
                            }
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Videoaulas sobre este tema",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onBackground,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                )
                                Text(
                                    text = "Curadoria em andamento para esta aula",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    maxLines = 1,
                                    softWrap = false,
                                    overflow = TextOverflow.Ellipsis,
                                )
                            }
                        }
                        Text(
                            text = "Enquanto selecionamos os melhores vídeos diretamente para esta aula, você já pode abrir uma busca filtrada no YouTube.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        SingleLinePill(
                            label = "Buscar no YouTube",
                            selected = true,
                            icon = Icons.Rounded.Search,
                            onClick = {
                                openExternalUrl(
                                    context,
                                    buildYouTubeSearchUrl(subjectName, lessonTitle),
                                )
                            },
                        )
                    }
                }
            }
        } else {
            item(key = "featured_player_${activeVideo.videoId}") {
                EditorialCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.fillMaxWidth()) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .aspectRatio(16f / 9f)
                                .background(Color.Black),
                            contentAlignment = Alignment.Center,
                        ) {
                            if (isEmbedActive && isOnline && isValidYouTubeId(activeVideo.videoId)) {
                                OfficialYouTubeEmbedPlayer(
                                    videoId = activeVideo.videoId,
                                    modifier = Modifier.fillMaxSize(),
                                    onOpenExternal = { url -> openExternalUrl(context, url) },
                                )
                            } else {
                                VideoPreviewThumbnail(
                                    thumbnailUrl = activeVideo.resolvedThumbnailUrl,
                                    title = activeVideo.title,
                                    enabled = isOnline,
                                    onPlayClick = {
                                        if (isOnline) {
                                            onStartVideoPlayback()
                                            isEmbedActive = true
                                        }
                                    },
                                )
                            }
                        }

                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = activeVideo.title,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onBackground,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                            )
                            if (activeVideo.channel.isNotBlank()) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.OndemandVideo,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(15.dp),
                                    )
                                    Text(
                                        text = activeVideo.channel,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        maxLines = 1,
                                        softWrap = false,
                                        overflow = TextOverflow.Ellipsis,
                                    )
                                }
                            }
                            if (activeVideo.summary.isNotBlank()) {
                                Text(
                                    text = activeVideo.summary,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                SingleLinePill(
                                    label = "Abrir no YouTube",
                                    selected = false,
                                    icon = Icons.AutoMirrored.Rounded.OpenInNew,
                                    onClick = { openExternalUrl(context, activeVideo.watchUrl) },
                                )
                                SingleLinePill(
                                    label = "Mais vídeos",
                                    selected = false,
                                    icon = Icons.Rounded.Search,
                                    onClick = {
                                        openExternalUrl(
                                            context,
                                            buildYouTubeSearchUrl(subjectName, lessonTitle),
                                        )
                                    },
                                )
                            }
                        }
                    }
                }
            }

            if (videos.size > 1) {
                item(key = "playlist_header") {
                    Text(
                        text = "Videoaulas selecionadas (${videos.size})",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                        modifier = Modifier.padding(top = 4.dp),
                    )
                }

                itemsIndexed(videos, key = { _, item -> item.videoId }) { index, video ->
                    val isSelected = index == safeIndex
                    VideoPlaylistCard(
                        video = video,
                        isSelected = isSelected,
                        onClick = {
                            selectedIndex = index
                            if (isOnline) {
                                onStartVideoPlayback()
                                isEmbedActive = true
                            }
                        },
                    )
                }
            }
        }
    }
}

@Composable
private fun VideoPreviewThumbnail(
    thumbnailUrl: String,
    title: String,
    enabled: Boolean,
    onPlayClick: () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center,
    ) {
        AsyncImage(
            model = thumbnailUrl,
            contentDescription = title,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.34f)),
        )
        Surface(
            onClick = onPlayClick,
            enabled = enabled,
            shape = CircleShape,
            color = if (enabled) MaterialTheme.colorScheme.primary else Color.DarkGray,
            modifier = Modifier.size(62.dp),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = if (enabled) Icons.Rounded.PlayArrow else Icons.Rounded.WifiOff,
                    contentDescription = "Reproduzir vídeo",
                    tint = Color.White,
                    modifier = Modifier.size(32.dp),
                )
            }
        }
    }
}

@Composable
private fun VideoPlaylistCard(
    video: VideoItem,
    isSelected: Boolean,
    onClick: () -> Unit,
) {
    val extended = MentorIaThemeDefaults.extended
    EditorialCard(
        modifier = Modifier.fillMaxWidth(),
        borderColor = if (isSelected) MaterialTheme.colorScheme.primary else extended.cardBorder,
        onClick = onClick,
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Box(
                modifier = Modifier
                    .width(116.dp)
                    .aspectRatio(16f / 9f)
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color.Black),
                contentAlignment = Alignment.Center,
            ) {
                AsyncImage(
                    model = video.resolvedThumbnailUrl,
                    contentDescription = video.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(
                            if (isSelected) MaterialTheme.colorScheme.primary
                            else Color.Black.copy(alpha = 0.65f),
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(
                        imageVector = Icons.Rounded.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }

            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = video.title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                if (video.channel.isNotBlank()) {
                    Text(
                        text = video.channel,
                        style = MaterialTheme.typography.bodySmall,
                        color = if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        softWrap = false,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
            }
        }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
private fun OfficialYouTubeEmbedPlayer(
    videoId: String,
    modifier: Modifier = Modifier,
    onOpenExternal: (String) -> Unit,
) {
    val html = remember(videoId) { buildOfficialYouTubeIframeHtml(videoId) }
    val context = LocalContext.current

    // HTML5 fullscreen (the YouTube player's expand button) only works when the
    // WebChromeClient implements onShowCustomView/onHideCustomView. The plain
    // WebChromeClient used before silently dropped the request, so the button
    // appeared dead. The custom view is hosted on the activity decor view in
    // landscape with the system bars hidden, and restored on exit.
    var fullscreenView by remember { mutableStateOf<View?>(null) }
    var fullscreenCallback by remember { mutableStateOf<WebChromeClient.CustomViewCallback?>(null) }

    fun exitFullscreen() {
        val activity = context.findActivity() ?: return
        fullscreenView?.let { view ->
            (activity.window.decorView as? ViewGroup)?.removeView(view)
        }
        fullscreenView = null
        activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        WindowCompat.getInsetsController(activity.window, activity.window.decorView)
            .show(WindowInsetsCompat.Type.systemBars())
    }

    BackHandler(enabled = fullscreenView != null) {
        fullscreenCallback?.onCustomViewHidden()
    }

    DisposableEffect(Unit) {
        onDispose {
            if (fullscreenView != null) exitFullscreen()
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { ctx ->
            WebView(ctx).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.MATCH_PARENT,
                )
                setBackgroundColor(android.graphics.Color.BLACK)
                settings.apply {
                    javaScriptEnabled = true
                    domStorageEnabled = true
                    mediaPlaybackRequiresUserGesture = false
                    loadWithOverviewMode = true
                    useWideViewPort = true
                    cacheMode = WebSettings.LOAD_DEFAULT
                }
                webChromeClient = object : WebChromeClient() {
                    override fun onShowCustomView(
                        view: View?,
                        callback: CustomViewCallback?,
                    ) {
                        val activity = ctx.findActivity()
                        if (view == null || activity == null) {
                            callback?.onCustomViewHidden()
                            return
                        }
                        if (fullscreenView != null) {
                            callback?.onCustomViewHidden()
                            return
                        }
                        fullscreenView = view
                        fullscreenCallback = callback
                        view.layoutParams = FrameLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT,
                        )
                        (activity.window.decorView as? ViewGroup)?.addView(view)
                        activity.requestedOrientation =
                            ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
                        WindowCompat.getInsetsController(
                            activity.window,
                            activity.window.decorView,
                        ).apply {
                            hide(WindowInsetsCompat.Type.systemBars())
                            systemBarsBehavior =
                                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
                        }
                    }

                    override fun onHideCustomView() {
                        exitFullscreen()
                        fullscreenCallback = null
                    }
                }
                webViewClient = object : WebViewClient() {
                    override fun shouldOverrideUrlLoading(
                        view: WebView?,
                        request: WebResourceRequest?,
                    ): Boolean {
                        val url = request?.url?.toString() ?: return false
                        val host = request.url?.host.orEmpty().lowercase()
                        val isEmbeddedYouTube = host.endsWith("youtube.com") ||
                            host.endsWith("youtube-nocookie.com") ||
                            host.endsWith("google.com")
                        if (isEmbeddedYouTube && url.contains("/embed/")) {
                            return false
                        }
                        onOpenExternal(url)
                        return true
                    }
                }
                tag = videoId
                loadDataWithBaseURL(
                    "https://www.youtube-nocookie.com",
                    html,
                    "text/html",
                    "utf-8",
                    null,
                )
            }
        },
        update = { webView ->
            if (webView.tag != videoId) {
                webView.tag = videoId
                webView.loadDataWithBaseURL(
                    "https://www.youtube-nocookie.com",
                    html,
                    "text/html",
                    "utf-8",
                    null,
                )
            }
        },
        onRelease = { webView ->
            webView.stopLoading()
            webView.loadUrl("about:blank")
            webView.destroy()
        },
    )
}

private fun Context.findActivity(): Activity? {
    var current: Context? = this
    while (current is ContextWrapper) {
        if (current is Activity) return current
        current = current.baseContext
    }
    return current as? Activity
}

private fun isValidYouTubeId(videoId: String): Boolean = VALID_YOUTUBE_ID_REGEX.matches(videoId)

private fun buildOfficialYouTubeIframeHtml(videoId: String): String {
    val embedUrl = "https://www.youtube-nocookie.com/embed/$videoId?rel=0&modestbranding=1&playsinline=1&autoplay=1"
    return """
        <!DOCTYPE html>
        <html>
        <head>
          <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no" />
          <style>
            html, body { margin: 0; padding: 0; width: 100%; height: 100%; background: #000000; overflow: hidden; }
            iframe { border: 0; width: 100%; height: 100%; display: block; }
          </style>
        </head>
        <body>
          <iframe
            src="$embedUrl"
            title="YouTube video player"
            referrerpolicy="strict-origin-when-cross-origin"
            allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share; fullscreen"
            allowfullscreen>
          </iframe>
        </body>
        </html>
    """.trimIndent()
}

private fun buildYouTubeSearchUrl(subjectName: String, lessonTitle: String): String {
    val cleanedTitle = lessonTitle
        .replace(Regex("^\\d+(?:\\.\\d+)?\\s*[-–—]\\s*"), "")
        .trim()
    val query = listOf(subjectName, cleanedTitle, "aula ENEM")
        .filter { it.isNotBlank() }
        .joinToString(" ")
    return "https://www.youtube.com/results?search_query=${Uri.encode(query)}"
}

private fun openExternalUrl(context: Context, url: String) {
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        }
        context.startActivity(intent)
    }
}

private fun isNetworkAvailable(context: Context): Boolean {
    val cm = context.getSystemService(Context.CONNECTIVITY_SERVICE) as? ConnectivityManager
        ?: return true
    val active = cm.activeNetwork ?: return false
    val caps = cm.getNetworkCapabilities(active) ?: return false
    return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}
