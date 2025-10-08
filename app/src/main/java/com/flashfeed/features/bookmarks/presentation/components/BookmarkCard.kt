package com.flashfeed.features.bookmarks.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.flashfeed.core.news.domain.model.Article
import com.flashfeed.features.bookmarks.data.mapper.toArticle
import com.flashfeed.features.bookmarks.domain.model.Bookmark

@Composable
fun BookmarkCard(
    bookmark: Bookmark,
    onRemoveClick: (String) -> Unit = {}
) {
    val article = bookmark.toArticle()
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Article image
            bookmark.imageUrl?.let { imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = bookmark.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Article title
            Text(
                text = bookmark.title,
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            
            Spacer(modifier = Modifier.height(8.dp))

            // Article description
            bookmark.description?.let { description ->
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Article metadata and remove button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left side: Author and date
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    bookmark.author?.let { author ->
                        Text(
                            text = "By $author",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    Text(
                        text = bookmark.formattedDate,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    
                    Text(
                        text = "Bookmarked ${formatBookmarkDate(bookmark.bookmarkedAt)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
                
                // Right side: Remove button
                IconButton(
                    onClick = { onRemoveClick(bookmark.articleId) }
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remove bookmark",
                        tint = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}

private fun formatBookmarkDate(timestamp: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timestamp
    
    return when {
        diff < 60_000 -> "just now"
        diff < 3600_000 -> "${diff / 60_000} minutes ago"
        diff < 86400_000 -> "${diff / 3600_000} hours ago"
        else -> "${diff / 86400_000} days ago"
    }
}

@Preview(showBackground = true)
@Composable
fun BookmarkCardPreview() {
    val sampleBookmark = Bookmark(
        articleId = "1",
        title = "Sample Bookmark Title",
        description = "This is a sample bookmark description that shows how the card looks.",
        content = null,
        author = "John Doe",
        sourceName = "Sample News",
        url = "https://example.com",
        imageUrl = null,
        publishedAt = "2024-01-01T00:00:00Z",
        formattedDate = "Jan 1, 2024",
        bookmarkedAt = System.currentTimeMillis() - 3600_000 // 1 hour ago
    )
    
    BookmarkCard(
        bookmark = sampleBookmark,
        onRemoveClick = {}
    )
}
