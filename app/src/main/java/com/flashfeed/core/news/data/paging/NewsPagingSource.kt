package com.flashfeed.core.news.data.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.flashfeed.core.news.data.remote.NewsApiService
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.data.mapper.toDomain
import com.flashfeed.core.news.data.local.dao.ArticleDao
import com.flashfeed.core.news.data.local.mapper.toEntityList
import com.flashfeed.core.news.data.local.mapper.toDomainList
import kotlinx.coroutines.flow.first

class NewsPagingSource(
    private val newsApiService: NewsApiService,
    private val articleDao: ArticleDao,
    private val query: String
) : PagingSource<Int, Article>() {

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
            // Try to load from network first
            val response = newsApiService.getNews(
                query = query,
                page = page,
                pageSize = pageSize
            )

            val articles = response.articles.map { articleDto ->
                articleDto.toDomain()
            }

            // Save articles to local database
            if (articles.isNotEmpty()) {
                try {
                    articleDao.insertArticles(articles.toEntityList(query))
                } catch (e: Exception) {
                    // Log error but don't fail the operation
                    e.printStackTrace()
                }
            }

            LoadResult.Page(
                data = articles,
                prevKey = if (page == 1) null else page - 1,
                nextKey = if (articles.size < pageSize) null else page + 1
            )
        } catch (e: Exception) {
            // If network fails, try to load from local database
            try {
                val localArticles = articleDao.getArticlesByQueryWithLimit(query, pageSize).first()
                if (localArticles.isNotEmpty()) {
                    LoadResult.Page(
                        data = localArticles.toDomainList(),
                        prevKey = null,
                        nextKey = null
                    )
                } else {
                    LoadResult.Error(e)
                }
            } catch (localException: Exception) {
                LoadResult.Error(e)
            }
        }
    }
}
