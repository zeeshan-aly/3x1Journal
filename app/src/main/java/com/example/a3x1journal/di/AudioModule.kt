package com.example.a3x1journal.di

import android.content.Context
import com.example.a3x1journal.data.audio.AndroidAudioPlayer
import com.example.a3x1journal.data.audio.AndroidAudioRecorder
import com.example.a3x1journal.domain.audio.AudioPlayer
import com.example.a3x1journal.domain.audio.AudioRecorder
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AudioModule {

    @Provides
    @Singleton
    fun provideAudioRecorder(
        context: Context
    ): AudioRecorder{
        return AndroidAudioRecorder(context)
    }


    @Provides
    @Singleton
    fun provideAudioPlayer(
    ): AudioPlayer{
        return AndroidAudioPlayer()
    }
}