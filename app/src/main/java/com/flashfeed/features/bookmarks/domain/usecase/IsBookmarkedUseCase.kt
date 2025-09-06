package com.flashfeed.features.bookmarks.domain.usecase

import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import javax.inject.Inject

class IsBookmarkedUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    suspend operator fun invoke(articleId: String): Boolean {
        return bookmarkRepository.isBookmarked(articleId)
    }
}
