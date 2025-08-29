package com.flashfeed.features.categories.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.features.categories.domain.usecase.GetCategoryNewsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val getCategoryNewsUseCase: GetCategoryNewsUseCase
) : ViewModel() {

    private val _pagedNews = MutableStateFlow<PagingData<Article>>(PagingData.empty())
    val pagedNews: StateFlow<PagingData<Article>> = _pagedNews.asStateFlow()

    private val _uiState = MutableStateFlow(CategoryUiState())
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    fun loadCategoryNews(category: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            try {
                if (category.isNotBlank()) {
                    val pagedData = getCategoryNewsUseCase(category).cachedIn(viewModelScope)
                   // _pagedNews.value = pagedData.first()
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = null,
                        currentCategory = category
                    )
                } else {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = "Invalid category"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = e.message ?: "Failed to load category news"
                )
            }
        }
    }

    fun refreshCategoryNews() {
        uiState.value.currentCategory?.let { category ->
            loadCategoryNews(category)
        }
    }
}

data class CategoryUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentCategory: String? = null
)
