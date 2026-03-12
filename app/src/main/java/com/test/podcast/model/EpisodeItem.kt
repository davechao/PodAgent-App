package com.test.podcast.model

import com.google.gson.annotations.SerializedName

data class EpisodeItem(
    @SerializedName("title") val title: String,
    @SerializedName("publish_time") val publishTime: String,
    @SerializedName("mp3_url") val url: String,
)
