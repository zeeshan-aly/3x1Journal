package com.example.a3x1journal.presentation.recording.state

import com.example.a3x1journal.domain.model.RecordingState

sealed interface RecordingEvent {
    object RequestPermission: RecordingEvent
    object PermissionGranted: RecordingEvent
    object StartRecording: RecordingEvent
    object StopRecording: RecordingEvent
    object SaveRecording: RecordingEvent
    object Retake: RecordingEvent
    object PlayRecording: RecordingEvent
}