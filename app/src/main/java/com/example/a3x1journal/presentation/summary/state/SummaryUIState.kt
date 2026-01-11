package com.example.a3x1journal.presentation.summary.state

import com.example.a3x1journal.presentation.recording.state.MoodConfig


data class SummaryEntry(
    val mood: MoodConfig,
    val filePath: String,
    val duration: Int
)

