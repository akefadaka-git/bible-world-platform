# ADR 0001: Initial Technology Baseline

- **Status:** Proposed
- **Date:** 2026-12-29
- **Decision owners:** Project owner and maintainers

## Context

The project must support Android-first learning, 2D and 3D educational games, web administration, Amharic localization, offline use, and a constrained budget.

## Proposed decisions

- Android: Kotlin + Jetpack Compose.
- Game runtime: Godot 4.
- Backend: Laravel modular monolith.
- Database: PostgreSQL.
- Admin portal: React / Next.js.
- Local development: free/open-source tooling; self-hosting as the default deployment model.
- CI: GitHub Actions free-tier-compatible workflows.

## Rationale

This stack favors mature ecosystems, open tooling, native Android integration, and a separate game runtime. It avoids using a full 3D engine for ordinary account, Bible reading, and administration workflows.

## Consequences and validation

This is not yet a locked production architecture. Prototype Godot embedding and Android lifecycle integration before committing to large-scale game content. Verify exact supported versions, license compatibility, build reproducibility, performance on low-end Android devices, hosting requirements, and maintenance capacity.

## Alternatives

- Unity may be reconsidered if the project later requires a larger commercial 3D production pipeline and the licensing/cost model is acceptable.
- A pure native Android game layer may be considered for simple 2D experiences if Godot integration adds unjustified complexity.
