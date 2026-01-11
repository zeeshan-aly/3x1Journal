package com.example.a3x1journal.domain.usecase

import com.example.a3x1journal.domain.audio.AudioPlayer
import javax.inject.Inject

class PlayAudioUseCase @Inject constructor(
    private val player: AudioPlayer
) {
    fun play(path: String) {
        try {
            player.play(path)
        } catch (e: Exception) {
            // Log error but don't crash - file might be missing
            android.util.Log.e("PlayAudioUseCase", "Failed to play audio: ${e.message}")
        }
    }

    fun stop() {
        player.stop()
    }
}