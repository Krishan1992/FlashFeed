package com.flashfeed.features.home.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.flashfeed.core.data.model.Article
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun NewsCard(article: Article) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Article image
            article.urlToImage?.let { imageUrl ->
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

            // Article metadata
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                article.author?.let { author ->
                    Text(
                        text = "By $author",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                
                article.publishedAt.let { publishedAt ->
                    Text(
                        text = formatDate(publishedAt),
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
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

@Preview(showBackground = true)
@Composable
fun NewsCardPreview() {
    val sampleArticle = Article(
        source = com.flashfeed.core.data.model.Source(id = "tech-crunch", name = "TechCrunch"),
        author = "John Doe",
        title = "Breaking News: Revolutionary AI Technology Changes Everything",
        description = "A groundbreaking artificial intelligence breakthrough has been announced that promises to revolutionize multiple industries. This new technology could transform how we work, live, and interact with machines.",
        url = "https://example.com/article",
        urlToImage = "https://imageio.forbes.com/specials-images/imageserve/68659b91bb13dae22592d671/0x0.jpg?format=jpg&height=400&width=400&fit=bounds",
        publishedAt = "2024-01-15T10:30:00Z",
        content = "The full article content would go here..."
    )
    
    NewsCard(article = sampleArticle)
}
