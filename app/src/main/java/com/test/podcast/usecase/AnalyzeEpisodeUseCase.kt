package com.test.podcast.usecase

import com.test.podcast.model.SummaryItem
import com.test.podcast.repository.PodcastRepository
import javax.inject.Inject

class AnalyzeEpisodeUseCase @Inject constructor(
    private val repository: PodcastRepository
) {
    suspend operator fun invoke(mp3Url: String): SummaryItem {
        return repository.analyzeEpisode(mp3Url)
    }
}