package com.flashfeed.features.bookmarks.domain.manager

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Centralized manager for tracking bookmark state changes across the app.
 * This allows different screens to react to bookmark changes made elsewhere.
 */
@Singleton
class BookmarkStateManager @Inject constructor() {
    
    // SharedFlow to emit bookmark changes
    private val _bookmarkChanges = MutableSharedFlow<BookmarkChange>(
        replay = 0, // Don't replay old events
        extraBufferCapacity = 10 // Buffer to handle bursts
    )
    val bookmarkChanges: SharedFlow<BookmarkChange> = _bookmarkChanges.asSharedFlow()
    
    /**
     * Notify that a bookmark was added
     */
    suspend fun notifyBookmarkAdded(articleId: String) {
        _bookmarkChanges.emit(BookmarkChange.Added(articleId))
    }
    
    /**
     * Notify that a bookmark was removed
     */
    suspend fun notifyBookmarkRemoved(articleId: String) {
        _bookmarkChanges.emit(BookmarkChange.Removed(articleId))
    }
    
    /**
     * Notify that all bookmarks were cleared
     */
    suspend fun notifyAllBookmarksCleared() {
        _bookmarkChanges.emit(BookmarkChange.AllCleared)
    }
}

/**
 * Sealed class representing different types of bookmark changes
 */
sealed class BookmarkChange {
    data class Added(val articleId: String) : BookmarkChange()
    data class Removed(val articleId: String) : BookmarkChange()
    object AllCleared : BookmarkChange()
}

