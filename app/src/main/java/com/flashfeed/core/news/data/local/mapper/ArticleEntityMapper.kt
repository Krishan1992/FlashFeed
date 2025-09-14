package com.flashfeed.core.news.data.local.mapper

import com.flashfeed.core.news.data.local.entity.ArticleEntity
import com.flashfeed.core.news.domain.model.Article

fun ArticleEntity.toDomain(): Article {
    return Article(
        id = id,
        title = title,
        description = description,
        content = content,
        author = author,
        sourceName = sourceName,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        formattedDate = formattedDate,
        isBookmarked = false // Default to false, will be updated by repository
    )
}

fun Article.toEntity(query: String): ArticleEntity {
    return ArticleEntity(
        id = id,
        title = title,
        description = description,
        content = content,
        author = author,
        sourceName = sourceName,
        url = url,
        imageUrl = imageUrl,
        publishedAt = publishedAt,
        formattedDate = formattedDate,
        query = query
    )
}

fun List<Article>.toEntityList(query: String): List<ArticleEntity> {
    return map { it.toEntity(query) }
}

fun List<ArticleEntity>.toDomainList(): List<Article> {
    return map { it.toDomain() }
}