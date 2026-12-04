package com.example.model

import androidx.annotation.DrawableRes

enum class ContentType(val displayName: String) {
    MOVIE("Movies"),
    WEB_SERIES("Web Series"),
    ANIME("Anime"),
    K_DRAMA("K-Dramas")
}

data class TimedCaption(
    val startMs: Long,
    val endMs: Long,
    val englishText: String,
    val hindiText: String
)

data class EpisodeItem(
    val episodeNumber: Int,
    val title: String,
    val hindiTitle: String,
    val durationLabel: String,
    val durationMs: Long,
    val synopsis: String,
    val videoUrl: String,
    val thumbnailUrl: String
)

data class MediaItem(
    val id: String,
    val title: String,
    val hindiTitle: String,
    val tagline: String,
    val description: String,
    val hindiDescription: String,
    val contentType: ContentType,
    val categories: List<String>,
    val genres: List<String>,
    val searchKeywords: List<String>,
    val releaseYear: Int,
    val durationLabel: String,
    val durationMs: Long,
    val maturityRating: String,
    val rating: Float,
    val matchPercent: Int,
    val isHindiDubbed: Boolean,
    val audioLanguages: List<String>,
    val subtitleLanguages: List<String>,
    val cast: List<String>,
    val director: String,
    val posterUrl: String,
    val backdropUrl: String,
    @DrawableRes val fallbackDrawable: Int,
    val videoUrl: String,
    val isTrending: Boolean = false,
    val isRecentlyAdded: Boolean = false,
    val isRecommended: Boolean = false,
    val isFeatured: Boolean = false,
    val episodes: List<EpisodeItem> = emptyList(),
    val captions: List<TimedCaption> = emptyList()
) {
    val isEpisodic: Boolean get() = episodes.isNotEmpty()
    val primaryLanguageBadge: String
        get() = when {
            audioLanguages.any { it.contains("Hindi", ignoreCase = true) } &&
                contentType != ContentType.MOVIE -> "HINDI DUB"
            audioLanguages.any { it.contains("Hindi", ignoreCase = true) } -> "HINDI"
            else -> audioLanguages.firstOrNull()?.uppercase() ?: "HD"
        }
}

data class ContinueWatchingItem(
    val media: MediaItem,
    val episodeNumber: Int,
    val positionMs: Long,
    val durationMs: Long,
    val lastWatchedAt: Long
) {
    val progressFraction: Float
        get() = if (durationMs > 0L) (positionMs.toFloat() / durationMs.toFloat()).coerceIn(0.02f, 0.99f) else 0.05f

    val remainingMinutes: Int
        get() = (((durationMs - positionMs).coerceAtLeast(0L)) / 60_000L).toInt().coerceAtLeast(1)
}

data class UserProfileState(
    val displayName: String = "Aarav Sharma",
    val handle: String = "@aarav_cinemora",
    val preferredAudio: String = "Hindi",
    val preferredSubtitle: String = "English",
    val dataSaverEnabled: Boolean = true,
    val autoPlayNext: Boolean = true
)
