package com.flashfeed.core.news.data.strategy

import com.flashfeed.core.news.domain.model.Article

/**
 * Represents a fresh data update from the network
 * Used to notify UI about new/updated data
 */
data class FreshDataUpdate(
    val query: String,
    val page: Int,
    val freshData: List<Article>,
    val changes: DataChangeAnalysis
)

/**
 * Analysis of data changes between local and network data
 * Helps track what changed and update UI accordingly
 */
data class DataChangeAnalysis(
    val totalArticles: Int,
    val newArticles: List<Article>,
    val updatedArticles: List<Article>,
    val removedArticles: List<Article>,
    val unchangedArticles: List<Article>
) {
    /**
     * Check if there are any meaningful changes
     */
    fun hasChanges(): Boolean {
        return newArticles.isNotEmpty() || 
               updatedArticles.isNotEmpty() || 
               removedArticles.isNotEmpty()
    }
    
    /**
     * Get summary of changes for UI display
     */
    fun getChangeSummary(): String {
        return when {
            newArticles.isNotEmpty() && updatedArticles.isNotEmpty() -> 
                "${newArticles.size} new, ${updatedArticles.size} updated"
            newArticles.isNotEmpty() -> 
                "${newArticles.size} new articles"
            updatedArticles.isNotEmpty() -> 
                "${updatedArticles.size} articles updated"
            removedArticles.isNotEmpty() -> 
                "${removedArticles.size} articles removed"
            else -> "No changes"
        }
    }
}

/**
 * Information about data updates for UI display
 */
data class DataUpdateInfo(
    val message: String,
    val changes: DataChangeAnalysis,
    val timestamp: Long,
    val query: String
) {
    /**
     * Check if this update is recent (within last 5 minutes)
     */
    fun isRecent(): Boolean {
        val currentTime = System.currentTimeMillis()
        val fiveMinutesAgo = currentTime - (5 * 60 * 1000L)
        return timestamp > fiveMinutesAgo
    }
}
