package com.test.podcast.model

import com.google.gson.annotations.SerializedName

data class PodcastItem(
    @SerializedName("podcast_title") val title: String?,
    @SerializedName("episodes") val episodes: MutableList<EpisodeItem> = mutableListOf(),
)
