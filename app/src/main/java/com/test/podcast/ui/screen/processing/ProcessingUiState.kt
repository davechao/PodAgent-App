package com.test.podcast.ui.screen.processing

import com.test.podcast.model.SummaryItem

data class ProcessingUiState(
    val isLoading: Boolean = false,
    val summary: SummaryItem? = null,
)