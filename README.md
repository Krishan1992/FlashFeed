# FlashFeed

A modern Android news application built with **Clean Architecture**, **Jetpack Compose**, and **MVVM** pattern. The app fetches news from the News API and displays them in a beautiful, responsive interface.

## 🏗️ Architecture Overview

FlashFeed follows **Clean Architecture** principles with a **single module structure** and **feature-based organization**. The architecture is designed to be scalable, maintainable, and testable.

### Architecture Layers

```
┌─────────────────────────────────────────────────────────────┐
│                    Presentation Layer                       │
│  (UI Components, ViewModels, State Management)            │
├─────────────────────────────────────────────────────────────┤
│                     Domain Layer                           │
│  (Use Cases, Repository Interfaces, Business Logic)       │
├─────────────────────────────────────────────────────────────┤
│                      Data Layer                            │
│  (Repository Implementations, API Services, Data Models)  │
├─────────────────────────────────────────────────────────────┤
│                    Core Infrastructure                     │
│  (Shared Components, DI, Network, Common Utils)           │
└─────────────────────────────────────────────────────────────┘
```

## 📁 Project Structure

```
FlashFeed/
├── app/
│   └── src/main/java/com/flashfeed/
│       ├── core/                           # 🎯 Shared Components
│       │   ├── data/
│       │   │   ├── model/                  # Shared API response models
│       │   │   │   ├── NewsApiResponse.kt
│       │   │   │   ├── Article.kt
│       │   │   │   └── Source.kt
│       │   │   ├── remote/                 # Shared API services
│       │   │   │   ├── NewsApiService.kt
│       │   │   │   └── RemoteDataModule.kt
│       │   │   └── repository/             # Shared repository implementations
│       │   │       └── NewsRepositoryImpl.kt
│       │   ├── domain/
│       │   │   ├── model/                  # Shared domain models
│       │   │   ├── repository/             # Shared repository interfaces
│       │   │   │   └── NewsRepository.kt
│       │   │   └── usecase/                # Shared use cases
│       │   │       └── GetNewsUseCase.kt
│       │   ├── di/                         # Shared dependency injection
│       │   │   └── CoreModule.kt
│       │   └── presentation/
│       │       ├── components/             # Shared UI components
│       │       │   └── AppToolbar.kt
│       │       ├── theme/                  # Shared theming
│       │       │   ├── Color.kt
│       │       │   ├── Theme.kt
│       │       │   ├── Type.kt
│       │       │   └── TypographyExtensions.kt
│       │       └── MainScreen.kt
│       ├── features/                       # 🚀 Feature Modules
│       │   ├── home/                       # Home Feature
│       │   │   ├── data/
│       │   │   ├── domain/
│       │   │   │   └── usecase/
│       │   │   │       └── GetHomeNewsUseCase.kt
│       │   │   └── presentation/
│       │   │       ├── HomeScreen.kt
│       │   │       ├── HomeViewModel.kt
│       │   │       └── navigation/
│       │   │           └── HomeNavigation.kt
│       │   ├── search/                     # Search Feature
│       │   │   ├── data/
│       │   │   ├── domain/
│       │   │   │   └── usecase/
│       │   │   │       └── GetSearchNewsUseCase.kt
│       │   │   └── presentation/
│       │   │       ├── SearchScreen.kt
│       │   │       ├── SearchViewModel.kt
│       │   │       └── navigation/
│       │   │           └── SearchNavigation.kt
│       │   ├── categories/                 # Categories Feature
│       │   │   ├── data/
│       │   │   ├── domain/
│       │   │   │   └── usecase/
│       │   │   │       └── GetCategoryNewsUseCase.kt
│       │   │   └── presentation/
│       │   │       ├── CategoryScreen.kt
│       │   │       ├── CategoryViewModel.kt
│       │   │       └── navigation/
│       │   │           └── CategoryNavigation.kt
│       │   └── bookmarks/                  # Bookmarks Feature
│       │       ├── data/
│       │       ├── domain/
│       │       │   └── usecase/
│       │       │       └── GetBookmarkNewsUseCase.kt
│       │       └── presentation/
│       │           ├── BookmarkScreen.kt
│       │           └── navigation/
│       │               └── BookmarkNavigation.kt
│       ├── navigation/                     # 🧭 Navigation Components
│       │   ├── BottomNavigation.kt
│       │   └── NavGraph.kt
│       ├── FlashFeedApplication.kt         # Application Class
│       └── MainActivity.kt                 # Main Activity
```

## 🔧 Key Components

### Core Layer (Shared Infrastructure)

#### **Data Models**
- `NewsApiResponse`: Main API response wrapper
- `Article`: News article data structure
- `Source`: News source information

#### **API Service**
- `NewsApiService`: Retrofit interface for News API
- Base URL: `https://newsapi.org/`
- Endpoint: `v2/everything`

#### **Repository Pattern**
- `NewsRepository`: Interface defining news operations
- `NewsRepositoryImpl`: Implementation using News API

#### **Use Cases**
- `GetNewsUseCase`: Core use case for fetching news by query

#### **Dependency Injection**
- `CoreModule`: Provides shared dependencies
- `RemoteDataModule`: Provides network-related dependencies

### Feature Modules

#### **Home Module**
- **Use Case**: `GetHomeNewsUseCase` - Always fetches "bitcoin" news
- **ViewModel**: `HomeViewModel` - Manages home screen state
- **Screen**: `HomeScreen` - Displays news feed with beautiful cards

#### **Search Module**
- **Use Case**: `GetSearchNewsUseCase` - Handles user queries with validation
- **Business Logic**: Validates queries (minimum 2 characters), trims whitespace
- **ViewModel**: `SearchViewModel` - Manages search functionality

#### **Categories Module**
- **Use Case**: `GetCategoryNewsUseCase` - Maps categories to search queries
- **Supported Categories**: Technology, Business, Politics, Sports, Entertainment, Health, Science
- **ViewModel**: `CategoryViewModel` - Manages category-specific news

#### **Bookmarks Module**
- **Use Case**: `GetBookmarkNewsUseCase` - Could fetch fresh data for bookmarked articles
- **Future Implementation**: Local storage, bookmark management

## 🚀 Features

### **News Display**
- Beautiful card-based layout
- Article images, titles, descriptions
- Author information and publication dates
- Responsive design with Material 3

### **State Management**
- Loading states with progress indicators
- Error handling with retry functionality
- Smooth data updates using StateFlow

### **Navigation**
- Bottom navigation with 4 main sections
- Feature-based navigation graphs
- Proper back stack management

## 🛠️ Technology Stack

### **UI & Framework**
- **Jetpack Compose**: Modern declarative UI toolkit
- **Material 3**: Latest Material Design components
- **Compose Navigation**: Type-safe navigation

### **Architecture & Patterns**
- **Clean Architecture**: Separation of concerns
- **MVVM**: Model-View-ViewModel pattern
- **Repository Pattern**: Data access abstraction
- **Use Case Pattern**: Business logic encapsulation

### **Networking**
- **Retrofit**: HTTP client for API calls
- **OkHttp**: HTTP client with interceptors
- **Gson**: JSON serialization/deserialization

### **Dependency Injection**
- **Hilt**: Android dependency injection library
- **Dagger**: Core DI framework

### **Asynchronous Programming**
- **Kotlin Coroutines**: Asynchronous programming
- **StateFlow**: Reactive state management
- **ViewModelScope**: Coroutine scope management

### **Image Loading**
- **Coil**: Efficient image loading for Compose

## 📱 API Integration

### **News API**
- **Base URL**: `https://newsapi.org/`
- **Endpoint**: `v2/everything`
- **Query Parameter**: Search term (e.g., "bitcoin", "technology")
- **API Key**: Configured in `NewsApiService`

### **Response Structure**
```json
{
  "status": "ok",
  "totalResults": 37,
  "articles": [
    {
      "source": { "id": null, "name": "Source Name" },
      "author": "Author Name",
      "title": "Article Title",
      "description": "Article Description",
      "url": "https://article-url.com",
      "urlToImage": "https://image-url.com",
      "publishedAt": "2025-08-21T05:33:37Z",
      "content": "Article content..."
    }
  ]
}
```

## 🔄 Data Flow

```
User Action → ViewModel → Use Case → Repository → API Service
     ↑                                                      ↓
     ← UI Update ← StateFlow ← Result ← Response ← News API
```

### **Example Flow (Home Screen)**
1. **HomeScreen** observes `HomeViewModel.uiState`
2. **HomeViewModel** calls `GetHomeNewsUseCase()`
3. **GetHomeNewsUseCase** calls `GetNewsUseCase("bitcoin")`
4. **GetNewsUseCase** calls `NewsRepository.getNews("bitcoin")`
5. **NewsRepositoryImpl** calls `NewsApiService.getNews("bitcoin")`
6. **NewsApiService** makes HTTP request to News API
7. Response flows back through the chain
8. **HomeViewModel** updates `uiState` with articles
9. **HomeScreen** recomposes with new data

## 🧪 Testing Strategy

### **Unit Tests**
- Use cases with mocked repositories
- ViewModels with mocked use cases
- Repository implementations with mocked API services

### **Integration Tests**
- API service with mock responses
- Repository with real API service

### **UI Tests**
- Compose UI testing
- Navigation testing
- User interaction testing

## 🚀 Getting Started

### **Prerequisites**
- Android Studio Hedgehog or later
- Android SDK 24+
- Kotlin 2.0.21+

### **Setup**
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle files
4. Build and run the project

### **Configuration**
- Ensure internet permission is granted
- API key is configured in `NewsApiService`
- Network security config allows cleartext traffic (if needed)

## 📈 Future Enhancements

### **Planned Features**
- **Offline Support**: Room database for cached articles
- **Push Notifications**: Breaking news alerts
- **Article Sharing**: Social media integration
- **Dark Theme**: User preference support
- **Article Bookmarks**: Local storage and sync

### **Architecture Improvements**
- **Multi-Module Structure**: Convert to feature modules
- **Caching Strategy**: Implement offline-first approach
- **Error Handling**: Comprehensive error management
- **Analytics**: User behavior tracking
- **A/B Testing**: Feature flag implementation

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Follow the existing code style
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 🙏 Acknowledgments

- **News API** for providing news data
- **Jetpack Compose** team for the amazing UI toolkit
- **Android Architecture Components** for architectural guidance
- **Material Design** for design principles and components

---

**FlashFeed** - Your gateway to the latest news, built with modern Android development practices! 🚀📰
