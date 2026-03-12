package com.test.podcast.ui.screen.processing

import android.widget.Toast
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.gson.Gson
import com.test.podcast.navigation.DestinationRoute
import com.test.podcast.navigation.LocalNavController
import com.test.podcast.ui.event.UiEvent
import com.test.podcast.ui.theme.Background
import com.test.podcast.ui.theme.Lime
import com.test.podcast.ui.theme.TextPrimary
import com.test.podcast.viewmodel.ProcessingViewModel
import java.net.URLDecoder

@Composable
fun ProcessingScreen(
    url: String,
    viewModel: ProcessingViewModel = hiltViewModel()
) {
    val navController = LocalNavController.current
    val context = LocalContext.current

    val uiState = viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(key1 = Unit) {
        viewModel.events.collect { event ->
            when (event) {
                is UiEvent.ShowToast -> {
                    Toast.makeText(context, event.message, Toast.LENGTH_SHORT).show()
                }
            }
        }
    }

    LaunchedEffect(key1 = Unit) {
        val decodedUrl = URLDecoder.decode(url, "UTF-8")
        viewModel.analyzeEpisode(
            mp3Url = decodedUrl,
            onResult = {
                val summaryJson = Gson().toJson(it)
                navController.currentBackStackEntry?.savedStateHandle?.set(
                    "summary",
                    summaryJson
                )
                navController.navigate(route = DestinationRoute.Summary.route)
            }
        )
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        containerColor = Background,
        topBar = {}
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(bottom = 60.dp)
            ) {
                AnimatedRingsWithCore()

                Spacer(Modifier.height(48.dp))

                Text(
                    text = "AI 分析中，請稍候",
                    color = TextPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-0.5).sp,
                )

                Spacer(Modifier.height(32.dp))

                AnimatedWaveform()
            }
        }
    }
}

@Composable
private fun AnimatedRingsWithCore() {
    val outerAngle by rememberInfiniteTransition(label = "outer").animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(4000, easing = LinearEasing)),
        label = "outerAngle"
    )
    val innerAngle by rememberInfiniteTransition(label = "inner").animateFloat(
        initialValue = 360f,
        targetValue = 0f,
        animationSpec = infiniteRepeatable(tween(3000, easing = LinearEasing)),
        label = "innerAngle"
    )
    val coreScale by rememberInfiniteTransition(label = "core").animateFloat(
        initialValue = 0.96f,
        targetValue = 1.04f,
        animationSpec = infiniteRepeatable(
            tween(1200, easing = FastOutSlowInEasing), RepeatMode.Reverse
        ),
        label = "coreScale"
    )
    val ringAlpha by rememberInfiniteTransition(label = "ring").animateFloat(
        initialValue = 0.5f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            tween(
                durationMillis = 2400,
                easing = FastOutSlowInEasing
            ),
            RepeatMode.Reverse
        ),
        label = "ringAlpha"
    )

    val size = 200.dp

    Box(
        modifier = Modifier.size(size),
        contentAlignment = Alignment.Center,
    ) {
        // Background radial glow
        Box(
            modifier = Modifier
                .size(size)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(Lime.copy(alpha = 0.05f), Color.Transparent)
                    )
                )
        )

        // Static rings
        Canvas(modifier = Modifier.size(size)) {
            val c = center
            listOf(
                size.toPx() / 2 to 0.15f * ringAlpha,
                size.toPx() / 2 * 0.8f to 0.22f * ringAlpha,
                size.toPx() / 2 * 0.61f to 0.30f * ringAlpha,
            ).forEach { (radius, alpha) ->
                drawCircle(
                    color = Lime.copy(alpha = alpha),
                    radius = radius,
                    center = c,
                    style = Stroke(width = 1.dp.toPx())
                )
            }
        }

        // Outer rotating arc
        Canvas(
            modifier = Modifier
                .size(size)
                .rotate(outerAngle)
        ) {
            drawArc(
                brush = Brush.sweepGradient(
                    listOf(
                        Lime.copy(0f),
                        Lime.copy(0.15f),
                        Lime.copy(0.5f)
                    )
                ),
                startAngle = 0f, sweepAngle = 270f,
                useCenter = false,
                style = Stroke(2.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Inner rotating arc (reverse)
        Canvas(
            modifier = Modifier
                .size(size * 0.8f)
                .rotate(innerAngle)
        ) {
            drawArc(
                brush = Brush.sweepGradient(
                    listOf(
                        Lime.copy(0f),
                        Lime.copy(0.1f),
                        Lime.copy(0.4f)
                    )
                ),
                startAngle = 180f, sweepAngle = 240f,
                useCenter = false,
                style = Stroke(1.5.dp.toPx(), cap = StrokeCap.Round)
            )
        }

        // Core circle
        Box(
            modifier = Modifier
                .size(84.dp)
                .scale(coreScale)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(
                            Lime.copy(alpha = 0.18f),
                            Lime.copy(alpha = 0.06f)
                        )
                    )
                )
                .border(1.5.dp, Lime.copy(alpha = 0.35f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Text("🎙️", fontSize = 32.sp)
        }
    }
}

@Composable
private fun AnimatedWaveform() {
    val barHeights = listOf(14, 26, 36, 22, 32, 18, 28, 36, 24, 16, 30, 20)
    val barDurations = listOf(500, 700, 400, 800, 600, 500, 900, 400, 700, 600, 500, 800)

    Row(
        horizontalArrangement = Arrangement.spacedBy(5.dp),
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier.height(36.dp)
    ) {
        barHeights.forEachIndexed { i, maxH ->
            AnimatedBar(
                maxHeight = maxH.dp,
                durationMs = barDurations[i],
                delayMs = i * 60,
            )
        }
    }
}

@Composable
private fun AnimatedBar(maxHeight: Dp, durationMs: Int, delayMs: Int) {
    val inf = rememberInfiniteTransition(label = "bar")
    val scale by inf.animateFloat(
        initialValue = 0.2f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            tween(
                durationMillis = durationMs,
                delayMillis = delayMs,
                easing = FastOutSlowInEasing
            ),
            RepeatMode.Reverse
        ),
        label = "scale"
    )
    val alpha by inf.animateFloat(
        initialValue = 0.3f,
        targetValue = 1.0f,
        animationSpec = infiniteRepeatable(
            tween(
                durationMillis = durationMs,
                delayMillis = delayMs,
                easing = FastOutSlowInEasing
            ),
            RepeatMode.Reverse
        ),
        label = "alpha"
    )

    Box(modifier = Modifier.height(36.dp), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .width(4.dp)
                .height(maxHeight * scale)
                .clip(RoundedCornerShape(3.dp))
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Lime.copy(alpha = 0.9f * alpha),
                            Lime.copy(alpha = 0.3f * alpha),
                        )
                    )
                )
        )
    }
}