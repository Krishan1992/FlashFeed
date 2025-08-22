package com.flashfeed.features.home.data.repository

import com.flashfeed.core.data.remote.NewsApiService
import com.flashfeed.core.data.model.NewsApiResponse
import com.flashfeed.core.domain.repository.NewsRepository
import javax.inject.Inject

class NewsRepositoryImpl @Inject constructor(
    private val apiService: NewsApiService
) : NewsRepository {
    
    override suspend fun getNews(query: String): Result<NewsApiResponse> {
        return try {
            val response = apiService.getNews(query)
            Result.success(response)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
