package com.flashfeed.features.categories.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.flashfeed.core.common.util.DebugLogger
import com.flashfeed.features.categories.domain.model.Category
import com.flashfeed.features.categories.presentation.state.CategoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    // We can inject use cases here when needed for category management
) : ViewModel() {

    private val _uiState = MutableStateFlow(CategoryUiState())
    val uiState: StateFlow<CategoryUiState> = _uiState.asStateFlow()

    init {
        loadCategories()
    }

    private fun loadCategories() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, error = null) }
            
            try {
                // Load default categories
                val categories = Category.getDefaultCategories()
                
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        categories = categories,
                        error = null
                    )
                }
                
                DebugLogger.d("CategoryViewModel", "Loaded ${categories.size} categories")
            } catch (e: Exception) {
                _uiState.update { 
                    it.copy(
                        isLoading = false,
                        error = e.message ?: "Failed to load categories"
                    )
                }
            }
        }
    }

    fun selectCategory(category: Category) {
        _uiState.update { it.copy(selectedCategory = category) }
        DebugLogger.d("CategoryViewModel", "Selected category: ${category.name}")
        // TODO: Navigate to category news screen
    }

    fun refreshCategories() {
        loadCategories()
    }
}
