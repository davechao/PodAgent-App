package com.test.podcast.datasource

import com.test.podcast.model.PodcastItem
import com.test.podcast.model.SummaryItem

interface PodcastDataSource {
    suspend fun getPodcast(rssUrl: String): PodcastItem

    suspend fun analyzeEpisode(mpeUrl: String): SummaryItem
}