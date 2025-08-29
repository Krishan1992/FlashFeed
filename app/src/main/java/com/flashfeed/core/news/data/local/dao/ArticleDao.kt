package com.flashfeed.core.news.data.local.dao

import androidx.room.*
import com.flashfeed.core.news.data.local.entity.ArticleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    
    // 🎯 PAGE 1 CACHING: Insert articles with REPLACE strategy
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<ArticleEntity>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: ArticleEntity)
    
    // 🎯 PAGE 1 CACHING: Get all articles for a query (for analysis and management)
    @Query("SELECT * FROM articles WHERE query = :query ORDER BY publishedAt DESC")
    fun getArticlesByQuery(query: String): Flow<List<ArticleEntity>>
    
    // 🎯 PAGE 1 CACHING: Get articles with limit (for page 1 display)
    @Query("SELECT * FROM articles WHERE query = :query ORDER BY publishedAt DESC LIMIT :limit")
    fun getArticlesByQueryWithLimit(query: String, limit: Int): Flow<List<ArticleEntity>>
    
    // 🎯 PAGE 1 CACHING: Count articles for a specific query
    @Query("SELECT COUNT(*) FROM articles WHERE query = :query")
    suspend fun getArticleCountByQuery(query: String): Int
    
    // 🎯 PAGE 1 CACHING: Get total count across all queries
    @Query("SELECT COUNT(*) FROM articles")
    suspend fun getTotalArticleCount(): Int
    
    // 🎯 PAGE 1 CACHING: Check if specific article exists
    @Query("SELECT EXISTS(SELECT 1 FROM articles WHERE url = :url)")
    suspend fun isArticleExists(url: String): Boolean
    
    // 🎯 PAGE 1 CACHING: Delete all articles for a specific query (clear page 1 cache)
    @Query("DELETE FROM articles WHERE query = :query")
    suspend fun deleteArticlesByQuery(query: String)
    
    // 🎯 PAGE 1 CACHING: Delete old articles based on timestamp (cache cleanup)
    @Query("DELETE FROM articles WHERE timestamp < :timestamp")
    suspend fun deleteOldArticles(timestamp: Long)
    
    // 🎯 PAGE 1 CACHING: Delete all articles (clear all cache)
    @Query("DELETE FROM articles")
    suspend fun deleteAllArticles()
    
    // 🎯 PAGE 1 CACHING: Get all unique queries (for cache management)
    @Query("SELECT DISTINCT query FROM articles")
    fun getAllQueries(): Flow<List<String>>
    
    // 🎯 PAGE 1 CACHING: Get last sync time for a query (for freshness checking)
    @Query("SELECT MAX(timestamp) FROM articles WHERE query = :query")
    suspend fun getLastSyncTime(query: String): Long?
    
    // 🎯 PAGE 1 CACHING: Get articles by query with pagination (for future flexibility)
    @Query("SELECT * FROM articles WHERE query = :query ORDER BY publishedAt DESC LIMIT :pageSize OFFSET :offset")
    suspend fun getArticlesByQueryWithPagination(
        query: String, 
        pageSize: Int, 
        offset: Int
    ): List<ArticleEntity>
}
