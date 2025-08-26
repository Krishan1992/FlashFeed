package com.flashfeed.features.home.di

import com.flashfeed.features.home.domain.usecase.GetHomePagedNewsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object HomeModule {

    @Provides
    @Singleton
    fun provideGetHomePagedNewsUseCase(
        newsRepository: com.flashfeed.core.news.domain.repository.NewsRepository
    ): GetHomePagedNewsUseCase = GetHomePagedNewsUseCase(newsRepository)
}
