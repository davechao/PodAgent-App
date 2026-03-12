package com.test.podcast.ui.screen.summary

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.gson.Gson
import com.test.podcast.model.SummaryItem
import com.test.podcast.navigation.DestinationRoute
import com.test.podcast.navigation.LocalNavController
import com.test.podcast.ui.theme.BorderWeak
import com.test.podcast.ui.theme.Lime
import com.test.podcast.ui.theme.Surface1
import com.test.podcast.ui.theme.TextPrimary

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryScreen() {
    val navController = LocalNavController.current

    val savedPodcastJson = navController.previousBackStackEntry
        ?.savedStateHandle
        ?.get<String>("summary")
    val summaryItem = Gson().fromJson(savedPodcastJson, SummaryItem::class.java)

    BackHandler {
        navController.popBackStack(
            DestinationRoute.Episodes.route,
            inclusive = false
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "摘要重點",
                        color = TextPrimary,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.ExtraBold,
                    )
                },
                navigationIcon = {
                    IconButton(
                        onClick = {
                            navController.popBackStack(
                                DestinationRoute.Episodes.route,
                                inclusive = false
                            )
                        }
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
        }
    ) { innerPadding ->
        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    start = 8.dp,
                    end = 8.dp,
                    bottom = 16.dp
                )
            ) {
                item {
                    // 摘要
                    SectionLabelItemView(text = "摘要")
                    Spacer(Modifier.height(12.dp))
                    SummaryCardItemView(text = summaryItem.answer ?: "")
                    Spacer(Modifier.height(28.dp))
                }

                item {
                    // 重點整理
                    SectionLabelItemView(text = "重點整理")
                    Spacer(Modifier.height(12.dp))
                }

                itemsIndexed(
                    items = summaryItem.keyPoints
                ) { index, keyPoint ->
                    KeyPointItemView(
                        number = index + 1,
                        text = keyPoint,
                    )
                    if (index < summaryItem.keyPoints.lastIndex) {
                        Spacer(Modifier.height(10.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionLabelItemView(text: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = text,
            color = Lime,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            letterSpacing = 0.14.sp,
        )
        Spacer(Modifier.width(8.dp))
        // Fading line
        Box(
            modifier = Modifier
                .weight(1f)
                .height(1.dp)
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Lime.copy(alpha = 0.25f), Color.Transparent)
                    )
                )
        )
    }
}

@Composable
private fun SummaryCardItemView(text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(Surface1)
            .border(1.dp, BorderWeak, RoundedCornerShape(18.dp))
    ) {
        // Top accent line
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .align(Alignment.TopCenter)
                .clip(RoundedCornerShape(topStart = 18.dp, topEnd = 18.dp))
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(Lime, Color.Transparent)
                    )
                )
        )

        Text(
            text = text,
            color = Color(0xFFCCCCDD),
            fontSize = 14.sp,
            lineHeight = 24.sp,
            modifier = Modifier.padding(18.dp),
        )
    }
}

@Composable
private fun KeyPointItemView(number: Int, text: String) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(Surface1)
            .border(1.dp, BorderWeak, RoundedCornerShape(16.dp))
    ) {
        // Left accent bar
        Box(
            modifier = Modifier
                .width(2.dp)
                .fillMaxHeight()
                .align(Alignment.CenterStart)
                .clip(RoundedCornerShape(topStart = 16.dp, bottomStart = 16.dp))
                .background(Lime.copy(alpha = 0.5f))
        )

        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Text(
                text = "%02d".format(number),
                color = Lime,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                modifier = Modifier
                    .padding(top = 1.dp)
                    .width(20.dp)
            )
            Text(
                text = text,
                color = TextPrimary,
                fontSize = 14.sp,
                lineHeight = 21.sp,
                modifier = Modifier.weight(1f),
            )
        }
    }
}