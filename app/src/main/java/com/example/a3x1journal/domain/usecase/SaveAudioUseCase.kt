package com.example.a3x1journal.domain.usecase

import android.util.Log
import com.example.a3x1journal.domain.model.AudioEntry
import com.example.a3x1journal.domain.model.JournalType
import com.example.a3x1journal.domain.repository.AudioJournalRepository
import javax.inject.Inject

class SaveAudioUseCase @Inject constructor(
    private val repository: AudioJournalRepository
) {
    suspend operator fun invoke(
        date: String,
        type: JournalType,
        entry: AudioEntry
    ){
        repository.saveAudio(date,type,entry)
        Log.d("SaveAudio", "Saving ${type.name} at ${entry.filePath}")
    }

}