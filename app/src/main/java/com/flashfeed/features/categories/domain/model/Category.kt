package com.flashfeed.features.categories.domain.model

import androidx.compose.ui.graphics.Color

data class Category(
    val id: String,
    val name: String,
    val query: String,
    val emoji: String,
    val description: String,
    val colorHex: String = "#6200EE"
) {
    companion object {
        fun getDefaultCategories(): List<Category> = listOf(
            Category(
                id = "bitcoin",
                name = "Bitcoin",
                query = "bitcoin",
                emoji = "₿",
                description = "Latest Bitcoin and cryptocurrency news",
                colorHex = "#F7931A"
            ),
            Category(
                id = "business",
                name = "Business",
                query = "business",
                emoji = "💼",
                description = "Business, finance, and economy updates",
                colorHex = "#1976D2"
            ),
            Category(
                id = "trump",
                name = "Trump",
                query = "trump",
                emoji = "🇺🇸",
                description = "Trump and politics news",
                colorHex = "#D32F2F"
            ),
            Category(
                id = "india",
                name = "India",
                query = "india",
                emoji = "🇮🇳",
                description = "Latest news from India",
                colorHex = "#FF9933"
            ),
            Category(
                id = "gold",
                name = "Gold",
                query = "gold",
                emoji = "🥇",
                description = "Gold prices and precious metals",
                colorHex = "#FFD700"
            ),
            Category(
                id = "us",
                name = "United States",
                query = "united states",
                emoji = "🗽",
                description = "US news and current affairs",
                colorHex = "#0D47A1"
            ),
            Category(
                id = "war",
                name = "War & Conflict",
                query = "war",
                emoji = "⚔️",
                description = "Global conflicts and warfare",
                colorHex = "#B71C1C"
            ),
            Category(
                id = "technology",
                name = "Technology",
                query = "technology",
                emoji = "💻",
                description = "Tech news and innovations",
                colorHex = "#4CAF50"
            ),
            Category(
                id = "sports",
                name = "Sports",
                query = "sports",
                emoji = "⚽",
                description = "Sports news and highlights",
                colorHex = "#FF5722"
            ),
            Category(
                id = "health",
                name = "Health",
                query = "health",
                emoji = "🏥",
                description = "Health and medical news",
                colorHex = "#E91E63"
            ),
            Category(
                id = "science",
                name = "Science",
                query = "science",
                emoji = "🔬",
                description = "Scientific discoveries and research",
                colorHex = "#9C27B0"
            ),
            Category(
                id = "entertainment",
                name = "Entertainment",
                query = "entertainment",
                emoji = "🎬",
                description = "Movies, music, and celebrities",
                colorHex = "#FF4081"
            )
        )
    }
}

