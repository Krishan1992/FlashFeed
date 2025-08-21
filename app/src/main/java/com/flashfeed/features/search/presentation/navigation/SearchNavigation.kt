package com.flashfeed.features.search.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.flashfeed.features.search.presentation.SearchScreen

object SearchRoutes {
    const val SEARCH = "search"
    const val SEARCH_GRAPH = "search_graph"
}

fun NavGraphBuilder.searchGraph(navController: NavHostController) {
    navigation(
        startDestination = SearchRoutes.SEARCH,
        route = SearchRoutes.SEARCH_GRAPH
    ) {
        composable(SearchRoutes.SEARCH) {
            SearchScreen()
        }
    }
}
