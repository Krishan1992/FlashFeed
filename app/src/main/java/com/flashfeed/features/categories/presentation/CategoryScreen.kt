package com.flashfeed.features.categories.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.flashfeed.core.common.presentation.components.AppToolbar
import com.flashfeed.core.common.presentation.theme.HeadlineSmallText
import com.flashfeed.core.common.util.DebugLogger
import com.flashfeed.features.categories.domain.model.Category
import com.flashfeed.features.categories.presentation.components.CategoryCard

@Composable
fun CategoryScreen(
    viewModel: CategoryViewModel = hiltViewModel()
) {
    // Track recompositions for CategoryScreen
    DebugLogger.logRecomposition("CategoryScreen")
    
    val uiState by viewModel.uiState.collectAsState()
    
    // Log UI state changes
    LaunchedEffect(uiState) {
        DebugLogger.logStateChange("CategoryScreen", "UIState", "previous", uiState)
    }
    
    Scaffold(
        topBar = {
            AppToolbar(
                title = "Categories",
            )
        }
    ) { innerPadding ->
        // Track recompositions for main content area
        DebugLogger.logRecomposition("CategoryScreen_Content")
        
        when {
            uiState.showLoading -> {
                // Track recompositions for loading state
                DebugLogger.logRecomposition("CategoryScreen_Loading")
                
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            uiState.hasError -> {
                // Track recompositions for error state
                DebugLogger.logRecomposition("CategoryScreen_Error")
                
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        HeadlineSmallText(text = "Error: ${uiState.error}")
                        Button(onClick = { viewModel.refreshCategories() }) {
                            Text("Retry")
                        }
                    }
                }
            }
            uiState.showContent -> {
                // Track recompositions for category grid
                DebugLogger.logRecomposition("CategoryScreen_CategoryGrid")
                
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(horizontal = 16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    items(
                        items = uiState.categories,
                        key = { category -> category.id }
                    ) { category ->
                        // Remember the callback to prevent recomposition of CategoryCard
                        val onCategoryClick = remember<(Category) -> Unit> {
                            { selectedCategory -> viewModel.selectCategory(selectedCategory) }
                        }
                        
                        CategoryCard(
                            category = category,
                            onCategoryClick = onCategoryClick
                        )
                    }
                }
            }
            else -> {
                // Empty state
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    HeadlineSmallText(text = "No categories available")
                }
            }
        }
    }
}
