# TodoApp

A small two-screen to-do app in Kotlin using the classic View system (XML layouts,
no Compose), Material 3 theming, and an in-memory task repository.

## Screens

1. **Login** — sign in with the demo credentials below.
2. **Tasks** — add tasks, tap a task to toggle it done (✓ + strikethrough), and
   watch the "Active: N" counter update.

## Demo credentials

| Username | Password |
|----------|----------|
| `demo`   | `1234`   |

## Requirements

- JDK 17+
- Android SDK (platform 36); Android Studio installs this for you
- min SDK 26 (Android 8.0)

## Build

```sh
./gradlew assembleDebug
```

The APK lands in `app/build/outputs/apk/debug/`.

## Run

Open the project in Android Studio and press Run, or install directly:

```sh
./gradlew installDebug
```

## Tests

Espresso/androidTest dependencies are configured (`espresso-core`,
`espresso-contrib`, `androidx.test.ext:junit`, `androidx.test:rules`) with
`AndroidJUnitRunner` as the instrumentation runner. Run instrumented tests on a
connected device/emulator with:

```sh
./gradlew connectedDebugAndroidTest
```

`InMemoryTaskRepository.clear()` is available for resetting state between tests.
