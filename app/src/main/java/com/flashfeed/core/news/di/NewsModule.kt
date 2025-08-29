package com.flashfeed.core.news.di

import com.flashfeed.core.news.data.repository.NewsRepositoryImpl
import com.flashfeed.core.news.domain.repository.NewsRepository
import com.flashfeed.core.news.data.strategy.OfflineFirstStrategy
import dagger.Binds
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NewsModule {

    @Binds
    abstract fun bindNewsRepository(
        newsRepositoryImpl: NewsRepositoryImpl
    ): NewsRepository

}

@Module
@InstallIn(SingletonComponent::class)
object NewsStrategyModule {
    
    @Provides
    @Singleton
    fun provideOfflineFirstStrategy(
        offlineFirstStrategy: OfflineFirstStrategy
    ): OfflineFirstStrategy = offlineFirstStrategy
}