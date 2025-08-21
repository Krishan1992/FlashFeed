# FlashFeed

A modern Android news application built with Clean Architecture principles using Jetpack Compose.

## Project Structure

The project follows a single base module structure with Clean Architecture:

```
app/
├── src/main/java/com/flashfeed/
│   ├── core/                    # Core functionality, DI, utilities
│   ├── features/                # Feature modules
│   │   ├── home/               # Home feature
│   │   ├── categories/         # Categories feature
│   │   ├── search/             # Search feature
│   │   └── bookmarks/          # Bookmarks feature
│   ├── navigation/              # Navigation components
│   └── presentation/            # Main presentation layer
```

## Features

- **Home Tab**: Main feed screen
- **Category Tab**: News categories
- **Search Tab**: Search functionality
- **Bookmark Tab**: Saved articles

## Architecture

- **Clean Architecture**: Separation of concerns with data, domain, and presentation layers
- **MVVM**: Model-View-ViewModel pattern
- **Jetpack Compose**: Modern declarative UI toolkit
- **Navigation Compose**: Type-safe navigation
- **Hilt**: Dependency injection
- **Material 3**: Modern Material Design components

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
