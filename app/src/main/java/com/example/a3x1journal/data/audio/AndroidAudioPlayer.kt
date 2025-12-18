package com.example.a3x1journal.data.audio

import android.media.MediaPlayer
import com.example.a3x1journal.domain.audio.AudioPlayer

class AndroidAudioPlayer: AudioPlayer {
    private var mediaPlayer: MediaPlayer? = null

    override fun play(filePath: String) {
        stop()
        mediaPlayer = MediaPlayer()
            .apply {
                setDataSource(filePath)
                prepare()
                start()
            }
     }

    override fun stop() {
        mediaPlayer?.apply {
            stop()
            release()
        }
        mediaPlayer = null
    }
}