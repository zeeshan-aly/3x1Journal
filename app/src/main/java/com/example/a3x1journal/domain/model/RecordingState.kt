package com.example.a3x1journal.domain.model

sealed class RecordingState{
    object Idle: RecordingState()
    object Recording: RecordingState()
    object Completed: RecordingState()

}