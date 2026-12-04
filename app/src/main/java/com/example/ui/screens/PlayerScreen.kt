package com.example.ui.screens

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.activity.compose.BackHandler
import androidx.annotation.OptIn
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Audiotrack
import androidx.compose.material.icons.filled.ErrorOutline
import androidx.compose.material.icons.filled.Forward10
import androidx.compose.material.icons.filled.Fullscreen
import androidx.compose.material.icons.filled.FullscreenExit
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Replay10
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.C
import androidx.media3.common.MediaItem as ExoMediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.datasource.DefaultHttpDataSource
import androidx.media3.exoplayer.DefaultLoadControl
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.source.DefaultMediaSourceFactory
import androidx.media3.ui.PlayerView
import com.example.data.StreamUrls
import com.example.model.MediaItem
import com.example.ui.theme.CinemoraBlack
import com.example.ui.theme.CinemoraOutline
import com.example.ui.theme.CinemoraPurple
import com.example.ui.theme.CinemoraRed
import com.example.ui.theme.CinemoraSurface
import com.example.ui.theme.CinemoraSurfaceElevated
import com.example.ui.theme.CinemoraTextPrimary
import com.example.ui.theme.CinemoraTextSecondary
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(UnstableApi::class)
@Composable
fun PlayerScreen(
    media: MediaItem,
    initialEpisodeNumber: Int,
    initialPositionMs: Long,
    preferredAudio: String,
    preferredSubtitle: String,
    dataSaverEnabled: Boolean,
    autoPlayNext: Boolean,
    onSaveProgress: (episodeNumber: Int, positionMs: Long, durationMs: Long) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val view = LocalView.current
    val activity = remember(context) { context.findActivity() }
    val lifecycleOwner = LocalLifecycleOwner.current

    var currentEpisodeNumber by remember(media.id, initialEpisodeNumber) {
        mutableIntStateOf(initialEpisodeNumber)
    }
    val activeEpisode = remember(media, currentEpisodeNumber) {
        media.episodes.find { it.episodeNumber == currentEpisodeNumber }
    }
    val streamUrl = activeEpisode?.videoUrl ?: media.videoUrl
    val streamTitle = if (activeEpisode != null) {
        "${media.title} • ${activeEpisode.title}"
    } else {
        media.title
    }

    var isLandscape by remember { mutableStateOf(true) }
    var controlsVisible by remember { mutableStateOf(true) }
    var isPlaying by remember { mutableStateOf(true) }
    var isBuffering by remember { mutableStateOf(true) }
    var playbackError by remember { mutableStateOf<String?>(null) }
    var currentPosMs by remember { mutableLongStateOf(initialPositionMs) }
    var durationMs by remember { mutableLongStateOf(activeEpisode?.durationMs ?: media.durationMs) }
    var isScrubbing by remember { mutableStateOf(false) }
    var scrubFraction by remember { mutableFloatStateOf(0f) }

    var selectedSpeed by remember { mutableFloatStateOf(1.0f) }
    var selectedSubtitle by remember(preferredSubtitle) { mutableStateOf(preferredSubtitle) }
    var selectedAudio by remember(preferredAudio, media.id) {
        mutableStateOf(
            media.audioLanguages.firstOrNull { it.contains(preferredAudio, ignoreCase = true) }
                ?: media.audioLanguages.firstOrNull()
                ?: "Hindi"
        )
    }

    var showSpeedMenu by remember { mutableStateOf(false) }
    var showSubtitleMenu by remember { mutableStateOf(false) }
    var showAudioMenu by remember { mutableStateOf(false) }

    var usedFallback by remember(streamUrl) { mutableStateOf(false) }

    // Configure compact buffer & cross-protocol HTTP DataSource for Galaxy A13
    val exoPlayer = remember(context, dataSaverEnabled) {
        val httpDataSourceFactory = DefaultHttpDataSource.Factory()
            .setUserAgent("CINEMORA-Android/1.0 (ExoPlayer)")
            .setAllowCrossProtocolRedirects(true)
            .setConnectTimeoutMs(10_000)
            .setReadTimeoutMs(15_000)

        val loadControl = DefaultLoadControl.Builder()
            .setBufferDurationsMs(
                if (dataSaverEnabled) 10_000 else 15_000,
                if (dataSaverEnabled) 25_000 else 45_000,
                1_500,
                3_000
            )
            .setPrioritizeTimeOverSizeThresholds(true)
            .build()

        ExoPlayer.Builder(context)
            .setMediaSourceFactory(DefaultMediaSourceFactory(httpDataSourceFactory))
            .setLoadControl(loadControl)
            .build()
            .apply {
                playWhenReady = true
            }
    }

    // Apply orientation and immersive fullscreen system bars
    DisposableEffect(isLandscape) {
        val window = activity?.window
        if (activity != null) {
            activity.requestedOrientation = if (isLandscape) {
                ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
            } else {
                ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
            }
        }
        if (window != null) {
            val controller = WindowCompat.getInsetsController(window, view)
            controller.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            controller.hide(WindowInsetsCompat.Type.systemBars())
        }
        onDispose {
            if (window != null) {
                WindowCompat.getInsetsController(window, view)
                    .show(WindowInsetsCompat.Type.systemBars())
            }
        }
    }

    // Restore orientation when leaving player completely
    DisposableEffect(Unit) {
        onDispose {
            activity?.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }
    }

    // Load media item whenever streamUrl changes
    LaunchedEffect(streamUrl) {
        playbackError = null
        isBuffering = true
        val startPos = if (currentEpisodeNumber == initialEpisodeNumber) initialPositionMs else 0L
        exoPlayer.setMediaItem(ExoMediaItem.fromUri(streamUrl))
        if (startPos > 2_000L) {
            exoPlayer.seekTo(startPos)
        }
        exoPlayer.prepare()
        exoPlayer.playWhenReady = true
    }

    // Apply track preferences when audio or subtitle language changes
    LaunchedEffect(selectedAudio, selectedSubtitle) {
        val audioCode = when {
            selectedAudio.contains("Hindi", ignoreCase = true) -> "hi"
            selectedAudio.contains("Japanese", ignoreCase = true) -> "ja"
            selectedAudio.contains("Korean", ignoreCase = true) -> "ko"
            else -> "en"
        }
        val builder = exoPlayer.trackSelectionParameters.buildUpon()
            .setPreferredAudioLanguage(audioCode)
        if (selectedSubtitle == "Off") {
            builder.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, true)
        } else {
            val subCode = if (selectedSubtitle.equals("Hindi", ignoreCase = true)) "hi" else "en"
            builder.setTrackTypeDisabled(C.TRACK_TYPE_TEXT, false)
                .setPreferredTextLanguage(subCode)
        }
        exoPlayer.trackSelectionParameters = builder.build()
    }

    // Player listener for state, duration, errors, and auto-play next episode
    DisposableEffect(exoPlayer) {
        val listener = object : Player.Listener {
            override fun onIsPlayingChanged(playing: Boolean) {
                isPlaying = playing
            }

            override fun onPlaybackStateChanged(playbackState: Int) {
                isBuffering = playbackState == Player.STATE_BUFFERING
                if (playbackState == Player.STATE_READY) {
                    val d = exoPlayer.duration
                    if (d > 0 && d != C.TIME_UNSET) {
                        durationMs = d
                    }
                    playbackError = null
                }
                if (playbackState == Player.STATE_ENDED && autoPlayNext) {
                    val nextEp = media.episodes.find { it.episodeNumber == currentEpisodeNumber + 1 }
                    if (nextEp != null) {
                        onSaveProgress(currentEpisodeNumber, durationMs, durationMs)
                        currentEpisodeNumber = nextEp.episodeNumber
                    }
                }
            }

            override fun onPlayerError(error: PlaybackException) {
                if (!usedFallback && streamUrl != StreamUrls.BIG_BUCK_BUNNY_HLS) {
                    usedFallback = true
                    playbackError = null
                    isBuffering = true
                    exoPlayer.setMediaItem(ExoMediaItem.fromUri(StreamUrls.BIG_BUCK_BUNNY_HLS))
                    exoPlayer.prepare()
                    exoPlayer.playWhenReady = true
                } else {
                    isBuffering = false
                    playbackError = error.localizedMessage
                        ?: "Unable to stream video. Please check your internet connection."
                }
            }
        }
        exoPlayer.addListener(listener)
        onDispose {
            val finalPos = exoPlayer.currentPosition.coerceAtLeast(0L)
            val finalDur = exoPlayer.duration.takeIf { it > 0 && it != C.TIME_UNSET } ?: durationMs
            onSaveProgress(currentEpisodeNumber, finalPos, finalDur)
            exoPlayer.removeListener(listener)
            exoPlayer.release()
        }
    }

    // Pause on background & save progress
    DisposableEffect(lifecycleOwner, exoPlayer) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_PAUSE) {
                val pos = exoPlayer.currentPosition.coerceAtLeast(0L)
                val dur = exoPlayer.duration.takeIf { it > 0 && it != C.TIME_UNSET } ?: durationMs
                onSaveProgress(currentEpisodeNumber, pos, dur)
                exoPlayer.pause()
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose { lifecycleOwner.lifecycle.removeObserver(observer) }
    }

    // Poll playback position & persist progress periodically
    LaunchedEffect(exoPlayer, currentEpisodeNumber) {
        var tick = 0
        while (true) {
            if (!isScrubbing) {
                val pos = exoPlayer.currentPosition.coerceAtLeast(0L)
                val dur = exoPlayer.duration.takeIf { it > 0 && it != C.TIME_UNSET } ?: durationMs
                currentPosMs = pos
                durationMs = dur
                if (tick % 4 == 0 && pos > 1_000L) {
                    onSaveProgress(currentEpisodeNumber, pos, dur)
                }
            }
            tick++
            delay(1_000L)
        }
    }

    // Auto-hide controls after 4 seconds when playing
    LaunchedEffect(controlsVisible, isPlaying) {
        if (controlsVisible && isPlaying) {
            delay(4_000L)
            if (!showSpeedMenu && !showSubtitleMenu && !showAudioMenu) {
                controlsVisible = false
            }
        }
    }

    BackHandler {
        val finalPos = exoPlayer.currentPosition.coerceAtLeast(0L)
        val finalDur = exoPlayer.duration.takeIf { it > 0 && it != C.TIME_UNSET } ?: durationMs
        onSaveProgress(currentEpisodeNumber, finalPos, finalDur)
        onBackClick()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.Black)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null
            ) { controlsVisible = !controlsVisible }
    ) {
        AndroidView(
            factory = { ctx ->
                PlayerView(ctx).apply {
                    player = exoPlayer
                    useController = false
                    keepScreenOn = true
                    layoutParams = FrameLayout.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT,
                        ViewGroup.LayoutParams.MATCH_PARENT
                    )
                }
            },
            update = { playerView ->
                playerView.player = exoPlayer
            },
            modifier = Modifier.fillMaxSize()
        )

        // Timed Bilingual Subtitle Overlay (English / Hindi)
        if (selectedSubtitle != "Off" && playbackError == null) {
            val activeCaption = media.captions.firstOrNull {
                currentPosMs in it.startMs..it.endMs
            }
            if (activeCaption != null) {
                val captionText = if (selectedSubtitle.equals("Hindi", ignoreCase = true)) {
                    activeCaption.hindiText
                } else {
                    activeCaption.englishText
                }
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color.Black.copy(alpha = 0.72f),
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(
                            bottom = if (controlsVisible) 112.dp else 28.dp,
                            start = 24.dp,
                            end = 24.dp
                        )
                ) {
                    Text(
                        text = captionText,
                        style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
                        color = Color.White,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp)
                    )
                }
            }
        }

        // Buffering Spinner
        if (isBuffering && playbackError == null) {
            CircularProgressIndicator(
                color = CinemoraRed,
                modifier = Modifier
                    .align(Alignment.Center)
                    .size(48.dp)
            )
        }

        // Network / Playback Error Overlay
        if (playbackError != null) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = CinemoraSurface.copy(alpha = 0.95f),
                border = BorderStroke(1.dp, CinemoraOutline),
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(24.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.padding(20.dp)
                ) {
                    Icon(
                        imageVector = Icons.Filled.ErrorOutline,
                        contentDescription = null,
                        tint = CinemoraRed,
                        modifier = Modifier.size(42.dp)
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Playback Interrupted",
                        style = MaterialTheme.typography.titleLarge,
                        color = CinemoraTextPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = playbackError.orEmpty(),
                        style = MaterialTheme.typography.bodySmall,
                        color = CinemoraTextSecondary,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(14.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            onClick = {
                                playbackError = null
                                isBuffering = true
                                exoPlayer.prepare()
                                exoPlayer.play()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = CinemoraRed)
                        ) {
                            Text("Retry")
                        }
                        Button(
                            onClick = onBackClick,
                            colors = ButtonDefaults.buttonColors(containerColor = CinemoraSurfaceElevated)
                        ) {
                            Text("Go Back")
                        }
                    }
                }
            }
        }

        // Custom Netflix-Inspired Player Controls Overlay
        AnimatedVisibility(
            visible = controlsVisible && playbackError == null,
            enter = fadeIn(),
            exit = fadeOut(),
            modifier = Modifier.fillMaxSize()
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                CinemoraBlack.copy(alpha = 0.85f),
                                CinemoraBlack.copy(alpha = 0.25f),
                                CinemoraBlack.copy(alpha = 0.9f)
                            )
                        )
                    )
            ) {
                // Top Bar: Back, Title, Orientation Toggle
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .statusBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                        .align(Alignment.TopCenter),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        IconButton(
                            onClick = {
                                val finalPos = exoPlayer.currentPosition.coerceAtLeast(0L)
                                val finalDur = exoPlayer.duration.takeIf { it > 0 && it != C.TIME_UNSET } ?: durationMs
                                onSaveProgress(currentEpisodeNumber, finalPos, finalDur)
                                onBackClick()
                            },
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("player_back_button")
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Exit player",
                                tint = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Column {
                            Text(
                                text = streamTitle,
                                style = MaterialTheme.typography.titleMedium,
                                color = Color.White,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = "$selectedAudio • Subtitles: $selectedSubtitle",
                                style = MaterialTheme.typography.labelSmall,
                                color = CinemoraPurple
                            )
                        }
                    }

                    IconButton(
                        onClick = { isLandscape = !isLandscape },
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("player_rotate_button")
                    ) {
                        Icon(
                            imageVector = if (isLandscape) Icons.Filled.FullscreenExit else Icons.Filled.Fullscreen,
                            contentDescription = "Toggle landscape fullscreen",
                            tint = Color.White
                        )
                    }
                }

                // Center Playback Controls: -10s, Play/Pause, +10s
                Row(
                    modifier = Modifier.align(Alignment.Center),
                    horizontalArrangement = Arrangement.spacedBy(32.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        onClick = {
                            val target = (exoPlayer.currentPosition - 10_000L).coerceAtLeast(0L)
                            exoPlayer.seekTo(target)
                            currentPosMs = target
                        },
                        shape = CircleShape,
                        color = CinemoraBlack.copy(alpha = 0.55f),
                        modifier = Modifier
                            .size(56.dp)
                            .testTag("player_rewind_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Replay10,
                                contentDescription = "Rewind 10 seconds",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }

                    Surface(
                        onClick = {
                            if (exoPlayer.isPlaying) {
                                exoPlayer.pause()
                            } else {
                                exoPlayer.play()
                            }
                        },
                        shape = CircleShape,
                        color = CinemoraRed,
                        modifier = Modifier
                            .size(72.dp)
                            .testTag("player_play_pause_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (isPlaying) Icons.Filled.Pause else Icons.Filled.PlayArrow,
                                contentDescription = if (isPlaying) "Pause" else "Play",
                                tint = Color.White,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }

                    Surface(
                        onClick = {
                            val maxDur = if (durationMs > 0L) durationMs else Long.MAX_VALUE
                            val target = (exoPlayer.currentPosition + 10_000L).coerceAtMost(maxDur)
                            exoPlayer.seekTo(target)
                            currentPosMs = target
                        },
                        shape = CircleShape,
                        color = CinemoraBlack.copy(alpha = 0.55f),
                        modifier = Modifier
                            .size(56.dp)
                            .testTag("player_forward_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Forward10,
                                contentDescription = "Forward 10 seconds",
                                tint = Color.White,
                                modifier = Modifier.size(30.dp)
                            )
                        }
                    }
                }

                // Bottom Bar: Seek Slider, Speed, Subtitles, Audio Language, Next Episode
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .align(Alignment.BottomCenter)
                        .navigationBarsPadding()
                        .padding(horizontal = 16.dp, vertical = 10.dp)
                ) {
                    val safeDuration = durationMs.coerceAtLeast(1L)
                    val sliderValue = if (isScrubbing) {
                        scrubFraction
                    } else {
                        (currentPosMs.toFloat() / safeDuration.toFloat()).coerceIn(0f, 1f)
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = formatDuration(
                                if (isScrubbing) (scrubFraction * safeDuration).toLong() else currentPosMs
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White
                        )
                        Slider(
                            value = sliderValue,
                            onValueChange = { fraction ->
                                isScrubbing = true
                                scrubFraction = fraction
                            },
                            onValueChangeFinished = {
                                val target = (scrubFraction * safeDuration).toLong()
                                exoPlayer.seekTo(target)
                                currentPosMs = target
                                isScrubbing = false
                            },
                            colors = SliderDefaults.colors(
                                thumbColor = CinemoraRed,
                                activeTrackColor = CinemoraRed,
                                inactiveTrackColor = Color.White.copy(alpha = 0.3f)
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .padding(horizontal = 10.dp)
                        )
                        Text(
                            text = formatDuration(safeDuration),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White
                        )
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Playback Speed Selector
                        Box {
                            PlayerControlPill(
                                icon = Icons.Filled.Speed,
                                label = "${selectedSpeed}x",
                                onClick = { showSpeedMenu = true },
                                modifier = Modifier.testTag("player_speed_button")
                            )
                            DropdownMenu(
                                expanded = showSpeedMenu,
                                onDismissRequest = { showSpeedMenu = false },
                                containerColor = CinemoraSurfaceElevated
                            ) {
                                listOf(0.5f, 0.75f, 1.0f, 1.25f, 1.5f, 2.0f).forEach { speed ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = "${speed}x",
                                                color = if (speed == selectedSpeed) CinemoraRed else CinemoraTextPrimary
                                            )
                                        },
                                        onClick = {
                                            selectedSpeed = speed
                                            exoPlayer.setPlaybackSpeed(speed)
                                            showSpeedMenu = false
                                        }
                                    )
                                }
                            }
                        }

                        // Subtitle Language Selector
                        Box {
                            PlayerControlPill(
                                icon = Icons.Filled.Subtitles,
                                label = "CC: $selectedSubtitle",
                                onClick = { showSubtitleMenu = true },
                                modifier = Modifier.testTag("player_subtitle_button")
                            )
                            DropdownMenu(
                                expanded = showSubtitleMenu,
                                onDismissRequest = { showSubtitleMenu = false },
                                containerColor = CinemoraSurfaceElevated
                            ) {
                                listOf("Off", "English", "Hindi").forEach { sub ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = if (sub == "Hindi") "Hindi (हिंदी)" else sub,
                                                color = if (sub == selectedSubtitle) CinemoraPurple else CinemoraTextPrimary
                                            )
                                        },
                                        onClick = {
                                            selectedSubtitle = sub
                                            showSubtitleMenu = false
                                        }
                                    )
                                }
                            }
                        }

                        // Audio Language Selector
                        Box {
                            PlayerControlPill(
                                icon = Icons.Filled.Audiotrack,
                                label = selectedAudio.substringBefore(" "),
                                onClick = { showAudioMenu = true },
                                modifier = Modifier.testTag("player_audio_button")
                            )
                            DropdownMenu(
                                expanded = showAudioMenu,
                                onDismissRequest = { showAudioMenu = false },
                                containerColor = CinemoraSurfaceElevated
                            ) {
                                media.audioLanguages.forEach { lang ->
                                    DropdownMenuItem(
                                        text = {
                                            Text(
                                                text = lang,
                                                color = if (lang == selectedAudio) CinemoraRed else CinemoraTextPrimary
                                            )
                                        },
                                        onClick = {
                                            selectedAudio = lang
                                            showAudioMenu = false
                                        }
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.weight(1f))

                        val nextEpisode = media.episodes.find { it.episodeNumber == currentEpisodeNumber + 1 }
                        if (nextEpisode != null) {
                            PlayerControlPill(
                                icon = Icons.Filled.SkipNext,
                                label = "Next Ep",
                                onClick = {
                                    onSaveProgress(currentEpisodeNumber, currentPosMs, safeDuration)
                                    currentEpisodeNumber = nextEpisode.episodeNumber
                                },
                                modifier = Modifier.testTag("player_next_episode_button")
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PlayerControlPill(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(10.dp),
        color = CinemoraSurface.copy(alpha = 0.8f),
        border = BorderStroke(1.dp, CinemoraOutline),
        modifier = modifier.height(40.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = Color.White,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color.White,
                maxLines = 1
            )
        }
    }
}

private fun formatDuration(ms: Long): String {
    val totalSeconds = (ms / 1000L).coerceAtLeast(0L)
    val hours = totalSeconds / 3600L
    val minutes = (totalSeconds % 3600L) / 60L
    val seconds = totalSeconds % 60L
    return if (hours > 0) {
        String.format(Locale.US, "%d:%02d:%02d", hours, minutes, seconds)
    } else {
        String.format(Locale.US, "%02d:%02d", minutes, seconds)
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}
