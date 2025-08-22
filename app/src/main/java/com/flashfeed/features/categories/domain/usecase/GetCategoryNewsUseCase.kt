package com.flashfeed.features.categories.domain.usecase

import com.flashfeed.core.data.model.NewsApiResponse
import com.flashfeed.core.domain.usecase.GetNewsUseCase
import javax.inject.Inject

class GetCategoryNewsUseCase @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase
) {
    suspend operator fun invoke(category: String): Result<NewsApiResponse> {
        // Category-specific business logic: map category to search query
        val query = when (category.lowercase()) {
            "technology" -> "technology"
            "business" -> "business"
            "politics" -> "politics"
            "sports" -> "sports"
            "entertainment" -> "entertainment"
            "health" -> "health"
            "science" -> "science"
            else -> category // Use the category name as is
        }
        return getNewsUseCase(query)
    }
}
