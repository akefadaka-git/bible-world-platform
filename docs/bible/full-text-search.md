# Full-text Scripture search

## Search contract

- Search one explicitly selected Scripture edition at a time; never mix translations or revisions in a result list.
- Search verse bodies, not just book names. A result contains the edition ID, canonical book ID/order, chapter, verse, and exact source text.
- Support Amharic and English queries according to the selected edition's language.
- Normalize Unicode to NFC and treat punctuation as word boundaries. Preserve the original verse text for display.
- Do not transliterate Amharic, stem words, or substitute similar-looking Ethiopic characters without a separately reviewed linguistic policy.
- Match all query terms; rank exact phrase matches first, then preserve canonical book/chapter/verse order.
- Support optional book filtering and a bounded result count.
- Search results must always display the edition label and verse reference.
- If no approved corpus is installed, show a clear unavailable state. Never synthesize Scripture text.

## Current code

ScriptureSearchIndex is a deterministic, edition-scoped in-memory search engine. It implements conservative Unicode normalization, Ethiopic/Latin punctuation handling, all-term matching, phrase-first ranking, canonical-order tie breaking, book filtering, and result limits.

Unit tests use synthetic non-Scripture strings solely to validate search mechanics. Those fixtures are not Bible content and must never be surfaced in the reader.

## Next data integration

The approved edition import should produce a validated verse pack and manifest. The Android repository can then load the selected pack and supply its verse records to ScriptureSearchIndex. For a full 66-book edition, use an on-device indexed store (SQLite FTS4 or an equivalent bounded local index) rather than loading all verse text repeatedly during each keystroke. Keep the original source text immutable; normalized search text is an index field only.
