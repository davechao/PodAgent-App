package com.test.podcast.ui.screen.episodes

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.test.podcast.model.EpisodeItem
import com.test.podcast.model.PodcastItem
import com.test.podcast.navigation.DestinationRoute
import com.test.podcast.navigation.LocalNavController
import com.test.podcast.ui.theme.BorderWeak
import com.test.podcast.ui.theme.Lime
import com.test.podcast.ui.theme.TextPrimary
import com.test.podcast.ui.theme.TextSub
import java.net.URLEncoder


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EpisodeListScreen() {
    val navController = LocalNavController.current

    val savedPodcastJson = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("podcast")
    val podcastItem = Gson().fromJson(savedPodcastJson, PodcastItem::class.java)

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(
                        onClick = { navController.popBackStack() }
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Lime,
                        )
                    }
                },
                windowInsets = WindowInsets(0, 0, 0, 0),
            )
        },
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                PodcastHeaderItemView(item = podcastItem)

                Spacer(modifier = Modifier.height(20.dp))

                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 20.dp),
                    color = BorderWeak,
                    thickness = 0.8.dp
                )

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    itemsIndexed(
                        items = podcastItem.episodes
                    ) { index, episode ->
                        EpisodeItemView(
                            number = index + 1,
                            item = episode,
                            onClick = {
                                val encodedUrl = URLEncoder.encode(it, "UTF-8")
                                navController.navigate(
                                    route = DestinationRoute.Processing.createRoute(encodedUrl)
                                )
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PodcastHeaderItemView(
    item: PodcastItem
) {
    // Podcast info row
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(52.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(
                    Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF1A1A30),
                            Color(0xFF2A1440)
                        )
                    )
                ),
            contentAlignment = Alignment.Center
        ) {
            Text("🎙️", fontSize = 24.sp)
        }

        Spacer(Modifier.width(12.dp))

        Column(
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = item.title ?: "",
                color = TextPrimary,
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = "共 ${item.episodes.size} 集 · 點選開始分析",
                color = TextSub,
                fontSize = 14.sp,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier.padding(top = 3.dp)
            )
        }
    }
}

@Composable
private fun EpisodeItemView(
    number: Int,
    item: EpisodeItem,
    onClick: (String) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(item.url) }
            .padding(horizontal = 20.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Number
        Text(
            text = "%02d".format(number),
            color = TextSub,
            fontSize = 12.sp,
            fontFamily = FontFamily.Monospace,
            modifier = Modifier
                .width(28.dp)
                .padding(end = 6.dp)
        )

        // Info
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.title,
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 19.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.padding(bottom = 3.dp)
            )
            Text(
                text = item.publishTime,
                color = TextSub,
                fontSize = 12.sp,
                fontFamily = FontFamily.Monospace
            )
        }

        Spacer(Modifier.width(8.dp))

        // Arrow
        Icon(
            Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = TextSub,
            modifier = Modifier.size(20.dp)
        )
    }

    // Divider
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 20.dp),
        color = BorderWeak,
        thickness = 0.5.dp
    )
}