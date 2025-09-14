package com.flashfeed.features.home.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.LoadState
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.usecase.GetNewsUseCase
import com.flashfeed.core.news.domain.repository.NewsRepository
import com.flashfeed.features.bookmarks.domain.usecase.AddBookmarkUseCase
import com.flashfeed.features.bookmarks.domain.usecase.RemoveBookmarkUseCase
import com.flashfeed.features.home.presentation.state.HomeUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getGetHomeNewsUseCase: GetNewsUseCase,
    private val newsRepository: NewsRepository,
    private val addBookmarkUseCase: AddBookmarkUseCase,
    private val removeBookmarkUseCase: RemoveBookmarkUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    // Expose pagedNews with bookmark state as a Flow for the UI to collect
    val pagedNews: Flow<PagingData<Article>> = getGetHomeNewsUseCase("bitcoin")
        .cachedIn(viewModelScope)

    init {
        loadNews()
        observePagingState()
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

    private fun observePagingState() {
        viewModelScope.launch {
            pagedNews.collect { pagingData ->
                _uiState.update { it.copy(pagedNews = pagingData) }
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
            currentState.copy(
                isInitialLoading = loadStates.refresh is LoadState.Loading && currentState.pagedNews == PagingData.empty<Article>(),
                isRefreshing = loadStates.refresh is LoadState.Loading && currentState.pagedNews != PagingData.empty<Article>(),
                isAppending = loadStates.append is LoadState.Loading,
                refreshError = if (loadStates.refresh is LoadState.Error) {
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
                if (article.isBookmarked) {
                    removeBookmarkUseCase(article.id)
                } else {
                    addBookmarkUseCase(article)
                }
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
