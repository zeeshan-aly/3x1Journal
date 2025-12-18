package com.example.a3x1journal.domain.usecase

import android.nfc.Tag
import android.util.Log
import com.example.a3x1journal.domain.audio.AudioRecorder
import javax.inject.Inject

class StopRecordingUsecase @Inject constructor(
    private val recorder: AudioRecorder
) {
    operator fun invoke(): Int{
        val duration = recorder.stopRecording()
        Log.d(TAG, "Duration returned $duration")
        return recorder.stopRecording()
    }
    companion object{
        const val TAG = "StopRecordingUseCase"
    }
}
