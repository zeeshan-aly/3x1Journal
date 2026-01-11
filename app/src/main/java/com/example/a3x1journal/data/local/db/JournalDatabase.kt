package com.example.a3x1journal.data.local.db

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.a3x1journal.data.local.entity.AudioJournalEntity


@Database(entities = [AudioJournalEntity::class], version = 2, exportSchema = true)
abstract class JournalDatabase
    : RoomDatabase(){

    abstract fun journalDao(): AudioJournalDao
    
    companion object {
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(database: SupportSQLiteDatabase) {
                database.execSQL(
                    "ALTER TABLE audio_journal ADD COLUMN isCompleted INTEGER NOT NULL DEFAULT 0"
                )
                database.execSQL(
                    "ALTER TABLE audio_journal ADD COLUMN completedAt INTEGER"
                )
            }
        }
    }
}
