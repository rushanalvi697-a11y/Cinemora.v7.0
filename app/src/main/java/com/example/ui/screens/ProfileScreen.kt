package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.model.ContinueWatchingItem
import com.example.model.MediaItem
import com.example.model.UserProfileState
import com.example.ui.CinemoraUiState
import com.example.ui.components.EmptyStateView
import com.example.ui.theme.CinemoraBlack
import com.example.ui.theme.CinemoraOutline
import com.example.ui.theme.CinemoraPurple
import com.example.ui.theme.CinemoraRed
import com.example.ui.theme.CinemoraSurface
import com.example.ui.theme.CinemoraSurfaceElevated
import com.example.ui.theme.CinemoraSurfaceHighlight
import com.example.ui.theme.CinemoraTextPrimary
import com.example.ui.theme.CinemoraTextSecondary

@Composable
fun ProfileScreen(
    uiState: CinemoraUiState,
    onOpenDetails: (MediaItem) -> Unit,
    onPlayMedia: (MediaItem, Int) -> Unit,
    onRemoveWatchlist: (String) -> Unit,
    onRemoveFavorite: (String) -> Unit,
    onRemoveHistory: (String) -> Unit,
    onClearHistory: () -> Unit,
    onUpdateProfile: (String, String, String, Boolean, Boolean) -> Unit,
    onBrowseHome: () -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedTab by remember { mutableIntStateOf(0) } // 0 = Watchlist, 1 = Favorites, 2 = History
    var showEditDialog by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CinemoraBlack)
            .statusBarsPadding()
    ) {
        // Profile Header Card
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = CinemoraSurface,
            border = BorderStroke(1.dp, CinemoraOutline),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .size(56.dp)
                                .clip(CircleShape)
                                .background(
                                    Brush.linearGradient(
                                        colors = listOf(CinemoraRed, CinemoraPurple)
                                    )
                                )
                        ) {
                            Text(
                                text = uiState.profile.displayName.take(1).uppercase(),
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = uiState.profile.displayName,
                                style = MaterialTheme.typography.titleLarge,
                                color = CinemoraTextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = uiState.profile.handle,
                                style = MaterialTheme.typography.bodySmall,
                                color = CinemoraPurple
                            )
                            Text(
                                text = "Audio: ${uiState.profile.preferredAudio} • Sub: ${uiState.profile.preferredSubtitle}",
                                style = MaterialTheme.typography.labelSmall,
                                color = CinemoraTextSecondary
                            )
                        }
                    }

                    Surface(
                        onClick = { showEditDialog = true },
                        shape = CircleShape,
                        color = CinemoraSurfaceElevated,
                        border = BorderStroke(1.dp, CinemoraOutline),
                        modifier = Modifier
                            .size(48.dp)
                            .testTag("edit_profile_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.Edit,
                                contentDescription = "Edit Profile",
                                tint = CinemoraTextPrimary
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Quick Stats Row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    ProfileStatPill(
                        count = uiState.watchlist.size,
                        label = "Watchlist",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStatPill(
                        count = uiState.favorites.size,
                        label = "Favorites",
                        modifier = Modifier.weight(1f)
                    )
                    ProfileStatPill(
                        count = uiState.watchHistory.size,
                        label = "Watched",
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        // Segmented Tabs: Watchlist / Favorites / History
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf("Watchlist", "Favorites", "History").forEachIndexed { idx, label ->
                val active = selectedTab == idx
                Surface(
                    onClick = { selectedTab = idx },
                    shape = RoundedCornerShape(12.dp),
                    color = if (active) CinemoraRed else CinemoraSurfaceElevated,
                    border = BorderStroke(1.dp, if (active) CinemoraRed else CinemoraOutline),
                    modifier = Modifier
                        .weight(1f)
                        .height(44.dp)
                        .testTag("profile_tab_$label")
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = label,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (active) Color.White else CinemoraTextSecondary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        when (selectedTab) {
            0 -> {
                if (uiState.watchlist.isEmpty()) {
                    EmptyStateView(
                        icon = Icons.Filled.BookmarkBorder,
                        title = "Your Watchlist is Empty",
                        subtitle = "Save movies, web series, anime, or K-dramas to watch later.",
                        actionLabel = "Explore Titles",
                        onActionClick = onBrowseHome
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 24.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(uiState.watchlist, key = { "wl_${it.id}" }) { media ->
                            SavedMediaRowCard(
                                item = media,
                                onOpenDetails = { onOpenDetails(media) },
                                onPlayClick = { onPlayMedia(media, 1) },
                                onRemoveClick = { onRemoveWatchlist(media.id) }
                            )
                        }
                    }
                }
            }

            1 -> {
                if (uiState.favorites.isEmpty()) {
                    EmptyStateView(
                        icon = Icons.Filled.FavoriteBorder,
                        title = "No Favorites Yet",
                        subtitle = "Tap the heart icon on any title to add it to your favorites.",
                        actionLabel = "Discover Favorites",
                        onActionClick = onBrowseHome
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 24.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        items(uiState.favorites, key = { "fav_${it.id}" }) { media ->
                            SavedMediaRowCard(
                                item = media,
                                onOpenDetails = { onOpenDetails(media) },
                                onPlayClick = { onPlayMedia(media, 1) },
                                onRemoveClick = { onRemoveFavorite(media.id) }
                            )
                        }
                    }
                }
            }

            else -> {
                if (uiState.watchHistory.isEmpty()) {
                    EmptyStateView(
                        icon = Icons.Filled.History,
                        title = "No Watch History",
                        subtitle = "Anything you start watching will appear here so you can resume anytime.",
                        actionLabel = "Start Watching",
                        onActionClick = onBrowseHome
                    )
                } else {
                    LazyColumn(
                        contentPadding = PaddingValues(bottom = 24.dp),
                        modifier = Modifier.fillMaxSize()
                    ) {
                        item(key = "clear_history_row") {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 16.dp, vertical = 4.dp),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = onClearHistory) {
                                    Text(
                                        text = "Clear All History",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = CinemoraRed
                                    )
                                }
                            }
                        }
                        items(uiState.watchHistory, key = { "hist_${it.media.id}" }) { entry ->
                            HistoryRowCard(
                                entry = entry,
                                onPlayClick = { onPlayMedia(entry.media, entry.episodeNumber) },
                                onOpenDetails = { onOpenDetails(entry.media) },
                                onRemoveClick = { onRemoveHistory(entry.media.id) }
                            )
                        }
                    }
                }
            }
        }
    }

    if (showEditDialog) {
        EditProfileDialog(
            profile = uiState.profile,
            onDismiss = { showEditDialog = false },
            onSave = { name, audio, sub, saver, autoNext ->
                onUpdateProfile(name, audio, sub, saver, autoNext)
                showEditDialog = false
            }
        )
    }
}

@Composable
private fun ProfileStatPill(
    count: Int,
    label: String,
    modifier: Modifier = Modifier
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CinemoraSurfaceElevated,
        border = BorderStroke(1.dp, CinemoraOutline),
        modifier = modifier
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 10.dp)
        ) {
            Text(
                text = count.toString(),
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold),
                color = CinemoraTextPrimary
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = CinemoraTextSecondary
            )
        }
    }
}

@Composable
private fun SavedMediaRowCard(
    item: MediaItem,
    onOpenDetails: () -> Unit,
    onPlayClick: () -> Unit,
    onRemoveClick: () -> Unit
) {
    val context = LocalContext.current
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CinemoraSurface,
        border = BorderStroke(1.dp, CinemoraOutline),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .clickable(onClick = onOpenDetails)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(item.posterUrl)
                    .size(220, 140)
                    .crossfade(true)
                    .build(),
                placeholder = painterResource(item.fallbackDrawable),
                error = painterResource(item.fallbackDrawable),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 96.dp, height = 64.dp)
                    .clip(RoundedCornerShape(8.dp))
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = item.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = CinemoraTextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${item.contentType.displayName} • ${item.genres.take(2).joinToString(" • ")}",
                    style = MaterialTheme.typography.labelSmall,
                    color = CinemoraTextSecondary
                )
            }
            IconButton(onClick = onPlayClick, modifier = Modifier.size(48.dp)) {
                Icon(
                    imageVector = Icons.Filled.PlayArrow,
                    contentDescription = "Play ${item.title}",
                    tint = CinemoraRed
                )
            }
            IconButton(onClick = onRemoveClick, modifier = Modifier.size(48.dp)) {
                Icon(
                    imageVector = Icons.Filled.DeleteOutline,
                    contentDescription = "Remove ${item.title}",
                    tint = CinemoraTextSecondary
                )
            }
        }
    }
}

@Composable
private fun HistoryRowCard(
    entry: ContinueWatchingItem,
    onPlayClick: () -> Unit,
    onOpenDetails: () -> Unit,
    onRemoveClick: () -> Unit
) {
    val context = LocalContext.current
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CinemoraSurface,
        border = BorderStroke(1.dp, CinemoraOutline),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .clickable(onClick = onOpenDetails)
    ) {
        Column {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(entry.media.backdropUrl)
                        .size(220, 140)
                        .crossfade(true)
                        .build(),
                    placeholder = painterResource(entry.media.fallbackDrawable),
                    error = painterResource(entry.media.fallbackDrawable),
                    contentDescription = entry.media.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(width = 96.dp, height = 64.dp)
                        .clip(RoundedCornerShape(8.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = entry.media.title,
                        style = MaterialTheme.typography.titleMedium,
                        color = CinemoraTextPrimary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    val epInfo = if (entry.media.isEpisodic) "Episode ${entry.episodeNumber} • " else ""
                    Text(
                        text = "$epInfo${entry.remainingMinutes}m left",
                        style = MaterialTheme.typography.labelSmall,
                        color = CinemoraPurple
                    )
                }
                IconButton(onClick = onPlayClick, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Resume ${entry.media.title}",
                        tint = CinemoraRed
                    )
                }
                IconButton(onClick = onRemoveClick, modifier = Modifier.size(48.dp)) {
                    Icon(
                        imageVector = Icons.Filled.DeleteOutline,
                        contentDescription = "Delete history item",
                        tint = CinemoraTextSecondary
                    )
                }
            }
            LinearProgressIndicator(
                progress = { entry.progressFraction },
                color = CinemoraRed,
                trackColor = CinemoraSurfaceHighlight,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(3.dp)
            )
        }
    }
}

@Composable
private fun EditProfileDialog(
    profile: UserProfileState,
    onDismiss: () -> Unit,
    onSave: (String, String, String, Boolean, Boolean) -> Unit
) {
    var name by remember { mutableStateOf(profile.displayName) }
    var audio by remember { mutableStateOf(profile.preferredAudio) }
    var subtitle by remember { mutableStateOf(profile.preferredSubtitle) }
    var dataSaver by remember { mutableStateOf(profile.dataSaverEnabled) }
    var autoPlay by remember { mutableStateOf(profile.autoPlayNext) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = CinemoraSurface,
        titleContentColor = CinemoraTextPrimary,
        textContentColor = CinemoraTextSecondary,
        title = { Text("Profile & Playback Preferences", style = MaterialTheme.typography.titleLarge) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Display Name") },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = CinemoraRed,
                        unfocusedBorderColor = CinemoraOutline,
                        focusedTextColor = CinemoraTextPrimary,
                        unfocusedTextColor = CinemoraTextPrimary
                    ),
                    modifier = Modifier.fillMaxWidth()
                )

                Text("Preferred Audio Language", style = MaterialTheme.typography.labelLarge, color = CinemoraTextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Hindi", "English", "Original").forEach { lang ->
                        val selected = audio == lang
                        Surface(
                            onClick = { audio = lang },
                            shape = RoundedCornerShape(10.dp),
                            color = if (selected) CinemoraRed else CinemoraSurfaceElevated,
                            border = BorderStroke(1.dp, if (selected) CinemoraRed else CinemoraOutline)
                        ) {
                            Text(
                                text = lang,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Text("Default Subtitles", style = MaterialTheme.typography.labelLarge, color = CinemoraTextPrimary)
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("English", "Hindi", "Off").forEach { sub ->
                        val selected = subtitle == sub
                        Surface(
                            onClick = { subtitle = sub },
                            shape = RoundedCornerShape(10.dp),
                            color = if (selected) CinemoraPurple else CinemoraSurfaceElevated,
                            border = BorderStroke(1.dp, if (selected) CinemoraPurple else CinemoraOutline)
                        ) {
                            Text(
                                text = sub,
                                style = MaterialTheme.typography.labelMedium,
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Galaxy A13 RAM & Data Saver", style = MaterialTheme.typography.labelLarge, color = CinemoraTextPrimary)
                        Text("Adaptive bitrate & compact buffer", style = MaterialTheme.typography.labelSmall, color = CinemoraTextSecondary)
                    }
                    Switch(
                        checked = dataSaver,
                        onCheckedChange = { dataSaver = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = CinemoraRed)
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text("Auto-Play Next Episode", style = MaterialTheme.typography.labelLarge, color = CinemoraTextPrimary)
                    Switch(
                        checked = autoPlay,
                        onCheckedChange = { autoPlay = it },
                        colors = SwitchDefaults.colors(checkedTrackColor = CinemoraPurple)
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(name, audio, subtitle, dataSaver, autoPlay) },
                colors = ButtonDefaults.buttonColors(containerColor = CinemoraRed)
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel", color = CinemoraTextSecondary)
            }
        }
    )
}
