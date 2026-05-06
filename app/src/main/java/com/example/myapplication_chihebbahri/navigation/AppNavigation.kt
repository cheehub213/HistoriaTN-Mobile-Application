package com.example.myapplication_chihebbahri.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication_chihebbahri.screens.CategoryScreen
import com.example.myapplication_chihebbahri.screens.DifficultyScreen
import com.example.myapplication_chihebbahri.screens.MainMenuScreen
import com.example.myapplication_chihebbahri.screens.QuizScreen
import com.example.myapplication_chihebbahri.screens.ResultScreen
import com.example.myapplication_chihebbahri.screens.SplashScreen
import com.example.myapplication_chihebbahri.viewmodel.QuizViewModel

/**
 * Sealed class representing navigation screens in the app
 */
sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Menu : Screen("menu")
    data object Category : Screen("category")
    data object Difficulty : Screen("difficulty/{category}")
    data object Quiz : Screen("quiz/{category}/{difficulty}")
    data object Result : Screen("result")
}

/**
 * Main navigation composable that sets up the NavHost and defines all navigation routes
 * Uses a single shared QuizViewModel instance across QuizScreen and ResultScreen
 */
@Composable
fun AppNavigation(
    navController: NavHostController = rememberNavController()
) {
    // Create a single shared QuizViewModel instance for the entire quiz flow
    val quizViewModel: QuizViewModel = viewModel()
    NavHost(
        navController = navController,
        startDestination = Screen.Splash.route
    ) {

        // Splash Screen
        composable(Screen.Splash.route) {

            SplashScreen(
                onSplashComplete = {

                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.Splash.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        // Main Menu Screen
        composable(Screen.Menu.route) {

            MainMenuScreen(
                onStartClick = {
                    navController.navigate(Screen.Category.route)
                }
            )
        }

        // Category Screen
        composable(Screen.Category.route) {

            CategoryScreen(
                onCategorySelected = { category ->
                    navController.navigate(Screen.Difficulty.route.replace("{category}", category))
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Difficulty Screen
        composable(Screen.Difficulty.route) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "Roman"

            DifficultyScreen(
                onDifficultySelected = { difficulty ->
                    navController.navigate(
                        Screen.Quiz.route
                            .replace("{category}", category)
                            .replace("{difficulty}", difficulty)
                    )
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Quiz Screen
        composable(Screen.Quiz.route) { backStackEntry ->
            val category = backStackEntry.arguments?.getString("category") ?: "Roman"
            val difficulty = backStackEntry.arguments?.getString("difficulty") ?: "Medium"

            QuizScreen(
                viewModel = quizViewModel,
                category = category,
                difficulty = difficulty,
                onQuizComplete = {
                    navController.navigate(Screen.Result.route) {
                        popUpTo(Screen.Quiz.route) {
                            inclusive = true
                        }
                    }
                },

                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        // Result Screen
        composable(Screen.Result.route) {
            ResultScreen(
                viewModel = quizViewModel,
                onReturnToMenu = {
                    navController.navigate(Screen.Menu.route) {
                        popUpTo(Screen.Menu.route) {
                            inclusive = true
                        }
                    }
                },
                onRestartQuiz = {
                    navController.navigate(Screen.Category.route) {

                        popUpTo(Screen.Result.route) {
                            inclusive = true
                        }
                    }
                }
            )
        }
    }
}

