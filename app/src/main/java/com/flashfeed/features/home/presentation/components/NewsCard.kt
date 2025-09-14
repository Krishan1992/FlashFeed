package com.flashfeed.features.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.flashfeed.core.common.util.DebugLogger
import com.flashfeed.core.news.domain.model.Article

@Composable
fun NewsCard(
    article: Article,
    onBookmarkClick: (Article) -> Unit = {}
) {
    DebugLogger.logRecomposition("NewsCard_Component for:- ${article.title}")
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Article image
            article.imageUrl?.let { imageUrl ->
                AsyncImage(
                    model = imageUrl,
                    contentDescription = article.title,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.height(12.dp))
            }

            // Article title
            Text(
                text = article.title,
                style = MaterialTheme.typography.headlineSmall,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
            
            Spacer(modifier = Modifier.height(8.dp))

            // Article description
            article.description?.let { description ->
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 3,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
            }

            // Article metadata and bookmark button
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Left side: Author and date
                Column(
                    modifier = Modifier.weight(1f)
                ) {
                    article.author?.let { author ->
                        Text(
                            text = "By $author",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    
                    Text(
                        text = article.formattedDate,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                // Right side: Bookmark button
                IconButton(
                    onClick = { onBookmarkClick(article) }
                ) {
                    Icon(
                        imageVector = if (article.isBookmarked) {
                            Icons.Filled.Favorite
                        } else {
                            Icons.Filled.FavoriteBorder
                        },
                        contentDescription = if (article.isBookmarked) {
                            "Remove from bookmarks"
                        } else {
                            "Add to bookmarks"
                        },
                        tint = if (article.isBookmarked) {
                            MaterialTheme.colorScheme.primary
                        } else {
                            MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                }
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun NewsCardPreview() {
    val sampleArticle = Article(
        id = "1",
        title = "Breaking News: Revolutionary AI Technology Changes Everything",
        description = "A groundbreaking artificial intelligence breakthrough has been announced that promises to revolutionize multiple industries. This new technology could transform how we work, live, and interact with machines.",
        content = "The full article content would go here...",
        author = "John Doe",
        sourceName = "TechCrunch",
        url = "https://example.com/article",
        imageUrl = "https://imageio.forbes.com/specials-images/imageserve/68659b91bb13dae22592d671/0x0.jpg?format=jpg&height=400&width=400&fit=bounds",
        publishedAt = "2024-01-15T10:30:00Z",
        formattedDate = "Jan 15, 2024",
        isBookmarked = false
    )
    
    NewsCard(article = sampleArticle)
}

@Preview(showBackground = true)
@Composable
fun NewsCardBookmarkedPreview() {
    val sampleArticle = Article(
        id = "2",
        title = "Bookmarked Article: Future of Technology",
        description = "This is a bookmarked article showing the filled bookmark icon.",
        content = "The full article content would go here...",
        author = "Jane Smith",
        sourceName = "Wired",
        url = "https://example.com/article2",
        imageUrl = "https://imageio.forbes.com/specials-images/imageserve/68659b91bb13dae22592d671/0x0.jpg?format=jpg&height=400&width=400&fit=bounds",
        publishedAt = "2024-01-16T14:20:00Z",
        formattedDate = "Jan 16, 2024",
        isBookmarked = true
    )
    
    NewsCard(article = sampleArticle)
}
