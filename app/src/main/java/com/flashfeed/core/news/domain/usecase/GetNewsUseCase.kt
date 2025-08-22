package com.flashfeed.core.news.domain.usecase

import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.repository.NewsRepository
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(query: String): Result<List<Article>> {
        return repository.getNews(query)
    }
}
