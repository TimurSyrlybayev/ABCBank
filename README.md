# ABC Bank

Android application with dynamic carousel, search, and statistics. Two UI implementations in separate branches.

## Branches

| Branch | UI Implementation | Documentation |
|--------|------------------|---------------|
| `compose` | Jetpack Compose + Material 3 | [README.compose.md](README.compose.md) |
| `xml` | XML Layouts + Views | [README.xml.md](README.xml.md) |

**Default branch:** `compose`

## Features

- **Image Carousel** - Swipeable image gallery with page indicators
- **Search** - Real-time filtering with debounce (300ms)
- **Statistics** - Character frequency analysis per page
- **Theme Support** - Light/Dark mode (Compose) or custom themes (XML)
- **Clean Architecture** - Domain/Data/Presentation layers with UseCases

## Tech Stack

- **Language:** Kotlin
- **Min SDK:** 24 (Android 7.0)
- **Target SDK:** 36
- **Architecture:** MVVM + Clean Architecture
- **DI:** Manual (no third-party libraries)
- **Async:** Coroutines + StateFlow
- **Build:** Gradle (Kotlin DSL + Version Catalog)

## Quick Start

### Prerequisites

- Android Studio
- JDK 17+
- Android Emulator or physical device (API 24+)

### Clone and Run

```bash
# Clone repository
git clone <your-repo-url>
cd ABCBank

# For Compose version (default)
git checkout compose
./gradlew assembleDebug

# For XML version
git checkout xml
./gradlew assembleDebug
```

Open project in Android Studio and run on emulator/device.

## Project Structure

```
app/
├── data/
│   ├── datasource/     # Mock data source
│   └── repository/     # Repository implementations
├── domain/
│   ├── models/         # Business entities
│   ├── repository/     # Repository interfaces
│   └── usecase/        # Business logic (GetPages, FilterItems, GetStatistics)
└── presentation/
├── main/           # Main screen + ViewModel
├── adapters/       # RecyclerView adapters (XML only)
├── fragments/      # Bottom sheet fragment (XML only)
└── theme/          # UI theming
```

## Architecture Highlights

### Clean Architecture Layers

Presentation (UI) → Domain (Business Logic) → Data (Repository)

- **Domain Layer:** Pure Kotlin, no Android dependencies
- **Use Cases:** `GetPagesUseCase`, `FilterItemsUseCase`, `GetStatisticsUseCase`
- **ViewModel:** StateFlow (Compose) / LiveData (XML) for state management
- **Repository Pattern:** Abstraction over data sources

### Key Features Implementation

**Search with Debounce:**
```kotlin
searchQuery.debounce(300).collect { query ->
    updateFilteredItems(query)
}
```

**Statistics Calculation:**
- Top 3 most frequent characters per page
- Real-time filtering based on current page

## Implementation Details

See branch-specific documentation:
- **Compose:** [README.compose.md](README.compose.md)
- **XML:** [README.xml.md](README.xml.md)

## Testing

Run tests:
```bash
./gradlew test
./gradlew connectedAndroidTest
```

## Author

Timur Syrlybayev

## License

This is a test task project.