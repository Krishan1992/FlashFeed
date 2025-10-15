package com.flashfeed.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.flashfeed.features.bookmarks.presentation.navigation.bookmarkGraph
import com.flashfeed.features.categories.presentation.navigation.categoryGraph
import com.flashfeed.features.categorynews.presentation.navigation.categoryNewsScreen
import com.flashfeed.features.home.presentation.navigation.homeGraph
import com.flashfeed.features.home.presentation.navigation.HomeRoutes
import com.flashfeed.features.search.presentation.navigation.searchGraph

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = HomeRoutes.HOME_GRAPH,
        modifier = modifier
    ) {
        homeGraph(navController)
        categoryGraph(navController)
        searchGraph(navController)
        bookmarkGraph(navController)
        
        // Category News Screen - accessible from any graph
        categoryNewsScreen(
            onBackClick = { navController.popBackStack() }
        )
    }
}
