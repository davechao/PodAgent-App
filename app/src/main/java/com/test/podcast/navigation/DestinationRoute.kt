package com.test.podcast.navigation

sealed class DestinationRoute(val route: String) {
    data object Podcast : DestinationRoute("podcast_screen_route")
    data object Episodes : DestinationRoute("episodes_screen_route")
    data object Processing : DestinationRoute("processing_screen_route/{url}") {
        fun createRoute(url: String) = "processing_screen_route/$url"
    }
    data object Summary : DestinationRoute("summary_screen_route")
}