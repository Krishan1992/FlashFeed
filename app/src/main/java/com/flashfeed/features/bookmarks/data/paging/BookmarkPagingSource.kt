package com.flashfeed.features.bookmarks.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.flashfeed.features.bookmarks.data.local.dao.BookmarkDao
import com.flashfeed.features.bookmarks.data.local.entity.BookmarkEntity
import com.flashfeed.features.bookmarks.data.mapper.toDomain
import com.flashfeed.features.bookmarks.domain.model.Bookmark

class BookmarkPagingSource(
    private val bookmarkDao: BookmarkDao
) : PagingSource<Int, Bookmark>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Bookmark> {
        return try {
            val page = params.key ?: 0
            val pageSize = params.loadSize
            
            val bookmarks = bookmarkDao.getBookmarksPaged(
                limit = pageSize,
                offset = page * pageSize
            )
            
            val domainBookmarks = bookmarks.map { it.toDomain() }
            
            LoadResult.Page(
                data = domainBookmarks,
                prevKey = if (page == 0) null else page - 1,
                nextKey = if (domainBookmarks.size < pageSize) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, Bookmark>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }
}
