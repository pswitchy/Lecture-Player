package com.example.lectureplayer

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView

class VideoAdapter(
    private val videos: List<VideoModel>,
    private val onVideoClick: (VideoModel) -> Unit
) : RecyclerView.Adapter<VideoAdapter.VideoViewHolder>() {

    private var selectedPosition: Int = 0

    inner class VideoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        // These IDs come from item_video.xml
        val tvTitle: TextView = itemView.findViewById(R.id.tvTitle)
        val tvDuration: TextView = itemView.findViewById(R.id.tvDuration)

        fun bind(video: VideoModel, position: Int) {
            tvTitle.text = video.title
            tvDuration.text = video.subtitle

            // Highlight logic
            if (selectedPosition == position) {
                itemView.setBackgroundColor(ContextCompat.getColor(itemView.context, android.R.color.holo_blue_light))
                tvTitle.setTextColor(Color.WHITE)
            } else {
                itemView.setBackgroundColor(Color.TRANSPARENT)
                tvTitle.setTextColor(Color.BLACK)
            }

            itemView.setOnClickListener {
                val previousPosition = selectedPosition
                selectedPosition = adapterPosition
                notifyItemChanged(previousPosition)
                notifyItemChanged(selectedPosition)
                onVideoClick(video)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideoViewHolder {
        // Requires item_video.xml to exist in res/layout
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_video, parent, false)
        return VideoViewHolder(view)
    }

    override fun onBindViewHolder(holder: VideoViewHolder, position: Int) {
        holder.bind(videos[position], position)
    }

    override fun getItemCount() = videos.size
}