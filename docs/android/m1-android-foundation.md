# M1 Android foundation

## Included

- Native Android application module using Kotlin and Jetpack Compose.
- Amharic-first onboarding with an Amharic/English UI switch.
- Age-band selection with a parent/guardian notice gate for ages 4–17; the adult band begins at age 18.
- A lightweight five-destination shell: Home, Bible, Play, Groups and Profile.
- Light/dark Material 3 palettes using the Android system's Ethiopic-capable sans-serif fallback.
- Unit tests for onboarding rules and a Compose instrumentation smoke test.
- Pull-request CI for repository validation, unit tests, instrumentation-test compilation and a debug APK build.

## Build baseline

- Android Gradle Plugin: 9.5.0
- Gradle: 9.7.0
- Kotlin / Compose compiler plugin: 2.4.10
- Compose BOM: 2026.09.00
- JDK: 17
- Android SDK platform: 37.0 (API 37)
- Android Build Tools: 36.0.0
- minSdk: 26

The versions are pinned and selected within the published Android Gradle Plugin / Kotlin Gradle Plugin compatibility range. All dependencies and CI actions are free/open-source or publicly available; no paid service is required.

## Local build

Install JDK 17, Android SDK platform 37.0, Build Tools 36.0.0 and Gradle 9.7.0, then run:

```sh
gradle --no-daemon :app:testDebugUnitTest :app:compileDebugAndroidTestKotlin :app:assembleDebug
```

The CI workflow provisions the pinned Gradle version and Android SDK components on a GitHub-hosted runner.

## Explicit scope limits

This is an application foundation, not a production-ready service. The onboarding state is in-memory/saveable UI state only. It does not create accounts, collect credentials, transmit age information, establish legally valid parental consent, or connect to a backend. Child account creation, verified guardian consent, secure identity, Bible content licensing and production data controls remain future release gates.

The Amharic UI currently relies on Android's system Ethiopic font fallback. No third-party font or media assets are bundled in this milestone.
