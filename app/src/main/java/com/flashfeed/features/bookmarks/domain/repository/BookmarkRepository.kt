package com.flashfeed.features.bookmarks.domain.repository

import androidx.paging.PagingData
import com.flashfeed.features.bookmarks.domain.model.Bookmark
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    
    // Add article to bookmarks
    suspend fun addBookmark(article: com.flashfeed.core.news.domain.model.Article): Result<Unit>
    
    // Remove article from bookmarks
    suspend fun removeBookmark(articleId: String): Result<Unit>
    
    // Get all bookmarks (for small datasets)
    fun getAllBookmarks(): Flow<List<Bookmark>>
    
    // Get paged bookmarks (for large datasets)
    fun getPagedBookmarks(): Flow<PagingData<Bookmark>>
    
    // Check if article is bookmarked
    suspend fun isBookmarked(articleId: String): Boolean
    
    // Get bookmark count
    suspend fun getBookmarkCount(): Int
    
    // Clear all bookmarks
    suspend fun clearAllBookmarks(): Result<Unit>
}
