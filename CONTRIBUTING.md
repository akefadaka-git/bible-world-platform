# Contributing

Thank you for helping build የመጽሐፍ ቅዱስ ዓለም (Bible World).

## Before contributing

- Read the product requirements and architecture documents.
- Read the security and child-protection policies.
- Check open issues and pull requests to avoid duplicate work.
- Keep changes focused and explain the user or engineering problem they solve.

## Branch and pull request conventions

- Keep `main` releasable.
- Use short-lived branches such as `feat/android-onboarding`, `fix/offline-sync`, or `docs/content-governance`.
- Submit changes through pull requests.
- Include a concise summary, rationale, test evidence, screenshots for UI changes, and known limitations.
- Do not merge failing checks or claim tests that were not run.
- Avoid force-pushing shared branches.

## Commit messages

Use clear prefixes where practical:

- `feat:` new functionality
- `fix:` defect correction
- `docs:` documentation
- `test:` tests
- `build:` build and tooling
- `security:` security or privacy improvement
- `refactor:` behavior-preserving restructuring

## Engineering expectations

- Prefer small, reviewable changes.
- Validate inputs at trust boundaries.
- Enforce authorization on the server, not only in the client.
- Use migrations for database changes and provide rollback considerations.
- Keep secrets, credentials, personal data, and production data out of Git.
- Add tests for scoring, permissions, age restrictions, content publication, and other critical behavior.
- Do not add paid dependencies or hosted services without documenting free/self-hosted alternatives and obtaining explicit project approval.

## Bible and learning content

Every question or learning item must include a precise Scripture reference, translation/edition provenance where applicable, language, difficulty, age suitability, explanation, and review status. Content must be reviewed before publication. Clearly distinguish Biblical text from commentary, historical reconstruction, and fictional game dialogue.

## Assets

Do not contribute media unless its source and redistribution rights are documented. A publicly viewable asset is not necessarily reusable. Include attribution and license metadata where required.

## Child safety

Do not add unrestricted child-to-adult messaging, public child contact details, precise location sharing, unmoderated user-generated worlds, or unsafe discovery features. Report suspected vulnerabilities privately according to SECURITY.md.

## Definition of done

A change is complete only when its acceptance criteria are met, relevant tests/checks pass, documentation is updated, and limitations are stated honestly.
