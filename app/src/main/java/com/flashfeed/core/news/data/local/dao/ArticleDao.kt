package com.flashfeed.core.news.data.local.dao

import androidx.room.*
import com.flashfeed.core.news.data.local.entity.ArticleEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticles(articles: List<ArticleEntity>)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertArticle(article: ArticleEntity)
    
    @Query("SELECT * FROM articles WHERE query = :query ORDER BY publishedAt DESC")
    fun getArticlesByQuery(query: String): Flow<List<ArticleEntity>>
    
    @Query("SELECT * FROM articles ORDER BY publishedAt DESC")
    fun getAllArticles(): Flow<List<ArticleEntity>>
    
    @Query("SELECT * FROM articles WHERE query = :query ORDER BY publishedAt DESC LIMIT :limit")
    fun getArticlesByQueryWithLimit(query: String, limit: Int): Flow<List<ArticleEntity>>
    
    @Query("SELECT COUNT(*) FROM articles WHERE query = :query")
    suspend fun getArticleCountByQuery(query: String): Int
    
    @Query("SELECT COUNT(*) FROM articles")
    suspend fun getTotalArticleCount(): Int
    
    @Query("SELECT EXISTS(SELECT 1 FROM articles WHERE url = :url)")
    suspend fun isArticleExists(url: String): Boolean
    
    @Query("DELETE FROM articles WHERE query = :query")
    suspend fun deleteArticlesByQuery(query: String)
    
    @Query("DELETE FROM articles WHERE timestamp < :timestamp")
    suspend fun deleteOldArticles(timestamp: Long)
    
    @Query("DELETE FROM articles")
    suspend fun deleteAllArticles()
    
    @Query("SELECT DISTINCT query FROM articles")
    fun getAllQueries(): Flow<List<String>>
    
    @Query("SELECT MAX(timestamp) FROM articles WHERE query = :query")
    suspend fun getLastSyncTime(query: String): Long?
}
