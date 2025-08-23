# FlashFeed Typography System

A comprehensive typography system for the FlashFeed news application, following Material Design 3 guidelines and providing practical text styles for various use cases.

## Overview

The typography system consists of three main components:
1. **Typography.kt** - Core typography definitions
2. **TypographyExtensions.kt** - Convenient composable functions
3. **TypographyGuide.kt** - Usage examples and best practices

## Typography Scale

### Display Styles
- **displayLarge** (57sp) - Hero headlines, main page titles
- **displayMedium** (45sp) - Large section headers
- **displaySmall** (36sp) - Prominent section headers

### Headline Styles
- **headlineLarge** (32sp) - Article titles, main content headers
- **headlineMedium** (28sp) - Section headers, category titles
- **headlineSmall** (24sp) - Subsection headers, card titles

### Title Styles
- **titleLarge** (22sp) - Card titles, navigation labels
- **titleMedium** (16sp) - Button text, form labels
- **titleSmall** (14sp) - Small headers, metadata labels

### Body Styles
- **bodyLarge** (16sp) - Main content, article body
- **bodyMedium** (14sp) - Secondary content, descriptions
- **bodySmall** (12sp) - Captions, helper text

### Label Styles
- **labelLarge** (14sp) - Button text, form labels
- **labelMedium** (12sp) - Navigation labels, small buttons
- **labelSmall** (11sp) - Captions, metadata

## Usage

### Method 1: Direct Typography Access
```kotlin
import com.flashfeed.core.presentation.theme.MaterialTheme

Text(
    text = "Article Title",
    style = MaterialTheme.typography.headlineLarge
)
```

### Method 2: Extension Functions (Recommended)
```kotlin
import com.flashfeed.core.presentation.theme.HeadlineLargeText

HeadlineLargeText(
    text = "Article Title",
    modifier = Modifier.padding(16.dp)
)
```

### Method 3: Custom Modifications
```kotlin
import com.flashfeed.core.presentation.theme.MaterialTheme
import com.flashfeed.core.presentation.theme.withWeight

Text(
    text = "Bold Article Title",
    style = MaterialTheme.typography.headlineLarge.withWeight(FontWeight.Bold)
)
```

## Common Use Cases

### Article Headlines
```kotlin
HeadlineLargeText(
    text = "Breaking News: Major Development",
    modifier = Modifier.padding(16.dp)
)
```

### Article Content
```kotlin
BodyLargeText(
    text = "Article content goes here...",
    modifier = Modifier.padding(16.dp)
)
```

### Navigation Labels
```kotlin
LabelMediumText(
    text = "Home",
    modifier = Modifier.padding(8.dp)
)
```

### Button Text
```kotlin
LabelLargeText(
    text = "READ MORE",
    modifier = Modifier.padding(16.dp)
)
```

### Metadata
```kotlin
LabelSmallText(
    text = "Published 2 hours ago • Technology",
    modifier = Modifier.padding(4.dp)
)
```

## Best Practices

1. **Hierarchy**: Maintain consistent typography hierarchy throughout the app
2. **Readability**: Use appropriate font sizes for different screen densities
3. **Consistency**: Use the same typography style for similar content types
4. **Accessibility**: Ensure sufficient contrast and readable font sizes
5. **Responsiveness**: Test typography on different screen sizes

## Customization

### Font Family
To use custom fonts, modify the `FontFamily` in the Typography definition:

```kotlin
val Typography = Typography(
    headlineLarge = TextStyle(
        fontFamily = FontFamily.Custom("Roboto"),
        fontWeight = FontWeight.SemiBold,
        fontSize = 32.sp,
        lineHeight = 40.sp,
        letterSpacing = 0.sp
    )
    // ... other styles
)
```

### Font Weights
Use the `withWeight` extension function to modify font weights:

```kotlin
MaterialTheme.typography.headlineLarge.withWeight(FontWeight.Bold)
```

### Custom Styles
Create custom typography styles for specific use cases:

```kotlin
val CustomArticleTitle = TextStyle(
    fontFamily = FontFamily.Default,
    fontWeight = FontWeight.Bold,
    fontSize = 20.sp,
    lineHeight = 28.sp,
    letterSpacing = 0.15.sp
)
```

## Examples

See `TypographyGuide.kt` for comprehensive examples of:
- Article layouts
- Navigation elements
- Form components
- Error states
- Loading states
- Empty states

## Testing

Use `TypographyScalePreview()` composable to preview all typography styles:

```kotlin
TypographyScalePreview()
```

## Migration from Old System

If migrating from a different typography system:

1. Replace direct `TextStyle` definitions with `MaterialTheme.typography.*`
2. Use extension functions for consistent styling
3. Update font sizes to match the new scale
4. Test on different screen sizes and orientations

## Support

For questions or issues with the typography system:
1. Check the examples in `TypographyGuide.kt`
2. Review Material Design 3 typography guidelines
3. Test with the `TypographyScalePreview()` composable
4. Ensure consistent usage across similar components
