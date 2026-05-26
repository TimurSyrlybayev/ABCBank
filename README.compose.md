# ABC-Task (Compose Implementation)

Jetpack Compose + Material 3 implementation with modern Android best practices.

## Branch

```bash
git checkout compose-implementation
```

## Tech Stack

### UI Layer
- **Jetpack Compose** - Declarative UI framework
- **Material 3** - Latest Material Design components
- **Compose Foundation** - HorizontalPager, LazyColumn
- **Compose Runtime** - State management with StateFlow

### Architecture
- **ViewModel** - StateFlow for reactive state
- **Coroutines** - Async operations with Flow
- **Clean Architecture** - Domain/Data/Presentation separation

### Key Libraries
```kotlin
// Core Compose
androidx.compose.ui
androidx.compose.material3
androidx.compose.foundation

// Lifecycle
androidx.lifecycle.viewmodel-compose
androidx.lifecycle.runtime-compose
```

## File Structure

```agsl
presentation/
├── main/
│   ├── MainActivity.kt          # ComponentActivity with setContent
│   ├── MainScreen.kt            # Main Composable screen
│   ├── MainViewModel.kt         # StateFlow-based ViewModel
│   └── MainViewModelFactory.kt  # ViewModel factory
└── theme/
    └── Theme.kt                 # Material 3 theme setup
```

## Running the App

```bash
git checkout compose
./gradlew :app:installDebug
adb shell am start -n com.example.abcbank/.presentation.main.MainActivity
```

## Design Decisions

### Why StateFlow over LiveData?
- Native Compose integration with `collectAsState()`
- Better performance (no lifecycle observation overhead)
- Cleaner API with Flow operators
- Kotlin Coroutines first-class support

### Why Native HorizontalPager?
- `accompanist-pager` is deprecated since Compose 1.4
- Native implementation is more stable and maintained
- Better integration with Compose Foundation

### Why height is fixed in BottomSheet LazyColumn?
- Prevents "infinite height constraint" crash
- LazyColumn needs bounded height to virtualize

## Common Pitfalls Avoided

**Don't:** LazyColumn without height constraint  
**Do:** Use `heightIn(max = ...)`

**Don't:** Search without debounce  
**Do:** Use `flow.debounce(300)` for better UX

**Don't:** Business logic in Composables  
**Do:** Logic in ViewModel, Composables render state

## Need XML Version?

```bash
git checkout xml
```

See [README.xml.md](README.xml.md) for details.