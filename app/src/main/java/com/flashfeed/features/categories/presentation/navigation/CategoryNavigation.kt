package com.flashfeed.features.categories.presentation.navigation

import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.flashfeed.features.categories.presentation.CategoryScreen
import com.flashfeed.features.categorynews.presentation.navigation.navigateToCategoryNews

object CategoryRoutes {
    const val CATEGORY = "category"
    const val CATEGORY_GRAPH = "category_graph"
}

fun NavGraphBuilder.categoryGraph(navController: NavHostController) {
    navigation(
        startDestination = CategoryRoutes.CATEGORY,
        route = CategoryRoutes.CATEGORY_GRAPH
    ) {
        composable(CategoryRoutes.CATEGORY) {
            CategoryScreen(
                onCategoryClick = { category ->
                    navController.navigateToCategoryNews(
                        categoryName = category.name,
                        categoryQuery = category.query
                    )
                }
            )
        }
    }
}
