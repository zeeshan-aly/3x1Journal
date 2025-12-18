package com.example.a3x1journal.domain.usecase

import android.media.MediaPlayer
import javax.inject.Inject

class PlayAudioUseCase @Inject constructor()
    {
        fun play(path: String){
            val player = MediaPlayer()
            player.setDataSource(path)
            player.prepare()
            player.start()
        }
}