package com.flashfeed.core.news.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "articles",
    indices = [
        Index(value = ["query"]),
        Index(value = ["publishedAt"]),
        Index(value = ["timestamp"])
    ]
)
data class ArticleEntity(
    @PrimaryKey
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
    val query: String, // To associate articles with search terms
    val timestamp: Long = System.currentTimeMillis() // For cache management
)
