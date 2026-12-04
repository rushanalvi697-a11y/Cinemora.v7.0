package com.example.ui.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface CinemoraRoute {
    @Serializable
    data object Home : CinemoraRoute

    @Serializable
    data object Movies : CinemoraRoute

    @Serializable
    data object Series : CinemoraRoute

    @Serializable
    data object Anime : CinemoraRoute

    @Serializable
    data object Profile : CinemoraRoute

    @Serializable
    data object Search : CinemoraRoute

    @Serializable
    data class Details(val mediaId: String) : CinemoraRoute

    @Serializable
    data class Player(val mediaId: String, val episodeNumber: Int = 1) : CinemoraRoute
}
