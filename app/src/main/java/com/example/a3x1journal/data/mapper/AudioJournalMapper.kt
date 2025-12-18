package com.example.a3x1journal.data.mapper

import com.example.a3x1journal.data.local.db.AudioJournalDao
import com.example.a3x1journal.data.local.entity.AudioJournalEntity
import com.example.a3x1journal.domain.model.AudioEntry
import com.example.a3x1journal.domain.model.AudioJournal

fun AudioJournalEntity.toDomain() : AudioJournal {
    return AudioJournal(
        data = date,
        happy = happyPath?.let{
            AudioEntry(it,happyDuration?: 0,0L)
        },
        grateful = gratefulPath?.let{
            AudioEntry(it, gratefulDuration?:0,0L)
        },
        annoying = annoyingPath?.let{
            AudioEntry(it, annoyingDuration?:0, 0L)
        }
    )
}