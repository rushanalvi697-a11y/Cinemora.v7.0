package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.MediaItem
import com.example.ui.CinemoraUiState
import com.example.ui.components.CinemoraPosterCard
import com.example.ui.components.CinemoraTopBar
import com.example.ui.components.ContinueWatchingCard
import com.example.ui.components.SectionHeader
import com.example.ui.theme.CinemoraBlack
import com.example.ui.theme.CinemoraGold
import com.example.ui.theme.CinemoraOutline
import com.example.ui.theme.CinemoraPurple
import com.example.ui.theme.CinemoraRed
import com.example.ui.theme.CinemoraSurface
import com.example.ui.theme.CinemoraSurfaceElevated
import com.example.ui.theme.CinemoraTextPrimary
import com.example.ui.theme.CinemoraTextSecondary

@Composable
fun HomeScreen(
    uiState: CinemoraUiState,
    onOpenDetails: (MediaItem) -> Unit,
    onPlayMedia: (MediaItem, Int) -> Unit,
    onToggleWatchlist: (String) -> Unit,
    onRemoveHistory: (String) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CinemoraBlack)
    ) {
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(bottom = 24.dp)
        ) {
            item(key = "featured_hero") {
                FeaturedHeroPager(
                    featuredItems = uiState.featuredItems,
                    watchlistIds = uiState.watchlistIds,
                    onPlayClick = { item -> onPlayMedia(item, 1) },
                    onDetailsClick = onOpenDetails,
                    onToggleWatchlist = onToggleWatchlist
                )
            }

            if (uiState.continueWatching.isNotEmpty()) {
                item(key = "continue_watching_header") {
                    Spacer(modifier = Modifier.height(14.dp))
                    SectionHeader(
                        title = "Continue Watching",
                        accentColor = CinemoraRed,
                        badge = "RESUME"
                    )
                }
                item(key = "continue_watching_rail") {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(uiState.continueWatching, key = { it.media.id }) { cw ->
                            ContinueWatchingCard(
                                item = cw,
                                onPlayClick = { onPlayMedia(cw.media, cw.episodeNumber) },
                                onDetailsClick = { onOpenDetails(cw.media) },
                                onRemoveClick = { onRemoveHistory(cw.media.id) }
                            )
                        }
                    }
                }
            }

            item(key = "trending_now") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Trending Now",
                    accentColor = CinemoraRed,
                    badge = "TOP PICKS"
                )
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    itemsIndexed(uiState.trendingNow, key = { _, item -> "trend_${item.id}" }) { index, item ->
                        CinemoraPosterCard(
                            item = item,
                            rankNumber = index + 1,
                            onClick = { onOpenDetails(item) }
                        )
                    }
                }
            }

            item(key = "popular_movies") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Popular Movies",
                    accentColor = CinemoraPurple,
                    badge = "BOLLYWOOD • DUBBED"
                )
                MediaRail(items = uiState.popularMovies, prefix = "pop_mov", onClick = onOpenDetails)
            }

            item(key = "latest_web_series") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Latest Web Series",
                    accentColor = CinemoraRed,
                    badge = "HINDI & GLOBAL"
                )
                MediaRail(items = uiState.latestWebSeries, prefix = "ser", onClick = onOpenDetails)
            }

            item(key = "hindi_dubbed_anime") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Hindi Dubbed Anime",
                    accentColor = CinemoraPurple,
                    badge = "HINDI AUDIO"
                )
                MediaRail(items = uiState.hindiDubbedAnime, prefix = "ani", onClick = onOpenDetails)
            }

            item(key = "popular_kdramas") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Popular K-Dramas",
                    accentColor = CinemoraRed,
                    badge = "HINDI DUBBED"
                )
                MediaRail(items = uiState.popularKdramas, prefix = "kd", onClick = onOpenDetails)
            }

            item(key = "recently_added") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Recently Added",
                    accentColor = CinemoraPurple
                )
                MediaRail(items = uiState.recentlyAdded, prefix = "rec", onClick = onOpenDetails)
            }

            item(key = "recommended_for_you") {
                Spacer(modifier = Modifier.height(14.dp))
                SectionHeader(
                    title = "Recommended For You",
                    accentColor = CinemoraRed
                )
                MediaRail(items = uiState.recommendedForYou, prefix = "reco", onClick = onOpenDetails)
            }
        }

        CinemoraTopBar(
            onSearchClick = onSearchClick,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}

@Composable
private fun MediaRail(
    items: List<MediaItem>,
    prefix: String,
    onClick: (MediaItem) -> Unit
) {
    LazyRow(
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items, key = { "${prefix}_${it.id}" }) { media ->
            CinemoraPosterCard(
                item = media,
                onClick = { onClick(media) }
            )
        }
    }
}

@Composable
private fun FeaturedHeroPager(
    featuredItems: List<MediaItem>,
    watchlistIds: Set<String>,
    onPlayClick: (MediaItem) -> Unit,
    onDetailsClick: (MediaItem) -> Unit,
    onToggleWatchlist: (String) -> Unit
) {
    if (featuredItems.isEmpty()) return
    val pagerState = rememberPagerState(pageCount = { featuredItems.size })

    Column {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(460.dp)
        ) { page ->
            val item = featuredItems[page]
            val inWatchlist = item.id in watchlistIds

            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(item.fallbackDrawable),
                    contentDescription = item.title,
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
                                    CinemoraBlack.copy(alpha = 0.72f),
                                    CinemoraBlack
                                )
                            )
                        )
                )

                Column(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 16.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = CinemoraRed
                        ) {
                            Text(
                                text = "FEATURED",
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = CinemoraPurple.copy(alpha = 0.85f)
                        ) {
                            Text(
                                text = item.primaryLanguageBadge,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                                color = Color.White,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Filled.Star,
                                contentDescription = null,
                                tint = CinemoraGold,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Text(
                                text = "${item.rating} • ${item.releaseYear}",
                                style = MaterialTheme.typography.labelMedium,
                                color = CinemoraTextPrimary
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.displaySmall,
                        color = CinemoraTextPrimary,
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )

                    Text(
                        text = "${item.hindiTitle} • ${item.genres.joinToString(" • ")}",
                        style = MaterialTheme.typography.bodySmall,
                        color = CinemoraTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Button(
                            onClick = { onPlayClick(item) },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = CinemoraRed,
                                contentColor = Color.White
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("hero_play_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.PlayArrow,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Play",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        OutlinedButton(
                            onClick = { onDetailsClick(item) },
                            border = BorderStroke(1.dp, CinemoraOutline),
                            colors = ButtonDefaults.outlinedButtonColors(
                                containerColor = CinemoraSurfaceElevated.copy(alpha = 0.85f),
                                contentColor = CinemoraTextPrimary
                            ),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier
                                .weight(1f)
                                .height(48.dp)
                                .testTag("hero_details_button")
                        ) {
                            Icon(
                                imageVector = Icons.Filled.Info,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "Details",
                                style = MaterialTheme.typography.labelLarge
                            )
                        }

                        Surface(
                            onClick = { onToggleWatchlist(item.id) },
                            shape = RoundedCornerShape(12.dp),
                            color = CinemoraSurface.copy(alpha = 0.85f),
                            border = BorderStroke(
                                1.dp,
                                if (inWatchlist) CinemoraPurple else CinemoraOutline
                            ),
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("hero_watchlist_button")
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = if (inWatchlist) Icons.Filled.Check else Icons.Filled.Add,
                                    contentDescription = if (inWatchlist) "In Watchlist" else "Add to Watchlist",
                                    tint = if (inWatchlist) CinemoraPurple else CinemoraTextPrimary
                                )
                            }
                        }
                    }
                }
            }
        }

        // Pager indicator dots
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(featuredItems.size) { idx ->
                val active = pagerState.currentPage == idx
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(width = if (active) 22.dp else 6.dp, height = 6.dp)
                        .clip(CircleShape)
                        .background(if (active) CinemoraRed else CinemoraOutline)
                )
            }
        }
    }
}
