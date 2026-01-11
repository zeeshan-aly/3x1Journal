package com.example.a3x1journal.presentation.recording.state

import com.example.a3x1journal.domain.model.AudioJournal

data class HistoryUiState(
    val journals: List<AudioJournal>,
    val isLoading: Boolean = false,
    val error: String? = null
)
