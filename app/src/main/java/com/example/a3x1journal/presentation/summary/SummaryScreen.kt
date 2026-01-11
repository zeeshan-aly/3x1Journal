package com.example.a3x1journal.presentation.summary

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.a3x1journal.presentation.recording.state.MoodConfig
import com.example.a3x1journal.presentation.summary.state.SummaryEvent

data class SummaryItem(
    val mood: MoodConfig,
    val filePath: String?,
    val duration: Int?,
    val recordedAt: Long?
)

data class SummaryUIState(
    val date: String = "",
    val items: List<SummaryItem> = emptyList(),
    val completedCount: Int = 0
)

@Composable
fun SummaryScreen(
    viewModel: SummaryViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onSaveDay:()-> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {

        SummaryHeader(
            date = state.date,
            completedCount = state.completedCount,
            onBack = onBack
        )

        Spacer(Modifier.height(24.dp))

        state.items.forEach { item ->
            SummarySection(item, viewModel)
            Spacer(Modifier.height(16.dp))
        }

        Spacer(Modifier.weight(1f))

        Button(
            onClick = onSaveDay,
            enabled = state.completedCount > 0,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            )
        ) {
            Text(text = "Save Daily Entry")
        }
    }
}



@Composable
fun SummaryHeader(
    date: String,
    completedCount: Int,
    onBack: () -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(
                    Icons.Default.ArrowBack, 
                    contentDescription = "Back",
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Today's Summary",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = date,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        val completionText = when (completedCount) {
            0 -> "No entries yet"
            1 -> "1 entry completed"
            2 -> "2 entries completed"
            3 -> "All 3 entries completed ✓"
            else -> "$completedCount entries"
        }
        
        Text(
            text = completionText,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
    }
}



@Composable
fun SummarySection(item: SummaryItem, viewModel: SummaryViewModel) {
    Column {

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(
                text = item.mood.question,
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(Modifier.height(8.dp))

        if (item.filePath == null) {
            EmptySummaryCard()
        } else {
            AudioSummaryCard(
                item, 
                onPlay = { viewModel.onEvent(SummaryEvent.Play(item.filePath)) },
                onDelete = { /* TODO: Implement in future */ }
            )
        }
    }
}

@Composable
fun AudioSummaryCard(
    item: SummaryItem, 
    onPlay: (String) -> Unit,
    onDelete: () -> Unit
) {
    Card(
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            IconButton(onClick = { item.filePath?.let(onPlay) }) {
                Icon(
                    Icons.Default.PlayArrow, 
                    contentDescription = "Play",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Audio entry",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                
                val durationText = formatDuration(item.duration)
                Text(
                    text = durationText,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }

            IconButton(onClick = onDelete, enabled = false) {
                Icon(
                    Icons.Default.Delete, 
                    contentDescription = "Delete",
                    tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                )
            }
        }
    }
}

@Composable
fun EmptySummaryCard() {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
        )
    ) {
        Text(
            text = "No entry recorded",
            modifier = Modifier.padding(16.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

private fun formatDuration(seconds: Int?): String {
    if (seconds == null || seconds == 0) return "0 sec"
    
    return when {
        seconds == 1 -> "1 sec"
        seconds < 60 -> "$seconds secs"
        else -> {
            val mins = seconds / 60
            val secs = seconds % 60
            if (secs == 0) {
                "${mins}min"
            } else {
                "${mins}min ${secs}s"
            }
        }
    }
}


