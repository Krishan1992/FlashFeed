package com.flashfeed.core.news.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.data.mapper.toDomain

class NewsPagingSource(
    private val newsApiService: NewsApiService,
    private val query: String
) : PagingSource<Int, Article>() {

    override fun getRefreshKey(state: PagingState<Int, Article>): Int? {
        return state.anchorPosition?.let { anchorPosition ->
            val anchorPage = state.closestPageToPosition(anchorPosition)
            anchorPage?.prevKey?.plus(1) ?: anchorPage?.nextKey?.minus(1)
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, Article> {
        return try {
            val page = params.key ?: 1
            val pageSize = params.loadSize

            val response = newsApiService.getNews(
                query = query,
                page = page,
                pageSize = pageSize
            )

            val articles = response.articles.map { articleDto ->
                articleDto.toDomain()
            }

            LoadResult.Page(
                data = articles,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (articles.size < pageSize) null else page + 1
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }
}
