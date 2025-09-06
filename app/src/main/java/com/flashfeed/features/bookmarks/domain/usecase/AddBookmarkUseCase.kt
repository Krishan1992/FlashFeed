package com.flashfeed.features.bookmarks.domain.usecase

import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import com.flashfeed.core.news.domain.model.Article
import javax.inject.Inject

class AddBookmarkUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    suspend operator fun invoke(article: Article): Result<Unit> {
        return bookmarkRepository.addBookmark(article)
    }
}
