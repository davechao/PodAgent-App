package com.test.podcast.usecase

import com.test.podcast.model.PodcastItem
import com.test.podcast.repository.PodcastRepository
import javax.inject.Inject

class FetchPodcastUseCase @Inject constructor(
    private val repository: PodcastRepository
) {
    suspend operator fun invoke(rssUrl: String): PodcastItem {
        return repository.fetchPodcast(rssUrl)
    }
}