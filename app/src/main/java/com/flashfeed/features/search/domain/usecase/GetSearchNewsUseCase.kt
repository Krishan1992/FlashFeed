package com.flashfeed.features.search.domain.usecase

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSearchNewsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(query: String): Flow<PagingData<Article>> {
        return newsRepository.getPagedNews(query.trim())
    }
}
