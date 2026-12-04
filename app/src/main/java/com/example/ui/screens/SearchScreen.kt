package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.example.R
import com.example.model.MediaItem
import com.example.ui.CinemoraUiState
import com.example.ui.components.EmptyStateView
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

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SearchScreen(
    uiState: CinemoraUiState,
    onQueryChange: (String) -> Unit,
    onSubmitSearch: (String) -> Unit,
    onOpenDetails: (MediaItem) -> Unit,
    onPlayMedia: (MediaItem, Int) -> Unit,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    val hindiAndEnglishTags = listOf(
        "Hindi Dubbed Anime", "Bollywood", "K-Drama", "Sci-Fi",
        "South Indian", "Horror", "एनिमे", "रोमांस", "थ्रिलर", "रहस्य"
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(CinemoraBlack)
            .statusBarsPadding()
    ) {
        // Top Search Bar Row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = onBackClick,
                modifier = Modifier
                    .size(48.dp)
                    .testTag("search_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = CinemoraTextPrimary
                )
            }

            OutlinedTextField(
                value = uiState.searchQuery,
                onValueChange = onQueryChange,
                placeholder = {
                    Text(
                        text = stringResource(R.string.search_hint),
                        style = MaterialTheme.typography.bodyMedium,
                        color = CinemoraTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Filled.Search,
                        contentDescription = null,
                        tint = CinemoraPurple
                    )
                },
                trailingIcon = {
                    if (uiState.searchQuery.isNotEmpty()) {
                        IconButton(onClick = { onQueryChange("") }) {
                            Icon(
                                imageVector = Icons.Filled.Close,
                                contentDescription = "Clear search",
                                tint = CinemoraTextSecondary
                            )
                        }
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        onSubmitSearch(uiState.searchQuery)
                        keyboardController?.hide()
                    }
                ),
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = CinemoraSurfaceElevated,
                    unfocusedContainerColor = CinemoraSurface,
                    focusedBorderColor = CinemoraRed,
                    unfocusedBorderColor = CinemoraOutline,
                    focusedTextColor = CinemoraTextPrimary,
                    unfocusedTextColor = CinemoraTextPrimary,
                    cursorColor = CinemoraRed
                ),
                modifier = Modifier
                    .weight(1f)
                    .testTag("search_input")
            )
        }

        if (uiState.searchQuery.isBlank()) {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item(key = "quick_bilingual_tags") {
                    SectionHeader(
                        title = "Popular Searches (English & हिंदी)",
                        accentColor = CinemoraPurple
                    )
                    FlowRow(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val combined = (uiState.recentSearches + hindiAndEnglishTags).distinct().take(10)
                        combined.forEach { tag ->
                            Surface(
                                onClick = {
                                    onSubmitSearch(tag)
                                    keyboardController?.hide()
                                },
                                shape = RoundedCornerShape(20.dp),
                                color = CinemoraSurfaceElevated,
                                border = BorderStroke(1.dp, CinemoraOutline),
                                modifier = Modifier.height(40.dp)
                            ) {
                                Box(
                                    contentAlignment = Alignment.Center,
                                    modifier = Modifier.padding(horizontal = 14.dp)
                                ) {
                                    Text(
                                        text = tag,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = CinemoraTextPrimary
                                    )
                                }
                            }
                        }
                    }
                }

                item(key = "top_searches_header") {
                    Spacer(modifier = Modifier.height(10.dp))
                    SectionHeader(
                        title = "Trending Across CINEMORA",
                        accentColor = CinemoraRed
                    )
                }

                items(uiState.trendingNow, key = { "search_trend_${it.id}" }) { item ->
                    SearchResultRowCard(
                        item = item,
                        onOpenDetails = { onOpenDetails(item) },
                        onPlayClick = { onPlayMedia(item, 1) }
                    )
                }
            }
        } else if (uiState.searchResults.isEmpty()) {
            EmptyStateView(
                icon = Icons.Filled.SearchOff,
                title = "No Matches Found",
                subtitle = "No movies, series, anime, or K-dramas matched \"${uiState.searchQuery}\". Try searching in English or हिंदी.",
                actionLabel = "Clear Search",
                onActionClick = { onQueryChange("") }
            )
        } else {
            LazyColumn(
                contentPadding = PaddingValues(bottom = 24.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item(key = "results_count") {
                    Text(
                        text = "${uiState.searchResults.size} results for \"${uiState.searchQuery}\"",
                        style = MaterialTheme.typography.labelMedium,
                        color = CinemoraTextSecondary,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 6.dp)
                    )
                }

                items(uiState.searchResults, key = { "res_${it.id}" }) { item ->
                    SearchResultRowCard(
                        item = item,
                        onOpenDetails = {
                            onSubmitSearch(uiState.searchQuery)
                            onOpenDetails(item)
                        },
                        onPlayClick = {
                            onSubmitSearch(uiState.searchQuery)
                            onPlayMedia(item, 1)
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun SearchResultRowCard(
    item: MediaItem,
    onOpenDetails: () -> Unit,
    onPlayClick: () -> Unit
) {
    val context = LocalContext.current
    Surface(
        shape = RoundedCornerShape(14.dp),
        color = CinemoraSurface,
        border = BorderStroke(1.dp, CinemoraOutline.copy(alpha = 0.7f)),
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 6.dp)
            .clickable(onClick = onOpenDetails)
            .testTag("search_result_${item.id}")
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
                    .size(280, 180)
                    .crossfade(true)
                    .build(),
                placeholder = painterResource(item.fallbackDrawable),
                error = painterResource(item.fallbackDrawable),
                contentDescription = item.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(width = 112.dp, height = 78.dp)
                    .clip(RoundedCornerShape(10.dp))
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
                    text = item.hindiTitle,
                    style = MaterialTheme.typography.labelMedium,
                    color = CinemoraPurple,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(3.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Filled.Star,
                        contentDescription = null,
                        tint = CinemoraGold,
                        modifier = Modifier.size(12.dp)
                    )
                    Spacer(modifier = Modifier.width(3.dp))
                    Text(
                        text = "${item.rating} • ${item.contentType.displayName} • ${item.genres.take(2).joinToString(", ")}",
                        style = MaterialTheme.typography.labelSmall,
                        color = CinemoraTextSecondary,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.description,
                    style = MaterialTheme.typography.bodySmall,
                    color = CinemoraTextSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }

            Spacer(modifier = Modifier.width(8.dp))

            Surface(
                onClick = onPlayClick,
                shape = CircleShape,
                color = CinemoraRed,
                modifier = Modifier.size(48.dp)
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Filled.PlayArrow,
                        contentDescription = "Play ${item.title}",
                        tint = Color.White
                    )
                }
            }
        }
    }
}
