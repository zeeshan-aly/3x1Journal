package com.example.a3x1journal.data.audio

import android.content.Context
import android.media.MediaRecorder
import android.os.Build
import android.provider.MediaStore
import androidx.annotation.RequiresApi
import com.example.a3x1journal.domain.audio.AudioRecorder

class AndroidAudioRecorder(
    private val context: Context
): AudioRecorder {

    private var recorder: MediaRecorder? = null
    private var startTime: Long =  0L
    @RequiresApi(Build.VERSION_CODES.S)
    override fun startRecording(outputPath: String) {
        startTime = System.currentTimeMillis()
        recorder = MediaRecorder(context).apply {
            setAudioSource(MediaRecorder.AudioSource.MIC)
            setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
            setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
            setAudioSamplingRate(44100)
            setAudioEncodingBitRate(128000)
            setOutputFile(outputPath)
            prepare()
            start()
        }
    }

    override fun stopRecording(): Int {
        recorder?.apply {
            stop()
            release()
        }
        recorder = null
        val durationMs = System.currentTimeMillis() - startTime
        return (durationMs/1000).toInt()
    }
}