package com.flashfeed.core.news.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.flashfeed.core.news.data.paging.NewsPagingSource
import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.domain.repository.NewsRepository
import com.flashfeed.core.news.data.mapper.toDomain
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.data.local.dao.ArticleDao
import com.flashfeed.core.news.data.local.mapper.toEntityList
import com.flashfeed.core.news.data.local.mapper.toDomainList
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val apiService: NewsApiService,
    private val articleDao: ArticleDao
) : NewsRepository {
    
    override suspend fun getNews(query: String): Result<List<Article>> {
        return try {
            // Try to get fresh data from network
            val response = apiService.getNews(query)
            val articles = response.articles.map { it.toDomain() }
            
            // Save to local database
            saveNewsToLocal(articles, query)
            
            Result.success(articles)
        } catch (e: Exception) {
            // If network fails, try to get from local database
            val localArticles = getNewsFromLocal(query)
            if (localArticles.isSuccess && localArticles.getOrNull()?.isNotEmpty() == true) {
                localArticles
            } else {
                Result.failure(e)
            }
        }
    }

    override fun getPagedNews(query: String): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                initialLoadSize = 20,
                pageSize = 20,
                enablePlaceholders = false,
                prefetchDistance = 5
            ),
            pagingSourceFactory = {
                NewsPagingSource(apiService, articleDao, query)
            }
        ).flow
    }
    
    override suspend fun getNewsFromLocal(query: String): Result<List<Article>> {
        return try {
            val localArticles = articleDao.getArticlesByQuery(query).first()
            Result.success(localArticles.toDomainList())
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
    
    override suspend fun saveNewsToLocal(articles: List<Article>, query: String) {
        try {
            val articleEntities = articles.toEntityList(query)
            articleDao.insertArticles(articleEntities)
        } catch (e: Exception) {
            // Log error but don't fail the operation
            e.printStackTrace()
        }
    }
    
    override suspend fun clearLocalCache() {
        try {
            articleDao.deleteAllArticles()
        } catch (e: Exception) {
            e.printStackTrace()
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
            articleDao.getLastSyncTime(query)
        } catch (e: Exception) {
            null
        }
    }
    
    override suspend fun isDataFresh(query: String, maxAgeHours: Int): Boolean {
        val lastSync = getLastSyncTime(query) ?: return false
        val currentTime = System.currentTimeMillis()
        val maxAgeMillis = maxAgeHours * 60 * 60 * 1000L
        
        return (currentTime - lastSync) < maxAgeMillis
    }
}
