package com.flashfeed.core.news.domain.repository

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    fun getPagedNews(query: String): Flow<PagingData<Article>>
    
    // Offline support methods
    suspend fun getNewsFromLocal(query: String): Result<List<Article>>
    suspend fun saveNewsToLocal(articles: List<Article>, query: String)
    suspend fun clearLocalCache()
    suspend fun isOfflineMode(): Boolean
    suspend fun getLastSyncTime(query: String): Long?
    suspend fun isDataFresh(query: String, maxAgeHours: Int = 1): Boolean
    
    // Bookmark state support methods
    suspend fun getPagedNewsWithBookmarkState(query: String): Flow<PagingData<Article>>
    suspend fun getNewsFromLocalWithBookmarkState(query: String): Result<List<Article>>
}