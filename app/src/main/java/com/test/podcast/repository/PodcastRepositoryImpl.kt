package com.test.podcast.repository

import com.test.podcast.datasource.PodcastDataSource
import com.test.podcast.model.PodcastItem
import com.test.podcast.model.SummaryItem
import javax.inject.Inject

class PodcastRepositoryImpl @Inject constructor(
    private val dataSource: PodcastDataSource
) : PodcastRepository {

    override suspend fun fetchPodcast(rssUrl: String): PodcastItem {
        return dataSource.getPodcast(rssUrl)
    }

    override suspend fun analyzeEpisode(mp3Url: String): SummaryItem {
        return dataSource.analyzeEpisode(mp3Url)
    }
}