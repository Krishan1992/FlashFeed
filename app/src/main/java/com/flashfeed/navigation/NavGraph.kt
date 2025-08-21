package com.flashfeed.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.flashfeed.features.bookmarks.presentation.BookmarkScreen
import com.flashfeed.features.categories.presentation.CategoryScreen
import com.flashfeed.features.home.presentation.HomeScreen
import com.flashfeed.features.search.presentation.SearchScreen

@Composable
fun NavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier
    ) {
        composable(BottomNavItem.Home.route) {
            HomeScreen()
        }
        
        composable(BottomNavItem.Category.route) {
            CategoryScreen()
        }
        
        composable(BottomNavItem.Search.route) {
            SearchScreen()
        }
        
        composable(BottomNavItem.Bookmark.route) {
            BookmarkScreen()
        }
    }
}
