# የመጽሐፍ ቅዱስ ዓለም
## Bible World Platform

An open-source, Amharic-first Bible learning, gaming, and exploration platform.

**Primary product name:** የመጽሐፍ ቅዱስ ዓለም  
**Repository:** `bible-world-platform`  
**Project status:** Foundation / pre-alpha  
**Languages:** Amharic first; English second  
**Initial client:** Android, with a web administration portal  
**Bible canon scope:** The 66-book Protestant canon (39 Old Testament, 27 New Testament)

## Vision

Make Scripture learning accessible, engaging, age-appropriate, and available to communities with limited connectivity and limited budgets. The platform will combine a Bible reader, structured learning, 2D and 3D educational games, family and church experiences, and contextual audio.

## Product principles

1. Scripture accuracy and transparent references come before game mechanics.
2. Amharic-first design, with reliable English support.
3. Child safety, privacy, and age-appropriate interaction are foundational requirements.
4. Offline-first learning for supported content and solo activities.
5. Open-source technologies and a no-paid-service-by-default operating model.
6. No gambling mechanics, loot boxes, pay-to-win advantages, or manipulative engagement patterns.
7. Distinguish Biblical text, historical evidence, interpretation, and fictional gameplay.
8. Public code does not mean unrestricted rights to Bible translations, music, fonts, images, or other assets.

## Planned technology baseline

| Area | Initial direction |
|---|---|
| Android application | Kotlin + Jetpack Compose |
| 2D/3D game runtime | Godot 4 |
| Backend API | Laravel |
| Database | PostgreSQL |
| Administration web | React / Next.js |
| Realtime features | WebSockets when required |
| Offline data | Android Room + versioned local content packs |
| CI | GitHub Actions free-tier-compatible workflows |

These are proposed engineering choices. Versions, integration boundaries, build size, and device compatibility must be validated before production commitments.

## Repository map

- `app/` — native Android application
- `apps/admin-web/` — web administration portal (planned)
- `backend/api/` — backend API (planned)
- `game-engine/` — Godot projects and shared game resources (planned)
- `content/` — structured, reviewed learning content
- `audio/` — licensed or original audio assets and metadata
- `assets/` — approved visual assets, including the Bible World brand source files
- `docs/` — product, architecture, safety, and editorial specifications
- `infrastructure/` — local development and deployment configuration
- `tools/` — validation and maintenance scripts

Directories will be populated incrementally; their presence does not imply that a component is implemented.

## Getting started

The Android foundation is in `app/`. Build requirements and commands are documented in [M1 Android foundation](docs/android/m1-android-foundation.md). Product and engineering boundaries are documented in:

1. [Bible World brand system](docs/design/brand-system.md)\n2. [Product requirements](docs/product/product-requirements.md)
3. [System architecture](docs/architecture/system-architecture.md)
4. [Bible canon policy](docs/bible/canon-66-books.md)
5. [Child protection baseline](docs/safety/child-protection.md)
6. [Contributing guide](CONTRIBUTING.md)
7. [Security policy](SECURITY.md)

The backend, web administration, Godot game runtime, real account services, and production content pipeline are not yet implemented.

## Cost and hosting policy

Development must be possible with free and open-source tools. Local development and self-hosting are the default. Before adopting any hosted service, document its free-tier limits, payment requirements, data location, export path, and a viable self-hosted alternative. Never assume a free tier is permanent or sufficient for production.

## Content and asset licensing

The repository's MIT license applies to project code only where applicable. It does **not** automatically license Bible translations, recordings, songs, photographs, illustrations, fonts, 3D models, or third-party materials. Every distributed asset must have recorded provenance and explicit reuse/distribution rights. Do not commit assets of uncertain licensing status.

## Current milestones

- **M0 — Engineering foundation:** product boundaries, architecture decisions, safety and editorial policies, contribution rules, and lightweight automated validation.
- **M1 — Android foundation:** Kotlin + Jetpack Compose shell, Amharic-first onboarding, age-band flow, basic navigation, theme and initial tests.\n- **Phase 1 — Brand system (in progress):** official bilingual identity, logo family, accessible color tokens, Android brand integration and validation.

Neither milestone authorizes production deployment or collection of user data. M1 onboarding is a UI foundation only; it does not create accounts or establish legal parental consent.
