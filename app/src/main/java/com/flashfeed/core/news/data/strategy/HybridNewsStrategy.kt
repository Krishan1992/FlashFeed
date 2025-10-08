package com.flashfeed.core.news.data.strategy

import android.util.Log
import com.flashfeed.core.news.data.local.dao.ArticleDao
import com.flashfeed.core.news.data.local.mapper.toDomainList
import com.flashfeed.core.news.data.local.mapper.toEntityList
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.features.bookmarks.domain.usecase.IsBookmarkedUseCase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Hybrid strategy for news data management:
 * - Page 1: Cached locally with real-time updates
 * - Page 2+: Direct network calls, no caching
 * - Smart data change analysis and UI notifications
 */
@Singleton
class HybridNewsStrategy @Inject constructor(
    private val articleDao: ArticleDao,
    private val isBookmarkedUseCase: IsBookmarkedUseCase
) {
    
    companion object {
        private const val TAG = "HybridNewsStrategy"
        private const val DEFAULT_CACHE_AGE_HOURS = 1
        private const val MAX_CACHE_AGE_HOURS = 24
        private const val DEFAULT_PAGE_SIZE = 20
    }
    
    // CoroutineScope for background operations
    private val strategyScope = CoroutineScope(SupervisorJob())
    
    // SharedFlow to emit fresh data updates to UI
    private val _freshDataUpdates = MutableSharedFlow<FreshDataUpdate>()
    val freshDataUpdates: SharedFlow<FreshDataUpdate> = _freshDataUpdates
    
    /**
     * Main method to get paged news with smart caching strategy
     */
    suspend fun getPagedNews(
        query: String,
        page: Int,
        pageSize: Int,
        networkCall: suspend () -> List<Article>
    ): Result<List<Article>> {
        return try {
            if (page == 1) {
                // 🎯 PAGE 1: Use hybrid approach with local caching
                return handlePage1WithCaching(query, pageSize, networkCall)
            } else {
                // 📄 PAGE 2+: Direct network call, no caching
                return handlePageBeyond1(query, page, pageSize, networkCall)
            }
        } catch (e: Exception) {
            Log.e(TAG, "Error in getPagedNews: ${e.message}", e)
            return Result.failure(e)
        }
    }
    
    /**
     * Handle page 1 with smart caching and background refresh
     */
    private suspend fun handlePage1WithCaching(
        query: String,
        pageSize: Int,
        networkCall: suspend () -> List<Article>
    ): Result<List<Article>> {
        // STEP 1: Check local DB for page 1 data
        val localPage1Data = getLocalPage1Data(query, pageSize)
        
        if (localPage1Data.isNotEmpty()) {
            // STEP 2: Return local data with bookmark state (FAST!)
            Log.d(TAG, "Page 1 cache hit for query: $query, returning ${localPage1Data.size} articles")
            
            // Check bookmark state for each article
            val articlesWithBookmarkState = localPage1Data.map { article ->
                val isBookmarked = try {
                    isBookmarkedUseCase(article.id)
                } catch (e: Exception) {
                    false
                }
                article.copy(isBookmarked = isBookmarked)
            }
            
            val result = Result.success(articlesWithBookmarkState)
            
            // STEP 3: Launch background refresh for page 1 only
            strategyScope.launch { 
                refreshPage1WithUIUpdates(query, pageSize, networkCall) 
            }
            
            return result
        }
        
        // STEP 4: No local data, fetch from network and cache
        Log.d(TAG, "Page 1 cache miss for query: $query, fetching from network")
        val networkArticles = networkCall()
        
        // Check bookmark state for network articles
        val networkArticlesWithBookmarks = networkArticles.map { article ->
            val isBookmarked = try {
                isBookmarkedUseCase(article.id)
            } catch (e: Exception) {
                false
            }
            article.copy(isBookmarked = isBookmarked)
        }
        
        savePage1ToLocal(query, networkArticles)
        return Result.success(networkArticlesWithBookmarks)
    }
    
    /**
     * Handle pages beyond page 1 with direct network calls
     */
    private suspend fun handlePageBeyond1(
        query: String,
        page: Int,
        pageSize: Int,
        networkCall: suspend () -> List<Article>
    ): Result<List<Article>> {
        // 📄 PAGE 2+: Direct network call, no caching
        Log.d(TAG, "Page $page requested for query: $query, direct network call")
        return try {
            val networkArticles = networkCall()
            
            // Check bookmark state for page 2+ articles
            val articlesWithBookmarks = networkArticles.map { article ->
                val isBookmarked = try {
                    isBookmarkedUseCase(article.id)
                } catch (e: Exception) {
                    false
                }
                article.copy(isBookmarked = isBookmarked)
            }
            
            // ❌ NO SAVING TO LOCAL DB for pages > 1
            Result.success(articlesWithBookmarks)
        } catch (e: Exception) {
            Log.e(TAG, "Network call failed for page $page: ${e.message}", e)
            Result.failure(e)
        }
    }
    
    /**
     * Background refresh for page 1 with UI updates
     */
    private suspend fun refreshPage1WithUIUpdates(
        query: String,
        pageSize: Int,
        networkCall: suspend () -> List<Article>
    ) {
        try {
            Log.d(TAG, "Starting background refresh for page 1, query: $query")
            
            // STEP 1: Get fresh page 1 data from network
            val freshData = networkCall()
            Log.d(TAG, "Received ${freshData.size} fresh articles from network")
            
            // STEP 2: Analyze data changes for page 1
            val dataAnalysis = analyzePage1DataChanges(query, pageSize, freshData)
            Log.d(TAG, "Data analysis: ${dataAnalysis.getChangeSummary()}")
            
            // STEP 3: Update local database (page 1 only)
            updatePage1LocalDatabase(query, freshData, dataAnalysis)
            
            // STEP 4: Emit update to UI with change information
            if (dataAnalysis.hasChanges()) {
                _freshDataUpdates.emit(
                    FreshDataUpdate(
                        query = query,
                        page = 1, // Always page 1 for caching
                        freshData = freshData,
                        changes = dataAnalysis
                    )
                )
                Log.d(TAG, "Emitted fresh data update to UI")
            } else {
                Log.d(TAG, "No changes detected, skipping UI update")
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "Background refresh failed: ${e.message}", e)
            // Background refresh failed, that's okay
            // User still has local data to work with
        }
    }
    
    /**
     * Analyze changes between local and network data for page 1
     */
    private suspend fun analyzePage1DataChanges(
        query: String,
        pageSize: Int,
        freshData: List<Article>
    ): DataChangeAnalysis {
        val existingPage1Data = getLocalPage1Data(query, pageSize)
        
        val newArticles = freshData.filter { fresh ->
            existingPage1Data.none { existing -> existing.id == fresh.id }
        }
        
        val updatedArticles = freshData.filter { fresh ->
            existingPage1Data.any { existing -> 
                existing.id == fresh.id && existing != fresh
            }
        }
        
        val removedArticles = existingPage1Data.filter { existing ->
            freshData.none { fresh -> fresh.id == existing.id }
        }
        
        val unchangedArticles = freshData.filter { fresh ->
            existingPage1Data.any { existing -> existing == fresh }
        }
        
        return DataChangeAnalysis(
            totalArticles = freshData.size,
            newArticles = newArticles,
            updatedArticles = updatedArticles,
            removedArticles = removedArticles,
            unchangedArticles = unchangedArticles
        )
    }
    
    /**
     * Update local database with fresh page 1 data
     */
    private suspend fun updatePage1LocalDatabase(
        query: String,
        freshData: List<Article>,
        dataAnalysis: DataChangeAnalysis
    ) {
        try {
            Log.d(TAG, "Updating local database for query: $query")
            
            // 🎯 ONLY UPDATE PAGE 1 DATA in local DB
            // Clear existing page 1 data for this query
            articleDao.deleteArticlesByQuery(query)
            Log.d(TAG, "Cleared existing cache for query: $query")
            
            // Insert fresh page 1 data
            articleDao.insertArticles(freshData.toEntityList(query))
            Log.d(TAG, "Inserted ${freshData.size} fresh articles for query: $query")
            
            // Log the changes for debugging
            logPage1DataChanges(query, dataAnalysis)
            
        } catch (e: Exception) {
            Log.e(TAG, "Failed to update local database: ${e.message}", e)
            throw e
        }
    }
    
    /**
     * Get page 1 data from local database
     */
    private suspend fun getLocalPage1Data(query: String, pageSize: Int): List<Article> {
        return try {
            // 🎯 ONLY GET PAGE 1 DATA from local DB
            val entities = articleDao.getArticlesByQueryWithLimit(query, pageSize).first()
            entities.toDomainList()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to get local page 1 data: ${e.message}", e)
            emptyList()
        }
    }
    
    /**
     * Save page 1 data to local database
     */
    private suspend fun savePage1ToLocal(query: String, articles: List<Article>) {
        try {
            // 🎯 ONLY SAVE PAGE 1 DATA to local DB
            Log.d(TAG, "Saving ${articles.size} articles to local DB for query: $query")
            articleDao.insertArticles(articles.toEntityList(query))
        } catch (e: Exception) {
            Log.e(TAG, "Failed to save page 1 data to local DB: ${e.message}", e)
            throw e
        }
    }
    
    /**
     * Log data changes for debugging
     */
    private fun logPage1DataChanges(query: String, analysis: DataChangeAnalysis) {
        Log.d(TAG, """
            Page 1 Data Changes for query '$query':
            - Total: ${analysis.totalArticles}
            - New: ${analysis.newArticles.size}
            - Updated: ${analysis.updatedArticles.size}
            - Removed: ${analysis.removedArticles.size}
            - Unchanged: ${analysis.unchangedArticles.size}
        """.trimIndent())
    }
    
    /**
     * Check if page 1 data is fresh (for manual refresh decisions)
     */
    suspend fun isPage1DataFresh(query: String, maxAgeHours: Int = DEFAULT_CACHE_AGE_HOURS): Boolean {
        val lastSync = articleDao.getLastSyncTime(query) ?: return false
        val currentTime = System.currentTimeMillis()
        val maxAgeMillis = maxAgeHours * 60 * 60 * 1000L
        
        return (currentTime - lastSync) < maxAgeMillis
    }
    
    /**
     * Get cache statistics for monitoring
     */
    suspend fun getCacheStats(): CacheStats {
        return try {
            val totalCount = articleDao.getTotalArticleCount()
            val queries = articleDao.getAllQueries().first()
            CacheStats(
                totalArticles = totalCount,
                uniqueQueries = queries.size,
                queries = queries
            )
        } catch (e: Exception) {
            Log.e(TAG, "Failed to get cache stats: ${e.message}", e)
            CacheStats(0, 0, emptyList())
        }
    }
    
    /**
     * Clear old cache based on age
     */
    suspend fun clearOldCache(maxAgeHours: Int = MAX_CACHE_AGE_HOURS) {
        try {
            val cutoffTime = System.currentTimeMillis() - (maxAgeHours * 60 * 60 * 1000L)
            val deletedCount = articleDao.deleteOldArticles(cutoffTime)
            Log.d(TAG, "Cleared $deletedCount old articles from cache")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear old cache: ${e.message}", e)
        }
    }
    
    /**
     * Clear all cache for a specific query
     */
    suspend fun clearQueryCache(query: String) {
        try {
            articleDao.deleteArticlesByQuery(query)
            Log.d(TAG, "Cleared cache for query: $query")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear cache for query $query: ${e.message}", e)
        }
    }
    
    /**
     * Clear all cache
     */
    suspend fun clearAllCache() {
        try {
            articleDao.deleteAllArticles()
            Log.d(TAG, "Cleared all cache")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to clear all cache: ${e.message}", e)
        }
    }
    
    /**
     * Cache statistics for monitoring
     */
    data class CacheStats(
        val totalArticles: Int,
        val uniqueQueries: Int,
        val queries: List<String>
    )
}
