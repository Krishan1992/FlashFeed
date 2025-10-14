package com.flashfeed.features.bookmarks.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.flashfeed.features.bookmarks.domain.model.Bookmark
import com.flashfeed.features.bookmarks.domain.usecase.GetPagedBookmarksUseCase
import com.flashfeed.features.bookmarks.domain.usecase.RemoveBookmarkUseCase
import com.flashfeed.features.bookmarks.domain.manager.BookmarkStateManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BookmarkViewModel @Inject constructor(
    private val getPagedBookmarksUseCase: GetPagedBookmarksUseCase,
    private val removeBookmarkUseCase: RemoveBookmarkUseCase,
    private val bookmarkStateManager: BookmarkStateManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(BookmarkUiState())
    val uiState: StateFlow<BookmarkUiState> = _uiState.asStateFlow()

    val pagedBookmarks: Flow<PagingData<Bookmark>> = getPagedBookmarksUseCase()
        .cachedIn(viewModelScope)

    fun removeBookmark(articleId: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            removeBookmarkUseCase(articleId)
                .onSuccess {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                    // Notify other screens (e.g., HomeScreen) that bookmark was removed
                    bookmarkStateManager.notifyBookmarkRemoved(articleId)
                }
                .onFailure { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Failed to remove bookmark"
                    )
                }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

data class BookmarkUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)
