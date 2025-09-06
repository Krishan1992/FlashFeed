package com.flashfeed.features.bookmarks.domain.usecase

import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import javax.inject.Inject

class GetBookmarkCountUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    suspend operator fun invoke(): Int {
        return bookmarkRepository.getBookmarkCount()
    }
}
