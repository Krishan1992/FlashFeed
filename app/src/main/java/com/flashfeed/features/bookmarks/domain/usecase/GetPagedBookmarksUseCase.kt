package com.flashfeed.features.bookmarks.domain.usecase

import androidx.paging.PagingData
import com.flashfeed.features.bookmarks.domain.model.Bookmark
import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetPagedBookmarksUseCase @Inject constructor(
    private val bookmarkRepository: BookmarkRepository
) {
    operator fun invoke(): Flow<PagingData<Bookmark>> {
        return bookmarkRepository.getPagedBookmarks()
    }
}
