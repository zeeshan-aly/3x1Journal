package com.example.a3x1journal.presentation.ui

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.a3x1journal.presentation.state.RecordingEvent
import com.example.a3x1journal.presentation.viewmodel.RecordingViewModel

@Composable
fun RecordingScreen(
    viewModel: RecordingViewModel = hiltViewModel(),
    onClose: ()-> Unit = {}
) {

    val state by viewModel.uiState.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.onEvent(RecordingEvent.PermissionGranted)
    }

    RecordingContent(
        state = state,
        onEvent = {
            viewModel.onEvent(it)
        },
        onClose =onClose
    )

}