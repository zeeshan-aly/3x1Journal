package com.example.a3x1journal.domain.repository

import com.example.a3x1journal.domain.model.AudioEntry
import com.example.a3x1journal.domain.model.AudioJournal
import com.example.a3x1journal.domain.model.JournalType

interface AudioJournalRepository{
    suspend fun saveAudio(
        date: String,
        type: JournalType,
        entry: AudioEntry
    )
    suspend fun getJournalByDate(date: String): AudioJournal?
    suspend fun getJournalHistory(): List<AudioJournal>
    suspend fun markDayCompleted(date: String, completedAt: Long)
}