# M1 Android foundation

## Included

- Native Android application module using Kotlin and Jetpack Compose.
- Amharic-first onboarding with an Amharic/English UI switch. The brand mark, page heading, tab labels, drawer destinations and page content share the selected language state.
- Age-band selection with a parent/guardian notice gate for ages 4–17; the adult band begins at age 18.
- A destination registry that creates navigation entries and placeholder pages for the planned product surface before feature implementation.
- Five initial primary destinations: Home, Bible, Play, Groups and Profile; the full destination catalogue is available through the mobile drawer.
- Notifications and messaging entry points with explicit foundation-state empty screens. Messaging is not connected to a backend, and unrestricted direct messaging is not enabled for child accounts.
- Expanded Profile with learning summary, account shortcuts, privacy/safety entry point and navigation customization.
- Three interchangeable navigation presentations: bottom tabs, mobile drawer and sidebar/navigation rail.
- Navigation customization for destination visibility and ordering. Hiding a destination removes it from primary navigation only; all destinations remain available in the full drawer.
- Reserved destinations include Search, Bookmarks, Reading Plans, Audio Bible, Daily Verse, Prayer, Progress, Achievements, Leaderboard, Family, Friends, Church, Classroom, Discover, Downloads, Bible Studio, Game Studio, Music Studio, Events, Settings, Navigation Settings, Privacy & Safety, Help and About.
- Feature destinations not yet implemented show a clear placeholder instead of dead links. A destination is marked available only when its foundation screen is implemented; feature activation remains gated on implementation, tests, content rights and applicable child-safety review.
- Light/dark Material 3 palettes using the Android system's Ethiopic-capable sans-serif fallback.
- Unit tests for onboarding rules and Compose instrumentation coverage for onboarding, age boundaries, language synchronization, profile, notifications, messaging and navigation destinations.
- Pull-request CI for repository validation, unit tests, instrumentation-test compilation, debug APK build and hosted-emulator UI execution.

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

\`\`\`sh
gradle --no-daemon :app:testDebugUnitTest :app:compileDebugAndroidTestKotlin :app:assembleDebug
gradle --no-daemon :app:connectedDebugAndroidTest
\`\`\`

The CI workflow provisions the pinned Gradle version and Android SDK components on a GitHub-hosted runner. The hosted emulator uses software CPU emulation; UI acceptance must be inspected from connected-test XML and artifacts, not inferred from APK assembly.

## Explicit scope limits

This is an application foundation, not a production-ready service. The onboarding state, navigation preferences, notification inbox and message centre are currently local UI foundations only. They do not create accounts, collect credentials, transmit age information, send/receive messages, deliver push notifications, establish legally valid parental consent, or connect to a backend. Placeholder navigation does not mean the underlying feature is active.

Child account creation, verified guardian consent, secure identity, server-side authorization, moderation/reporting, message delivery controls, Bible content licensing and production data controls remain future release gates. Unrestricted direct messaging is not available for child accounts.

The Amharic UI currently relies on Android's system Ethiopic font fallback. No third-party font or media assets are bundled in this milestone.
