package com.flashfeed.core.news.data.repository

import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.domain.repository.NewsRepository
import com.flashfeed.core.news.data.mapper.toDomain
import com.flashfeed.core.news.domain.model.Article
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val apiService: NewsApiService
) : NewsRepository {
    
    override suspend fun getNews(query: String): Result<List<Article>> {
        return try {
            val response = apiService.getNews(query)
            Result.success(response.articles.map { it.toDomain() })
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
