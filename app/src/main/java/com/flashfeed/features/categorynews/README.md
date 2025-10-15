# Category News Feature

## Overview
The Category News feature displays news articles based on a selected category. It follows the same architecture pattern as the HomeScreen and reuses common components from the `core.news` module.

## Architecture

### Structure
```
categorynews/
├── presentation/
│   ├── CategoryNewsScreen.kt      # Main composable screen
│   ├── CategoryNewsViewModel.kt   # ViewModel with business logic
│   ├── state/
│   │   └── CategoryNewsUiState.kt # UI state data class
│   ├── components/                # Reuses NewsCard from home feature
│   └── navigation/
│       └── CategoryNewsNavigation.kt # Navigation setup
```

### Key Components

#### 1. CategoryNewsScreen
- Displays paginated news articles for a specific category
- Uses `LazyColumn` with Paging3 for efficient scrolling
- Reuses `NewsCard` component from home feature
- Supports bookmark functionality
- Shows loading, error, and empty states

#### 2. CategoryNewsViewModel
- Manages UI state and business logic
- Uses `GetNewsUseCase` from core.news to fetch articles
- Implements Paging3 for pagination
- Handles bookmark state management
- Listens to bookmark changes from other screens via `BookmarkStateManager`

#### 3. CategoryNewsUiState
- Tracks loading states (initial, refreshing, appending)
- Manages error states
- Contains computed properties for UI state rendering

## Usage

### Navigation
To navigate to the Category News screen from anywhere in the app:

```kotlin
import com.flashfeed.features.categorynews.presentation.navigation.navigateToCategoryNews

// In your composable or navigation setup
navController.navigateToCategoryNews(
    categoryName = "Technology",
    categoryQuery = "technology"
)
```

### Integration Example
From the Category Screen, when a user clicks on a category:

```kotlin
CategoryCard(
    category = category,
    onClick = {
        navController.navigateToCategoryNews(
            categoryName = category.name,
            categoryQuery = category.query
        )
    }
)
```

### NavGraph Setup ✅ (Already Configured)
The category news screen is already integrated in the main navigation graph:

Location: `app/src/main/java/com/flashfeed/navigation/NavGraph.kt`

```kotlin
import com.flashfeed.features.categorynews.presentation.navigation.categoryNewsScreen

NavHost(navController = navController, startDestination = "home") {
    // Other routes...
    
    categoryNewsScreen(
        onBackClick = { navController.popBackStack() }
    )
}
```

The CategoryScreen automatically navigates to CategoryNewsScreen when a category card is clicked.

## Dependencies

### From Core Module
- `GetNewsUseCase` - Fetches paginated news articles
- `Article` model - Domain model for news articles
- `NewsCard` component - Reusable card for displaying articles

### From Bookmarks Feature
- `AddBookmarkUseCase` - Adds article to bookmarks
- `RemoveBookmarkUseCase` - Removes article from bookmarks
- `BookmarkStateManager` - Manages bookmark state across screens

### External Libraries
- Hilt - Dependency injection
- Paging3 - Pagination support
- Jetpack Compose - UI framework

## Features

1. **Pagination**: Automatically loads more articles as user scrolls
2. **Bookmark Support**: Toggle bookmark state with real-time updates
3. **Error Handling**: Graceful error states with retry functionality
4. **Loading States**: Shows appropriate loading indicators
5. **Debug Logging**: Tracks recompositions for performance monitoring
6. **Shared State**: Bookmark changes reflect across all screens

## Example Flow

1. User navigates from Category Screen with selected category
2. `CategoryNewsViewModel.setCategory()` is called with the category query
3. ViewModel fetches paginated news using `GetNewsUseCase`
4. Articles are displayed in a `LazyColumn`
5. User can bookmark/unbookmark articles
6. Bookmark state is synchronized across all screens via `BookmarkStateManager`

## Testing
To test the feature, you can use any of the predefined categories from `Category.kt`:
- Bitcoin
- Business
- Technology
- Sports
- Health
- Science
- Entertainment
- etc.

## Future Enhancements
- Pull-to-refresh support
- Article detail view
- Share functionality
- Filter and sort options
- Offline support indication

