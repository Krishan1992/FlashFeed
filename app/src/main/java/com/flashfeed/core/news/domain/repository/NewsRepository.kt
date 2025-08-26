package com.flashfeed.core.news.domain.repository

import androidx.paging.PagingData
import com.flashfeed.core.news.domain.model.Article
import kotlinx.coroutines.flow.Flow

interface NewsRepository {
    suspend fun getNews(query: String): Result<List<Article>>
    fun getPagedNews(query: String): Flow<PagingData<Article>>
}
