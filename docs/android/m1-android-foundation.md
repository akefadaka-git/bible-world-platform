# M1 Android foundation

## Included

- Native Android application module using Kotlin and Jetpack Compose.
- Amharic-first onboarding with an Amharic/English UI switch.
- Age-band selection and a parent/guardian notice gate for ages 4–12.
- A lightweight five-destination shell: Home, Bible, Play, Groups and Profile.
- Light/dark Material 3 palettes using the Android system's Ethiopic-capable sans-serif fallback.
- Unit tests for onboarding rules and a Compose instrumentation smoke test.
- Pull-request CI for unit tests, instrumentation-test compilation and a debug APK build.

## Build baseline

- Android Gradle Plugin: 9.6.0
- Gradle: 9.9.3
- Kotlin / Compose compiler plugin: 2.5.0
- Compose BOM: 2026.12.00
- JDK: 17
- compileSdk / targetSdk: 37
- minSdk: 26

All dependencies and CI actions are free/open-source or publicly available. Versions are pinned; no dynamic dependency versions are used.

## Local build

Install JDK 17, Android SDK platform 37, Build Tools 37.0.0 and Gradle 9.9.3, then run:

```sh
gradle --no-daemon :app:testDebugUnitTest :app:compileDebugAndroidTestKotlin :app:assembleDebug
```

The CI workflow provisions the pinned Gradle version and Android SDK components on a GitHub-hosted runner.

## Explicit scope limits

This is an application foundation, not a production-ready service. The onboarding state is in-memory/saveable UI state only. It does not create accounts, collect credentials, transmit age information, establish legally valid parental consent, or connect to a backend. Child account creation, verified guardian consent, secure identity, Bible content licensing and production data controls remain future release gates.

The Amharic UI currently relies on Android's system Ethiopic font fallback. No third-party font or media assets are bundled in this milestone.
