package com.example.taskvmg2.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.taskvmg2.ui.screen.TaskDetailScreen
import com.example.taskvmg2.ui.screen.TaskListScreen
import com.example.taskvmg2.ui.viewmodel.TaskViewModel

// Definimos las rutas de navegación
sealed class Screen(val route: String) {
    object TaskList : Screen("task_list")
    object TaskDetail : Screen("task_detail")
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    // Compartimos el mismo ViewModel para ambas pantallas
    val taskViewModel: TaskViewModel = viewModel()

    NavHost(navController = navController, startDestination = Screen.TaskList.route) {
        composable(Screen.TaskList.route) {
            TaskListScreen(
                viewModel = taskViewModel,
                onNavigateToCreate = { navController.navigate(Screen.TaskDetail.route) }
            )
        }
        composable(Screen.TaskDetail.route) {
            TaskDetailScreen(
                viewModel = taskViewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}