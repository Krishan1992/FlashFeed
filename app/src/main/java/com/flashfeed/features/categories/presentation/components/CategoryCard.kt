package com.flashfeed.features.categories.presentation.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.flashfeed.core.common.util.DebugLogger
import com.flashfeed.features.categories.domain.model.Category

@Composable
fun CategoryCard(
    category: Category,
    onCategoryClick: (Category) -> Unit = {}
) {
    DebugLogger.logRecomposition("CategoryCard_Component for: ${category.name}")
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
            .clickable { onCategoryClick(category) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(parseColor(category.colorHex)),
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier.padding(16.dp)
            ) {
                // Emoji icon
                Text(
                    text = category.emoji,
                    fontSize = 48.sp,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                // Category name
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                
                Spacer(modifier = Modifier.height(4.dp))
                
                // Category description
                Text(
                    text = category.description,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color.White.copy(alpha = 0.9f)
                    ),
                    textAlign = TextAlign.Center,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

/**
 * Helper function to parse hex color string to Compose Color
 */
private fun parseColor(colorHex: String): Color {
    return try {
        val hex = colorHex.removePrefix("#")
        val colorInt = hex.toLong(16)
        Color(colorInt or 0xFF000000)
    } catch (e: Exception) {
        Color(0xFF6200EE) // Default material purple
    }
}

@Preview(showBackground = true)
@Composable
fun CategoryCardPreview() {
    val category = Category(
        id = "bitcoin",
        name = "Bitcoin",
        query = "bitcoin",
        emoji = "₿",
        description = "Latest Bitcoin and cryptocurrency news",
        colorHex = "#F7931A"
    )
    
    CategoryCard(category = category)
}

@Preview(showBackground = true)
@Composable
fun CategoryCardBusinessPreview() {
    val category = Category(
        id = "business",
        name = "Business",
        query = "business",
        emoji = "💼",
        description = "Business, finance, and economy updates",
        colorHex = "#1976D2"
    )
    
    CategoryCard(category = category)
}

@Preview(showBackground = true)
@Composable
fun CategoryCardTrumpPreview() {
    val category = Category(
        id = "trump",
        name = "Trump",
        query = "trump",
        emoji = "🇺🇸",
        description = "Trump and politics news",
        colorHex = "#D32F2F"
    )
    
    CategoryCard(category = category)
}

