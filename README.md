# FlashFeed

A modern Android news application built with Clean Architecture principles using Jetpack Compose.

## Project Structure

The project follows a single base module structure with Clean Architecture:

```
app/
├── src/main/java/com/flashfeed/
│   ├── core/                    # Core functionality, DI, utilities
│   │   └── presentation/        # Main presentation layer
│   ├── features/                # Feature modules
│   │   ├── home/               # Home feature
│   │   │   └── presentation/
│   │   │       ├── navigation/ # Home navigation
│   │   │       └── HomeScreen.kt
│   │   ├── categories/         # Categories feature
│   │   │   └── presentation/
│   │   │       ├── navigation/ # Category navigation
│   │   │       └── CategoryScreen.kt
│   │   ├── search/             # Search feature
│   │   │   └── presentation/
│   │   │       ├── navigation/ # Search navigation
│   │   │       └── SearchScreen.kt
│   │   └── bookmarks/          # Bookmarks feature
│   │       └── presentation/
│   │           ├── navigation/ # Bookmark navigation
│   │           └── BookmarkScreen.kt
│   └── navigation/              # Main navigation components
```

## Features

- **Home Tab**: Main feed screen with toolbar
- **Category Tab**: News categories with toolbar
- **Search Tab**: Search functionality with toolbar
- **Bookmark Tab**: Saved articles with toolbar

## Architecture

- **Clean Architecture**: Separation of concerns with data, domain, and presentation layers
- **MVVM**: Model-View-ViewModel pattern
- **Jetpack Compose**: Modern declarative UI toolkit
- **Navigation Compose**: Type-safe navigation
- **Hilt**: Dependency injection
- **Material 3**: Modern Material Design components
- **Custom Toolbar**: Reusable toolbar component across all screens

## Setup

1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Run the application

## Dependencies

- Kotlin 1.9+
- Android Gradle Plugin 8.0+
- Compose BOM 2024.01+
- Navigation Compose
- Hilt for DI
- Material 3
- Room for local database
- Retrofit for network calls

## Navigation

The app uses bottom navigation with 4 main tabs:
- Home (default)
- Category
- Search
- Bookmark

Each tab is implemented as a separate feature module following Clean Architecture principles.

### Navigation Structure

Each feature has its own navigation file located at:
- `features/home/presentation/navigation/HomeNavigation.kt`
- `features/categories/presentation/navigation/CategoryNavigation.kt`
- `features/search/presentation/navigation/SearchNavigation.kt`
- `features/bookmarks/presentation/navigation/BookmarkNavigation.kt`

The main navigation graph (`navigation/NavGraph.kt`) includes all feature navigation graphs, providing a modular and scalable navigation architecture.
