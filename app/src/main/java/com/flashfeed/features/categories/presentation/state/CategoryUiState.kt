package com.flashfeed.features.categories.presentation.state

import com.flashfeed.features.categories.domain.model.Category

data class CategoryUiState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val categories: List<Category> = emptyList(),
    val selectedCategory: Category? = null
) {
    val hasError: Boolean
        get() = error != null
    
    val showLoading: Boolean
        get() = isLoading && categories.isEmpty()
    
    val showContent: Boolean
        get() = categories.isNotEmpty()
}

