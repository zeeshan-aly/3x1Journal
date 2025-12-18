package com.example.a3x1journal.domain.model

data class AudioJournal (
    val data: String,
    val happy: AudioEntry?,
    val annoying: AudioEntry?,
    val grateful: AudioEntry?
)