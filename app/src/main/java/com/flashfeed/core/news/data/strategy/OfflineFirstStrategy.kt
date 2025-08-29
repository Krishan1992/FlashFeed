package com.flashfeed.core.news.data.strategy

import com.flashfeed.core.news.data.local.dao.ArticleDao
import com.flashfeed.core.news.data.local.mapper.toDomainList
import com.flashfeed.core.news.data.local.mapper.toEntityList
import com.flashfeed.core.news.domain.model.Article
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class OfflineFirstStrategy @Inject constructor(
    private val articleDao: ArticleDao
) {
    
    companion object {
        private const val DEFAULT_CACHE_AGE_HOURS = 1
        private const val MAX_CACHE_AGE_HOURS = 24
    }
    
    suspend fun getNewsWithOfflineFallback(
        query: String,
        networkCall: suspend () -> List<Article>
    ): Result<List<Article>> {
        return try {
            // Check if we have fresh local data
            if (isDataFresh(query)) {
                val localArticles = getLocalNews(query)
                if (localArticles.isNotEmpty()) {
                    return Result.success(localArticles)
                }
            }
            
            // Try to get fresh data from network
            val networkArticles = networkCall()
            
            // Save to local database
            saveToLocal(networkArticles, query)
            
            Result.success(networkArticles)
        } catch (e: Exception) {
            // Network failed, try local data
            val localArticles = getLocalNews(query)
            if (localArticles.isNotEmpty()) {
                Result.success(localArticles)
            } else {
                Result.failure(e)
            }
        }
    }
    
    suspend fun isDataFresh(query: String, maxAgeHours: Int = DEFAULT_CACHE_AGE_HOURS): Boolean {
        val lastSync = articleDao.getLastSyncTime(query) ?: return false
        val currentTime = System.currentTimeMillis()
        val maxAgeMillis = maxAgeHours * 60 * 60 * 1000L
        
        return (currentTime - lastSync) < maxAgeMillis
    }
    
    suspend fun getLocalNews(query: String): List<Article> {
        return try {
            articleDao.getArticlesByQuery(query).first().toDomainList()
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    suspend fun saveToLocal(articles: List<Article>, query: String) {
        try {
            if (articles.isNotEmpty()) {
                articleDao.insertArticles(articles.toEntityList(query))
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
    suspend fun clearOldCache(maxAgeHours: Int = MAX_CACHE_AGE_HOURS) {
        try {
            val cutoffTime = System.currentTimeMillis() - (maxAgeHours * 60 * 60 * 1000L)
            articleDao.deleteOldArticles(cutoffTime)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
    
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
            CacheStats(0, 0, emptyList())
        }
    }
    
    data class CacheStats(
        val totalArticles: Int,
        val uniqueQueries: Int,
        val queries: List<String>
    )
}
