package com.example.a3x1journal.domain.audio

interface AudioRecorder {
    fun startRecording(outputPath: String)

    fun stopRecording():Int // returns duration in seconds
 }