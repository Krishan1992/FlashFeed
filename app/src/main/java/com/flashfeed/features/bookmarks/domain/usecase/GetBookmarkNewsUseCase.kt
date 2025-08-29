package com.flashfeed.features.bookmarks.domain.usecase

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.repository.NewsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBookmarkNewsUseCase @Inject constructor(
    private val newsRepository: NewsRepository
) {
    operator fun invoke(query: String = "bookmark"): Flow<PagingData<Article>> {
        // Bookmark-specific business logic: could fetch fresh data for bookmarked articles
        // or implement a different strategy based on your requirements
        return newsRepository.getPagedNews(query)
    }
}
