package com.test.podcast

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.test.podcast.navigation.AppNavHost
import com.test.podcast.ui.theme.PodcastAgentTheme

@Composable
fun MainScreen() {

    val navController = rememberNavController()
    val currentBackStackEntryAsState by navController.currentBackStackEntryAsState()

    val currentDestination = currentBackStackEntryAsState?.destination
    val context = LocalContext.current

    PodcastAgentTheme {
        Scaffold { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                AppNavHost(navController = navController)
            }
        }
    }
}