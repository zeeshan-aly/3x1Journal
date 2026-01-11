package com.example.a3x1journal.presentation.recording.screens.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun CircularTimer(elapsed: Int, maxSeconds: Int) {
    val progress = if (maxSeconds > 0) {
        elapsed / maxSeconds.toFloat()
    } else {
        0f
    }

    val remaining = (maxSeconds - elapsed).coerceAtLeast(0)

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(220.dp)
    ) {
        CircularProgressIndicator(
            progress = progress,
            modifier = Modifier.size(220.dp),
            strokeWidth = 8.dp,
            color = MaterialTheme.colorScheme.primary
        )
        Text(
            text = formatTime(remaining),
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}

private fun formatTime(seconds: Int): String{
    val m  = seconds/60;
    val s = seconds%60
    return "%d:%02d".format(m,s)
}