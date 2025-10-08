package com.flashfeed.features.bookmarks.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.paging.compose.LazyPagingItems
import androidx.paging.compose.collectAsLazyPagingItems
import androidx.paging.compose.itemKey

import com.flashfeed.core.common.presentation.components.AppToolbar
import com.flashfeed.core.common.presentation.theme.BodyMediumText
import com.flashfeed.features.bookmarks.domain.model.Bookmark
import com.flashfeed.features.bookmarks.presentation.components.BookmarkCard

@Composable
fun BookmarkScreen(
    viewModel: BookmarkViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val pagedBookmarks = viewModel.pagedBookmarks.collectAsLazyPagingItems()

    Scaffold(
        topBar = {
            AppToolbar(
                title = "Bookmarks",
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.error != null -> {
                    // Show error state
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            BodyMediumText(text = "Error: ${uiState.error}")
                            Button(
                                onClick = { viewModel.clearError() }
                            ) {
                                Text("Retry")
                            }
                        }
                    }
                }
                
                pagedBookmarks.itemCount == 0 -> {
                    // Show empty state
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.spacedBy(16.dp)
                        ) {
                            BodyMediumText(text = "No bookmarks yet")
                            Text(
                                text = "Articles you bookmark will appear here",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
                
                else -> {
                    // Show bookmarks list
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp),
                        contentPadding = PaddingValues(vertical = 16.dp)
                    ) {
                        items(
                            count = pagedBookmarks.itemCount,
                            key = pagedBookmarks.itemKey { it.articleId }
                        ) { index ->
                            val bookmark = pagedBookmarks[index]
                            bookmark?.let { 
                                BookmarkCard(
                                    bookmark = it,
                                    onRemoveClick = { articleId ->
                                        viewModel.removeBookmark(articleId)
                                    }
                                )
                            }
                        }
                        
                        // Show loading indicator when loading more items
                        if (pagedBookmarks.loadState.append is androidx.paging.LoadState.Loading) {
                            item {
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
                        
                        // Show error state for append
                        if (pagedBookmarks.loadState.append is androidx.paging.LoadState.Error) {
                            item {
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(16.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Column(
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(8.dp)
                                    ) {
                                        Text(
                                            text = "Failed to load more bookmarks",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.error
                                        )
                                        Button(
                                            onClick = { pagedBookmarks.retry() }
                                        ) {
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
}
