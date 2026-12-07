
# RecipeBook

RecipeBook is a native Android application for creating, organizing and discovering cooking recipes. The application was developed as a university project for the Mobile Applications course.

## Project Idea

The goal is to provide a personal digital cookbook where users can store their own recipes and discover new meals through an external recipe API.

Saved recipes are available offline, without registration or authentication.

## Features

- Create, view, edit and delete recipes (CRUD).
- Organize recipes by category.
- Store ingredients, instructions, descriptions, cooking time, servings and difficulty.
- Mark and view favorite recipes.
- Capture photos using the camera.
- Select images from the device gallery.
- Search for online recipes using TheMealDB REST API.
- Import online recipes into the local database.
- Light, Dark and System Default themes.
- Persistent local storage using Room and SQLite.

## How It Works

The home screen displays all recipes stored in the local database.

Users can create a new recipe by pressing the "+" button, entering the required information and optionally attaching an image.

Each recipe can be opened, edited, deleted or marked as a favorite.

The navigation drawer provides access to:

- Home
- Favorites
- Recipe Discovery
- Settings

The Recipe Discovery screen allows users to search for recipes through TheMealDB REST API. Selected recipes can be imported, customized and saved in the local database.

Internet access is required for online recipe discovery. Locally saved recipes are available offline.

## Technologies Used

| Technology | Purpose |
|---|---|
| Kotlin | Programming language |
| Jetpack Compose | Declarative user interface |
| Material 3 | UI components and themes |
| Room | Local database management |
| SQLite | Persistent data storage |
| MVVM | Application architecture |
| Repository Pattern | Data access abstraction |
| Dependency Injection | Dependency management |
| Kotlin Coroutines | Asynchronous operations |
| Flow and StateFlow | Reactive state management |
| REST API | External recipe discovery |
| JSON | Remote data processing |
| JUnit 4 | Unit testing |
| Gradle | Build management |
| Git and GitHub | Version control |

## Application Architecture

The application follows the MVVM architecture combined with the Repository pattern and manual constructor dependency injection.

```text
          UI Layer
     Jetpack Compose
             |
         ViewModel
             |
         Repository
          /      \
    Room DAO    REST API
       |            |
     SQLite      TheMealDB
```

### UI Layer

Contains application screens, reusable UI components, navigation and Material 3 themes.

### ViewModel Layer

Manages application state, user interactions and asynchronous operations.

### Repository Layer

Provides access to local and remote data sources and separates data access from the user interface.

### Data Layer

Contains Room entities, DAOs, database configuration, remote API communication and DTO models.

### Dependency Injection

Manual dependency injection is implemented using:

- AppContainer
- RecipeBookApplication
- ViewModelFactory

Repositories are provided to ViewModels through constructor injection.

## Project Structure

```text
com.example.recipebook
├── data
│   ├── local
│   │   ├── dao
│   │   ├── database
│   │   └── entity
│   ├── remote
│   │   └── dto
│   └── repository
├── di
├── navigation
├── ui
│   ├── components
│   ├── screens
│   └── theme
├── utils
├── viewmodel
├── MainActivity.kt
├── RecipeDiscoveryActivity.kt
└── RecipeBookApplication.kt
```

## Database

The application uses Room as an abstraction layer over SQLite.

The database contains two main entities.

### Recipe

Stores:

- ID
- Category ID
- Title
- Description
- Ingredients
- Instructions
- Cooking time
- Servings
- Difficulty
- Image path
- Favorite status
- Creation date

### Category

Stores:

- ID
- Category name

### Database Relationship

```text
Category (1) -------- (N) Recipe
```

One category can contain multiple recipes.

Images are stored in the application's internal storage, while their file paths are stored in the database.

## Navigation

The application contains two Android Activities:

- MainActivity
- RecipeDiscoveryActivity

Navigation between the activities is implemented using Android Intents.

The main activity provides access to the following screens:

- Home Screen
- Add Recipe Screen
- Recipe Details Screen
- Edit Recipe Screen
- Favorites Screen
- Settings Screen

## User Flow

1. Launch the application.
2. Browse saved recipes.
3. Add a new recipe using the "+" button.
4. Enter recipe information.
5. Optionally capture or select an image.
6. Save the recipe.
7. View, edit or delete an existing recipe.
8. Mark recipes as favorites.
9. Discover and import recipes from TheMealDB.
10. Customize the application theme through Settings.

## External REST API

The application integrates TheMealDB REST API for online recipe discovery.

Website:

https://www.themealdb.com/

The API provides recipe information, including:

- Recipe names
- Categories
- Ingredients
- Cooking instructions
- Recipe images

Users can import recipes from the API and store them locally.

## Android Configuration

- Minimum SDK: 24
- Target SDK: 37
- Compile SDK: 37
- Programming language: Kotlin
- UI Framework: Jetpack Compose
- Design System: Material 3

## Installation and Running

### Requirements

- Android Studio
- Android SDK 37
- Android Emulator or physical Android device
- Internet connection for online recipe discovery

### Instructions

1. Clone or download the GitHub repository.
2. Open the project in Android Studio.
3. Synchronize Gradle dependencies.
4. Start an Android Emulator or connect a physical device.
5. Select the app configuration.
6. Click Run.

## Test Accounts

The application does not require user registration or authentication.

All functionality is available without a user account.

## Testing

The project includes six successful JUnit unit tests for RecipeDiscoveryViewModel.

The tests cover:

| Test | Description |
|---|---|
| initialRecipesAreEmpty | Verifies the initial recipe list |
| initialLoadingStateIsFalse | Verifies the initial loading state |
| initialErrorMessageIsEmpty | Verifies the initial error state |
| emptySearchReturnsError | Validates empty search input |
| whitespaceSearchReturnsError | Validates whitespace-only input |
| invalidSearchDoesNotStartLoading | Verifies that invalid input does not start loading |

### Run Unit Tests

```bash
./gradlew :app:testDebugUnitTest
```

### Unit Test Results

- Total tests: 6
- Passed: 6
- Failed: 0

Instrumented UI testing was attempted but has not been successfully completed. Overall code coverage has not been verified.



## APK

The intended location of the release APK is:

```text
apk/app-release.apk
```

The release APK has not been included yet.

## Future Improvements

- Advanced recipe filtering
- Recipe search within the local database
- Shopping list generation
- Meal planning
- Nutritional information
- Cloud synchronization
- AI-powered recipe recommendations
- Extended automated testing

## Author

Developed as a university coursework project.

**University:** Plovdiv University "Paisii Hilendarski"

**Specialty:** Software Engineering

**Course:** Mobile Applications

**Academic Year:** 2026/2027
