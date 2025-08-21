package com.flashfeed.features.bookmarks.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.flashfeed.features.bookmarks.presentation.BookmarkScreen

object BookmarkRoutes {
    const val BOOKMARK = "bookmark"
    const val BOOKMARK_GRAPH = "bookmark_graph"
}

fun NavGraphBuilder.bookmarkGraph(navController: NavHostController) {
    navigation(
        startDestination = BookmarkRoutes.BOOKMARK,
        route = BookmarkRoutes.BOOKMARK_GRAPH
    ) {
        composable(BookmarkRoutes.BOOKMARK) {
            BookmarkScreen()
        }
    }
}
