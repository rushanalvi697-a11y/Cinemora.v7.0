package com.example.data

import com.example.model.ContentType
import com.example.model.MediaItem

object CatalogProvider {
    val allItems: List<MediaItem> = moviesAndSeriesCatalog + animeAndKdramaCatalog

    val featuredItems: List<MediaItem> = allItems.filter { it.isFeatured }

    fun findById(id: String): MediaItem? = allItems.find { it.id == id }

    fun trendingNow(): List<MediaItem> = allItems.filter { it.isTrending }

    fun popularMovies(): List<MediaItem> = allItems.filter { it.contentType == ContentType.MOVIE }

    fun latestWebSeries(): List<MediaItem> = allItems.filter { it.contentType == ContentType.WEB_SERIES }

    fun hindiDubbedAnime(): List<MediaItem> = allItems.filter {
        it.contentType == ContentType.ANIME && it.isHindiDubbed
    }

    fun popularKdramas(): List<MediaItem> = allItems.filter { it.contentType == ContentType.K_DRAMA }

    fun recentlyAdded(): List<MediaItem> = allItems.filter { it.isRecentlyAdded }

    fun recommendedForYou(): List<MediaItem> = allItems.filter { it.isRecommended }

    val movieCategories = listOf(
        "All", "Bollywood", "Hollywood Hindi Dubbed", "South Indian Hindi Dubbed",
        "Action", "Comedy", "Horror", "Sci-Fi", "Thriller"
    )

    val seriesCategories = listOf(
        "All", "Hindi Web Series", "International Series",
        "Mystery & Suspense", "Supernatural & Fantasy",
        "K-Dramas", "Romance", "Thriller", "Mystery", "Action", "Hindi Dubbed K-Dramas"
    )

    val animeCategories = listOf(
        "All", "Hindi Dubbed Anime", "Action Anime", "Adventure Anime",
        "Fantasy Anime", "Popular Anime"
    )

    fun filterMovies(category: String): List<MediaItem> {
        val movies = allItems.filter { it.contentType == ContentType.MOVIE }
        return if (category == "All") movies else movies.filter { category in it.categories || category in it.genres }
    }

    fun filterSeriesAndKdramas(category: String): List<MediaItem> {
        val series = allItems.filter {
            it.contentType == ContentType.WEB_SERIES || it.contentType == ContentType.K_DRAMA
        }
        return when (category) {
            "All" -> series
            "K-Dramas" -> series.filter { it.contentType == ContentType.K_DRAMA }
            else -> series.filter { category in it.categories || category in it.genres }
        }
    }

    fun filterAnime(category: String): List<MediaItem> {
        val anime = allItems.filter { it.contentType == ContentType.ANIME }
        return if (category == "All") anime else anime.filter { category in it.categories || category in it.genres }
    }

    fun search(query: String): List<MediaItem> {
        val trimmed = query.trim().lowercase()
        if (trimmed.isEmpty()) return emptyList()
        return allItems.filter { item ->
            item.title.lowercase().contains(trimmed) ||
                item.hindiTitle.lowercase().contains(trimmed) ||
                item.description.lowercase().contains(trimmed) ||
                item.hindiDescription.lowercase().contains(trimmed) ||
                item.genres.any { it.lowercase().contains(trimmed) } ||
                item.categories.any { it.lowercase().contains(trimmed) } ||
                item.searchKeywords.any { it.lowercase().contains(trimmed) } ||
                item.cast.any { it.lowercase().contains(trimmed) }
        }
    }

    fun relatedTo(item: MediaItem): List<MediaItem> {
        return allItems
            .filter { it.id != item.id }
            .sortedByDescending { candidate ->
                val sharedGenres = candidate.genres.count { it in item.genres }
                val sameType = if (candidate.contentType == item.contentType) 2 else 0
                sharedGenres + sameType
            }
            .take(6)
    }
}
