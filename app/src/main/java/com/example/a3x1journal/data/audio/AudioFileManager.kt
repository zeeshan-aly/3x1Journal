package com.example.a3x1journal.data.audio

import android.content.Context
import android.net.ConnectivityManager
import com.example.a3x1journal.domain.model.JournalType
import java.io.File

class AudioFileManager(
    private val context: Context
) {
    fun createAudioFile(date: String, type: JournalType): File{
        val dir = File(
            context.getExternalFilesDir(null), "journal/$date"
        )
        if(!dir.exists()) dir.mkdirs()
        return File(dir, "${type.name.lowercase()}.m4a")
    }

}

// this exists because file logic should not be in the viewmodel