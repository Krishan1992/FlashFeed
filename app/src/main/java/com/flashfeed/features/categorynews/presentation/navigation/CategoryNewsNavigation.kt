package com.flashfeed.features.categorynews.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.flashfeed.features.categorynews.presentation.CategoryNewsScreen
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.charset.StandardCharsets

object CategoryNewsRoutes {
    const val CATEGORY_NEWS = "category_news/{categoryName}/{categoryQuery}"
    const val CATEGORY_NEWS_BASE = "category_news"
    
    fun createRoute(categoryName: String, categoryQuery: String): String {
        val encodedName = URLEncoder.encode(categoryName, StandardCharsets.UTF_8.toString())
        val encodedQuery = URLEncoder.encode(categoryQuery, StandardCharsets.UTF_8.toString())
        return "$CATEGORY_NEWS_BASE/$encodedName/$encodedQuery"
    }
}

fun NavGraphBuilder.categoryNewsScreen(
    onBackClick: () -> Unit
) {
    composable(
        route = CategoryNewsRoutes.CATEGORY_NEWS,
        arguments = listOf(
            navArgument("categoryName") { type = NavType.StringType },
            navArgument("categoryQuery") { type = NavType.StringType }
        )
    ) { backStackEntry ->
        val encodedCategoryName = backStackEntry.arguments?.getString("categoryName") ?: ""
        val encodedCategoryQuery = backStackEntry.arguments?.getString("categoryQuery") ?: ""
        
        val categoryName = URLDecoder.decode(encodedCategoryName, StandardCharsets.UTF_8.toString())
        val categoryQuery = URLDecoder.decode(encodedCategoryQuery, StandardCharsets.UTF_8.toString())
        
        CategoryNewsScreen(
            categoryName = categoryName,
            categoryQuery = categoryQuery,
            onBackClick = onBackClick
        )
    }
}

fun NavController.navigateToCategoryNews(categoryName: String, categoryQuery: String) {
    navigate(CategoryNewsRoutes.createRoute(categoryName, categoryQuery))
}

