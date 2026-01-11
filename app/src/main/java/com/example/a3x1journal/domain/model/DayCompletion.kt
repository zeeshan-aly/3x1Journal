package com.example.a3x1journal.domain.model

data class DayCompletion(
    val date: String,
    val completionLevel: CompletionLevel
)

enum class CompletionLevel {
    NONE,       // No entries
    PARTIAL,    // 1-2 entries
    COMPLETE    // All 3 entries
}
