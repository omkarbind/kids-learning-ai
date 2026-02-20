package com.kids.learningai.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.kids.learningai.ui.screens.*
import com.kids.learningai.viewmodel.MainViewModel

/**
 * Navigation routes/destinations for the Kids Learning App.
 * Each screen has a unique route string.
 */
object Routes {
    const val HOME = "home"
    const val ALPHABETS = "alphabets"
    const val ALPHABET_DETAIL = "alphabet_detail/{index}"
    const val NUMBERS = "numbers"
    const val NUMBER_DETAIL = "number_detail/{number}"
    const val TABLES = "tables"
    const val TABLE_DETAIL = "table_detail/{number}"
    const val QUIZ = "quiz"
    const val SETTINGS = "settings"
}

/**
 * Main Navigation Graph for Kids Learning App.
 * Sets up all screen destinations and navigation routes.
 *
 * @param navController NavHostController to manage navigation
 * @param viewModel Shared ViewModel for all screens
 */
@Composable
fun KidsLearningNavGraph(
    navController: NavHostController,
    viewModel: MainViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {
        // ========================= Home Screen =========================
        composable(Routes.HOME) {
            HomeScreen(
                viewModel = viewModel,
                onNavigateToAlphabets = { navController.navigate(Routes.ALPHABETS) },
                onNavigateToNumbers = { navController.navigate(Routes.NUMBERS) },
                onNavigateToTables = { navController.navigate(Routes.TABLES) },
                onNavigateToQuiz = { navController.navigate(Routes.QUIZ) },
                onNavigateToSettings = { navController.navigate(Routes.SETTINGS) }
            )
        }

        // ========================= Alphabets Screen =========================
        composable(Routes.ALPHABETS) {
            AlphabetsScreen(
                viewModel = viewModel,
                onAlphabetClick = { index ->
                    navController.navigate("alphabet_detail/$index")
                },
                onBack = { navController.popBackStack() }
            )
        }

        // Alphabet Detail Screen
        composable(
            route = Routes.ALPHABET_DETAIL,
            arguments = listOf(navArgument("index") { type = NavType.IntType })
        ) { backStackEntry ->
            val index = backStackEntry.arguments?.getInt("index") ?: 0
            AlphabetDetailScreen(
                viewModel = viewModel,
                alphabetIndex = index,
                onBack = { navController.popBackStack() }
            )
        }

        // ========================= Numbers Screen =========================
        composable(Routes.NUMBERS) {
            NumbersScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // ========================= Tables Screen =========================
        composable(Routes.TABLES) {
            TablesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // ========================= Quiz Screen =========================
        composable(Routes.QUIZ) {
            QuizScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        // ========================= Settings Screen =========================
        composable(Routes.SETTINGS) {
            SettingsScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
