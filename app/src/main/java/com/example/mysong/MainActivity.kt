package com.example.mysong

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var songAdapter: SongAdapter
    private val songList = mutableListOf<SongModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        songAdapter = SongAdapter(this, songList)
        recyclerView.adapter = songAdapter

        addSongs()
    }

    private fun addSongs() {
        // TODO: Replace 0 with actual raw resource IDs (e.g., R.raw.my_song)
        songList.add(SongModel("Lighter anthem", "vaderthanh", R.drawable.lighter, R.raw.lighter, true))
        songList.add(SongModel("Em Không Sai Chúng Ta Sai", "ERIK", R.drawable.song_avatar1, R.raw.lighter, true))
        songList.add(SongModel("Đi Đu Đưa Đi", "Bích Phương", R.drawable.song_avatar2, R.raw.lighter, true))
        songList.add(SongModel("Anh Sẽ Đợi / 我会等", "Thừa Hoàn / 承桓", R.drawable.song_avatar1, R.raw.lighter, false))

        for (i in 1..1000) {
            val songName = "Song $i"
            val songArtist = "Artist $i"
            val imageResId = if (i % 2 == 0) R.drawable.song_avatar2 else R.drawable.song_avatar1
            val isFavorite = (i % 5 == 0)
            songList.add(SongModel(songName, songArtist, imageResId, R.raw.lighter, isFavorite))
        }
    }
}