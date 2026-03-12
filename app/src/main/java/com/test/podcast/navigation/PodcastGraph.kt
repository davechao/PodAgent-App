package com.test.podcast.navigation

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.navigation
import com.test.podcast.ui.screen.episodes.EpisodeListScreen
import com.test.podcast.ui.screen.podcast.PodcastScreen
import com.test.podcast.ui.screen.processing.ProcessingScreen
import com.test.podcast.ui.screen.summary.SummaryScreen


fun NavGraphBuilder.podcastNavGraph() {
    navigation(
        route = RootGraph.Podcast.graph,
        startDestination = DestinationRoute.Podcast.route
    ) {
        composable(
            route = DestinationRoute.Podcast.route
        ) {
            PodcastScreen()
        }

        composable(
            route = DestinationRoute.Episodes.route,
        ) {
            EpisodeListScreen()
        }

        composable(
            route = DestinationRoute.Processing.route,
            arguments = listOf(
                navArgument("url") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val url = backStackEntry.arguments?.getString("url") ?: return@composable
            ProcessingScreen(url = url)
        }

        composable(
            route = DestinationRoute.Summary.route,
        ) {
            SummaryScreen()
        }
    }
}