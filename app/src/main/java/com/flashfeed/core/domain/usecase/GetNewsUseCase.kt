package com.flashfeed.core.domain.usecase

import com.flashfeed.core.domain.model.Article
import com.flashfeed.core.domain.repository.NewsRepository
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(query: String): Result<List<Article>> {
        return repository.getNews(query)
    }
}
