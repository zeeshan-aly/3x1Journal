package com.example.a3x1journal.presentation.summary

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a3x1journal.domain.repository.AudioJournalRepository
import com.example.a3x1journal.domain.usecase.PlayAudioUseCase
import com.example.a3x1journal.presentation.recording.state.MoodConfig
import com.example.a3x1journal.presentation.summary.state.SummaryEvent
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject


@HiltViewModel
class SummaryViewModel @Inject constructor(
    private val repository: AudioJournalRepository,
    private val playAudio: PlayAudioUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SummaryUIState())
    val uiState = _uiState.asStateFlow()

    init {
        loadToday()
    }

    private fun loadToday() {
        viewModelScope.launch {
            val today = storageDate()
            val journal = repository.getJournalByDate(today)

            _uiState.value = SummaryUIState(
                date = displayDate(),
                items = listOf(
                    SummaryItem(
                        mood = MoodConfig.Happy,
                        filePath = journal?.happy?.filePath,
                        duration = journal?.happy?.durationSeconds,
                        recordedAt = journal?.happy?.recordedAt
                    ),
                    SummaryItem(
                        mood = MoodConfig.Annoying,
                        filePath = journal?.annoying?.filePath,
                        duration = journal?.annoying?.durationSeconds,
                        recordedAt = journal?.annoying?.recordedAt
                    ),
                    SummaryItem(
                        mood = MoodConfig.Grateful,
                        filePath = journal?.grateful?.filePath,
                        duration = journal?.grateful?.durationSeconds,
                        recordedAt = journal?.grateful?.recordedAt
                    )
                )
            )
        }
    }

    fun onEvent(event: SummaryEvent){
        when(event){
            is SummaryEvent.Play -> playAudio.play(event.path)
            SummaryEvent.SaveDay -> markDayCompleted()
        }
    }

    private fun markDayCompleted() {
        TODO("Not yet implemented")
    }

    private fun todayDate(): String {
        val formatter = SimpleDateFormat("EEEE, MMM d", Locale.getDefault())
        return formatter.format(Date())
    }
    private fun storageDate(): String =
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())

    private fun displayDate(): String =
        SimpleDateFormat("EEEE, MMM d", Locale.getDefault()).format(Date())

}
