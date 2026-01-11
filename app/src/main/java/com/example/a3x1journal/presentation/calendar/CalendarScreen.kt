package com.example.a3x1journal.presentation.calendar

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.example.a3x1journal.domain.model.CompletionLevel
import com.example.a3x1journal.domain.model.DayCompletion

@Composable
fun CalendarScreen(
    viewModel: CalendarViewModel = hiltViewModel(),
    onBack: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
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
                text = "Your Journey",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Spacer(Modifier.height(16.dp))

        Text(
            text = state.monthYearLabel,
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(Modifier.height(8.dp))

        // Week day headers
        Row(modifier = Modifier.fillMaxWidth()) {
            listOf("Sun", "Mon", "Tue", "Wed", "Thu", "Fri", "Sat").forEach { day ->
                Text(
                    text = day,
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }
        }

        Spacer(Modifier.height(8.dp))

        // Calendar grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(7),
            contentPadding = PaddingValues(4.dp)
        ) {
            items(state.days) { dayCompletion ->
                DayCell(dayCompletion)
            }
        }

        Spacer(Modifier.height(24.dp))

        // Legend
        CalendarLegend()
    }
}

@Composable
fun DayCell(dayCompletion: DayCompletion) {
    val day = dayCompletion.date.split("-").last().toIntOrNull() ?: 0
    
    val backgroundColor = when (dayCompletion.completionLevel) {
        CompletionLevel.COMPLETE -> MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
        CompletionLevel.PARTIAL -> MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        CompletionLevel.NONE -> MaterialTheme.colorScheme.surface
    }

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .padding(4.dp)
            .background(backgroundColor, MaterialTheme.shapes.small)
            .border(
                1.dp,
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                MaterialTheme.shapes.small
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = day.toString(),
            style = MaterialTheme.typography.bodyMedium,
            color = if (dayCompletion.completionLevel == CompletionLevel.NONE)
                MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            else
                MaterialTheme.colorScheme.onPrimary
        )
    }
}

@Composable
fun CalendarLegend() {
    Column {
        Text(
            text = "Legend",
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onBackground
        )
        Spacer(Modifier.height(8.dp))
        
        LegendItem("All 3 entries", CompletionLevel.COMPLETE)
        Spacer(Modifier.height(4.dp))
        LegendItem("1-2 entries", CompletionLevel.PARTIAL)
        Spacer(Modifier.height(4.dp))
        LegendItem("No entries", CompletionLevel.NONE)
    }
}

@Composable
fun LegendItem(label: String, level: CompletionLevel) {
    val backgroundColor = when (level) {
        CompletionLevel.COMPLETE -> MaterialTheme.colorScheme.primary.copy(alpha = 0.8f)
        CompletionLevel.PARTIAL -> MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
        CompletionLevel.NONE -> MaterialTheme.colorScheme.surface
    }

    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(
            modifier = Modifier
                .size(24.dp)
                .background(backgroundColor, MaterialTheme.shapes.small)
                .border(
                    1.dp,
                    MaterialTheme.colorScheme.onSurface.copy(alpha = 0.1f),
                    MaterialTheme.shapes.small
                )
        )
        Spacer(Modifier.width(8.dp))
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
