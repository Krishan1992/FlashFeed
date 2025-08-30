package com.flashfeed.core.news.domain.usecase

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    
    operator fun invoke(category: String): Flow<PagingData<Article>> {
        // Dynamic business logic: fetch news based on the provided category
        return newsRepository.getPagedNews(category)
    }
}