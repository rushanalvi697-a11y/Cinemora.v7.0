package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.CatalogProvider
import com.example.data.CinemoraRepository
import com.example.model.ContinueWatchingItem
import com.example.model.MediaItem
import com.example.model.UserProfileState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class CinemoraUiState(
    val isLoading: Boolean = false,
    val featuredItems: List<MediaItem> = CatalogProvider.featuredItems,
    val trendingNow: List<MediaItem> = CatalogProvider.trendingNow(),
    val popularMovies: List<MediaItem> = CatalogProvider.popularMovies(),
    val latestWebSeries: List<MediaItem> = CatalogProvider.latestWebSeries(),
    val hindiDubbedAnime: List<MediaItem> = CatalogProvider.hindiDubbedAnime(),
    val popularKdramas: List<MediaItem> = CatalogProvider.popularKdramas(),
    val recentlyAdded: List<MediaItem> = CatalogProvider.recentlyAdded(),
    val recommendedForYou: List<MediaItem> = CatalogProvider.recommendedForYou(),
    val continueWatching: List<ContinueWatchingItem> = emptyList(),
    val watchHistory: List<ContinueWatchingItem> = emptyList(),
    val watchlist: List<MediaItem> = emptyList(),
    val favorites: List<MediaItem> = emptyList(),
    val watchlistIds: Set<String> = emptySet(),
    val favoriteIds: Set<String> = emptySet(),
    val userRatings: Map<String, Int> = emptyMap(),
    val selectedMovieCategory: String = "All",
    val selectedSeriesCategory: String = "All",
    val selectedAnimeCategory: String = "All",
    val searchQuery: String = "",
    val searchResults: List<MediaItem> = emptyList(),
    val recentSearches: List<String> = emptyList(),
    val profile: UserProfileState = UserProfileState()
) {
    val filteredMovies: List<MediaItem>
        get() = CatalogProvider.filterMovies(selectedMovieCategory)

    val filteredSeriesAndKdramas: List<MediaItem>
        get() = CatalogProvider.filterSeriesAndKdramas(selectedSeriesCategory)

    val filteredAnime: List<MediaItem>
        get() = CatalogProvider.filterAnime(selectedAnimeCategory)
}

class CinemoraViewModel(
    private val repository: CinemoraRepository
) : ViewModel() {

    private val movieCategory = MutableStateFlow("All")
    private val seriesCategory = MutableStateFlow("All")
    private val animeCategory = MutableStateFlow("All")
    private val searchQuery = MutableStateFlow("")

    private val filterAndSearchFlow = combine(
        movieCategory,
        seriesCategory,
        animeCategory,
        searchQuery
    ) { mCat, sCat, aCat, query ->
        FilterBundle(mCat, sCat, aCat, query)
    }

    private val userCollectionsFlow = combine(
        repository.watchlistIds,
        repository.favoriteIds,
        repository.watchHistory,
        repository.userRatings,
        repository.userProfile
    ) { watchIds, favIds, history, ratings, profile ->
        UserCollectionsBundle(watchIds, favIds, history, ratings, profile)
    }

    val uiState: StateFlow<CinemoraUiState> = combine(
        filterAndSearchFlow,
        userCollectionsFlow,
        repository.recentSearches
    ) { filters, collections, recents ->
        val continueList = collections.history.filter { item ->
            val fraction = item.progressFraction
            fraction < 0.96f
        }
        val watchlistItems = collections.watchlistIds.mapNotNull { CatalogProvider.findById(it) }
        val favoriteItems = collections.favoriteIds.mapNotNull { CatalogProvider.findById(it) }
        val results = if (filters.query.isBlank()) {
            emptyList()
        } else {
            CatalogProvider.search(filters.query)
        }
        CinemoraUiState(
            isLoading = false,
            continueWatching = continueList,
            watchHistory = collections.history,
            watchlist = watchlistItems,
            favorites = favoriteItems,
            watchlistIds = collections.watchlistIds,
            favoriteIds = collections.favoriteIds,
            userRatings = collections.ratings,
            selectedMovieCategory = filters.movieCategory,
            selectedSeriesCategory = filters.seriesCategory,
            selectedAnimeCategory = filters.animeCategory,
            searchQuery = filters.query,
            searchResults = results,
            recentSearches = recents,
            profile = collections.profile
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = CinemoraUiState(isLoading = true)
    )

    fun selectMovieCategory(category: String) {
        movieCategory.value = category
    }

    fun selectSeriesCategory(category: String) {
        seriesCategory.value = category
    }

    fun selectAnimeCategory(category: String) {
        animeCategory.value = category
    }

    fun updateSearchQuery(query: String) {
        searchQuery.value = query
    }

    fun submitSearch(query: String) {
        searchQuery.value = query
        if (query.trim().length >= 2) {
            viewModelScope.launch { repository.recordSearch(query) }
        }
    }

    fun toggleWatchlist(mediaId: String) {
        val saved = mediaId in uiState.value.watchlistIds
        viewModelScope.launch { repository.toggleWatchlist(mediaId, saved) }
    }

    fun toggleFavorite(mediaId: String) {
        val fav = mediaId in uiState.value.favoriteIds
        viewModelScope.launch { repository.toggleFavorite(mediaId, fav) }
    }

    fun rateContent(mediaId: String, stars: Int) {
        viewModelScope.launch { repository.saveUserRating(mediaId, stars) }
    }

    fun savePlaybackProgress(
        mediaId: String,
        episodeNumber: Int,
        positionMs: Long,
        durationMs: Long
    ) {
        viewModelScope.launch {
            repository.savePlaybackProgress(mediaId, episodeNumber, positionMs, durationMs)
        }
    }

    fun removeHistoryItem(mediaId: String) {
        viewModelScope.launch { repository.removeHistoryItem(mediaId) }
    }

    fun clearWatchHistory() {
        viewModelScope.launch { repository.clearHistory() }
    }

    fun updateProfile(
        displayName: String,
        preferredAudio: String,
        preferredSubtitle: String,
        dataSaverEnabled: Boolean,
        autoPlayNext: Boolean
    ) {
        viewModelScope.launch {
            repository.updateProfile(
                displayName = displayName,
                preferredAudio = preferredAudio,
                preferredSubtitle = preferredSubtitle,
                dataSaverEnabled = dataSaverEnabled,
                autoPlayNext = autoPlayNext
            )
        }
    }

    fun getInitialEpisodeAndPosition(mediaId: String): Pair<Int, Long> {
        val existing = uiState.value.watchHistory.find { it.media.id == mediaId }
        return if (existing != null && existing.progressFraction < 0.96f) {
            existing.episodeNumber to existing.positionMs
        } else {
            (existing?.episodeNumber ?: 1) to 0L
        }
    }

    private data class FilterBundle(
        val movieCategory: String,
        val seriesCategory: String,
        val animeCategory: String,
        val query: String
    )

    private data class UserCollectionsBundle(
        val watchlistIds: Set<String>,
        val favoriteIds: Set<String>,
        val history: List<ContinueWatchingItem>,
        val ratings: Map<String, Int>,
        val profile: UserProfileState
    )

    companion object {
        fun factory(repository: CinemoraRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return CinemoraViewModel(repository) as T
                }
            }
    }
}
