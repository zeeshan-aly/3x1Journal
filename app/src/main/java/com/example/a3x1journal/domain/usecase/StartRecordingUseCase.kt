package com.example.a3x1journal.domain.usecase

import com.example.a3x1journal.domain.audio.AudioRecorder
import javax.inject.Inject

class StartRecordingUseCase @Inject constructor(
    private val recorder: AudioRecorder
) {
    operator fun invoke(outputPath: String){
        recorder.startRecording(outputPath)
    }
}