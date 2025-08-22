package com.flashfeed.features.home.domain.usecase

import com.flashfeed.core.data.model.NewsApiResponse
import com.flashfeed.core.domain.usecase.GetNewsUseCase
import javax.inject.Inject

class GetHomeNewsUseCase @Inject constructor(
    private val getNewsUseCase: GetNewsUseCase
) {
    suspend operator fun invoke(): Result<NewsApiResponse> {
        // Home-specific business logic: always fetch bitcoin news
        return getNewsUseCase("bitcoin")
    }
}
