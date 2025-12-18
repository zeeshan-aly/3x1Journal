package com.example.a3x1journal.presentation.ui

import androidx.compose.foundation.background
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
import androidx.compose.material.icons.filled.Settings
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
import com.example.a3x1journal.presentation.ui.components.TimeBox
import com.example.a3x1journal.presentation.ui.components.WaveformPlaceholder
import com.example.a3x1journal.ui.theme.MutedGray
import com.example.a3x1journal.ui.theme.PrimaryBlue
import com.example.a3x1journal.ui.theme.PureWhite

@Composable
fun RecordingContent(
    state: RecordingUIState,
    onEvent: (RecordingEvent) -> Unit,
    onClose: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 24.dp, vertical = 16.dp)
            .background(MaterialTheme.colorScheme.background),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        /** ───────── HEADER ───────── **/
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onClose) {
                Icon(Icons.Default.Close, contentDescription = "close")
            }
            Text(
                text = "HAPPY MOMENT",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
            IconButton(onClick = { /* settings placeholder */ }) {
                Icon(Icons.Default.Settings, contentDescription = "settings")
            }
        }

        /** ───────── QUESTION ───────── **/
        Text(
            text = "What made you smile today?",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.padding(top = 24.dp)
        )

        Spacer(Modifier.height(24.dp))

        /** ───────── TIMER ROW ───────── **/
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            TimeBox(label = "MINUTES", value = (state.elapsedSecond / 60).toString().padStart(2, '0'))
            Text(
                text = " : ",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.padding(horizontal = 8.dp)
            )
            TimeBox(label = "SECONDS", value = (state.elapsedSecond % 60).toString().padStart(2, '0'))
        }

        Spacer(Modifier.height(24.dp))

        /** ───────── WAVEFORM PLACEHOLDER ───────── **/
        WaveformPlaceholder()

        Spacer(Modifier.height(16.dp))

        Text(
            text = "Tap to record your highlight of the day.",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )

        Spacer(Modifier.height(16.dp))

        /** ───────── RECORD BUTTON ───────── **/
        RecordButton(
            isRecording = state.isRecording,
            onClick = {
                if (state.isRecording)
                    onEvent(RecordingEvent.StopRecording)
                else
                    onEvent(RecordingEvent.StartRecording)
            }
        )

        Spacer(Modifier.height(16.dp))

        /** ───────── ACTION BAR ───────── **/
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ActionButton(
                label = "Listen",
                icon = Icons.Default.PlayArrow,
                enabled = state.canListen,
                onClick = { onEvent(RecordingEvent.PlayRecording) }
            )
            ActionButton(
                label = "Retake",
                icon = Icons.Default.Refresh,
                enabled = true,
                onClick = { onEvent(RecordingEvent.Retake) }
            )
            PrimaryButton(
                label = "Save",
                enabled = state.canSave,
                onClick = { onEvent(RecordingEvent.SaveRecording) }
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
            containerColor = MaterialTheme.colorScheme.primary,
            contentColor = MaterialTheme.colorScheme.onPrimary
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

