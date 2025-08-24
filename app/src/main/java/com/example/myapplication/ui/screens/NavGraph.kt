package com.example.myapplication.ui.screens

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.myapplication.ui.screens.details_screen.DetailsScreen
import com.example.myapplication.ui.screens.home_screen.HomeScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    NavHost(
        navController = navController, startDestination = Screens.MainScreen
    ) {
        composable<Screens.MainScreen> {
            HomeScreen(navController)
        }

        composable<Screens.DetailScreen> { backStackEntry ->
            val id = backStackEntry.toRoute<Screens.DetailScreen>().id
            DetailsScreen(id)
        }
    }
}