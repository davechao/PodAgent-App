package com.test.podcast.datasource

import com.test.podcast.api.ApiService
import com.test.podcast.model.PodcastItem
import com.test.podcast.model.SummaryItem
import javax.inject.Inject

class PodcastDataSourceImpl @Inject constructor(
    private val api: ApiService
) : PodcastDataSource {

    override suspend fun getPodcast(rssUrl: String): PodcastItem {
        return api.getPodcast(rssUrl)
    }

    override suspend fun analyzeEpisode(mpeUrl: String): SummaryItem {
        return api.analyzeEpisode(mpeUrl)
    }
}