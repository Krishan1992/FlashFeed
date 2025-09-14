package com.flashfeed.core.news.domain.model

data class Article(
    val id: String,
    val title: String,
    val description: String?,
    val content: String?,
    val author: String?,
    val sourceName: String,
    val url: String,
    val imageUrl: String?,
    val publishedAt: String,
    val formattedDate: String,
    val isBookmarked: Boolean = false
)