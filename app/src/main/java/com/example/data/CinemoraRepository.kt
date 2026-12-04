package com.example.data

import com.example.data.local.CinemoraDao
import com.example.data.local.FavoriteEntity
import com.example.data.local.UserPreferencesStore
import com.example.data.local.UserRatingEntity
import com.example.data.local.WatchHistoryEntity
import com.example.data.local.WatchlistEntity
import com.example.model.ContinueWatchingItem
import com.example.model.MediaItem
import com.example.model.UserProfileState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CinemoraRepository(
    private val dao: CinemoraDao,
    private val prefs: UserPreferencesStore
) {
    val allCatalog: List<MediaItem> = CatalogProvider.allItems

    val watchlistIds: Flow<Set<String>> = dao.observeWatchlist()
        .map { list -> list.map { it.mediaId }.toSet() }

    val favoriteIds: Flow<Set<String>> = dao.observeFavorites()
        .map { list -> list.map { it.mediaId }.toSet() }

    val userRatings: Flow<Map<String, Int>> = dao.observeUserRatings()
        .map { list -> list.associate { it.mediaId to it.stars } }

    val watchHistory: Flow<List<ContinueWatchingItem>> = dao.observeWatchHistory()
        .map { entities ->
            entities.mapNotNull { entity ->
                val media = CatalogProvider.findById(entity.mediaId) ?: return@mapNotNull null
                val totalDuration = if (entity.durationMs > 0L) entity.durationMs else media.durationMs
                ContinueWatchingItem(
                    media = media,
                    episodeNumber = entity.episodeNumber,
                    positionMs = entity.positionMs,
                    durationMs = totalDuration,
                    lastWatchedAt = entity.lastWatchedAt
                )
            }
        }

    val userProfile: Flow<UserProfileState> = prefs.profileFlow
    val recentSearches: Flow<List<String>> = prefs.recentSearchesFlow

    suspend fun toggleWatchlist(mediaId: String, currentlySaved: Boolean) {
        if (currentlySaved) {
            dao.removeFromWatchlist(mediaId)
        } else {
            dao.addToWatchlist(WatchlistEntity(mediaId = mediaId))
        }
    }

    suspend fun toggleFavorite(mediaId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.removeFromFavorites(mediaId)
        } else {
            dao.addToFavorites(FavoriteEntity(mediaId = mediaId))
        }
    }

    suspend fun savePlaybackProgress(
        mediaId: String,
        episodeNumber: Int,
        positionMs: Long,
        durationMs: Long
    ) {
        if (positionMs <= 0L) return
        dao.upsertWatchHistory(
            WatchHistoryEntity(
                mediaId = mediaId,
                episodeNumber = episodeNumber,
                positionMs = positionMs,
                durationMs = durationMs.coerceAtLeast(1L),
                lastWatchedAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun getSavedProgress(mediaId: String): WatchHistoryEntity? {
        return dao.getWatchProgress(mediaId)
    }

    suspend fun removeHistoryItem(mediaId: String) {
        dao.deleteHistoryItem(mediaId)
    }

    suspend fun clearHistory() {
        dao.clearWatchHistory()
    }

    suspend fun saveUserRating(mediaId: String, stars: Int) {
        dao.upsertUserRating(UserRatingEntity(mediaId = mediaId, stars = stars.coerceIn(1, 5)))
    }

    suspend fun updateProfile(
        displayName: String,
        preferredAudio: String,
        preferredSubtitle: String,
        dataSaverEnabled: Boolean,
        autoPlayNext: Boolean
    ) {
        prefs.updateProfile(
            displayName = displayName,
            preferredAudio = preferredAudio,
            preferredSubtitle = preferredSubtitle,
            dataSaverEnabled = dataSaverEnabled,
            autoPlayNext = autoPlayNext
        )
    }

    suspend fun recordSearch(query: String) {
        prefs.addRecentSearch(query)
    }
}
