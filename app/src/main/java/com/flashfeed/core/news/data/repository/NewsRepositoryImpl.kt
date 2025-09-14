package com.flashfeed.core.news.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import androidx.paging.map
import com.flashfeed.core.news.data.paging.NewsPagingSource
import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.data.strategy.HybridNewsStrategy
import com.flashfeed.core.news.domain.repository.NewsRepository
import com.flashfeed.core.news.data.mapper.toDomain
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.data.local.dao.ArticleDao
import com.flashfeed.core.news.data.local.mapper.toEntityList
import com.flashfeed.core.news.data.local.mapper.toDomainList
import com.flashfeed.features.bookmarks.domain.usecase.IsBookmarkedUseCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val apiService: NewsApiService,
    private val articleDao: ArticleDao,
    private val hybridNewsStrategy: HybridNewsStrategy,
    private val isBookmarkedUseCase: IsBookmarkedUseCase
) : NewsRepository {
    
    override fun getPagedNews(query: String): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                initialLoadSize = 20,
                pageSize = 20,
                enablePlaceholders = false,
                prefetchDistance = 5
            ),
            pagingSourceFactory = {
                // 🎯 Pass HybridNewsStrategy to PagingSource for smart pagination
                NewsPagingSource(apiService, hybridNewsStrategy, query)
            }
        ).flow
    }
    
    override suspend fun getNewsFromLocal(query: String): Result<List<Article>> {
        return try {
            // 🎯 Use strategy's local data access for consistency
            val localArticles = hybridNewsStrategy.getPagedNews(
                query = query,
                page = 1,
                pageSize = 20,
                networkCall = { emptyList() } // Force local-only access
            )
            
            if (localArticles.isSuccess) {
                localArticles
            } else {
                // Fallback to direct DAO access
                val directLocalArticles = articleDao.getArticlesByQuery(query).first()
                Result.success(directLocalArticles.toDomainList())
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun saveNewsToLocal(articles: List<Article>, query: String) {
        try {
            // 🎯 Use strategy's save method for page 1 caching
            if (articles.isNotEmpty()) {
                hybridNewsStrategy.getPagedNews(
                    query = query,
                    page = 1,
                    pageSize = articles.size,
                    networkCall = { articles }
                )
            }
        } catch (e: Exception) {
            // Fallback to direct DAO access
            try {
                val articleEntities = articles.toEntityList(query)
                articleDao.insertArticles(articleEntities)
            } catch (fallbackException: Exception) {
                // Log error but don't fail the operation
                fallbackException.printStackTrace()
            }
        }
    }
    
    override suspend fun clearLocalCache() {
        try {
            // 🎯 Use strategy's cache management
            hybridNewsStrategy.clearAllCache()
        } catch (e: Exception) {
            // Fallback to direct DAO access
            try {
                articleDao.deleteAllArticles()
            } catch (fallbackException: Exception) {
                fallbackException.printStackTrace()
            }
        }
    }
    
    override suspend fun isOfflineMode(): Boolean {
        return try {
            // Try to make a simple network call to check connectivity
            apiService.getNews("test")
            false // Online
        } catch (e: Exception) {
            true // Offline
        }
    }
    
    override suspend fun getLastSyncTime(query: String): Long? {
        return try {
            // 🎯 Use strategy's sync time checking
            if (hybridNewsStrategy.isPage1DataFresh(query, 0)) {
                hybridNewsStrategy.getCacheStats().let { stats ->
                    if (stats.queries.contains(query)) {
                        // Return a recent timestamp if data exists
                        System.currentTimeMillis()
                    } else null
                    }
            } else null
        } catch (e: Exception) {
            // Fallback to direct DAO access
            try {
                articleDao.getLastSyncTime(query)
            } catch (fallbackException: Exception) {
                null
            }
        }
    }
    
    override suspend fun isDataFresh(query: String, maxAgeHours: Int): Boolean {
        return try {
            // 🎯 Use strategy's freshness checking
            hybridNewsStrategy.isPage1DataFresh(query, maxAgeHours)
        } catch (e: Exception) {
            // Fallback to direct timestamp checking
            val lastSync = getLastSyncTime(query) ?: return false
            val currentTime = System.currentTimeMillis()
            val maxAgeMillis = maxAgeHours * 60 * 60 * 1000L
            
            (currentTime - lastSync) < maxAgeMillis
        }
    }

    // 🎯 NEW: Bookmark state support methods - Direct integration
    override suspend fun getPagedNewsWithBookmarkState(query: String): Flow<PagingData<Article>> {
        return getPagedNews(query).map { pagingData ->
            pagingData.map { article ->
                try {
                    val isBookmarked = isBookmarkedUseCase(article.id)
                    article.copy(isBookmarked = isBookmarked)
                } catch (e: Exception) {
                    // If bookmark check fails, return original article
                    article
                }
            }
        }
    }
    
    override suspend fun getNewsFromLocalWithBookmarkState(query: String): Result<List<Article>> {
        return try {
            val localArticles = getNewsFromLocal(query)
            if (localArticles.isSuccess) {
                val articlesWithBookmarkState = localArticles.getOrThrow().map { article ->
                    try {
                        val isBookmarked = isBookmarkedUseCase(article.id)
                        article.copy(isBookmarked = isBookmarked)
                    } catch (e: Exception) {
                        article
                    }
                }
                Result.success(articlesWithBookmarkState)
            } else {
                localArticles
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    // 🎯 NEW: Get real-time data updates from strategy
    fun getFreshDataUpdates() = hybridNewsStrategy.freshDataUpdates
    
    // 🎯 NEW: Check if page 1 data is fresh (strategy-specific)
    suspend fun isPage1DataFresh(query: String, maxAgeHours: Int = 1): Boolean {
        return hybridNewsStrategy.isPage1DataFresh(query, maxAgeHours)
    }
    
    // 🎯 NEW: Get cache statistics
    suspend fun getCacheStats() = hybridNewsStrategy.getCacheStats()
    
    // 🎯 NEW: Clear cache for specific query
    suspend fun clearQueryCache(query: String) {
        hybridNewsStrategy.clearQueryCache(query)
    }
    
    // 🎯 NEW: Clear old cache based on age
    suspend fun clearOldCache(maxAgeHours: Int = 24) {
        hybridNewsStrategy.clearOldCache(maxAgeHours)
    }
}