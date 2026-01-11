package com.example.a3x1journal.presentation.recording.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.a3x1journal.presentation.recording.state.MoodConfig
import com.example.a3x1journal.presentation.recording.state.RecordingEvent
import com.example.a3x1journal.presentation.viewmodel.RecordingViewModel

@Composable
fun RecordingScreen(
    mood: MoodConfig,
    viewModel: RecordingViewModel = hiltViewModel(),
    onRecordingComplete: () ->Unit,
    onClose: ()-> Unit = {}
) {

    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(RecordingEvent.PermissionGranted)
    }

    LaunchedEffect(state.isFinished) {
         if (state.isFinished){
             onRecordingComplete()
         }
    }


    RecordingContent(
        state = state,
        onEvent = {
            viewModel.onEvent(it)
        },
        onClose = onClose,
        mood = mood
    )

}