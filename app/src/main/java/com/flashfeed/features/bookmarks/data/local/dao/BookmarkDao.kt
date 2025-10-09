package com.flashfeed.features.bookmarks.data.local.dao

import androidx.paging.PagingSource
import androidx.room.*
import com.flashfeed.features.bookmarks.data.local.entity.BookmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {
    
    // Insert bookmark
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBookmark(bookmark: BookmarkEntity)
    
    // Delete bookmark by article ID
    @Query("DELETE FROM bookmarks WHERE articleId = :articleId")
    suspend fun deleteBookmark(articleId: String)
    
    // Get all bookmarks ordered by bookmark date (newest first)
    @Query("SELECT * FROM bookmarks ORDER BY bookmarkedAt DESC")
    fun getAllBookmarks(): Flow<List<BookmarkEntity>>
    
    // Get bookmark by article ID
    @Query("SELECT * FROM bookmarks WHERE articleId = :articleId")
    suspend fun getBookmark(articleId: String): BookmarkEntity?
    
    // Check if article is bookmarked
    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE articleId = :articleId)")
    suspend fun isBookmarked(articleId: String): Boolean
    
    // Get bookmark count
    @Query("SELECT COUNT(*) FROM bookmarks")
    suspend fun getBookmarkCount(): Int
    
    // Delete all bookmarks
    @Query("DELETE FROM bookmarks")
    suspend fun deleteAllBookmarks()
    
    // Get bookmarks with pagination support (manual)
    @Query("SELECT * FROM bookmarks ORDER BY bookmarkedAt DESC LIMIT :limit OFFSET :offset")
    suspend fun getBookmarksPaged(limit: Int, offset: Int): List<BookmarkEntity>
    
    // Get bookmarks with Room's native PagingSource (auto-invalidates on DB changes)
    @Query("SELECT * FROM bookmarks ORDER BY bookmarkedAt DESC")
    fun getBookmarksPagingSource(): PagingSource<Int, BookmarkEntity>
}
