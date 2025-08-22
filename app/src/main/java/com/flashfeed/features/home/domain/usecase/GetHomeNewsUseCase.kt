package com.flashfeed.features.home.domain.usecase

import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.core.news.domain.usecase.GetNewsUseCase
import javax.inject.Inject

class GetHomeNewsUseCase @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase
) {
    suspend operator fun invoke(): Result<List<Article>> {
        // Home-specific business logic: always fetch bitcoin news
        return getNewsUseCase("bitcoin")
    }
}
