# System Architecture — Initial Baseline

**Status:** Proposed; implementation validation pending.

## 1. Architecture principles

- Modular monolith first; split services only when measured needs justify it.
- Backend is authoritative for identity, permissions, content publication, scoring, progression, and competitive results.
- Android owns native app lifecycle, account flows, accessibility, notifications, and offline data.
- Godot owns interactive game scenes and gameplay presentation, not identity or authoritative scoring.
- Content and asset delivery is versioned, integrity-checked, and rights-aware.
- Design for local development and self-hosting before selecting paid infrastructure.

## 2. Logical components

### Android client

Kotlin and Jetpack Compose provide onboarding, account settings, Bible reading, group navigation, accessibility, offline storage, and platform integration. Room is the proposed local database. A controlled bridge launches and communicates with embedded Godot game experiences.

### Game runtime

Godot 4 is the proposed 2D/3D runtime. Game projects consume signed/versioned content manifests and call backend APIs through a narrow integration boundary. The runtime must not contain secrets or decide authoritative competitive outcomes.

### Backend API

Laravel exposes versioned REST endpoints and, when required, authenticated realtime events. Domain modules include identity, profiles, Bible catalog, learning content, game sessions, groups, tournaments, safety, moderation, and administration.

### Database

PostgreSQL stores normalized domain records, authorization assignments, versioned content, game events, and audit records. Use UUID identifiers where appropriate, foreign keys, unique constraints, transactions, and indexes based on measured access patterns.

### Administration portal

React/Next.js provides permission-aware administration for Bible content, editorial review, game campaigns, audio licensing, organizations, safety cases, and operational audit.

## 3. Trust boundaries

- Client input is untrusted.
- All authorization is enforced server-side for each resource and action.
- Correct answers are not sent to clients before the relevant round closes.
- Score, XP, achievements, and leaderboard changes are server-validated and auditable.
- Child profile and guardian data are restricted to authorized relationships and staff roles.
- Content is not publishable until its required editorial and licensing gates pass.

## 4. Offline model

Cache only approved, licensed, versioned content. Solo activity can be recorded locally and synchronized idempotently. Offline competitive outcomes are not eligible for public rankings until validated by the server. Define conflict handling and deletion behavior before implementing synchronization.

## 5. Asset delivery

Use versioned manifests, checksums, resumable downloads, explicit platform/device requirements, and rollback-safe activation. Separate core assets from optional 2D, 3D, audio, language, and seasonal packs. Do not bundle large media unnecessarily in the initial Android download.

## 6. Initial API domains

Proposed API prefix: `/api/v1`.

- Authentication and current user
- Profiles, preferences, and guardian relationships
- Bible catalog, editions, and passages
- Learning content and question sets
- Game sessions, participants, answers, and results
- Learning progress and achievements
- Groups, memberships, and invitations
- Tournaments and disputes
- Safety reports and moderation
- Administration and audit

Detailed endpoint contracts must be versioned in OpenAPI before client integration.

## 7. Technology validation gates

Before selecting exact dependency versions or production deployment targets, validate:
- Android minimum/target SDK and supported reference devices.
- Godot Android export, Kotlin bridge, app size, memory, and lifecycle behavior.
- Laravel and PHP compatibility with selected hosting.
- PostgreSQL backup/restore and migration strategy.
- Web administration build and accessibility.
- CI availability and free-tier limits.
- Data residency, privacy, content licensing, and operational ownership.

## 8. Deployment posture

M0 and early development run locally and in free public CI where available. Production hosting, object storage, email/SMS, push services, and monitoring must be evaluated individually. No paid service is assumed, and no production data is collected until the relevant controls and operating plan are approved.
