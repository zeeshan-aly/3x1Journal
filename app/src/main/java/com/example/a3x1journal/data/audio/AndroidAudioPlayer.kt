package com.example.a3x1journal.data.audio

import android.media.MediaPlayer
import com.example.a3x1journal.domain.audio.AudioPlayer
import java.io.File

class AndroidAudioPlayer: AudioPlayer {
    private var mediaPlayer: MediaPlayer? = null

    override fun play(filePath: String) {
        stop()
        
        // Validate file exists
        if (!File(filePath).exists()) {
            throw IllegalArgumentException("Audio file not found: $filePath")
        }
        
        mediaPlayer = MediaPlayer().apply {
            setDataSource(filePath)
            prepare()
            setOnCompletionListener {
                stop()
            }
            start()
        }
     }

    override fun stop() {
        mediaPlayer?.apply {
            if (isPlaying) {
                stop()
            }
            release()
        }
        mediaPlayer = null
    }
}