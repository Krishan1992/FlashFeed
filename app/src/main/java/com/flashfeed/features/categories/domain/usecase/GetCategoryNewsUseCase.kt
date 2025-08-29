package com.flashfeed.features.categories.domain.usecase

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCategoryNewsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(category: String): Flow<PagingData<Article>> {
        // Category-specific business logic: validate category, apply filters
        return if (category.isNotBlank()) {
            newsRepository.getPagedNews(category.trim())
        } else {
            // Return empty paged data for invalid categories
            kotlinx.coroutines.flow.flowOf(androidx.paging.PagingData.empty())
        }
    }
}
