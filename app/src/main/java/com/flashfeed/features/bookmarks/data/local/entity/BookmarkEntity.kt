package com.flashfeed.features.bookmarks.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.Index

@Entity(
    tableName = "bookmarks",
    indices = [
        Index(value = ["articleId"], unique = true),
        Index(value = ["bookmarkedAt"])
    ]
)
data class BookmarkEntity(
    @PrimaryKey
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
    val bookmarkedAt: Long = System.currentTimeMillis()
)
