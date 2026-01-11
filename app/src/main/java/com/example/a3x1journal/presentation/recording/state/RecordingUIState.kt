package com.example.a3x1journal.presentation.recording.state

data class RecordingUIState(
    val isPermissionGranted: Boolean = false,
    val isRecording: Boolean = false,
    val elapsedSecond: Int = 0,
    val maxSecond:Int = 0,
    val audioFilePath: String? = null,
    val canListen: Boolean = false,
    val canSave: Boolean =false,
    val isFinished: Boolean = false,
    val showSaveOptions: Boolean = false,
    val errorMessage: String? = null
    )