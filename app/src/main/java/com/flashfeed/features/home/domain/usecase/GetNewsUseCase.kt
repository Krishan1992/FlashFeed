package com.flashfeed.features.home.domain.usecase

import com.flashfeed.core.data.model.NewsApiResponse
import com.flashfeed.core.domain.repository.NewsRepository
import javax.inject.Inject

class GetNewsUseCase @Inject constructor(
    private val repository: NewsRepository
) {
    suspend operator fun invoke(query: String): Result<NewsApiResponse> {
        return repository.getNews(query)
    }
}
