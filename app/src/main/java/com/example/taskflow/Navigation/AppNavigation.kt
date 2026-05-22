package com.example.taskflow.Navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.taskflow.Screen.AddTaskScreen
import com.example.taskflow.Screen.EditTaskScreen
import com.example.taskflow.Screen.SplashScreen
import com.example.taskflow.Screen.TaskListScreen
import com.example.taskflow.ViewModel.TaskViewModel

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val taskViewModel: TaskViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "splash"
    ) {
        composable("splash") {
            SplashScreen(navController)
        }

        composable("taskList") {
            TaskListScreen(navController, taskViewModel)
        }

        composable("addTask") {
            AddTaskScreen(navController, taskViewModel)
        }

        composable(
            route = "editTask/{taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->

            val taskId = backStackEntry.arguments?.getInt("taskId") ?: 0

            EditTaskScreen(
                navController = navController,
                taskViewModel = taskViewModel,
                taskId = taskId
            )
        }
    }
}