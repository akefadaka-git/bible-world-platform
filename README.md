# የመጽሐፍ ቅዱስ ዓለም

**Bible World** is an open-source, Amharic-first Bible gaming, learning and exploration platform.

## Repository status

- M0: engineering and product foundation (review in [PR #1](https://github.com/akefadaka-git/bible-world-platform/pull/1)).
- M1: Android application foundation (this branch / stacked review).
- The project is in early development. No production backend, accounts, multiplayer service or release build is claimed.

## Android app

The native Android application is in `app/`. It uses Kotlin, Jetpack Compose and Material 3. The first screen is Amharic-first onboarding with an English switch, age-band selection and a parent/guardian notice for younger audiences. After onboarding, the shell exposes Home, Bible, Play, Groups and Profile destinations.

See [M1 Android foundation](docs/android/m1-android-foundation.md) for pinned toolchain versions, build commands and scope limits.

## Product principles

- Exactly 66 books in the initial Protestant canon (39 Old Testament, 27 New Testament).
- Amharic first; English second.
- Age-appropriate experiences and child protection by design.
- Open-source and free-tier-friendly technology.
- Bible text, translations, music, fonts and media require their own rights and licensing review; the repository's MIT code license does not grant those rights.

## Project documentation

- [Product requirements](docs/product/product-requirements.md)
- [System architecture](docs/architecture/system-architecture.md)
- [66-book canon](docs/bible/canon-66-books.md)
- [Child protection](docs/safety/child-protection.md)
- [Technology decision](docs/decisions/0001-technology-baseline.md)
- [Contributing](CONTRIBUTING.md)
- [Security](SECURITY.md)
