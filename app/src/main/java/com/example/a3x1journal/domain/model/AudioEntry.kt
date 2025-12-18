package com.example.a3x1journal.domain.model

data class AudioEntry(
    val filePath: String,
    val durationSeconds: Int,
    val recordedAt: Long
)