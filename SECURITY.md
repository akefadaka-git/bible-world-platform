# Security Policy

## Scope

This policy applies to the Bible World Platform source code, build workflows, APIs, administration tools, and project-operated services.

## Reporting a vulnerability

Please do not publish exploitable vulnerability details in a public issue or pull request.

Use GitHub's private vulnerability reporting feature if it is enabled for this repository. Otherwise, contact the repository owner privately through a verified channel listed on the owner's GitHub profile. Include affected component, impact, reproduction steps, and any safe proof of concept. Do not include real children's personal information or production secrets.

## Response principles

- Acknowledge reports as soon as reasonably possible.
- Reproduce and assess impact before making claims.
- Prioritize exploitable authorization bypasses, account compromise, exposure of children's data, secret leakage, and remote code execution.
- Coordinate fixes and disclosure with the reporter.
- Do not publish personal data or exploit instructions while a vulnerability remains unresolved.

## Secure development baseline

- Server-side authorization for every protected resource.
- Least-privilege roles and administrative access.
- Secure password hashing and revocable sessions.
- Secrets supplied through environment or secret-management facilities, never committed.
- Input validation, output encoding, upload restrictions, rate limiting, and audit trails.
- Minimize collection of children's data and restrict staff access.
- Dependency and workflow review; pin or verify third-party actions before production use.
- Tested backup restoration and documented incident response before production.

## Supported versions

The project is pre-alpha. No production release is currently declared supported. Security reports are still welcome for the default branch and active pull requests.
