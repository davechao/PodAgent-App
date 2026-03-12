package com.test.podcast.api

import com.test.podcast.model.PodcastItem
import com.test.podcast.model.SummaryItem
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @GET("/podcast")
    suspend fun getPodcast(@Query("rss_url") rssUrl: String): PodcastItem

    @POST("/analyze")
    suspend fun analyzeEpisode(@Query("mp3_url") mp3Url: String): SummaryItem
}