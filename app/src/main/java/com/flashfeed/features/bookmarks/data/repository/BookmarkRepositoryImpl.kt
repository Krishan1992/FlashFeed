package com.flashfeed.features.bookmarks.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.flashfeed.features.bookmarks.data.local.dao.BookmarkDao
import com.flashfeed.features.bookmarks.data.mapper.toBookmarkEntity
import com.flashfeed.features.bookmarks.data.mapper.toDomain
import com.flashfeed.features.bookmarks.domain.model.Bookmark
import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import com.flashfeed.core.news.domain.model.Article
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class BookmarkRepositoryImpl @Inject constructor(
    private val bookmarkDao: BookmarkDao
) : BookmarkRepository {

    override suspend fun addBookmark(article: Article): Result<Unit> {
        return try {
            val bookmarkEntity = article.toBookmarkEntity()
            bookmarkDao.insertBookmark(bookmarkEntity)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override suspend fun removeBookmark(articleId: String): Result<Unit> {
        return try {
            bookmarkDao.deleteBookmark(articleId)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun getAllBookmarks(): Flow<List<Bookmark>> {
        return bookmarkDao.getAllBookmarks().map { entities ->
            entities.map { it.toDomain() }
        }
    }

    override fun getPagedBookmarks(): Flow<PagingData<Bookmark>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                enablePlaceholders = false,
                prefetchDistance = 5
            ),
            pagingSourceFactory = {
                // Use Room's native PagingSource - it auto-invalidates on DB changes
                bookmarkDao.getBookmarksPagingSource()
            }
        ).flow.map { pagingData ->
            // Map each BookmarkEntity to Bookmark domain model
            pagingData.map { entity -> entity.toDomain() }
        }
    }

    override suspend fun isBookmarked(articleId: String): Boolean {
        return try {
            bookmarkDao.isBookmarked(articleId)
        } catch (e: Exception) {
            false
        }
    }

    override suspend fun getBookmarkCount(): Int {
        return try {
            bookmarkDao.getBookmarkCount()
        } catch (e: Exception) {
            0
        }
    }

    override suspend fun clearAllBookmarks(): Result<Unit> {
        return try {
            bookmarkDao.deleteAllBookmarks()
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
