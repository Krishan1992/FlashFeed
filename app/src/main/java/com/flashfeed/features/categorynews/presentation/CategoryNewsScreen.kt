package com.flashfeed.features.categorynews.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey
import androidx.paging.LoadState
import com.flashfeed.core.common.presentation.components.AppToolbar
import com.flashfeed.core.common.presentation.theme.HeadlineSmallText
import com.flashfeed.core.common.util.DebugLogger
import com.flashfeed.features.home.presentation.components.NewsCard
import com.flashfeed.core.news.domain.model.Article

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoryNewsScreen(
    categoryName: String,
    categoryQuery: String,
    onBackClick: () -> Unit = {},
    viewModel: CategoryNewsViewModel = hiltViewModel()
) {
    // Track recompositions for CategoryNewsScreen
    DebugLogger.logRecomposition("CategoryNewsScreen")
    
    // Set category when screen is opened
    LaunchedEffect(categoryQuery) {
        viewModel.setCategory(categoryQuery)
    }
    
    val uiState by viewModel.uiState.collectAsState()
    
    // Log UI state changes
    LaunchedEffect(uiState) {
        DebugLogger.logStateChange("CategoryNewsScreen", "UIState", "previous", uiState)
    }
    
    // Collect pagedNews from the ViewModel's Flow
    val lazyPagingItems: LazyPagingItems<Article> = 
        viewModel.pagedNews.collectAsLazyPagingItems()

    // Update ViewModel with paging load states
    LaunchedEffect(lazyPagingItems.loadState) {
        viewModel.updateLoadStates(
            LoadStates(
                refresh = lazyPagingItems.loadState.refresh,
                append = lazyPagingItems.loadState.append
            )
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = categoryName)
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        // Track recompositions for main content area
        DebugLogger.logRecomposition("CategoryNewsScreen_Content")
        when {
            uiState.showInitialLoading -> {
                // Track recompositions for loading state
                DebugLogger.logRecomposition("CategoryNewsScreen_Loading")
                
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            uiState.showRefreshError -> {
                // Track recompositions for error state
                DebugLogger.logRecomposition("CategoryNewsScreen_Error")
                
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
                        HeadlineSmallText(text = "Error: ${uiState.refreshError}")
                        Button(onClick = { viewModel.refreshNews() }) {
                            Text("Retry")
                        }
                    }
                }
            }
            else -> {
                // Track recompositions for news list
                DebugLogger.logRecomposition("CategoryNewsScreen_NewsList")
                
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(horizontal = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    items(
                        count = lazyPagingItems.itemCount,
                        key = lazyPagingItems.itemKey { it.id }
                    ) { index ->
                        val article = lazyPagingItems[index]
                        article?.let { 
                            // Remember the callback to prevent recomposition of NewsCard
                            val onBookmarkClick = remember<(Article) -> Unit> {
                                { article -> viewModel.toggleBookmark(article) }
                            }
                            
                            NewsCard(
                                article = it,
                                onBookmarkClick = onBookmarkClick
                            )
                        }
                    }
                    
                    // Show loading indicator at the bottom when loading more items
                    if (uiState.isAppending) {
                        item {
                            // Track recompositions for append loading
                            DebugLogger.logRecomposition("CategoryNewsScreen_AppendLoading")
                            
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator()
                            }
                        }
                    }
                    
                    // Show append error if any
                    if (uiState.showAppendError) {
                        item {
                            // Track recompositions for append error
                            DebugLogger.logRecomposition("CategoryNewsScreen_AppendError")
                            
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(16.dp)
                                ) {
                                    HeadlineSmallText(text = "Error loading more: ${uiState.appendError}")
                                    Button(onClick = { lazyPagingItems.refresh() }) {
                                        Text("Retry")
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

