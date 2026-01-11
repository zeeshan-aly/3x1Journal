package com.example.a3x1journal.presentation.recording.screens.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun RecordButton(isRecording: Boolean,
                 onClick: ()-> Unit) {

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier.size(180.dp)
    ){
        FloatingActionButton(
            onClick = onClick,
            modifier = Modifier.size(140.dp),
            containerColor = if(isRecording) Color.Red.copy(alpha = 0.8f) else MaterialTheme.colorScheme.primary

        ) {
            Icon(
                if(isRecording) Icons.Default.Stop else Icons.Default.Mic,
                contentDescription = null,
                modifier = Modifier.size(48.dp)
            )
        }
    }
    
}