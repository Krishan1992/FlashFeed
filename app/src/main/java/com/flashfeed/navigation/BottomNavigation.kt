package com.flashfeed.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBox
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.currentBackStackEntryAsState
import com.flashfeed.core.common.presentation.theme.LabelMediumText
import com.flashfeed.features.bookmarks.presentation.navigation.BookmarkRoutes
import com.flashfeed.features.categories.presentation.navigation.CategoryRoutes
import com.flashfeed.features.home.presentation.navigation.HomeRoutes
import com.flashfeed.features.search.presentation.navigation.SearchRoutes

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
) {
    object Home : BottomNavItem(
        route = HomeRoutes.HOME_GRAPH,
        title = "Home",
        icon = Icons.Default.Home
    )
    
    object Category : BottomNavItem(
        route = CategoryRoutes.CATEGORY_GRAPH,
        title = "Category",
        icon = Icons.Default.AccountBox
    )
    
    object Search : BottomNavItem(
        route = SearchRoutes.SEARCH_GRAPH,
        title = "Search",
        icon = Icons.Default.Search
    )
    
    object Bookmark : BottomNavItem(
        route = BookmarkRoutes.BOOKMARK_GRAPH,
        title = "Bookmark",
        icon = Icons.Default.Favorite
    )
}

@Composable
fun BottomNavigation(navController: NavController) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Category,
        BottomNavItem.Search,
        BottomNavItem.Bookmark
    )
    
    NavigationBar {
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route
        
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.title) },
                label = { 
                    LabelMediumText(
                        text = item.title,
                        textAlign = TextAlign.Center
                    )
                },
                selected = currentRoute?.startsWith(item.route) == true,
                onClick = {
                    navController.navigate(item.route) {
                       /* popUpTo(navController.graph.startDestinationId) {
                            inclusive = false
                        }
                        launchSingleTop = true*/
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}
