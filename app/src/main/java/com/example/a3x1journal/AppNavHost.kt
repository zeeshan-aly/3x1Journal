package com.example.a3x1journal

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.a3x1journal.presentation.ui.RecordingScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "recording/happy"
    ) {
        composable("recording/{type}") {
            RecordingScreen(
                onClose = { }
            )
        }
    }
}
