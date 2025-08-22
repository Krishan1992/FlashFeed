package com.flashfeed.features.search.domain.usecase

import com.flashfeed.core.data.model.NewsApiResponse
import com.flashfeed.core.domain.usecase.GetNewsUseCase
import javax.inject.Inject

class GetSearchNewsUseCase @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase
) {
    suspend operator fun invoke(query: String): Result<NewsApiResponse> {
        // Search-specific business logic: validate query, apply filters
        return if (query.isNotBlank() && query.length >= 2) {
            getNewsUseCase(query.trim())
        } else {
            Result.failure(IllegalArgumentException("Search query must be at least 2 characters long"))
        }
    }
}
