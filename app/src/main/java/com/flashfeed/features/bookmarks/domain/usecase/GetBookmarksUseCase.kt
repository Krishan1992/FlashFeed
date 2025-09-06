package com.flashfeed.features.bookmarks.domain.usecase

import com.flashfeed.features.bookmarks.domain.model.Bookmark
import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetBookmarksUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    operator fun invoke(): Flow<List<Bookmark>> {
        return bookmarkRepository.getAllBookmarks()
    }
}
