package com.flashfeed.features.bookmarks.di

import com.flashfeed.features.bookmarks.data.repository.BookmarkRepositoryImpl
import com.flashfeed.features.bookmarks.domain.repository.BookmarkRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class BookmarkModule {

    @Binds
    abstract fun bindBookmarkRepository(
        bookmarkRepositoryImpl: BookmarkRepositoryImpl
    ): BookmarkRepository
}
