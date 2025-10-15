package com.flashfeed.features.categorynews.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import androidx.paging.LoadState
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.usecase.GetNewsUseCase
import com.flashfeed.features.bookmarks.domain.usecase.AddBookmarkUseCase
import com.flashfeed.features.bookmarks.domain.usecase.RemoveBookmarkUseCase
import com.flashfeed.features.bookmarks.domain.manager.BookmarkStateManager
import com.flashfeed.features.bookmarks.domain.manager.BookmarkChange
import com.flashfeed.features.categorynews.presentation.state.CategoryNewsUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryNewsViewModel @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase,
    private val addBookmarkUseCase: AddBookmarkUseCase,
    private val removeBookmarkUseCase: RemoveBookmarkUseCase,
    private val bookmarkStateManager: BookmarkStateManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoryNewsUiState())
    val uiState: StateFlow<CategoryNewsUiState> = _uiState.asStateFlow()

    // Track the current category query
    private val _categoryQuery = MutableStateFlow("")

    // Track ONLY manual bookmark toggles with their target state (articleId -> isBookmarked)
    // Empty map means no toggles, so articles keep their DB state
    private val _toggledBookmarks = MutableStateFlow<Map<String, Boolean>>(emptyMap())

    // Expose pagedNews with reactive bookmark state for toggles
    val pagedNews: Flow<PagingData<Article>> = _categoryQuery
        .filter { it.isNotEmpty() } // Only proceed when category is set
        .flatMapLatest { query ->
            getNewsUseCase(query)
                .cachedIn(viewModelScope)
                .combine(_toggledBookmarks) { pagingData, toggledBookmarks ->
                    // Map through paging data and update ONLY manually toggled articles
                    pagingData.map { article ->
                        // Check if this article was manually toggled
                        val toggledState = toggledBookmarks[article.id]
                        if (toggledState != null) {
                            // This article was toggled, use the toggled state
                            article.copy(isBookmarked = toggledState)
                        } else {
                            // Keep original bookmark state from DB
                            article
                        }
                    }
                }
        }

    init {
        observeBookmarkChanges()
    }

    /**
     * Set the category to load news for
     */
    fun setCategory(categoryQuery: String) {
        if (_categoryQuery.value != categoryQuery) {
            _categoryQuery.value = categoryQuery
            _toggledBookmarks.value = emptyMap() // Reset toggles when changing category
            _uiState.update { it.copy(categoryQuery = categoryQuery) }
            loadNews()
        }
    }

    /**
     * Listen to bookmark changes from other screens (e.g., BookmarkScreen)
     * and update the local toggledBookmarks map accordingly
     */
    private fun observeBookmarkChanges() {
        viewModelScope.launch {
            bookmarkStateManager.bookmarkChanges.collect { change ->
                when (change) {
                    is BookmarkChange.Added -> {
                        // Update the toggled bookmarks map to show as bookmarked
                        _toggledBookmarks.update { it + (change.articleId to true) }
                    }
                    is BookmarkChange.Removed -> {
                        // Update the toggled bookmarks map to show as not bookmarked
                        _toggledBookmarks.update { it + (change.articleId to false) }
                    }
                    is BookmarkChange.AllCleared -> {
                        // Clear all bookmarks from the map (set all to false)
                        // Or we can just clear the map and let DB state take over
                        _toggledBookmarks.value = emptyMap()
                    }
                }
            }
        }
    }

    private fun loadNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isInitialLoading = true, error = null) }
            
            try {
                // The pagedNews Flow is already set up in the property
                _uiState.update { it.copy(isInitialLoading = false) }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        error = e.message ?: "Unknown error occurred",
                        isInitialLoading = false
                    )
                }
            }
        }
    }

    fun refreshNews() {
        viewModelScope.launch {
            _uiState.update { it.copy(isRefreshing = true, refreshError = null) }
            try {
                // Trigger refresh by collecting the flow again
                pagedNews.collect { }
                _uiState.update { it.copy(isRefreshing = false) }
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        refreshError = e.message ?: "Refresh failed",
                        isRefreshing = false
                    )
                }
            }
        }
    }

    fun clearErrors() {
        _uiState.update { 
            it.copy(
                error = null,
                refreshError = null,
                appendError = null
            )
        }
    }

    fun updateLoadStates(loadStates: LoadStates) {
        _uiState.update { currentState ->
            val isRefreshLoading = loadStates.refresh is LoadState.Loading
            val isRefreshNotLoading = loadStates.refresh is LoadState.NotLoading
            val isRefreshError = loadStates.refresh is LoadState.Error
            
            currentState.copy(
                isInitialLoading = isRefreshLoading && !currentState.hasData,
                isRefreshing = isRefreshLoading && currentState.hasData,
                isAppending = loadStates.append is LoadState.Loading,
                hasData = currentState.hasData || isRefreshNotLoading,
                refreshError = if (isRefreshError) {
                    (loadStates.refresh as LoadState.Error).error.message
                } else null,
                appendError = if (loadStates.append is LoadState.Error) {
                    (loadStates.append as LoadState.Error).error.message
                } else null
            )
        }
    }

    fun toggleBookmark(article: Article) {
        viewModelScope.launch {
            try {
                val newBookmarkState = !article.isBookmarked
                
                if (article.isBookmarked) {
                    removeBookmarkUseCase(article.id)
                    // Notify other screens about bookmark removal
                    bookmarkStateManager.notifyBookmarkRemoved(article.id)
                } else {
                    addBookmarkUseCase(article)
                    // Notify other screens about bookmark addition
                    bookmarkStateManager.notifyBookmarkAdded(article.id)
                }
                
                // Track this toggle with the new target state
                _toggledBookmarks.update { it + (article.id to newBookmarkState) }
            } catch (e: Exception) {
                // Handle error - could show a snackbar or update UI state
                _uiState.update { 
                    it.copy(
                        error = "Failed to ${if (article.isBookmarked) "remove" else "add"} bookmark: ${e.message}"
                    )
                }
            }
        }
    }
}

data class LoadStates(
    val refresh: LoadState,
    val append: LoadState
)

