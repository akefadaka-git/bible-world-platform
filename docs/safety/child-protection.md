# Child Protection and Privacy Baseline

**Status:** Mandatory design constraints; legal review and implementation tests remain outstanding.

## 1. Core principles

- Child safety takes precedence over engagement, growth, and competitive features.
- Collect the minimum data necessary.
- Make age-appropriate experiences the default.
- Give guardians understandable controls where appropriate.
- Do not expose children's contact details or precise location.
- Do not profile children for targeted advertising or sell personal data.

## 2. Identity and age

Design age-aware onboarding and access controls without collecting unnecessary identity documents. Age assurance and guardian consent mechanisms must be reviewed against applicable Ethiopian law and other relevant jurisdictions before launch. Do not treat a self-declared age as verified where stronger assurance is legally or operationally required.

## 3. Social interaction

- No unrestricted child-to-adult direct messaging.
- No public child profiles containing contact information.
- Use controlled invitations and private groups with clear membership permissions.
- Provide report, block, and moderation pathways.
- Children use predefined safe interactions where appropriate.
- Voice, live chat, and user-generated public content remain disabled until a documented safety case and moderation capability are approved.

## 4. Guardian controls

Plan for guardian-linked accounts, consent records, child-appropriate settings, group permissions, interaction controls, screen-time options, and a way to report concerns. Access to a child's information must be limited to the authorized relationship and documented purpose.

## 5. Content and game design

- Age-rate stories, questions, audio, imagery, and interactions.
- Review frightening or emotionally intense content.
- Do not reward risky disclosure or contact with strangers.
- No gambling-style rewards, loot boxes, manipulative scarcity, or paid competitive advantage.
- Clearly label fictional game scenes and historical reconstructions.

## 6. Staff and moderation

Use least privilege, administrative MFA, access logging, case handling procedures, escalation rules, and staff training. Moderators should see only the information required to resolve a case. Define response and retention policies before operating a live community.

## 7. Data lifecycle

Document collection purpose, retention period, deletion, export, backup expiry, and access controls for every sensitive data category. Deletion must propagate to derived systems and expire from backups under a documented schedule.

## 8. Release gates

Do not launch child-facing social features until:
- Applicable legal review is complete.
- Guardian consent and age-appropriate controls are tested.
- Authorization and data isolation tests pass.
- Reporting, blocking, moderation, and escalation work end-to-end.
- Privacy notices and retention/deletion workflows are ready.
- Security review finds no unresolved critical or high-severity issues.
