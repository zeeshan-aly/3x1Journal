package com.example.a3x1journal.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.a3x1journal.presentation.calendar.CalendarScreen
import com.example.a3x1journal.presentation.routes.Routes
import com.example.a3x1journal.presentation.recording.state.MoodConfig
import com.example.a3x1journal.presentation.recording.screens.RecordingScreen
import com.example.a3x1journal.presentation.home.HomeScreen
import com.example.a3x1journal.presentation.summary.SummaryScreen
import java.util.Locale

@Composable
fun AppNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        // Landing page (HOME)
        composable(Routes.HOME) {
            HomeScreen(
                onStartJournal = {
                    navController.navigate("${Routes.RECORD}/happy")
                },
                onViewCalendar = {
                    navController.navigate(Routes.CALENDAR)
                }
            )
        }

        // Recording Screen(Mood based)
        composable(
            route = "${Routes.RECORD}/{mood}",
            arguments = listOf(
                navArgument("mood"){
                    type = NavType.StringType
                }
            )
        ){ backstackEntry->
            val moodArg = backstackEntry.arguments?.getString("mood") ?: "happy"

            val mood = when(moodArg.toLowerCase(Locale.ROOT)){
                "happy" -> MoodConfig.Happy
                "annoying" -> MoodConfig.Annoying
                "grateful" -> MoodConfig.Grateful
                else -> MoodConfig.Happy
            }

            RecordingScreen(
                mood = mood,
                onRecordingComplete = {
                    when(mood){
                        MoodConfig.Happy -> navController.navigate("${Routes.RECORD}/annoying")
                        MoodConfig.Annoying -> navController.navigate("${Routes.RECORD}/grateful")
                        MoodConfig.Grateful -> navController.navigate(Routes.SUMMARY)
                    }
                },
                onClose = {
                    navController.popBackStack()

                }
            )
        }

        composable(Routes.SUMMARY){
            SummaryScreen(
                onBack = {
                    navController.popBackStack()
                },
                onSaveDay = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.HOME) { inclusive = false }
                    }
                }
            )
        }

        composable(Routes.CALENDAR) {
            CalendarScreen(
                onBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}

