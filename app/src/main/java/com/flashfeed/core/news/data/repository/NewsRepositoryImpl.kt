package com.flashfeed.core.news.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.flashfeed.core.news.data.paging.NewsPagingSource
import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.domain.repository.NewsRepository
import com.flashfeed.core.news.data.mapper.toDomain
import com.flashfeed.core.news.domain.model.Article
import kotlinx.coroutines.flow.Flow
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

    override fun getPagedNews(query: String): Flow<PagingData<Article>> {
        return Pager(
            config = PagingConfig(
                initialLoadSize = 20,
                pageSize = 20,
                enablePlaceholders = false,
                prefetchDistance = 5
            ),
            pagingSourceFactory = {
                NewsPagingSource(apiService, query)
            }
        ).flow
    }
}
