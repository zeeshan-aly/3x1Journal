package com.example.a3x1journal.presentation.summary.state

sealed class SummaryEvent {
    data class Play(val path: String): SummaryEvent()
    object SaveDay: SummaryEvent()
}