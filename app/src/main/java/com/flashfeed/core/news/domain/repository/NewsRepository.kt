package com.flashfeed.core.news.domain.repository

import com.flashfeed.core.news.domain.model.Article

interface NewsRepository {
    suspend fun getNews(query: String): Result<List<Article>>
}
