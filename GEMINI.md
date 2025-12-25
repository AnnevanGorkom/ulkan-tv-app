# Ulkan TV App

## Project Overview

This is an Android TV application named "Ulkan". It's built with Kotlin and Jetpack Compose, specifically using the Material Design components for TV (`androidx.tv.material`). The application is designed to be a player for TV shows and movies retrieved from the IPTV API.

The project is structured as a standard Gradle project with an `app` module. It uses a `libs.versions.toml` file to manage dependency versions, which is a modern and recommended approach for Gradle projects.

## Building and Running

### Building the project

To build the project, you can use the following command in the root directory:

```bash
./gradlew build
```

### Running the project

To run the project on a connected Android TV device or emulator, you can use the following command:

```bash
./gradlew :app:installDebug
./gradlew :app:launchDebug
```

Alternatively, you can open the project in Android Studio and run it from there.

### Running tests

To run the tests, you can use the following command:

```bash
./gradlew test
```

## Development Conventions

*   **Language:** The project is written in Kotlin.
*   **UI:** The UI is built with Jetpack Compose, using the TV Material Design library.
*   **Dependencies:** Dependencies are managed using a `libs.versions.toml` file.
*   **Architecture:** The project now follows an MVVM (Model-View-ViewModel) architecture. The `ChannelsViewModel` fetches data from the `IptvApi` and exposes it to the `ChannelsScreen` as a `StateFlow`. The UI state is encapsulated in the `ChannelsUiState` sealed interface, which allows for robust handling of loading, success, and error states.
*   **Styling:** The app's theme is defined in the `app/src/main/java/com/example/ulkan/ui/theme` directory.
*   **Code Quality:** All newly created code should be tested by a linter to ensure code quality and consistency.
