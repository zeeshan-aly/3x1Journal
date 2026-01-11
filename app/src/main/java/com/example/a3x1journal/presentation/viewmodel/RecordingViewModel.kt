package com.example.a3x1journal.presentation.viewmodel

import android.app.Application
import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a3x1journal.domain.model.AudioEntry
import com.example.a3x1journal.domain.model.JournalType
import com.example.a3x1journal.domain.usecase.PlayAudioUseCase
import com.example.a3x1journal.domain.usecase.SaveAudioUseCase
import com.example.a3x1journal.domain.usecase.StartRecordingUseCase
import com.example.a3x1journal.domain.usecase.StopRecordingUsecase
import com.example.a3x1journal.presentation.recording.state.RecordingEvent
import com.example.a3x1journal.presentation.recording.state.RecordingUIState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.io.File
import java.text.SimpleDateFormat
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class RecordingViewModel @Inject constructor(
    private val startRecording: StartRecordingUseCase,
    private val stopRecording: StopRecordingUsecase,
    private val saveAudio: SaveAudioUseCase,
    private val playAudio: PlayAudioUseCase,
    private val application: Application, savedStateHandle: SavedStateHandle
): ViewModel(){

    private val journalType: JournalType = savedStateHandle
        .get<String>("mood")
        ?.uppercase()
        ?.let{ JournalType.valueOf(it) }
        ?: JournalType.HAPPY

    private val _uiState = MutableStateFlow(RecordingUIState())
    val uiState = _uiState.asStateFlow()

    // One-time navigation events
    private val _navigationEvent = MutableSharedFlow<NavigationEvent>()
    val navigationEvent = _navigationEvent.asSharedFlow()

    private var timerJob: Job? = null
    private var filePath: String? = null

    fun onEvent(event: RecordingEvent){
        when(event){
            RecordingEvent.RequestPermission -> {}
            RecordingEvent.PermissionGranted->{
                _uiState.update {
                    it.copy(isPermissionGranted = true)
                }
            }
            RecordingEvent.StartRecording -> {
                start()
            }
            RecordingEvent.StopRecording -> {
                stop()
            }
            RecordingEvent.SaveRecording -> save()

            RecordingEvent.Retake -> retake()
            RecordingEvent.PlayRecording -> play()
        }
    }

    private fun play() {
        val filePath = _uiState.value.audioFilePath?:return
        Log.d(TAG, "Playing audio $filePath")
        playAudio.play(filePath)
    }


    private fun start() {
        if(!_uiState.value.isPermissionGranted) return
        val path = generateNewFilePath()
        filePath = path
        Log.d(TAG, "Path generated $filePath")

        _uiState.update {
            it.copy(
                isRecording = true,
                isFinished = false,
                showSaveOptions = false,
                elapsedSecond = 0,
                maxSecond = 60
            )
        }
        startRecording(path)
        startTimer()
    }

    private fun generateNewFilePath() : String{
        val dir = File(application.filesDir, "recordings")
        if(!dir.exists()) dir.mkdirs()
        val fileName = "rec${System.currentTimeMillis()}.m4a"
        return File(dir,fileName).absolutePath
     }

    private fun stop(){
        Log.d(TAG, "Stop called → stopping recorder")
        timerJob?.cancel()
        val duration = stopRecording()
        Log.d(TAG, "Duration returned from StopRecordingUseCase = $duration")

        _uiState.update {
            it.copy(
                isRecording = false,
                audioFilePath = filePath,
                canListen = true,
                canSave = true
            )
        }
        Log.d(TAG, "canListen=${_uiState.value.canListen}, filePath=${_uiState.value.audioFilePath}")
    }

    private fun save(){
        val ui = _uiState.value
        val path = ui.audioFilePath?: return
        viewModelScope.launch {
            Log.d(TAG, "Calling save audio Use case for path $path")
            saveAudio(
                date = todayDate(),
                type = journalType,
                entry = AudioEntry(filePath = path, durationSeconds = ui.elapsedSecond, recordedAt = System.currentTimeMillis())
            )
             Log.d(TAG,  "save audio use case returned with ${journalType.name}")

            // Emit one-time navigation event
            _navigationEvent.emit(NavigationEvent.NavigateToNext)
        }
    }

    private fun todayDate(): String{
        val formatter = SimpleDateFormat("yyyy-MM-dd", java.util.Locale.getDefault())
        return formatter.format(Date())
    }

    private fun retake() {
        // Stop any playing audio
        playAudio.stop()
        _uiState.update {
            RecordingUIState(
                isPermissionGranted =  true
            )
        }
    }

    private fun startTimer(){
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            while(_uiState.value.isRecording){
                delay(1000)
                _uiState.update {
                    it.copy(elapsedSecond = it.elapsedSecond + 1)
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        // Stop playback when ViewModel is destroyed
        playAudio.stop()
        timerJob?.cancel()
    }

    companion object{
        const val TAG = "RecordingViewModel"
    }
}

