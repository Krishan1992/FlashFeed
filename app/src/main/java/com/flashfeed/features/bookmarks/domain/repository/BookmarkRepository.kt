package com.flashfeed.features.bookmarks.domain.repository

import com.flashfeed.features.bookmarks.domain.model.Bookmark
import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    
    // Add article to bookmarks
    suspend fun addBookmark(article: com.flashfeed.core.news.domain.model.Article): Result<Unit>
    
    // Remove article from bookmarks
    suspend fun removeBookmark(articleId: String): Result<Unit>
    
    // Get all bookmarks
    fun getAllBookmarks(): Flow<List<Bookmark>>
    
    // Check if article is bookmarked
    suspend fun isBookmarked(articleId: String): Boolean
    
    // Get bookmark count
    suspend fun getBookmarkCount(): Int
    
    // Clear all bookmarks
    suspend fun clearAllBookmarks(): Result<Unit>
}
