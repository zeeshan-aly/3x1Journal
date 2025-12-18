package com.example.a3x1journal.di

import com.example.a3x1journal.data.local.db.AudioJournalDao
import com.example.a3x1journal.data.repository.AudioJournalRepositoryImpl
import com.example.a3x1journal.domain.repository.AudioJournalRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {


    @Provides
    @Singleton
    fun provideAudioJournalRepository(
        dao: AudioJournalDao
    ): AudioJournalRepository{
        return AudioJournalRepositoryImpl(dao)
    }
}