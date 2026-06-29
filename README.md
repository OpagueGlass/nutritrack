# NutriTrack
NutriTrack is a nutrition tracking native Android app that helps patients login securely, complete their nutrition and behavioral questionnaire, view personalised insights, and interact with fruit data and AI-generated guidance. The app is built around a clean and extensible MVVM structure where data flows through Data Access Objects (DAOs), repositories and view models instead of being handled directly inside screens.

## Introduction
The app features authentication, patient profile management, questionnaire recording, nutrition insights, fruit fact lookups, and clinician/admin analytics. It stores user and health data locally, keeps users signed in until they log out, with a consistent navigation flow to guide users through appropriate screens based on their current state.


## Design
The project follows an MVVM architecture using ViewModels with a clear separation of concerns between UI and business logic. Screens are only responsible for displaying data and handling user interactions, while ViewModels manage the underlying state, validation, data synchronization and business logic. This decouples the UI from the business logic, allowing for lifecycle-aware state management, ensuring that state is preserved across configuration changes and the UI can be modified without affecting the underlying business logic. 

The app uses Room for local persistence with Kotlin coroutines and background threads for asynchronous database operations to avoid blocking the main thread, ensuring a smooth user experience. The app also integrates Retrofit for REST API access and LiveData for reactive UI updates, with Gemini GenAI integration for generating personalised nutrition tips and insights with GSON parsing of structured responses into three pattern cards for clear visualisation of dietary trends.

Additional key design ideas include:
- Secure password handling for patient accounts with hashing and synchronisation.
- Enforces mandatory questionnaire completion so incomplete profiles are redirected appropriately upon app restart.
- Dynamic, extensible bottom navigation bar that highlights the current route, provides smooth transitions with NavHost and is easily extendable for future screens with enums.
- Dedicated settings and clinician/admin screens for user management and analytics.
- A modular package structure that separates UI, navigation, data, and utility code.

## Project Structure

The main app code is under `app/src/main/java/com/nutritrack`:

- `MainActivity.kt` - App entry point.
- `components/` - Reusable Compose UI elements and shared composables.
- `data/` - Authentication, database, repositories, entities, and view models.
	- `AuthManager.kt` - Login/session management.
	- `NutriTrackDatabase.kt` - Room database setup.
	- `foodIntakes/` - Food intake entity, DAO, and repository.
	- `fruit/` - Fruit info models, repository, and API service.
	- `genModel/` - Gemini GenAI response handling and UI state.
	- `patients/` - Patient entities, DAO, scores, and repository.
	- `tips/` - Stored tips, DAO, and repository.
	- `viewModels/` - Screen-specific MVVM logic.
- `navigation/` - Route definitions and bottom bar navigation.
- `screens/` - App screens such as login, welcome, home, insights, settings, questionnaire, and NutriCoach.
- `ui/theme/` - Theme, colors, typography, and styling.
- `util/` - Supporting utilities such as password hashing and patient database seeding.

## Getting Started
1. Obtain the source code by cloning the repository or downloading the ZIP.
2. Open the project in Android Studio.
3. Place the Gemini API key in `local.properties` as `apiKey=YOUR_API_KEY`.
4. Let Gradle sync finish and allow any required dependencies to download.
5. Run the app on an emulator or connected Android device.
6. Use the login flow to claim an account, complete the questionnaire, and explore the dashboard.

## Notes
- The app is designed to keep user state and data persistent across sessions until the user logs out.
- All major features are separated into reusable layers so the codebase remains easier to maintain and extend.
- The project uses local storage and network services together, so an active internet connection is needed for features that call external APIs or GenAI services.
