package com.example.a3x1journal.di

import android.content.Context
import androidx.room.Room
import com.example.a3x1journal.data.local.db.AudioJournalDao
import com.example.a3x1journal.data.local.db.JournalDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(
        context: Context
    ): JournalDatabase{
        return  Room.databaseBuilder(context, JournalDatabase::class.java, "journal_db")
            .addMigrations(JournalDatabase.MIGRATION_1_2)
            .build()
    }

    @Provides
    @Singleton
    fun provideJournalDao(
        db: JournalDatabase
    ): AudioJournalDao{
            return db.journalDao()
        }
}