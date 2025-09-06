package com.flashfeed.features.bookmarks.domain.model

data class Bookmark(
    val articleId: String,
    val title: String,
    val description: String?,
    val content: String?,
    val author: String?,
    val sourceName: String,
    val url: String,
    val imageUrl: String?,
    val publishedAt: String,
    val formattedDate: String,
    val bookmarkedAt: Long
)
