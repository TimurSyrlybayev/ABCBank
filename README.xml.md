# ABC-Task (XML Implementation)

Classic Android XML + Views implementation with ViewBinding and RecyclerView.

## Branch

```bash
git checkout xml-implementation
```

## Tech Stack

### UI Layer
- **XML Layouts** - Traditional Android View system
- **ViewBinding** - Type-safe view access
- **RecyclerView** - Efficient list rendering
- **CoordinatorLayout** - Scroll behavior coordination
- **ViewPager2** - Carousel implementation

### Architecture
- **ViewModel** - LiveData for lifecycle-aware state
- **Clean Architecture** - Domain/Data/Presentation separation

### Key Libraries
```kotlin
// Android Jetpack
androidx.appcompat
androidx.coordinatorlayout
androidx.recyclerview
androidx.viewpager2

// Lifecycle
androidx.lifecycle.viewmodel-ktx
androidx.lifecycle.livedata-ktx
```

## File Structure

```agsl
presentation/
├── main/
│   ├── MainActivity.kt          # AppCompatActivity
│   ├── MainViewModel.kt         # LiveData-based ViewModel
│   └── MainViewModelFactory.kt  # ViewModel factory
├── adapters/
│   ├── ListItemsAdapter.kt      # Main list adapter
│   ├── ImagePagerAdapter.kt     # Carousel adapter
│   └── StatisticsAdapter.kt     # Statistics adapter
└── fragments/
    └── StatisticsBottomSheetFragment.kt  # Bottom sheet
```

## Running the App

```bash
git checkout xml
./gradlew :app:installDebug
adb shell am start -n com.example.abcbank/.presentation.main.MainActivity
```

## Design Decisions

### Why CoordinatorLayout?
- Elegant scroll behavior coordination
- Built-in AppBar collapse/expand
- Search bar sticky header with native support

### Why ViewBinding over findViewById?
- Compile-time safety
- Null safety
- No runtime overhead

### Why BottomSheetDialogFragment?
- Survives configuration changes (rotation)
- Proper lifecycle management
- Material Design guidelines compliance

## Common Pitfalls Avoided

**Don't:** RecyclerView inside NestedScrollView with `nestedScrollingEnabled=false`  
**Do:** Use CoordinatorLayout with proper behaviors

**Don't:** Inflate BottomSheet directly in Activity  
**Do:** Use BottomSheetDialogFragment for lifecycle management

**Don't:** Manual findViewById calls  
**Do:** Use ViewBinding for type safety

**Don't:** `notifyDataSetChanged()` everywhere  
**Do:** Use ListAdapter with DiffUtil for efficient updates

## Need Compose Version?

```bash
git checkout compose
```

See [README.compose.md](README.compose.md) for details.