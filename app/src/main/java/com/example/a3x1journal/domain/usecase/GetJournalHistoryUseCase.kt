package com.example.a3x1journal.domain.usecase

import com.example.a3x1journal.domain.model.AudioJournal
import com.example.a3x1journal.domain.repository.AudioJournalRepository

class GetJournalHistoryUseCase(
    private val repository: AudioJournalRepository
) {
    suspend operator fun invoke(): List<AudioJournal>{
        return repository.getJournalHistory()
    }
}