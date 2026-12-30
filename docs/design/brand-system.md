# Bible World brand system

**Product identity:** የመጽሐፍ ቅዱስ ዓለም  
**English name:** Bible World  
**Short name:** Bible World  
**Positioning:** An Amharic-first, all-ages Bible learning, play, exploration and discipleship platform.

This identity belongs only to Bible World. It is not a Kal Studio or Maale Arna brand extension.

## Brand idea

**A world opened by the Word.** The identity combines an open Bible (learning and Scripture), a globe/horizon (discovery across ages and communities), and a small guiding star (curiosity and direction). The mark is intentionally welcoming rather than childish: it must work for children, youth, adults, families, classrooms, teams and churches.

## Name and language

- Lead with the Amharic name in Amharic-first experiences: **የመጽሐፍ ቅዱስ ዓለም**.
- Use **Bible World** as the English name and secondary lockup.
- Keep Amharic first in navigation, onboarding, learning content and product communications; English is the second language.
- Do not shorten or transliterate the official Amharic name in the primary lockup.
- The brand must not imply that games replace Scripture, church, family or discipleship.

## Logo family

- **Primary mark:** open-book pages under a globe arc with a guiding star, on an indigo rounded-square field.
- **Primary lockup:** mark + Amharic name, with English name as a supporting line.
- **English lockup:** mark + “Bible World”.
- **App icon:** mark only, with clear padding at small sizes.
- Use the SVG in `assets/brand/` as the editable source of truth. The Android vector drawable mirrors the mark for native rendering.
- Keep clear space around the mark equal to at least one quarter of its width. Do not stretch, rotate, recolor individual parts, add shadows, or place it on low-contrast imagery.

## Color tokens

| Token | Hex | Role |
|---|---|---|
| World Indigo | `#243B63` | Primary identity, trust, headings |
| World Indigo Light | `#B7C7E5` | Dark-theme primary |
| World Teal | `#197D78` | Learning, positive action, secondary |
| World Teal Light | `#7CC8BE` | Dark-theme secondary |
| World Gold | `#E3AE4A` | Discovery, achievement, highlights |
| World Coral | `#E87962` | Warm accent; never the only status signal |
| Warm Canvas | `#FFF8EC` | Light-theme background |
| Deep Ink | `#20283A` | Primary text |
| Night Background | `#101827` | Dark-theme background |
| Night Surface | `#1B2940` | Dark-theme cards and surfaces |
| Muted Ink | `#667085` | Secondary text on light surfaces |

Use indigo/teal for primary actions and gold/coral for accents. Do not use color alone to communicate correctness, safety, age, status or permissions. Pair status with text or an icon.

Core text pairings are selected to meet WCAG AA contrast for normal text: white on indigo (11.17:1), white on teal (4.95:1), deep ink on gold (7.31:1), deep ink on coral (5.15:1), muted ink on warm canvas (4.71:1), and warm text on night background (15.92:1). Recheck contrast whenever a token or opacity changes.

## Typography

- Prefer **Noto Sans Ethiopic** for Amharic and **Noto Sans** for Latin where available.
- Use Android/system sans-serif fallback until a font family is selected, licensed and packaged. Do not bundle an unverified font file.
- Preserve Ethiopic glyph shaping, punctuation, numerals and line-height. Do not artificially letter-space Amharic.
- Use a clear hierarchy: display/headline for page purpose, title for cards and sections, body for reading, label for controls.
- Keep reading text comfortable and scalable; never reduce Scripture text to fit a decorative layout.

## Shape, iconography and motion

- Use rounded rectangles with a consistent 12–24 dp radius range; reserve pill shapes for compact filters and status chips.
- Icons should be simple, recognizable and consistent in stroke weight. Use text labels alongside navigation icons.
- Use subtle motion for orientation and feedback, not reward pressure. Respect reduced-motion/system animation settings.
- Characters and illustrations are a separate art-direction phase. They must not be used to make the entire product look child-only.

## Product-wide rules

- One coherent visual language across Android, games and web administration, adapted to each platform.
- All-age visual hierarchy: playful where helpful, calm and readable for study, dignified for family/church and adult experiences.
- The 12 launch modes remain in scope: Solo, Family, Friends, Church, Kids, Youth, Academic, Classroom, Couples, Community, Discipleship and Tournament.
- Safety, privacy, accessibility and content provenance are product requirements, not decorative brand attributes.
- Do not use gambling-like visual mechanics, loot-box imagery, punitive streak loss or manipulative scarcity.

## Phase 1 acceptance checklist

- [x] Official Amharic and English names defined.
- [x] Distinct Bible World logo mark and lockup source files created.
- [x] Color tokens and light/dark roles defined.
- [x] Amharic/English typography and fallback rules documented.
- [x] Android theme no longer uses ARNA-named color tokens.
- [ ] Verify rendered logo and text on supported physical Android devices.
- [ ] Review visual contrast and scaling on device before accepting the phase.
