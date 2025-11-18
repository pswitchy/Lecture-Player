# 📱 LecturePlayer - EdTech Video Streaming App

> **A high-performance video learning application built with Kotlin and Jetpack Media3 (ExoPlayer), designed to simulate the core learning experience of platforms like Unacademy.**

## 📖 About The Project

**LecturePlayer** is a fully functional Android video streaming application tailored for educational content. It addresses the complexities of mobile video consumption, including seamless state management, background playback, and multitasking capabilities.

This project demonstrates proficiency in **Android Lifecycle management**, **Media3 integration**, and **responsive UI implementation**—critical skills for building scalable EdTech products.

---

## 🚀 Key Features

### 1. 🎥 Professional Video Playback (Media3 / ExoPlayer)
- Implements **Google's Media3 (formerly ExoPlayer)**, the industry standard for Android video.
- Supports HTTP streaming (MP4/HLS) with adaptive buffering.
- Handles play/pause states, seeking, and error handling gracefully.

### 2. 🖼️ Picture-in-Picture (PiP) Mode
- **Multitasking Support:** Allows the video to continue playing in a floating window when the user minimizes the app (pressing Home or switching apps).
- **Smart UI Adjustment:** Automatically hides playlists and controls when entering PiP mode to maximize video real estate.
- *Technical Implementation:* Uses `onUserLeaveHint()` and `setPictureInPictureParams()` logic.

### 3. 🔄 Robust Lifecycle Management
- **Memory Optimization:** ensuring the player is released in `onPause`/`onStop` to prevent memory leaks.
- **Rotation Handling:** Configured to handle orientation changes (`android:configChanges`) seamlessly without restarting the video stream, ensuring an uninterrupted learning experience.

### 4. 📝 Dynamic Playlist Engine
- Features a scrollable playlist using **RecyclerView** with custom Adapters.
- **Interactive UI:** Highlights the currently playing lesson visually to track progress.

---

## 🛠️ Tech Stack

| Category | Technologies Used |
| :--- | :--- |
| **Language** | Kotlin (100%) |
| **Media Engine** | Jetpack Media3 (ExoPlayer) |
| **UI Components** | XML Layouts, ConstraintLayout, RecyclerView |
| **Architecture** | MVC (Model-View-Controller) pattern |
| **Build Tool** | Gradle (Kotlin DSL) |
| **Min SDK** | API 24 (Android 7.0) |

---

## 📂 Project Structure

```text
com.example.lectureplayer
├── model
│   └── VideoModel.kt        # Data class representing a Lesson/Video
├── adapter
│   └── VideoAdapter.kt      # RecyclerView Adapter with logic for highlighting active video
├── ui
│   ├── MainActivity.kt      # Core Logic: Player init, Lifecycle, PiP config
├── res/layout
│   ├── activity_main.xml    # Main UI: PlayerView + Playlist
│   └── item_video.xml       # Custom row design for playlist items
```

---

## ⚡ How to Run This Project

1. **Clone the Repository**
   ```bash
   git clone https://github.com/your-username/LecturePlayer.git
   ```
2. **Open in Android Studio**
   - Select `File > Open` and choose the project folder.
   - Let Gradle sync complete.
3. **Build & Run**
   - Connect a physical device or use an Emulator (API 24+).
   - Press the green **Run** button.
4. **Test PiP Mode**
   - Play a video.
   - Press the **Home Button** on your device.
   - *Result:* The video should shrink to the corner and keep playing.

---

## 🎯 Alignment with Job Description (Unacademy)

This project was engineered specifically to demonstrate the skills required for the **Software Engineer - Android** role:

*   **"Ensure app performance & responsiveness":** The app manages expensive video resources efficiently, releasing them instantly when the app is not visible to save battery and memory.
*   **"Understanding of Android SDK & Lifecycle":** The project handles the complex state transitions between Fullscreen, Background, and Picture-in-Picture modes.
*   **"Third-party libraries":** Demonstrates mastery of **Media3**, a complex external library essential for any media-heavy application.
*   **"Problem Solving":** Solved the common issue of "Video restarting on screen rotation" by manually handling configuration changes.

---

## 🔮 Future Improvements

*   **Offline Downloads:** Implement `DownloadManager` to allow learners to watch videos offline.
*   **Video Quality Selection:** Add a settings dialog to switch between 1080p, 720p, and 360p.
*   **Playback Speed Control:** Add UI to toggle speeds (1.25x, 1.5x, 2x) for faster revision.

