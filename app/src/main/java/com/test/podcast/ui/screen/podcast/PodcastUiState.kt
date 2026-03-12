package com.test.podcast.ui.screen.podcast

import com.test.podcast.model.PodcastItem

data class PodcastUiState(
    val isLoading: Boolean = false,
    val podcast: PodcastItem? = null,
)