package com.example.a3x1journal.presentation.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.a3x1journal.presentation.state.RecordingEvent
import com.example.a3x1journal.presentation.state.RecordingUIState
import com.example.a3x1journal.presentation.ui.components.CircularTimer
import com.example.a3x1journal.presentation.ui.components.RecordButton

@Composable
fun RecordingContent(state: RecordingUIState, onEvent: (RecordingEvent) -> Unit, onClose: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp),
        horizontalAlignment =  Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ){
            Spacer(modifier = Modifier.size(48.dp))
            Text(text = "Happy",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            IconButton(onClick = onClose) {
                Icon(Icons.Default.Close, contentDescription = "close")
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text("Record a happy moment",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Text("Tap the button to begin the recording",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f),
            modifier = Modifier.padding(top = 8.dp))

        Spacer(modifier = Modifier.height(40.dp))

        CircularTimer(
            elapsed = state.elapsedSecond,
            maxSeconds = state.maxSecond
            )
        Spacer(Modifier.height(24.dp))
        RecordButton(isRecording = state.isRecording,
            onClick = {
                if(state.isRecording) onEvent(RecordingEvent.StopRecording)
                else onEvent(RecordingEvent.StartRecording)
            })
        Spacer(modifier = Modifier.height(40.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly,
            ){
                ActionButton(
                    label = "Listen",
                    icon = Icons.Default.PlayArrow,
                    onClick = {
                        onEvent(RecordingEvent.PlayRecording)
                    },
                    enabled = state.canListen
                )
                ActionButton(
                    label = "Retake",
                    icon = Icons.Default.Refresh,
                    enabled = true,
                    onClick = {
                        onEvent(RecordingEvent.Retake)
                    }
                )

                PrimaryButton(
                    label = "Save Journal",
                    enabled = state.canSave,
                     onClick = {
                        onEvent(RecordingEvent.SaveRecording)
                    }
                )

            }


    }
}

@Composable
fun ActionButton(label: String, icon: ImageVector, enabled: Boolean,  onClick: () -> Unit) {
    Button(
        onClick = onClick,
        enabled = enabled,
        colors = ButtonDefaults.buttonColors(
            containerColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.15f),
            contentColor = MaterialTheme.colorScheme.primary
        )
    ){
        Icon(icon, null)
        Spacer(modifier = Modifier.width(6.dp))
        Text(label)
    }
}

@Composable
fun PrimaryButton(label: String, onClick: () -> Unit, enabled: Boolean) {
    Button(
        onClick = onClick,
        enabled = enabled,
        modifier = Modifier.fillMaxWidth().height(56.dp),
        colors = ButtonDefaults.buttonColors(
            MaterialTheme.colorScheme.primary,
            MaterialTheme.colorScheme.onPrimary
        )
    ){
        Text(label)
    }
}

