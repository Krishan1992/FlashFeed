package com.flashfeed.features.search.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.features.search.domain.usecase.GetSearchNewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val getSearchNewsUseCase: GetSearchNewsUseCase
) : ViewModel() {

    private val _pagedNews = MutableStateFlow<PagingData<Article>>(PagingData.empty())
    val pagedNews: StateFlow<PagingData<Article>> = _pagedNews.asStateFlow()

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    fun searchNews(query: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                if (query.isNotBlank() && query.length >= 2) {
                    val pagedData = getSearchNewsUseCase(query).cachedIn(viewModelScope)
                   // _pagedNews.value = pagedData.first()
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = null
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Search query must be at least 2 characters long"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Search failed"
                )
            }
        }
    }

    fun clearSearch() {
        _pagedNews.value = PagingData.empty()
        _uiState.value = SearchUiState()
    }
}

data class SearchUiState(
    val isLoading: Boolean = false,
    val error: String? = null
)
