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
import com.example.a3x1journal.presentation.recording.screens.PrimaryButton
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
    val items: List<SummaryItem> = emptyList()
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
            onBack = onBack
        )

        Spacer(Modifier.height(24.dp))

        state.items.forEach { item ->
            SummarySection(item, viewModel)
            Spacer(Modifier.height(16.dp))
        }

        Spacer(Modifier.weight(1f))

        PrimaryButton(
            label = "Save Daily Entry",
            enabled = true,
            onClick = onSaveDay
        )
    }
}



@Composable
fun SummaryHeader(
    date: String,
    onBack: () -> Unit
) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = onBack) {
                Icon(Icons.Default.ArrowBack, null)
            }
            Spacer(Modifier.width(8.dp))
            Text(
                text = "Today's Summary",
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(Modifier.height(8.dp))

        Text(
            text = date,
            style = MaterialTheme.typography.headlineSmall
        )

        Text(
            text = "3 entries completed",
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
                style = MaterialTheme.typography.titleMedium
            )
        }

        Spacer(Modifier.height(8.dp))

        if (item.filePath == null) {
            EmptySummaryCard()
        } else {
            AudioSummaryCard(item, onPlay = { viewModel.onEvent(SummaryEvent.Play(item.filePath))})
        }
    }
}
@Composable
fun AudioSummaryCard(item: SummaryItem, onPlay: (String)->Unit) {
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

            IconButton(onClick = {item.filePath?.let(onPlay)}) {
                Icon(Icons.Default.PlayArrow, null)
            }

            Spacer(Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "Audio entry",
                    style = MaterialTheme.typography.bodyMedium
                )
                val durationWord = if (item.duration.toString() == "1") "second" else "seconds"
                val durationText = "${item.duration} $durationWord"

                Text(
                 text = durationText,
                style = MaterialTheme.typography.bodySmall
                )
            }

            IconButton(onClick = { /* delete later */ }) {
                Icon(Icons.Default.Delete, null)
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
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}


