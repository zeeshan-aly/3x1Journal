package com.example.a3x1journal.presentation.calendar

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a3x1journal.domain.model.DayCompletion
import com.example.a3x1journal.domain.usecase.GetMonthCompletionUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

data class CalendarUIState(
    val monthYearLabel: String = "",
    val days: List<DayCompletion> = emptyList()
)

@HiltViewModel
class CalendarViewModel @Inject constructor(
    private val getMonthCompletion: GetMonthCompletionUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CalendarUIState())
    val uiState = _uiState.asStateFlow()

    init {
        loadCurrentMonth()
    }

    private fun loadCurrentMonth() {
        viewModelScope.launch {
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)

            val monthYearFormat = SimpleDateFormat("MMMM yyyy", Locale.getDefault())
            val monthYearLabel = monthYearFormat.format(calendar.time)

            val days = getMonthCompletion(year, month)

            _uiState.value = CalendarUIState(
                monthYearLabel = monthYearLabel,
                days = days
            )
        }
    }
}
