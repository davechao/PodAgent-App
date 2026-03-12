package com.test.podcast.repository

import com.test.podcast.model.PodcastItem
import com.test.podcast.model.SummaryItem

interface PodcastRepository {
    suspend fun fetchPodcast(rssUrl: String): PodcastItem

    suspend fun analyzeEpisode(mp3Url: String): SummaryItem
}