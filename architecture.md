# Android Clean Architecture Template & Engineering Guide

This document defines the architectural blueprint, folder structure, dependency stack, and implementation patterns for Android applications built with **Clean Architecture**, **Jetpack Compose (Material 3)**, and **Dagger Hilt**.

Any developer or AI agent can use this document as a definitive reference to scaffold, build, and maintain robust, scalable, and testable Android applications regardless of business domain.

---

## 1. Architectural Philosophy & Core Principles

Clean Architecture organizes the codebase into concentric layers with a strict **Dependency Rule**:

```
 ┌─────────────────────────────────────────────────────────┐
 │                   PRESENTATION LAYER                    │
 │    Jetpack Compose UI • ViewModels • UI State & Events  │
 └────────────────────────────┬────────────────────────────┘
                              │ depends on
                              ▼
 ┌─────────────────────────────────────────────────────────┐
 │                      DOMAIN LAYER                       │
 │      Use Cases • Domain Models • Repository Interfaces   │
 │         (Pure Kotlin — Zero Android SDK dependencies)    │
 └────────────────────────────▲────────────────────────────┘
                              │ implements / depends on
 ┌────────────────────────────┴────────────────────────────┐
 │                       DATA LAYER                        │
 │     Repository Impls • Remote (Retrofit) • Local (Room)  │
 │              DTOs • Entities • Data Mappers             │
 └─────────────────────────────────────────────────────────┘
                              │
 ┌────────────────────────────┴────────────────────────────┐
 │                  DEPENDENCY INJECTION                   │
 │       Dagger Hilt Modules wires Data -> Domain -> UI    │
 └─────────────────────────────────────────────────────────┘
```

### The Golden Rules:
1. **The Dependency Inversion Rule**: Dependencies always point **inward** toward the `domain` layer.
   - `presentation` depends only on `domain`.
   - `data` depends only on `domain` (implements domain repository contracts).
   - `domain` depends on **nothing** (no Android framework imports, no database, no network libraries).
2. **Unidirectional Data Flow (UDF)**:
   - **State flows down**: ViewModels expose immutable `StateFlow<UiState>` to UI Composables.
   - **Events flow up**: UI Composables pass user interactions up to ViewModels via lambdas/sealed events.
3. **Single Source of Truth**: The Repository coordinates data sources (local cache first, remote fallback/sync) and exposes consistent data streams (`Flow<T>`).
4. **Separation of Concerns**: Each class has exactly one responsibility. Business rules are never mixed with UI rendering or network serialization.

---

## 2. Directory & Package Structure

A standard Clean Architecture app package (`<package_root>`) must follow this standardized layout:

```
<package_root>/
├── app_theme/                  # Centralized Theme & Design System
│   ├── ColorSystem.kt          # Semantic color palettes (Light/Dark)
│   ├── TypographySystem.kt     # App typography tokens & text styles
│   ├── ContentSystem.kt        # Spacing, shapes, icon sizing, elevations
│   └── AppTheme.kt             # CompositionLocalProvider & Theme wrapper
│
├── common/                     # Cross-cutting utility classes & extensions
│   ├── extensions/             # Context, Flow, String, Modifier extensions
│   └── Constants.kt            # App-wide constant definitions
│
├── di/                         # Dependency Injection (Dagger Hilt Modules)
│   ├── AppModule.kt            # App-level singletons (Context, Dispatchers)
│   ├── NetworkModule.kt        # OkHttpClient, Retrofit, Serialization
│   ├── DatabaseModule.kt       # Room Database, DAOs
│   └── RepositoryModule.kt     # Interface bindings (@Binds Domain -> Data)
│
├── domain/                     # CORE BUSINESS LOGIC (Pure Kotlin)
│   ├── model/                  # Domain business entities (e.g., User.kt, Product.kt)
│   ├── repository/             # Repository interfaces (e.g., UserRepository.kt)
│   ├── usecase/                # Single-purpose interactors (e.g., GetUserUseCase.kt)
│   └── util/                   # Domain utilities (Resource.kt, UiText.kt)
│
├── data/                       # DATA SOURCES & IMPLEMENTATION
│   ├── local/                  # Local storage (Room DB, DataStore, SharedPreferences)
│   │   ├── dao/                # Room Data Access Objects
│   │   ├── entity/             # Room Database Entities
│   │   └── AppDatabase.kt      # Room Database definition
│   ├── remote/                 # Remote network communication
│   │   ├── api/                # Retrofit API interfaces
│   │   └── dto/                # Network Data Transfer Objects (@Serializable)
│   ├── mapper/                 # Converters (DTO <-> Domain, Entity <-> Domain)
│   └── repository/             # Repository implementations (e.g., UserRepositoryImpl.kt)
│
├── presentation/               # UI & USER INTERACTION
│   ├── navigation/             # App navigation routing, NavHost, Screens enum/sealed
│   │   ├── AppNavGraph.kt      # Main NavHost declaration
│   │   └── Screen.kt           # Navigation routes & type-safe arguments
│   ├── components/             # Reusable atomic Compose widgets
│   │   ├── common/             # Buttons, Cards, Dialogs, LoadingIndicators
│   │   └── TopAppBar.kt        # Common scaffold bars
│   ├── screen/                 # Feature screens (Composables)
│   │   └── <feature>/          # Feature-grouped screens (or directly Screen.kt)
│   ├── view_models/            # Jetpack ViewModels & UI States
│   │   ├── <Feature>UiState.kt # Immutable screen state data class
│   │   ├── <Feature>UiEvent.kt # Sealed UI events/actions
│   │   └── <Feature>ViewModel.kt # @HiltViewModel handling business logic
│   └── util/                   # Presentation helpers (UiTextCompose.kt)
│
├── App.kt                      # @HiltAndroidApp Application class (Timber init)
└── MainActivity.kt             # @AndroidEntryPoint single Activity host
```

---

## 3. Mandatory & Recommended Dependencies

All dependencies must be declared in `gradle/libs.versions.toml` (Gradle Version Catalog) to ensure centralized version control.

### `gradle/libs.versions.toml` Template

```toml
[versions]
# Build & Tooling
agp = "8.8.0"                      # Android Gradle Plugin
kotlin = "2.1.0"                   # Kotlin version
ksp = "2.1.0-1.0.29"               # Kotlin Symbol Processing

# AndroidX & Core
coreKtx = "1.15.0"
lifecycle = "2.8.7"
activityCompose = "1.9.3"
navigationCompose = "2.8.5"

# Jetpack Compose BOM
composeBom = "2024.12.01"

# Dependency Injection
hilt = "2.53.1"
hiltNavigationCompose = "1.2.0"

# Networking & Serialization
retrofit = "2.11.0"
okhttp = "4.12.0"
kotlinxSerialization = "1.7.3"

# Local Storage (Room & DataStore)
room = "2.6.1"
datastore = "1.1.1"

# Concurrency & Image Loading
coroutines = "1.9.0"
coil = "2.7.0"

# Logging & Debugging
timber = "5.0.1"

# Testing
junit = "4.13.2"
junitExt = "1.2.1"
espresso = "3.6.1"
mockk = "1.13.13"
turbine = "1.2.0"

[libraries]
# AndroidX & Lifecycle
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
androidx-lifecycle-runtime-compose = { group = "androidx.lifecycle", name = "lifecycle-runtime-compose", version.ref = "lifecycle" }
androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycle" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }

# Compose BOM & UI
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-compose-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended" }
androidx-compose-foundation = { group = "androidx.compose.foundation", name = "foundation" }
androidx-compose-foundation-layout = { group = "androidx.compose.foundation", name = "foundation-layout" }

# Dependency Injection (Hilt)
hilt-android = { group = "com.google.dagger", name = "hilt-android", version.ref = "hilt" }
hilt-compiler = { group = "com.google.dagger", name = "hilt-compiler", version.ref = "hilt" }
androidx-hilt-navigation-compose = { group = "androidx.hilt", name = "hilt-navigation-compose", version.ref = "hiltNavigationCompose" }

# Networking (Retrofit & OkHttp)
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
retrofit-converter-kotlinx-serialization = { group = "com.squareup.retrofit2", name = "converter-kotlinx-serialization", version.ref = "retrofit" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
okhttp-logging = { group = "com.squareup.okhttp3", name = "logging-interceptor", version.ref = "okhttp" }
kotlinx-serialization-json = { group = "org.jetbrains.kotlinx", name = "kotlinx-serialization-json", version.ref = "kotlinxSerialization" }

# Local Database (Room)
androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "room" }
androidx-room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "room" }
androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "room" }

# DataStore Preferences
androidx-datastore-preferences = { group = "androidx.datastore", name = "datastore-preferences", version.ref = "datastore" }

# Image Loading (Coil)
coil-compose = { group = "io.coil-kt", name = "coil-compose", version.ref = "coil" }

# Logging (Timber)
timber = { group = "com.jakewharton.timber", name = "timber", version.ref = "timber" }

# Unit Testing
junit = { group = "junit", name = "junit", version.ref = "junit" }
mockk = { group = "io.mockk", name = "mockk", version.ref = "mockk" }
turbine = { group = "app.cash.turbine", name = "turbine", version.ref = "turbine" }
kotlinx-coroutines-test = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-test", version.ref = "coroutines" }

[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-android = { id = "org.jetbrains.kotlin.android", version.ref = "kotlin" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
ksp = { id = "com.google.devtools.ksp", version.ref = "ksp" }
hilt-android = { id = "com.google.dagger.hilt.android", version.ref = "hilt" }
```

---

## 4. Layer Implementations & Code Templates

### 4.1. Core Utilities (`domain/util/`)

#### A. Result / Resource Wrapper (`Resource.kt`)
Encapsulates operation state across layers without leaking HTTP or SQL exceptions into the UI:
```kotlin
package com.example.app.domain.util

sealed interface Resource<out T> {
    data object Idle : Resource<Nothing>
    data object Loading : Resource<Nothing>
    data class Success<out T>(val data: T) : Resource<T>
    data class NoContent(val message: UiText? = null) : Resource<Nothing>
    data class Error(val message: UiText, val cause: Throwable? = null) : Resource<Nothing>
}
```

#### B. Localization Wrapper (`UiText.kt` & `UiTextCompose.kt`)
Enables clean architecture string localization. Domain and Data layers can specify resource IDs or dynamic strings without requiring an Android `Context`:
```kotlin
// domain/util/UiText.kt
package com.example.app.domain.util

import android.content.Context
import androidx.annotation.StringRes

sealed interface UiText {
    data class DynamicString(val value: String) : UiText
    class StringResource(
        @StringRes val resId: Int,
        vararg val args: Any
    ) : UiText

    fun asString(context: Context? = null): String {
        return when (this) {
            is DynamicString -> value
            is StringResource -> context?.getString(resId, *args).orEmpty()
        }
    }
}

// presentation/util/UiTextCompose.kt
package com.example.app.presentation.util

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.stringResource
import com.example.app.domain.util.UiText

@Composable
fun UiText.asString(): String {
    return when (this) {
        is UiText.DynamicString -> value
        is UiText.StringResource -> stringResource(resId, *args)
    }
}
```

---

### 4.2. Domain Layer (`domain/`)

The heart of the application. Contains **zero** framework dependencies.

#### A. Domain Model (`domain/model/Item.kt`)
```kotlin
package com.example.app.domain.model

data class Item(
    val id: String,
    val title: String,
    val description: String,
    val isFavorite: Boolean
)
```

#### B. Repository Contract (`domain/repository/ItemRepository.kt`)
```kotlin
package com.example.app.domain.repository

import com.example.app.domain.model.Item
import com.example.app.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface ItemRepository {
    fun getItems(): Flow<Resource<List<Item>>>
    suspend fun getItemById(id: String): Resource<Item>
    suspend fun toggleFavorite(id: String): Resource<Unit>
}
```

#### C. Use Case / Interactor (`domain/usecase/GetItemsUseCase.kt`)
Each use case represents a **single business operation**. Overrides `operator fun invoke()`:
```kotlin
package com.example.app.domain.usecase

import com.example.app.domain.model.Item
import com.example.app.domain.repository.ItemRepository
import com.example.app.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetItemsUseCase @Inject constructor(
    private val repository: ItemRepository
) {
    operator fun invoke(): Flow<Resource<List<Item>>> {
        return repository.getItems()
    }
}
```

---

### 4.3. Data Layer (`data/`)

Implements the repository contract defined by the domain layer.

#### A. Data Transfer Object & Entity (`data/remote/dto/ItemDto.kt`)
```kotlin
package com.example.app.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ItemDto(
    @SerialName("id") val id: String,
    @SerialName("title") val title: String,
    @SerialName("description") val description: String,
    @SerialName("is_favorite") val isFavorite: Boolean = false
)
```

#### B. Mapper (`data/mapper/ItemMapper.kt`)
Extension functions convert DTOs/Entities to Domain Models:
```kotlin
package com.example.app.data.mapper

import com.example.app.data.remote.dto.ItemDto
import com.example.app.domain.model.Item

fun ItemDto.toDomain(): Item {
    return Item(
        id = id,
        title = title,
        description = description,
        isFavorite = isFavorite
    )
}
```

#### C. Repository Implementation (`data/repository/ItemRepositoryImpl.kt`)
Coordinates data sources, handles exceptions, maps DTOs to Domain, and emits `Resource`:
```kotlin
package com.example.app.data.repository

import com.example.app.R
import com.example.app.data.mapper.toDomain
import com.example.app.data.remote.api.ItemApiService
import com.example.app.domain.model.Item
import com.example.app.domain.repository.ItemRepository
import com.example.app.domain.util.Resource
import com.example.app.domain.util.UiText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import timber.log.Timber
import java.io.IOException
import javax.inject.Inject

class ItemRepositoryImpl @Inject constructor(
    private val apiService: ItemApiService
) : ItemRepository {

    override fun getItems(): Flow<Resource<List<Item>>> = flow {
        emit(Resource.Loading)
        try {
            val response = apiService.fetchItems()
            val domainItems = response.map { it.toDomain() }
            if (domainItems.isEmpty()) {
                emit(Resource.NoContent(UiText.StringResource(R.string.no_items_found)))
            } else {
                emit(Resource.Success(domainItems))
            }
        } catch (e: IOException) {
            Timber.e(e, "Network error fetching items")
            emit(Resource.Error(UiText.StringResource(R.string.error_network_unavailable), e))
        } catch (e: Exception) {
            Timber.e(e, "Unexpected error fetching items")
            emit(Resource.Error(UiText.StringResource(R.string.error_unexpected), e))
        }
    }

    override suspend fun getItemById(id: String): Resource<Item> {
        // Implementation
        return Resource.Loading
    }

    override suspend fun toggleFavorite(id: String): Resource<Unit> {
        // Implementation
        return Resource.Success(Unit)
    }
}
```

---

### 4.4. Presentation Layer (`presentation/`)

#### A. UI State (`presentation/view_models/ItemUiState.kt`)
Immutable representation of the screen state at any given millisecond:
```kotlin
package com.example.app.presentation.view_models

import com.example.app.domain.model.Item
import com.example.app.domain.util.Resource

data class ItemUiState(
    val itemsState: Resource<List<Item>> = Resource.Idle,
    val searchQuery: String = "",
    val isRefreshing: Boolean = false
)
```

#### B. UI Event (`presentation/view_models/ItemUiEvent.kt`)
Actions dispatched by the UI:
```kotlin
package com.example.app.presentation.view_models

sealed interface ItemUiEvent {
    data class SearchQueryChanged(val query: String) : ItemUiEvent
    data object Refresh : ItemUiEvent
    data class ToggleFavorite(val itemId: String) : ItemUiEvent
}
```

#### C. ViewModel (`presentation/view_models/ItemViewModel.kt`)
```kotlin
package com.example.app.presentation.view_models

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.app.domain.usecase.GetItemsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class ItemViewModel @Inject constructor(
    private val getItemsUseCase: GetItemsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ItemUiState())
    val uiState: StateFlow<ItemUiState> = _uiState.asStateFlow()

    init {
        loadItems()
    }

    fun onEvent(event: ItemUiEvent) {
        when (event) {
            is ItemUiEvent.SearchQueryChanged -> {
                _uiState.update { it.copy(searchQuery = event.query) }
            }
            is ItemUiEvent.Refresh -> loadItems()
            is ItemUiEvent.ToggleFavorite -> { /* toggle favorite */ }
        }
    }

    private fun loadItems() {
        getItemsUseCase()
            .onEach { resource ->
                _uiState.update { it.copy(itemsState = resource) }
            }
            .launchIn(viewModelScope)
    }
}
```

#### D. Jetpack Compose Screen (`presentation/screen/ItemScreen.kt`)
Separated into a **Stateful Route Wrapper** and a **Stateless Screen Composable**:
```kotlin
package com.example.app.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.app.domain.util.Resource
import com.example.app.presentation.util.asString
import com.example.app.presentation.view_models.ItemUiEvent
import com.example.app.presentation.view_models.ItemUiState
import com.example.app.presentation.view_models.ItemViewModel

/**
 * Stateful Route Wrapper: connects ViewModel to Screen
 */
@Composable
fun ItemRoute(
    onNavigateToDetails: (String) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: ItemViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    ItemScreen(
        uiState = uiState,
        onEvent = viewModel::onEvent,
        onItemClick = onNavigateToDetails,
        modifier = modifier
    )
}

/**
 * Stateless Screen Composable: purely declarative, easy to preview & test
 */
@Composable
fun ItemScreen(
    uiState: ItemUiState,
    onEvent: (ItemUiEvent) -> Unit,
    onItemClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier.fillMaxSize()
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            contentAlignment = Alignment.Center
        ) {
            when (val state = uiState.itemsState) {
                is Resource.Loading -> CircularProgressIndicator()
                is Resource.Error -> Text(text = state.message.asString())
                is Resource.NoContent -> Text(text = state.message?.asString().orEmpty())
                is Resource.Success -> {
                    // Render LazyColumn with items
                }
                is Resource.Idle -> Unit
            }
        }
    }
}
```

---

### 4.5. Dependency Injection Layer (`di/`)

Hilt provides dependency graphs automatically scoped to the Application, Activity, or ViewModel.

#### A. Repository Binding Module (`di/RepositoryModule.kt`)
Uses `@Binds` for interface implementations:
```kotlin
package com.example.app.di

import com.example.app.data.repository.ItemRepositoryImpl
import com.example.app.domain.repository.ItemRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindItemRepository(
        impl: ItemRepositoryImpl
    ): ItemRepository
}
```

#### B. Network Module (`di/NetworkModule.kt`)
```kotlin
package com.example.app.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideOkHttpClient(): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(15, TimeUnit.SECONDS)
            .readTimeout(15, TimeUnit.SECONDS)
            .addInterceptor(HttpLoggingInterceptor().apply {
                level = HttpLoggingInterceptor.Level.BODY
            })
            .build()
    }
}
```

---

### 4.6. Application & Logging (`App.kt`)

Initialize **Timber** in the Application class and annotate with `@HiltAndroidApp`:
```kotlin
package com.example.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber

@HiltAndroidApp
class App : Application() {

    override fun onCreate() {
        super.onCreate()
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
    }
}
```

#### Logging Rule:
Never use `println()` or `android.util.Log`. Always use `Timber`:
- `Timber.d("Message: %s", variable)`
- `Timber.e(exception, "Failed to load data")`

---

## 5. Jetpack Compose Theming System (`app_theme/`)

The design system should be modularized to support dynamic light/dark theming and custom semantic design tokens:

1. **`ColorSystem.kt`**: Defines explicit light and dark color palettes.
2. **`TypographySystem.kt`**: Defines typography scales (`displayLarge`, `headlineMedium`, `bodyMedium`, etc.).
3. **`ContentSystem.kt`**: Defines spacing scales (`small = 4.dp`, `medium = 8.dp`, `large = 16.dp`), shapes, and elevations.
4. **`AppTheme.kt`**: Provides the values via `CompositionLocalProvider` and exposes convenience accessors (e.g., `AppTheme.colors`, `AppTheme.typography`, `AppTheme.content`).

---

## 6. Step-by-Step Implementation Recipe for AI Agents & Developers

When prompted to build or expand any feature, execute the following steps in order:

```mermaid
flowchart TD
    Step1["1. Domain Model & Contract\n(domain/model/ & domain/repository/)"] --> Step2["2. Use Case Interactor\n(domain/usecase/)"]
    Step2 --> Step3["3. Data DTOs / Entities\n(data/remote/dto/ or data/local/entity/)"]
    Step3 --> Step4["4. Mappers\n(data/mapper/)"]
    Step4 --> Step5["5. Repository Implementation\n(data/repository/)"]
    Step5 --> Step6["6. Dependency Injection Binding\n(di/RepositoryModule.kt)"]
    Step6 --> Step7["7. UI State & ViewModel\n(presentation/view_models/)"]
    Step7 --> Step8["8. Jetpack Compose UI\n(presentation/screen/ & components/)"]
    Step8 --> Step9["9. Navigation Route Integration\n(presentation/navigation/)"]
    Step9 --> Step10["10. Unit Tests & Verification\n(Run tests & assembleDebug)"]
```

### Checklist for Every New Feature:
- [ ] Are all user-facing strings in `res/values/strings.xml` and wrapped in `UiText`?
- [ ] Does the `domain/` layer remain completely free of Android SDK imports?
- [ ] Is the Repository exposing clean domain models, rather than DTOs or DB entities?
- [ ] Does the ViewModel expose a single, immutable `StateFlow<UiState>`?
- [ ] Is UI state observed using `collectAsStateWithLifecycle()`?
- [ ] Are public composables stateless with a default `modifier: Modifier = Modifier`?
- [ ] Are dependencies injected via Dagger Hilt (`@Inject`, `@HiltViewModel`, `@AndroidEntryPoint`)?
- [ ] Is Timber used for all diagnostics and logging?
- [ ] Did `gradlew test` and `gradlew assembleDebug` pass without errors?
