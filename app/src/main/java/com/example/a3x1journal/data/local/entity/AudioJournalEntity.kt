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
    val annoyingDuration: Int?,
    val isCompleted: Boolean = false,  // Marks if user finalized this day
    val completedAt: Long? = null  // Timestamp when "Save Day" was clicked
)