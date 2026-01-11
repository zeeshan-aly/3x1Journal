package com.example.a3x1journal.presentation.recording.state

sealed class MoodConfig(
    val title: String,
    val question: String
) {
    object Happy: MoodConfig(
        title = "HAPPY MOMENT",
        question = "What made you smile today?"
    )

    object Annoying: MoodConfig(
        title = "ANNOYING MOMENT",
        question = "What got on your nerves today?"
    )

    object Grateful: MoodConfig(
        title = "GRATEFUL MOMENT",
        question = "What are you grateful for today?"
    )
}