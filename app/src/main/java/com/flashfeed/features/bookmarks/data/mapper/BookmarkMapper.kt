package com.flashfeed.features.bookmarks.data.mapper

import com.flashfeed.features.bookmarks.data.local.entity.BookmarkEntity
import com.flashfeed.features.bookmarks.domain.model.Bookmark
import com.flashfeed.core.news.domain.model.Article

// Convert Article to BookmarkEntity
fun Article.toBookmarkEntity(): BookmarkEntity {
    return BookmarkEntity(
        articleId = id,
        title = title,
        description = description,
        content = content,
        author = author,
        sourceName = sourceName,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        formattedDate = formattedDate,
        bookmarkedAt = System.currentTimeMillis()
    )
}

// Convert BookmarkEntity to Bookmark domain model
fun BookmarkEntity.toDomain(): Bookmark {
    return Bookmark(
        articleId = articleId,
        title = title,
        description = description,
        content = content,
        author = author,
        sourceName = sourceName,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        formattedDate = formattedDate,
        bookmarkedAt = bookmarkedAt
    )
}

// Convert Bookmark to Article (for displaying in UI)
fun Bookmark.toArticle(): Article {
    return Article(
        id = articleId,
        title = title,
        description = description,
        content = content,
        author = author,
        sourceName = sourceName,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        formattedDate = formattedDate
    )
}
