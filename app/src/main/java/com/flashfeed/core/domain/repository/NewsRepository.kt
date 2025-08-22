package com.flashfeed.core.domain.repository

import com.flashfeed.core.domain.model.Article

interface NewsRepository {
    suspend fun getNews(query: String): Result<List<Article>>
}
