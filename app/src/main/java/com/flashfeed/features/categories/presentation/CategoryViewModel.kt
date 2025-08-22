package com.flashfeed.features.categories.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flashfeed.core.data.model.Article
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

    private val _uiState = MutableStateFlow(CategoryUiState())
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    fun loadCategoryNews(category: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            
            getCategoryNewsUseCase(category).fold(
                onSuccess = { response ->
                    _uiState.value = _uiState.value.copy(
                        articles = response.articles,
                        isLoading = false,
                        error = null,
                        currentCategory = category
                    )
                },
                onFailure = { exception ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = exception.message ?: "Failed to load category news"
                    )
                }
            )
        }
    }

    fun refreshCategoryNews() {
        uiState.value.currentCategory?.let { category ->
            loadCategoryNews(category)
        }
    }
}

data class CategoryUiState(
    val articles: List<Article> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val currentCategory: String? = null
)
