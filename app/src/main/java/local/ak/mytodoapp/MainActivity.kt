package local.ak.mytodoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import local.ak.mytodoapp.ui.AddTask
import local.ak.mytodoapp.ui.home.HomeScreen

import local.ak.mytodoapp.ui.TaskViewModel
import local.ak.mytodoapp.ui.repository.TaskViewModelFactory


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val navController = rememberNavController()
            val viewModel: TaskViewModel = viewModel(
                factory = TaskViewModelFactory(application)
            )
            NavHost(navController = navController, startDestination = "homescreen") {
                composable("homescreen") {
                    HomeScreen(navController, viewModel)
                }
                composable("addtask") {
                    AddTask(taskId = null, navController = navController, viewModel = viewModel)
                }
                composable(
                    route = "addtask/{taskId}",
                    arguments = listOf(
                        navArgument("taskId") {
                            type = NavType.IntType
                            defaultValue = -1
                        }
                    )
                ) { backStackEntry ->
                    val taskId = backStackEntry.arguments?.getInt("taskId") ?: -1
                    val resolvedTaskId = if (taskId == -1) null else taskId
                    AddTask(taskId = resolvedTaskId, navController = navController, viewModel = viewModel)
                }
            }

        }
    }
}

