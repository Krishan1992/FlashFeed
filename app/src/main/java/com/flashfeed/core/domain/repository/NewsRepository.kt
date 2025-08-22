package com.flashfeed.core.domain.repository

import com.flashfeed.core.data.model.NewsApiResponse

interface NewsRepository {
    suspend fun getNews(query: String): Result<NewsApiResponse>
}
