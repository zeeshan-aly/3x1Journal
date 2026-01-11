package com.example.a3x1journal.domain.usecase

import com.example.a3x1journal.domain.model.CompletionLevel
import com.example.a3x1journal.domain.model.DayCompletion
import com.example.a3x1journal.domain.repository.AudioJournalRepository
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import javax.inject.Inject

class GetMonthCompletionUseCase @Inject constructor(
    private val repository: AudioJournalRepository
) {
    suspend operator fun invoke(year: Int, month: Int): List<DayCompletion> {
        val calendar = Calendar.getInstance()
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val result = mutableListOf<DayCompletion>()

        calendar.set(year, month, 1)
        val daysInMonth = calendar.getActualMaximum(Calendar.DAY_OF_MONTH)

        for (day in 1..daysInMonth) {
            calendar.set(year, month, day)
            val dateStr = dateFormat.format(calendar.time)
            val journal = repository.getJournalByDate(dateStr)

            val completionLevel = when {
                journal == null -> CompletionLevel.NONE
                else -> {
                    val entryCount = listOfNotNull(
                        journal.happy,
                        journal.annoying,
                        journal.grateful
                    ).size
                    when (entryCount) {
                        3 -> CompletionLevel.COMPLETE
                        0 -> CompletionLevel.NONE
                        else -> CompletionLevel.PARTIAL
                    }
                }
            }

            result.add(DayCompletion(dateStr, completionLevel))
        }

        return result
    }
}
