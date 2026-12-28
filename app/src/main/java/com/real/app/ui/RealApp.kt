package com.real.app.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.BarChart
import androidx.compose.material.icons.outlined.Checklist
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

object Routes {
    const val HOME = "home"
    const val TASKS = "tasks"
    const val STATS = "stats"
    const val PROFILE = "profile"
    const val TASK_DETAIL = "task/{taskId}"

    fun taskDetail(taskId: Int) = "task/$taskId"
}

private data class BottomItem(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val icon: ImageVector,
)

private val bottomItems = listOf(
    BottomItem(Routes.HOME, "HOME", Icons.Filled.Home, Icons.Outlined.Home),
    BottomItem(Routes.TASKS, "TASK", Icons.Filled.Checklist, Icons.Outlined.Checklist),
    BottomItem(Routes.STATS, "STATISTIC", Icons.Filled.BarChart, Icons.Outlined.BarChart),
    BottomItem(Routes.PROFILE, "PROFILE", Icons.Filled.Person, Icons.Outlined.Person),
)

@Composable
fun RealApp(viewModel: RealViewModel = viewModel()) {
    val navController = rememberNavController()
    val state = viewModel.uiState
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomItems.map { it.route }) {
                NavigationBar {
                    bottomItems.forEach { item ->
                        val selected = currentRoute == item.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(item.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) item.selectedIcon else item.icon,
                                    contentDescription = item.label,
                                )
                            },
                            label = { Text(item.label) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.HOME,
            modifier = Modifier.padding(
                top = innerPadding.calculateTopPadding(),
                bottom = innerPadding.calculateBottomPadding(),
            ),
        ) {
            composable(Routes.HOME) {
                HomeScreen(
                    state = state,
                    onOpenTask = { taskId -> navController.navigate(Routes.taskDetail(taskId)) },
                    onSeeStats = { navController.navigate(Routes.STATS) },
                    onManageApps = { navController.navigate(Routes.PROFILE) },
                    onOpenSettings = { navController.navigate(Routes.PROFILE) },
                )
            }
            composable(Routes.TASKS) {
                TasksScreen(
                    state = state,
                    onOpenTask = { taskId -> navController.navigate(Routes.taskDetail(taskId)) },
                )
            }
            composable(
                route = Routes.TASK_DETAIL,
                arguments = listOf(navArgument("taskId") { type = NavType.IntType }),
            ) { entry ->
                val taskId = entry.arguments?.getInt("taskId") ?: -1
                TaskDetailScreen(
                    taskId = taskId,
                    state = state,
                    onBack = { navController.popBackStack() },
                    onComplete = { viewModel.completeTask(taskId) },
                    onAddPhoto = { viewModel.addPhoto(taskId) },
                    onToggleFavorite = { viewModel.toggleFavorite(taskId) },
                    onSkip = {
                        viewModel.skipTask(taskId)
                        navController.popBackStack()
                    },
                )
            }
            composable(Routes.STATS) {
                StatsScreen(state = state)
            }
            composable(Routes.PROFILE) {
                ProfileScreen(
                    state = state,
                    onLimitChange = { viewModel.setDailyLimit(it) },
                    onAppToggle = { appId, enabled -> viewModel.setAppEnabled(appId, enabled) },
                    onNameChange = { viewModel.setUserName(it) },
                )
            }
        }
    }
}
