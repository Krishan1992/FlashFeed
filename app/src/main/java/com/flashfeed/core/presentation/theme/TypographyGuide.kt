package com.flashfeed.core.presentation.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Typography Usage Guide and Examples
 * 
 * This file demonstrates how to use the typography system effectively
 * and provides examples for different use cases in the FlashFeed app.
 */

/**
 * Example: Article Headline
 * Use for main article titles and featured content
 */
@Composable
fun ArticleHeadlineExample() {
    HeadlineLargeText(
        text = "Breaking News: Major Development in Technology Sector",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Section Header
 * Use for category headers, section dividers
 */
@Composable
fun SectionHeaderExample() {
    HeadlineMediumText(
        text = "Technology News",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Article Title
 * Use for article cards, list items
 */
@Composable
fun ArticleTitleExample() {
    TitleLargeText(
        text = "New AI Breakthrough Promises Revolutionary Changes",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Article Summary
 * Use for article descriptions, excerpts
 */
@Composable
fun ArticleSummaryExample() {
    BodyLargeText(
        text = "Scientists have discovered a new artificial intelligence algorithm that could transform how we approach complex problem-solving in various industries.",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Article Body
 * Use for main article content
 */
@Composable
fun ArticleBodyExample() {
    BodyMediumText(
        text = "The research team, led by Dr. Sarah Johnson, spent three years developing this breakthrough technology. Their findings suggest that this new approach could reduce computational complexity by up to 40% while maintaining accuracy levels above 95%.",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Metadata Text
 * Use for timestamps, author names, category labels
 */
@Composable
fun MetadataExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        LabelMediumText(
            text = "By John Smith",
            modifier = Modifier.padding(bottom = 4.dp)
        )
        LabelSmallText(
            text = "Published 2 hours ago • Technology",
            modifier = Modifier.padding(bottom = 4.dp)
        )
        LabelSmallText(
            text = "5 min read"
        )
    }
}

/**
 * Example: Button Text
 * Use for action buttons, navigation elements
 */
@Composable
fun ButtonTextExample() {
    LabelLargeText(
        text = "READ MORE",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Navigation Labels
 * Use for bottom navigation, tab labels
 */
@Composable
fun NavigationLabelExample() {
    LabelMediumText(
        text = "Home",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Form Labels
 * Use for input field labels, form sections
 */
@Composable
fun FormLabelExample() {
    LabelLargeText(
        text = "Email Address",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Caption Text
 * Use for image captions, small helper text
 */
@Composable
fun CaptionExample() {
    BodySmallText(
        text = "Image: The research team working in their laboratory",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Quote Text
 * Use for highlighted quotes, testimonials
 */
@Composable
fun QuoteExample() {
    BodyLargeText(
        text = "\"This discovery represents a fundamental shift in how we think about artificial intelligence.\"",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Card Title
 * Use for news card titles, category headers
 */
@Composable
fun CardTitleExample() {
    TitleMediumText(
        text = "Latest Updates",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Search Results
 * Use for search result titles and snippets
 */
@Composable
fun SearchResultExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        TitleSmallText(
            text = "AI Technology Advances",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        BodySmallText(
            text = "Recent developments in artificial intelligence show promising results...",
            maxLines = 2
        )
    }
}

/**
 * Example: Error Messages
 * Use for error states, validation messages
 */
@Composable
fun ErrorMessageExample() {
    BodyMediumText(
        text = "Unable to load content. Please check your connection and try again.",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Success Messages
 * Use for confirmation messages, success states
 */
@Composable
fun SuccessMessageExample() {
    BodyMediumText(
        text = "Article saved to bookmarks successfully!",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Loading States
 * Use for loading indicators, placeholder text
 */
@Composable
fun LoadingStateExample() {
    BodyMediumText(
        text = "Loading latest news...",
        modifier = Modifier.padding(16.dp)
    )
}

/**
 * Example: Empty State
 * Use for when there's no content to display
 */
@Composable
fun EmptyStateExample() {
    Column(modifier = Modifier.padding(16.dp)) {
        HeadlineSmallText(
            text = "No Articles Found",
            modifier = Modifier.padding(bottom = 8.dp)
        )
        BodyMediumText(
            text = "Try adjusting your search criteria or check back later for new content.",
            modifier = Modifier.padding(bottom = 16.dp)
        )
    }
}

/**
 * Example: Typography Scale Preview
 * Shows all available typography styles
 */
@Composable
fun TypographyScalePreview() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Display Large", style = MaterialTheme.typography.displayLarge)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Display Medium", style = MaterialTheme.typography.displayMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Display Small", style = MaterialTheme.typography.displaySmall)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Headline Large", style = MaterialTheme.typography.headlineLarge)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Headline Medium", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Headline Small", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Title Large", style = MaterialTheme.typography.titleLarge)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Title Medium", style = MaterialTheme.typography.titleMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Title Small", style = MaterialTheme.typography.titleSmall)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Body Large", style = MaterialTheme.typography.bodyLarge)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Body Medium", style = MaterialTheme.typography.bodyMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Body Small", style = MaterialTheme.typography.bodySmall)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Label Large", style = MaterialTheme.typography.labelLarge)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Label Medium", style = MaterialTheme.typography.labelMedium)
        Spacer(modifier = Modifier.height(8.dp))
        
        Text("Label Small", style = MaterialTheme.typography.labelSmall)
    }
}

/**
 * Typography Best Practices:
 * 
 * 1. Use Display styles sparingly - only for hero content and main headlines
 * 2. Headline styles are perfect for section headers and article titles
 * 3. Title styles work well for card titles and navigation elements
 * 4. Body styles are ideal for readable content and descriptions
 * 5. Label styles are perfect for buttons, form fields, and small text
 * 6. Maintain consistent hierarchy - don't mix styles randomly
 * 7. Use maxLines and overflow properties for text that might be too long
 * 8. Consider text alignment for different contexts (left for LTR languages)
 * 9. Use the extension functions for consistent styling across the app
 * 10. Test typography on different screen sizes and orientations
 */
