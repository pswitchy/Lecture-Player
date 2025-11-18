package com.example.lectureplayer

import android.app.PictureInPictureParams
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.util.Rational
import android.view.View
import android.widget.TextView // Import added
import android.widget.Toast
import androidx.annotation.OptIn // CRITICAL FIX
import androidx.media3.common.util.UnstableApi // CRITICAL FIX
import androidx.appcompat.app.AppCompatActivity
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

// This annotation fixes the "Opt-in" errors for Media3
@OptIn(UnstableApi::class)
class MainActivity : AppCompatActivity() {

    private lateinit var playerView: PlayerView
    private lateinit var rvPlaylist: RecyclerView
    private lateinit var labelView: View

    private var player: ExoPlayer? = null

    private val playlist = listOf(
        VideoModel("Intro to Android", "Lecture 1 • Basics", "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
        VideoModel("Layouts & Views", "Lecture 2 • UI Design", "https://storage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"),
        VideoModel("Advanced Kotlin", "Lecture 3 • Coroutines", "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4"),
        VideoModel("Networking", "Lecture 4 • Retrofit", "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerEscapes.mp4")
    )

    private var currentWindow = 0
    private var playbackPosition = 0L
    private var playWhenReady = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // This links to activity_main.xml
        setContentView(R.layout.activity_main)

        // Initialize Views (IDs must match activity_main.xml)
        playerView = findViewById(R.id.playerView)
        rvPlaylist = findViewById(R.id.rvPlaylist)
        labelView = findViewById(R.id.tvLabel)

        setupRecyclerView()
    }

    private fun setupRecyclerView() {
        rvPlaylist.layoutManager = LinearLayoutManager(this)
        rvPlaylist.adapter = VideoAdapter(playlist) { video ->
            playVideo(video)
        }
    }

    private fun initializePlayer() {
        if (player == null) {
            player = ExoPlayer.Builder(this).build()
            playerView.player = player

            player?.addListener(object : Player.Listener {
                override fun onPlayerError(error: PlaybackException) {
                    Toast.makeText(this@MainActivity, "Video Error: ${error.message}", Toast.LENGTH_LONG).show()
                }
            })
        }

        if (player?.mediaItemCount == 0) {
            playVideo(playlist[0])
        }

        player?.playWhenReady = playWhenReady
        player?.seekTo(currentWindow, playbackPosition)
        player?.prepare()
    }

    private fun playVideo(video: VideoModel) {
        player?.let {
            it.stop()
            it.clearMediaItems()
            val mediaItem = MediaItem.fromUri(video.videoUrl)
            it.setMediaItem(mediaItem)
            it.prepare()
            it.play()
        }
    }

    private fun releasePlayer() {
        player?.let {
            playbackPosition = it.currentPosition
            currentWindow = it.currentMediaItemIndex
            playWhenReady = it.playWhenReady
            it.release()
        }
        player = null
    }

    // --- LIFECYCLE ---

    override fun onStart() {
        super.onStart()
        if (Build.VERSION.SDK_INT > 23) {
            initializePlayer()
        }
    }

    override fun onResume() {
        super.onResume()
        if (Build.VERSION.SDK_INT <= 23 || player == null) {
            initializePlayer()
        }
    }

    override fun onPause() {
        super.onPause()
        if (Build.VERSION.SDK_INT <= 23) {
            releasePlayer()
        }
    }

    override fun onStop() {
        super.onStop()
        if (Build.VERSION.SDK_INT > 23) {
            releasePlayer()
        }
    }

    // --- PICTURE IN PICTURE ---

    override fun onUserLeaveHint() {
        super.onUserLeaveHint()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            if (player?.isPlaying == true) {
                val aspectRatio = Rational(16, 9)
                val params = PictureInPictureParams.Builder()
                    .setAspectRatio(aspectRatio)
                    .build()
                enterPictureInPictureMode(params)
            }
        }
    }

    override fun onPictureInPictureModeChanged(isInPictureInPictureMode: Boolean, newConfig: Configuration) {
        super.onPictureInPictureModeChanged(isInPictureInPictureMode, newConfig)
        if (isInPictureInPictureMode) {
            rvPlaylist.visibility = View.GONE
            labelView.visibility = View.GONE
            playerView.hideController()
        } else {
            rvPlaylist.visibility = View.VISIBLE
            labelView.visibility = View.VISIBLE
            playerView.showController()
        }
    }
}