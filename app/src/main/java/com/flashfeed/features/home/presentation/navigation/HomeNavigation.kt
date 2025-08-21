package com.flashfeed.features.home.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.flashfeed.features.home.presentation.HomeScreen

object HomeRoutes {
    const val HOME = "home"
    const val HOME_GRAPH = "home_graph"
}

fun NavGraphBuilder.homeGraph(navController: NavHostController) {
    navigation(
        startDestination = HomeRoutes.HOME,
        route = HomeRoutes.HOME_GRAPH
    ) {
        composable(HomeRoutes.HOME) {
            HomeScreen()
        }
    }
}
