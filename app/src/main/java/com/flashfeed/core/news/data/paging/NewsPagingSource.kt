package com.flashfeed.core.news.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.data.strategy.HybridNewsStrategy
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.data.mapper.toDomain
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.launch

class NewsPagingSource(
    private val newsApiService: NewsApiService,
    private val hybridNewsStrategy: HybridNewsStrategy,
    private val query: String
) : PagingSource<Int, Article>() {

    // �� CoroutineScope for background operations
    private val backgroundScope = CoroutineScope(Dispatchers.IO)

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        val page = params.key ?: 1
        val pageSize = params.loadSize

        return try {
            // 🎯 Use HybridNewsStrategy for smart data loading
            val result = hybridNewsStrategy.getPagedNews(
                query = query,
                page = page,
                pageSize = pageSize,
                networkCall = {
                    // Network call for the specific page
                    val response = newsApiService.getNews(
                        query = query,
                        page = page,
                        pageSize = pageSize
                    )

                    response.articles.map { articleDto ->
                        articleDto.toDomain()
                    }
                }
            )

            if (result.isSuccess) {
                val articles = result.getOrNull() ?: emptyList()

                // �� For page 1, set up fresh data listener
                if (page == 1) {
                    setupFreshDataListener()
                }

                LoadResult.Page(
                    data = articles,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (articles.size < pageSize) null else page + 1
                )
            } else {
                // Strategy failed, fallback to direct network call
                val fallbackResponse = newsApiService.getNews(
                    query = query,
                    page = page,
                    pageSize = pageSize
                )

                val fallbackArticles = fallbackResponse.articles.map { articleDto ->
                    articleDto.toDomain()
                }

                LoadResult.Page(
                    data = fallbackArticles,
                    prevKey = if (page == 1) null else page - 1,
                    nextKey = if (fallbackArticles.size < pageSize) null else page + 1
                )
            }

        } catch (e: Exception) {
            // 🎯 If network fails, try to get cached data (page 1 only)
            if (page == 1) {
                try {
                    // Try to get cached page 1 data
                    val cachedResult = hybridNewsStrategy.getPagedNews(
                        query = query,
                        page = 1,
                        pageSize = pageSize,
                        networkCall = { emptyList() } // Force local-only access
                    )

                    if (cachedResult.isSuccess) {
                        val cachedArticles = cachedResult.getOrNull() ?: emptyList()
                        if (cachedArticles.isNotEmpty()) {
                            // 🆕 Set up fresh data listener even for cached data
                            setupFreshDataListener()

                            LoadResult.Page(
                                data = cachedArticles,
                                prevKey = null,
                                nextKey = null // No more pages available from cache
                            )
                        } else {
                            LoadResult.Error(e)
                        }
                    } else {
                        LoadResult.Error(e)
                    }
                } catch (cacheException: Exception) {
                    LoadResult.Error(e)
                }
            } else {
                // For pages > 1, just return the network error
                LoadResult.Error(e)
            }
        }
    }

    /**
     * 🆕 Set up listener for fresh data updates from the strategy
     * This will automatically refresh the UI when fresh data arrives
     */
    private fun setupFreshDataListener() {
        backgroundScope.launch {
            try {
                hybridNewsStrategy.freshDataUpdates
                    .filter { it.query == query && it.page == 1 }
                    .collect { update ->
                        // �� Fresh data arrived! Trigger paging refresh
                        // This will cause the UI to automatically update with new data
                        invalidate()
                    }
            } catch (e: Exception) {
                // Ignore listener errors - don't crash the paging system
            }
        }
    }
}