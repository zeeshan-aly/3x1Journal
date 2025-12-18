package com.example.a3x1journal.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "audio_journal")
data class AudioJournalEntity(
    @PrimaryKey val date: String,
    val happyPath: String?,
    val gratefulPath: String?,
    val annoyingPath: String?,
    val happyDuration: Int?,
    val gratefulDuration:Int?,
    val annoyingDuration: Int?
)