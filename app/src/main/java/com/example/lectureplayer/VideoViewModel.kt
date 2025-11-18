package com.example.lectureplayer

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class VideoViewModel : ViewModel() {

    // State: The list of videos
    private val _playlist = MutableStateFlow<List<VideoModel>>(emptyList())
    val playlist: StateFlow<List<VideoModel>> = _playlist.asStateFlow()

    // State: The currently playing video
    private val _currentVideo = MutableStateFlow<VideoModel?>(null)
    val currentVideo: StateFlow<VideoModel?> = _currentVideo.asStateFlow()

    init {
        // Load mock data
        _playlist.value = listOf(
            VideoModel("Intro to Android", "Lecture 1 • Basics", "https://storage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"),
            VideoModel("Understanding Layouts", "Lecture 2 • Compose", "https://storage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"),
            VideoModel("Kotlin Coroutines", "Lecture 3 • Async", "https://storage.googleapis.com/gtv-videos-bucket/sample/ForBiggerBlazes.mp4")
        )
        // Auto-play first video
        _currentVideo.value = _playlist.value.firstOrNull()
    }

    fun onVideoSelected(video: VideoModel) {
        _currentVideo.value = video
    }
}