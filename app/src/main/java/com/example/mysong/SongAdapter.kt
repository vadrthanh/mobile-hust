package com.example.mysong

import android.content.Context
import android.media.MediaPlayer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView

class SongAdapter(
    private val context: Context,
    private val songList: List<SongModel>
) : RecyclerView.Adapter<SongAdapter.SongViewHolder>() {

    private var mediaPlayer: MediaPlayer? = null
    private var currentlyPlayingPosition: Int? = null

    inner class SongViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgAvatar: ImageView = itemView.findViewById(R.id.imgAvatar)
        val tvSongName: TextView = itemView.findViewById(R.id.tvSongName)
        val tvArtist: TextView = itemView.findViewById(R.id.tvArtist)
        val imgFavorite: ImageView = itemView.findViewById(R.id.imgFavorite)
        val imgPlaying: ImageView = itemView.findViewById(R.id.imgPlaying)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SongViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.list_item_song, parent, false)
        return SongViewHolder(view)
    }

    override fun onBindViewHolder(holder: SongViewHolder, position: Int) {
        val currentSong = songList[position]

        holder.tvSongName.text = currentSong.songName
        holder.tvArtist.text = currentSong.songArtist
        holder.imgAvatar.setImageResource(currentSong.songImageResId)

        holder.imgPlaying.visibility = if (currentSong.isPlaying) View.VISIBLE else View.GONE
        holder.imgFavorite.visibility = if (currentSong.isFavorite) View.VISIBLE else View.GONE

        holder.imgAvatar.setOnClickListener {
            if (currentSong.songRawResId != 0) {
                if (mediaPlayer?.isPlaying == true && currentlyPlayingPosition == position) {
                    // Pause the song
                    mediaPlayer?.pause()
                    currentSong.isPlaying = false
                    notifyItemChanged(position)
                } else {
                    // Stop any other song that is playing
                    mediaPlayer?.stop()
                    mediaPlayer?.release()
                    mediaPlayer = null
                    currentlyPlayingPosition?.let {
                        songList[it].isPlaying = false
                        notifyItemChanged(it)
                    }

                    // Start the new song
                    mediaPlayer = MediaPlayer.create(context, currentSong.songRawResId)
                    mediaPlayer?.start()
                    currentSong.isPlaying = true
                    currentlyPlayingPosition = position
                    notifyItemChanged(position)

                    mediaPlayer?.setOnCompletionListener {
                        currentSong.isPlaying = false
                        notifyItemChanged(position)
                    }
                }
            } else {
                Toast.makeText(context, "Audio file not found for ${currentSong.songName}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun getItemCount(): Int {
        return songList.size
    }
}