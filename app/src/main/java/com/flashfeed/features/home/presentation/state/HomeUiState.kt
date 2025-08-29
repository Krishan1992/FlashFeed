package com.flashfeed.features.home.presentation.state

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article

data class HomeUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val pagedNews: PagingData<Article> = PagingData.empty(),
    val isInitialLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isAppending: Boolean = false,
    val refreshError: String? = null,
    val appendError: String? = null
) {
    val hasError: Boolean
        get() = error != null || refreshError != null || appendError != null
    
    val showInitialLoading: Boolean
        get() = isInitialLoading && pagedNews == PagingData.empty<Article>()
    
    val showContent: Boolean
        get() = !isInitialLoading || pagedNews != PagingData.empty<Article>()
    
    val showRefreshError: Boolean
        get() = refreshError != null && pagedNews == PagingData.empty<Article>()
    
    val showAppendError: Boolean
        get() = appendError != null
}
