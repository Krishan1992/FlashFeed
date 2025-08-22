package com.flashfeed.features.bookmarks.domain.usecase

import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.usecase.GetNewsUseCase
import javax.inject.Inject

class GetBookmarkNewsUseCase @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase
) {
    suspend operator fun invoke(query: String = "bookmark"): Result<List<Article>> {
        // Bookmark-specific business logic: could fetch fresh data for bookmarked articles
        // or implement a different strategy based on your requirements
        return getNewsUseCase(query)
    }
}
