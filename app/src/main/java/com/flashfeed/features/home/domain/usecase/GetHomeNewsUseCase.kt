package com.flashfeed.features.home.domain.usecase

import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetHomeNewsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(): Flow<PagingData<Article>> {
        // Home-specific business logic: always fetch bitcoin news
        return newsRepository.getPagedNews("bitcoin")
    }
}
