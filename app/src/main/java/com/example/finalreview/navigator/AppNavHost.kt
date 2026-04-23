package com.example.finalreview.navigator

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.finalreview.screens.AddHabitScreen
import com.example.finalreview.screens.HabitListScreen
import com.example.finalreview.screens.QuoteScreen
import com.example.finalreview.viewmodels.HabitViewModel

object Routes {
    const val LIST = "list"
    const val ADD = "add"
    const val QUOTE = "quote"
}

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val habitViewModel: HabitViewModel = viewModel()

    NavHost(navController = navController, startDestination = Routes.LIST) {

        composable(Routes.LIST) {
            HabitListScreen(
                onAddHabitClick = { navController.navigate(Routes.ADD) },
                viewModel = habitViewModel
            )
        }

        composable(Routes.ADD) {
            AddHabitScreen(
                onHabitSaved = { navController.popBackStack() },
                viewModel = habitViewModel
            )
        }

        composable(Routes.QUOTE) {
            QuoteScreen (
                onQuoteSubmit = { navController.popBackStack() },
            )
        }
    }
}