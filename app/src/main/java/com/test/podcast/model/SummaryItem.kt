package com.test.podcast.model

import com.google.gson.annotations.SerializedName

data class SummaryItem(
    @SerializedName("answer") val answer: String?,
    @SerializedName("key_points") val keyPoints: MutableList<String> = mutableListOf(),
)
