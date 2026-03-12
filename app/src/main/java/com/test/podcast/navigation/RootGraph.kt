package com.test.podcast.navigation

sealed class RootGraph(val graph: String) {
    data object Podcast : RootGraph("podcast_graph")
}