package com.example.a3x1journal.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.a3x1journal.data.local.entity.AudioJournalEntity


@Database(entities = [AudioJournalEntity::class], version = 1)
abstract class JournalDatabase
    : RoomDatabase(){

    abstract fun journalDao(): AudioJournalDao
}