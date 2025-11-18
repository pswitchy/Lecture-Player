package com.example.lectureplayer

import android.app.Activity
import android.content.Context
import android.content.pm.ActivityInfo
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.annotation.OptIn
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackParameters
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView

@Composable
fun VideoPlayerScreen(viewModel: VideoViewModel) {
    val context = LocalContext.current
    val playlist by viewModel.playlist.collectAsState()
    val currentVideo by viewModel.currentVideo.collectAsState()

    // Initialize ExoPlayer
    val exoPlayer = remember {
        ExoPlayer.Builder(context).build().apply {
            playWhenReady = true
        }
    }

    // Effect: Update player when currentVideo changes
    LaunchedEffect(currentVideo) {
        currentVideo?.let { video ->
            val mediaItem = MediaItem.fromUri(video.videoUrl)
            exoPlayer.setMediaItem(mediaItem)
            exoPlayer.prepare()
        }
    }

    // Cleanup when screen is destroyed
    DisposableEffect(Unit) {
        onDispose {
            exoPlayer.release()
        }
    }

    Column(modifier = Modifier.fillMaxSize().background(Color.White)) {

        // 1. VIDEO PLAYER AREA
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(250.dp)
                .background(Color.Black)
        ) {
            AndroidView(
                factory = { ctx ->
                    PlayerView(ctx).apply {
                        player = exoPlayer
                        layoutParams = FrameLayout.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT,
                            ViewGroup.LayoutParams.MATCH_PARENT
                        )
                    }
                },
                modifier = Modifier.fillMaxSize()
            )
        }

        // 2. EXTRA FEATURE: SPEED CONTROLS
        PlaybackSpeedControl(exoPlayer)

        // 3. PLAYLIST HEADER
        Text(
            text = "Up Next",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(16.dp)
        )

        // 4. PLAYLIST (LazyColumn replaces RecyclerView)
        LazyColumn {
            items(playlist) { video ->
                VideoRow(video = video, isPlaying = video == currentVideo) {
                    viewModel.onVideoSelected(video)
                }
            }
        }
    }
}

// --- EXTRA FEATURE COMPONENT: SPEED CONTROL ---
@Composable
fun PlaybackSpeedControl(player: ExoPlayer) {
    var currentSpeed by remember { mutableFloatStateOf(1.0f) }
    val speeds = listOf(0.5f, 1.0f, 1.5f, 2.0f)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .background(Color(0xFFF0F0F0)),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text("Speed:", fontWeight = FontWeight.Bold)

        speeds.forEach { speed ->
            val isSelected = currentSpeed == speed
            Button(
                onClick = {
                    currentSpeed = speed
                    player.playbackParameters = PlaybackParameters(speed)
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (isSelected) Color.Blue else Color.Gray
                ),
                modifier = Modifier.height(35.dp)
            ) {
                Text("${speed}x", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun VideoRow(video: VideoModel, isPlaying: Boolean, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .background(if (isPlaying) Color(0xFFE3F2FD) else Color.White)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column {
            Text(
                text = video.title,
                fontWeight = FontWeight.Bold,
                color = if (isPlaying) Color.Blue else Color.Black
            )
            Text(
                text = video.subtitle,
                fontSize = 14.sp,
                color = Color.Gray
            )
        }
    }
}