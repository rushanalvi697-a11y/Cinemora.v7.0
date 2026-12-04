package com.example.ui.screens

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MovieFilter
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.CatalogProvider
import com.example.model.MediaItem
import com.example.ui.CinemoraUiState
import com.example.ui.components.CategoryChipsRow
import com.example.ui.components.CinemoraPosterCard
import com.example.ui.components.CinemoraTopBar
import com.example.ui.components.EmptyStateView
import com.example.ui.theme.CinemoraBlack
import com.example.ui.theme.CinemoraTextPrimary
import com.example.ui.theme.CinemoraTextSecondary

@Composable
fun MoviesScreen(
    uiState: CinemoraUiState,
    onSelectCategory: (String) -> Unit,
    onOpenDetails: (MediaItem) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    CategoryBrowseGridScreen(
        topTitle = "Movies",
        subtitle = "Bollywood, Hollywood & South Indian Hindi Dubbed Cinema",
        bannerDrawable = R.drawable.img_banner_bollywood,
        categories = CatalogProvider.movieCategories,
        selectedCategory = uiState.selectedMovieCategory,
        items = uiState.filteredMovies,
        onSelectCategory = onSelectCategory,
        onOpenDetails = onOpenDetails,
        onSearchClick = onSearchClick,
        modifier = modifier
    )
}

@Composable
fun SeriesScreen(
    uiState: CinemoraUiState,
    onSelectCategory: (String) -> Unit,
    onOpenDetails: (MediaItem) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    CategoryBrowseGridScreen(
        topTitle = "Series & K-Dramas",
        subtitle = "Hindi Web Series, Global Thrillers & Hindi Dubbed K-Dramas",
        bannerDrawable = R.drawable.img_banner_kdrama,
        categories = CatalogProvider.seriesCategories,
        selectedCategory = uiState.selectedSeriesCategory,
        items = uiState.filteredSeriesAndKdramas,
        onSelectCategory = onSelectCategory,
        onOpenDetails = onOpenDetails,
        onSearchClick = onSearchClick,
        modifier = modifier
    )
}

@Composable
fun AnimeScreen(
    uiState: CinemoraUiState,
    onSelectCategory: (String) -> Unit,
    onOpenDetails: (MediaItem) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    CategoryBrowseGridScreen(
        topTitle = "Anime",
        subtitle = "Action, Adventure, Fantasy & Hindi Dubbed Anime",
        bannerDrawable = R.drawable.img_banner_anime,
        categories = CatalogProvider.animeCategories,
        selectedCategory = uiState.selectedAnimeCategory,
        items = uiState.filteredAnime,
        onSelectCategory = onSelectCategory,
        onOpenDetails = onOpenDetails,
        onSearchClick = onSearchClick,
        modifier = modifier
    )
}

@Composable
private fun CategoryBrowseGridScreen(
    topTitle: String,
    subtitle: String,
    @DrawableRes bannerDrawable: Int,
    categories: List<String>,
    selectedCategory: String,
    items: List<MediaItem>,
    onSelectCategory: (String) -> Unit,
    onOpenDetails: (MediaItem) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(CinemoraBlack)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Adaptive(minSize = 148.dp),
            contentPadding = PaddingValues(bottom = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            item(span = { GridItemSpan(maxLineSpan) }, key = "banner_header") {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(210.dp)
                ) {
                    Image(
                        painter = painterResource(bannerDrawable),
                        contentDescription = topTitle,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        CinemoraBlack.copy(alpha = 0.6f),
                                        Color.Transparent,
                                        CinemoraBlack
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 16.dp, vertical = 12.dp)
                    ) {
                        Text(
                            text = topTitle,
                            style = MaterialTheme.typography.headlineMedium,
                            color = CinemoraTextPrimary
                        )
                        Text(
                            text = subtitle,
                            style = MaterialTheme.typography.bodySmall,
                            color = CinemoraTextSecondary
                        )
                    }
                }
            }

            item(span = { GridItemSpan(maxLineSpan) }, key = "chips_row") {
                CategoryChipsRow(
                    categories = categories,
                    selectedCategory = selectedCategory,
                    onCategorySelected = onSelectCategory
                )
            }

            if (items.isEmpty()) {
                item(span = { GridItemSpan(maxLineSpan) }, key = "empty_state") {
                    EmptyStateView(
                        icon = Icons.Filled.MovieFilter,
                        title = "No Titles in $selectedCategory",
                        subtitle = "Try another genre filter or explore all titles.",
                        actionLabel = "Show All",
                        onActionClick = { onSelectCategory("All") }
                    )
                }
            } else {
                items(items, key = { it.id }) { media ->
                    Box(modifier = Modifier.padding(horizontal = 4.dp)) {
                        CinemoraPosterCard(
                            item = media,
                            isGridCard = true,
                            onClick = { onOpenDetails(media) }
                        )
                    }
                }
            }
        }

        CinemoraTopBar(
            title = topTitle,
            onSearchClick = onSearchClick,
            modifier = Modifier.align(Alignment.TopCenter)
        )
    }
}
