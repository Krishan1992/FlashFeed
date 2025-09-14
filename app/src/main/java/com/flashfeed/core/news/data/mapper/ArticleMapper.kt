package com.flashfeed.core.news.data.mapper

import com.flashfeed.core.news.data.model.Article as DataArticle
import com.flashfeed.core.news.domain.model.Article as DomainArticle
import java.text.SimpleDateFormat
import java.util.*

fun DataArticle.toDomain(): DomainArticle {
    return DomainArticle(
        id = url.hashCode().toString(), // Generate unique ID from URL
        title = title,
        description = description,
        content = content,
        author = author,
        sourceName = source.name,
        url = url,
        imageUrl = urlToImage,
        publishedAt = publishedAt,
        formattedDate = formatDate(publishedAt),
        isBookmarked = false // Default to false, will be updated by repository
    )
}

private fun formatDate(dateString: String): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        val outputFormat = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        val date = inputFormat.parse(dateString)
        outputFormat.format(date ?: Date())
    } catch (e: Exception) {
        dateString
    }
}