package com.flashfeed.features.home.presentation.state

data class HomeUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val hasData: Boolean = false,
    val isInitialLoading: Boolean = false,
    val isRefreshing: Boolean = false,
    val isAppending: Boolean = false,
    val refreshError: String? = null,
    val appendError: String? = null
) {
    val hasError: Boolean
        get() = error != null || refreshError != null || appendError != null
    
    val showInitialLoading: Boolean
        get() = isInitialLoading && !hasData
    
    val showContent: Boolean
        get() = !isInitialLoading || hasData
    
    val showRefreshError: Boolean
        get() = refreshError != null && !hasData
    
    val showAppendError: Boolean
        get() = appendError != null
}
