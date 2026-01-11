package com.example.a3x1journal.data.repository

import com.example.a3x1journal.data.local.db.AudioJournalDao
import com.example.a3x1journal.data.local.entity.AudioJournalEntity
import com.example.a3x1journal.data.mapper.toDomain
import com.example.a3x1journal.domain.model.AudioEntry
import com.example.a3x1journal.domain.model.AudioJournal
import com.example.a3x1journal.domain.model.JournalType
import com.example.a3x1journal.domain.repository.AudioJournalRepository

class AudioJournalRepositoryImpl(
    private val dao: AudioJournalDao
) : AudioJournalRepository{
    override suspend fun saveAudio(
        date: String,
        type: JournalType,
        entry: AudioEntry
    ) {
        val existing = dao.getByDate(date)
        val updated =  when(type){
            JournalType.HAPPY -> existing?.copy(happyPath = entry.filePath, happyDuration = entry.durationSeconds)
            JournalType.ANNOYING -> existing?.copy(annoyingPath = entry.filePath, annoyingDuration = entry.durationSeconds)
            JournalType.GRATEFUL -> existing?.copy(gratefulPath = entry.filePath, gratefulDuration = entry.durationSeconds)
        }?: createNew(date, type, entry)
        dao.upsert(updated)
    }

    private fun createNew(
        date: String,
        type: JournalType,
        entry: AudioEntry
    ): AudioJournalEntity{
        return when(type){
            JournalType.HAPPY -> AudioJournalEntity(date, entry.filePath, null, null, entry.durationSeconds, null, null)
            JournalType.ANNOYING-> AudioJournalEntity(date, null, entry.filePath, null, null, entry.durationSeconds, null)
            JournalType.GRATEFUL -> AudioJournalEntity(date, null, null, entry.filePath, null, null, entry.durationSeconds)
        }
    }

    override suspend fun getJournalByDate(date: String): AudioJournal? {
        return dao.getByDate(date)?.toDomain()
    }

    override suspend fun getJournalHistory(): List<AudioJournal> {
        return dao.getAll().map {
            it.toDomain()
        }
    }

    override suspend fun markDayCompleted(date: String, completedAt: Long) {
        val existing = dao.getByDate(date)
        if (existing != null) {
            dao.upsert(existing.copy(isCompleted = true, completedAt = completedAt))
        }
    }
}