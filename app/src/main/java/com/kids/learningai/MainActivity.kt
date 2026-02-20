package com.kids.learningai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat
import androidx.navigation.compose.rememberNavController
import com.kids.learningai.navigation.KidsLearningNavGraph
import com.kids.learningai.ui.theme.KidsLearningAITheme
import com.kids.learningai.viewmodel.MainViewModel

/**
 * MainActivity - The entry point of the Kids Learning AI app.
 *
 * This Activity:
 * - Sets up the Compose UI
 * - Initializes the shared ViewModel
 * - Hosts the Navigation graph
 *
 * Architecture: MVVM (Model-View-ViewModel) with Jetpack Compose
 */
class MainActivity : ComponentActivity() {

    // Shared ViewModel - survives configuration changes (rotation)
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Make the app full screen (hide status bar notch area background)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContent {
            KidsLearningApp(viewModel = viewModel)
        }
    }
}

/**
 * Root composable for the Kids Learning App.
 * Sets up the theme and navigation.
 *
 * @param viewModel Shared ViewModel passed from Activity
 */
@Composable
fun KidsLearningApp(viewModel: MainViewModel) {
    KidsLearningAITheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            // NavController manages the back stack and navigation
            val navController = rememberNavController()

            // Set up the full navigation graph
            KidsLearningNavGraph(
                navController = navController,
                viewModel = viewModel
            )
        }
    }
}
