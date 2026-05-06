# Project Architecture - HistoriaTN 🏛️

This document outlines the architectural patterns and project structure used in **HistoriaTN**.

## 🏗️ Architectural Pattern: MVVM

The project follows the **Model-View-ViewModel (MVVM)** pattern to ensure a clean separation of concerns, making the code more maintainable and testable.

- **Model**: Represents the data layer. In this project, it includes data classes like `Question` and `Category`.
- **View**: Built using **Jetpack Compose**. These are stateless and stateful composables that observe data from the ViewModel and emit UI events.
- **ViewModel**: Acts as a bridge between the Model and the View. It handles the UI logic, manages the state using `StateFlow` or `MutableState`, and survives configuration changes.

## 📁 Project Structure

```text
app/src/main/java/com/example/myapplication_chihebbahri/
├── model/                # Data classes and business logic entities
├── screens/              # UI Composables for different app screens
├── ui/theme/             # Material3 theme, typography, and AppColors
├── viewmodel/            # Logic for managing screen state and data
└── MainActivity.kt       # Single Activity entry point with Navigation host
```

## 🗺️ Navigation

The app uses **Jetpack Compose Navigation** to handle screen transitions. The `NavHost` is defined in `MainActivity.kt`, managing the following routes:
- `Splash`: The initial entry screen.
- `MainMenu`: The main hub of the app.
- `Category`: Where users select a quiz topic.
- `Difficulty`: Where users select the level of challenge.
- `Quiz`: The core interactive experience.
- `Result`: The final score summary.

## 🎨 Theme and Styling

- **Material3**: The app fully embraces Material Design 3.
- **Dynamic Colors**: Support for light and dark themes.
- **Centralized Colors**: `AppColors.kt` provides a unified palette inspired by Tunisian heritage.

## 🧪 Testing Strategy

- **Unit Tests**: Located in `app/src/test`. These test the logic within the ViewModels (e.g., score calculation, question rotation).
- **UI Tests**: Located in `app/src/androidTest`. These use the Compose testing library to verify UI components and navigation.

## 📦 Dependency Management

We use **Gradle Version Catalogs** (`gradle/libs.versions.toml`) to manage dependencies centrally, ensuring version consistency across the project.
