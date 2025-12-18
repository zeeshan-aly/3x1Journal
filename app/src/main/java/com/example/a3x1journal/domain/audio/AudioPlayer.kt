package com.example.a3x1journal.domain.audio

interface AudioPlayer {
    fun play(filePath: String)
    fun stop()
}