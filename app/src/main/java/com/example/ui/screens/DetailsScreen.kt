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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.Subtitles
import androidx.compose.material.icons.outlined.StarOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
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
import com.example.data.CatalogProvider
import com.example.model.EpisodeItem
import com.example.model.MediaItem
import com.example.ui.CinemoraUiState
import com.example.ui.components.CinemoraPosterCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CinemoraBlack
import com.example.ui.theme.CinemoraEmerald
import com.example.ui.theme.CinemoraGold
import com.example.ui.theme.CinemoraOutline
import com.example.ui.theme.CinemoraPurple
import com.example.ui.theme.CinemoraRed
import com.example.ui.theme.CinemoraSurface
import com.example.ui.theme.CinemoraSurfaceElevated
import com.example.ui.theme.CinemoraTextPrimary
import com.example.ui.theme.CinemoraTextSecondary

@Composable
fun DetailsScreen(
    media: MediaItem,
    uiState: CinemoraUiState,
    onBackClick: () -> Unit,
    onPlayClick: (MediaItem, Int) -> Unit,
    onToggleWatchlist: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onRateContent: (String, Int) -> Unit,
    onOpenDetails: (MediaItem) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val inWatchlist = media.id in uiState.watchlistIds
    val isFavorite = media.id in uiState.favoriteIds
    val userStars = uiState.userRatings[media.id] ?: 0
    val savedProgress = uiState.watchHistory.find { it.media.id == media.id }
    val resumeEpisode = savedProgress?.episodeNumber ?: 1
    val canResume = savedProgress != null && savedProgress.positionMs > 2_000L && savedProgress.progressFraction < 0.96f
    var showHindiSynopsis by remember { mutableStateOf(false) }
    val relatedItems = remember(media.id) { CatalogProvider.relatedTo(media) }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CinemoraBlack)
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(bottom = 32.dp)
        ) {
            item(key = "hero_backdrop") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(310.dp)
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(media.backdropUrl)
                            .size(900, 520)
                            .crossfade(true)
                            .build(),
                        placeholder = painterResource(media.fallbackDrawable),
                        error = painterResource(media.fallbackDrawable),
                        contentDescription = media.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        CinemoraBlack.copy(alpha = 0.55f),
                                        Color.Transparent,
                                        CinemoraBlack.copy(alpha = 0.85f),
                                        CinemoraBlack
                                    )
                                )
                            )
                    )

                    Surface(
                        onClick = onBackClick,
                        shape = CircleShape,
                        color = CinemoraBlack.copy(alpha = 0.7f),
                        border = BorderStroke(1.dp, CinemoraOutline),
                        modifier = Modifier
                            .statusBarsPadding()
                            .padding(16.dp)
                            .size(48.dp)
                            .testTag("details_back_button")
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = "Back",
                                tint = CinemoraTextPrimary
                            )
                        }
                    }

                    // Center Play shortcut
                    Surface(
                        onClick = { onPlayClick(media, resumeEpisode) },
                        shape = CircleShape,
                        color = CinemoraRed.copy(alpha = 0.92f),
                        modifier = Modifier
                            .align(Alignment.Center)
                            .size(64.dp)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = "Play ${media.title}",
                                tint = Color.White,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                    }
                }
            }

            item(key = "metadata_and_actions") {
                Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = "${media.matchPercent}% Match",
                            style = MaterialTheme.typography.labelLarge,
                            color = CinemoraEmerald
                        )
                        Text(
                            text = "${media.releaseYear}",
                            style = MaterialTheme.typography.labelMedium,
                            color = CinemoraTextSecondary
                        )
                        Surface(
                            shape = RoundedCornerShape(4.dp),
                            color = CinemoraSurfaceElevated,
                            border = BorderStroke(1.dp, CinemoraOutline)
                        ) {
                            Text(
                                text = media.maturityRating,
                                style = MaterialTheme.typography.labelSmall,
                                color = CinemoraTextPrimary,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                        Text(
                            text = media.durationLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = CinemoraTextSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = media.title,
                        style = MaterialTheme.typography.headlineMedium,
                        color = CinemoraTextPrimary
                    )
                    Text(
                        text = media.hindiTitle,
                        style = MaterialTheme.typography.titleMedium,
                        color = CinemoraPurple
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Filled.Star,
                            contentDescription = null,
                            tint = CinemoraGold,
                            modifier = Modifier.size(18.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "${media.rating}/10",
                            style = MaterialTheme.typography.titleMedium,
                            color = CinemoraTextPrimary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = media.genres.joinToString(" • "),
                            style = MaterialTheme.typography.bodySmall,
                            color = CinemoraTextSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Button(
                        onClick = { onPlayClick(media, resumeEpisode) },
                        colors = ButtonDefaults.buttonColors(
                            containerColor = CinemoraRed,
                            contentColor = Color.White
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("details_play_button")
                    ) {
                        Icon(imageVector = Icons.Filled.PlayArrow, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = when {
                                canResume && media.isEpisodic -> "Resume Ep $resumeEpisode"
                                canResume -> "Resume Playback"
                                media.isEpisodic -> "Play Episode 1"
                                else -> "Play Now"
                            },
                            style = MaterialTheme.typography.titleMedium
                        )
                    }

                    Spacer(modifier = Modifier.height(12.dp))

                    // Action Pills: My List, Favorite, Language Synopsis Toggle
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        ActionTileButton(
                            icon = if (inWatchlist) Icons.Filled.Check else Icons.Filled.Add,
                            label = if (inWatchlist) "In Watchlist" else "Watchlist",
                            isActive = inWatchlist,
                            activeColor = CinemoraPurple,
                            onClick = { onToggleWatchlist(media.id) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("details_watchlist_button")
                        )

                        ActionTileButton(
                            icon = if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            label = if (isFavorite) "Favorited" else "Favorite",
                            isActive = isFavorite,
                            activeColor = CinemoraRed,
                            onClick = { onToggleFavorite(media.id) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("details_favorite_button")
                        )

                        ActionTileButton(
                            icon = Icons.Filled.Language,
                            label = if (showHindiSynopsis) "English" else "हिंदी",
                            isActive = showHindiSynopsis,
                            activeColor = CinemoraPurple,
                            onClick = { showHindiSynopsis = !showHindiSynopsis },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("details_language_toggle")
                        )
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Description & Credits Card
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CinemoraSurface,
                        border = BorderStroke(1.dp, CinemoraOutline)
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Text(
                                text = media.tagline,
                                style = MaterialTheme.typography.titleMedium,
                                color = CinemoraTextPrimary
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (showHindiSynopsis) media.hindiDescription else media.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = CinemoraTextSecondary
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Filled.Language,
                                        contentDescription = null,
                                        tint = CinemoraPurple,
                                        modifier = Modifier.size(16.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Audio: ${media.audioLanguages.joinToString(", ")}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = CinemoraTextPrimary
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Filled.Subtitles,
                                    contentDescription = null,
                                    tint = CinemoraRed,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = "Subtitles: ${media.subtitleLanguages.joinToString(", ")}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CinemoraTextPrimary
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Cast: ${media.cast.joinToString(", ")}",
                                style = MaterialTheme.typography.bodySmall,
                                color = CinemoraTextSecondary
                            )
                            Text(
                                text = "Director: ${media.director}",
                                style = MaterialTheme.typography.bodySmall,
                                color = CinemoraTextSecondary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Interactive User Rating Bar
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = CinemoraSurface,
                        border = BorderStroke(1.dp, CinemoraOutline)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = if (userStars > 0) "Your Rating: $userStars / 5" else "Rate This Title",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = CinemoraTextPrimary
                                )
                                Text(
                                    text = "Saved to your profile",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = CinemoraTextSecondary
                                )
                            }
                            Row {
                                for (star in 1..5) {
                                    IconButton(
                                        onClick = { onRateContent(media.id, star) },
                                        modifier = Modifier.size(40.dp)
                                    ) {
                                        Icon(
                                            imageVector = if (star <= userStars) Icons.Filled.Star else Icons.Outlined.StarOutline,
                                            contentDescription = "Rate $star stars",
                                            tint = if (star <= userStars) CinemoraGold else CinemoraTextSecondary
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            if (media.episodes.isNotEmpty()) {
                item(key = "episodes_header") {
                    Spacer(modifier = Modifier.height(18.dp))
                    SectionHeader(
                        title = "Episodes (${media.episodes.size})",
                        accentColor = CinemoraPurple
                    )
                }
                items(media.episodes, key = { "ep_${media.id}_${it.episodeNumber}" }) { ep ->
                    EpisodeRowCard(
                        episode = ep,
                        fallbackDrawable = media.fallbackDrawable,
                        isCurrent = canResume && resumeEpisode == ep.episodeNumber,
                        onPlayEpisode = { onPlayClick(media, ep.episodeNumber) }
                    )
                }
            }

            item(key = "more_like_this") {
                Spacer(modifier = Modifier.height(18.dp))
                SectionHeader(
                    title = "More Like This",
                    accentColor = CinemoraRed
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(relatedItems, key = { "rel_${it.id}" }) { rel ->
                        CinemoraPosterCard(
                            item = rel,
                            onClick = { onOpenDetails(rel) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ActionTileButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    isActive: Boolean,
    activeColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(12.dp),
        color = if (isActive) activeColor.copy(alpha = 0.18f) else CinemoraSurfaceElevated,
        border = BorderStroke(1.dp, if (isActive) activeColor else CinemoraOutline),
        modifier = modifier.height(54.dp)
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = if (isActive) activeColor else CinemoraTextPrimary,
                modifier = Modifier.size(20.dp)
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = CinemoraTextPrimary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun EpisodeRowCard(
    episode: EpisodeItem,
    fallbackDrawable: Int,
    isCurrent: Boolean,
    onPlayEpisode: () -> Unit
) {
    val context = LocalContext.current
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = CinemoraSurface,
        border = BorderStroke(1.dp, if (isCurrent) CinemoraRed else CinemoraOutline),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 5.dp)
            .clickable(onClick = onPlayEpisode)
            .testTag("episode_card_${episode.episodeNumber}")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(width = 112.dp, height = 68.dp)
                    .clip(RoundedCornerShape(8.dp))
            ) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(episode.thumbnailUrl)
                        .size(260, 160)
                        .crossfade(true)
                        .build(),
                    placeholder = painterResource(fallbackDrawable),
                    error = painterResource(fallbackDrawable),
                    contentDescription = episode.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(CinemoraBlack.copy(alpha = 0.35f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = episode.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = CinemoraTextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = "${episode.hindiTitle} • ${episode.durationLabel}",
                    style = MaterialTheme.typography.labelSmall,
                    color = CinemoraPurple,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Text(
                    text = episode.synopsis,
                    style = MaterialTheme.typography.bodySmall,
                    color = CinemoraTextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}
