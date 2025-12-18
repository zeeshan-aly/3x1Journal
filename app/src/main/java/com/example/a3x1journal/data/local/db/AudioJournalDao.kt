package com.example.a3x1journal.data.local.db

import androidx.room.Dao
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.a3x1journal.data.local.entity.AudioJournalEntity
import com.example.a3x1journal.domain.model.AudioEntry

@Dao
interface AudioJournalDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(entity: AudioJournalEntity)

    @Query("SELECT * FROM audio_journal WHERE date = :date")
    suspend fun getByDate(date: String): AudioJournalEntity?

    @Query("SELECT * FROM audio_journal ORDER BY date DESC")
    suspend fun getAll(): List<AudioJournalEntity>

}