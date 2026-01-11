package com.example.a3x1journal.presentation.recording.screens.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun WaveformPlaceholder() {
    // simple gray vertical bars — replace with animated bars later
    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        repeat(10) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height((10 + it * 2).dp)
                    .padding(top = 10.dp)
                    .background(MaterialTheme.colorScheme.surface)
            )
        }
    }
}
