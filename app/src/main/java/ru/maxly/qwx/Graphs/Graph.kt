package ru.maxly.qwx.Graphs

import androidx.navigation.compose.composable
import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import ru.maxly.qwx.Graphs.Objects.Home
import ru.maxly.qwx.Screens.HomeScreen

@Composable
fun Graph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Home
    ) {
        composable<Home> {
            HomeScreen()
        }
    }
}