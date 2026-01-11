package com.example.a3x1journal.domain.usecase

import com.example.a3x1journal.domain.repository.AudioJournalRepository
import javax.inject.Inject

class CompleteDayUseCase @Inject constructor(
    private val repository: AudioJournalRepository
) {
    suspend operator fun invoke(date: String) {
        repository.markDayCompleted(date, System.currentTimeMillis())
    }
}
