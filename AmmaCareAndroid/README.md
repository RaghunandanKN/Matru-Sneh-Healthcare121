# AmmaCare Android

AmmaCare is a Kotlin Android app based on the maternal-health SOP provided in `C:\Users\RAGHU\Downloads\README.md`.

## What is implemented

- Native Android app in Kotlin with Jetpack Compose.
- Five-screen flow: Dashboard, Kick Counter, Nutrition & Health, Health Alerts & History, and Settings.
- Offline-first local persistence for profile, language preference, kick events, and danger reports.
- 1-second kick tap debounce implemented in `KickDebouncer` with unit tests.
- English and Kannada UI copy for the core flows.
- Red Alert banner that appears across screens after reporting danger signs and requires acknowledgment.
- 7-day local kick history.
- Expected due date setting and dashboard countdown.
- Local nutrition guide seeded with common Karnataka-friendly foods.

## Open and run

1. Open this folder in Android Studio:

   `C:\Users\RAGHU\OneDrive\Desktop\PROJECTS\AmmaCareAndroid`

2. Let Android Studio sync Gradle.
3. Run the `app` configuration on an emulator or Android device.

## Tests

Run unit tests from Android Studio, or from a terminal that has Java/Gradle available:

```powershell
gradle testDebugUnitTest
```

This workspace has Android Studio's bundled Java, but `gradle`, `git`, and `kotlinc` were not available on PATH, so the project was not compiled locally during creation.

## Notes for production hardening

- Backend sync is represented by local `pending` sync state and ready-to-extend repository boundaries. Add API clients and WorkManager when the backend exists.
- `EncryptedSharedPreferences` is attempted first, with a normal `SharedPreferences` fallback so the app remains usable on devices where crypto setup fails.
- The app provides general guidance only and intentionally avoids diagnosis or treatment language.
