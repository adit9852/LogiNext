# LogiNext Food Delivery App

## Problem Statement

This Android application is a **food delivery home screen app** built for the LogiNext assignment. The app fetches a list of UI components — including promotional banners, food categories, offer collections, and restaurant listings — from a remote API and displays them in a rich, scrollable home feed.

The reference API (`https://mocki.io/v1/0c5d380f-972a-44c9-bd11-ca5a2f154019`) was found to be returning `404 Not Found` at the time of development. To keep the architecture correct while ensuring reliable data display, the app calls the Retrofit endpoint first, and **gracefully falls back to a bundled `assets/mock_response.json`** if the network request fails. This pattern reflects real-world production apps that support offline/degraded-network modes.

---

## Architecture: MVVM + Clean Layers

```
app/
├── data/
│   ├── model/         ← Kotlin data classes (HomeResponse, Restaurant, Banner, …)
│   ├── remote/        ← Retrofit ApiService + RetrofitInstance singleton
│   └── repository/    ← HomeRepository (network-first, asset fallback)
├── ui/
│   ├── home/          ← HomeViewModel (StateFlow<HomeUiState>) + HomeScreen
│   ├── orders/        ← OrderViewModel + OrderScreen
│   ├── account/       ← AccountScreen (placeholder)
│   ├── components/    ← Reusable composables (CategoryItem, RestaurantCard, …)
│   └── navigation/    ← BottomNavItem + AppNavigation (NavHost + BottomBar)
└── MainActivity.kt    ← Entry point, hosts LogiNextTheme > AppNavigation
```

### Data Flow

```
ApiService (Retrofit)
       ↓ fails → assets/mock_response.json
HomeRepository.getHomeData(): Result<HomeData>
       ↓
HomeViewModel._uiState: StateFlow<HomeUiState>
       ↓
HomeScreen (collectAsState) → renders banners / categories / restaurants
```

---

## Screens

| Tab | Screen | Description |
|-----|--------|-------------|
| 🏠 Home | `HomeScreen` | Scrollable feed: banner pager, categories, voucher, collections, restaurant lists |
| 🛒 Order | `OrderScreen` | Order history with status chips (Delivered / In Progress / Cancelled) |
| 👤 Account | `AccountScreen` | Empty placeholder tab |

---

## Tech Stack

| Concern | Library |
|---------|---------|
| Language | **Kotlin** |
| UI | **Jetpack Compose** + Material 3 |
| Architecture | **MVVM** — ViewModel + StateFlow + Repository |
| Networking | **Retrofit 2** + OkHttp logging interceptor + Gson converter |
| Async | **Kotlin Coroutines** + `viewModelScope` |
| Navigation | **Navigation Compose** |
| Image loading | **Coil** |
| Testing | **JUnit 4** + **MockK** + `kotlinx-coroutines-test` |

---

## How to Build & Run

### Prerequisites
- Android Studio **Hedgehog** or later
- JDK 11
- Android device / emulator (API 24+)

### Steps

```bash
# 1. Open the project in Android Studio
#    File → Open → select the LogiNext/ folder

# 2. Let Gradle sync (auto-downloads dependencies)

# 3. Run on emulator or device
#    Press the ▶ Run button, or:
.\gradlew installDebug
```

### Run Unit Tests

```bash
.\gradlew test
```

Expected output: all tests **PASSED** in `HomeViewModelTest`.

---

## Key Design Decisions & Assumptions

1. **API fallback** — The mocki.io endpoint returned 404. The repository wraps the Retrofit call in a `try/catch` and falls back to `assets/mock_response.json`, keeping MVVM architecture intact.
2. **Auto-scrolling banner pager** — Uses `HorizontalPager` with a `LaunchedEffect` coroutine that advances the page every 3 seconds.
3. **State management** — `StateFlow<HomeUiState>` with sealed class (Loading / Success / Error) allows the UI to react declaratively to data changes.
4. **Pull-to-refresh trigger** — `HomeViewModel.fetchHomeData()` is public, allowing the screen to re-trigger data loading (e.g., on a retry button click).
5. **Image loading** — Coil handles async image fetching and caching efficiently within Compose.
6. **No hardcoded UI strings** — All content data comes from the JSON model layer.
