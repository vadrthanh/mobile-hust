package com.example.mysong

import androidx.annotation.DrawableRes

data class SongModel(
    val songName: String,
    val songArtist: String,
    @DrawableRes val songImageResId: Int,
    val songRawResId: Int,
    val isFavorite: Boolean,
    var isPlaying: Boolean = false
)
