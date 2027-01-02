# Amharic Scripture edition provenance and rights review

## Decision

Do not bundle or redistribute an Amharic Scripture corpus until the exact source edition, source file, editorial/transcription rights, scope, and redistribution terms are recorded and reviewed. The reader must keep edition identity visible and must never silently substitute a historic text for a modern translation.

## Candidate A — 1886/1887 historic Amharic Bible (full Bible)

Bibliographic research identifies The Holy Bible containing the Old and New Testaments [in Amharic], St. Chrischona, Mission-Press, 1886 (the Amharic text is reported as 1887), revised by J. M. Flad with assistance from Mika’el Aregawi. A specialist bibliography distinguishes the 1886/87 full Bible from the separately published New Testament and earlier Old Testament volumes.

A digital preservation catalogue points to the University of Hamburg digitized source and reports Public Domain Mark 1.0 / open access for a historic 1886 full-Bible scan (reported extent 756 + 275 pages). This is a strong candidate for an independent scan-to-text workflow, but the library's primary item-level rights statement and complete downloadable source must be rechecked before OCR, transcription, or redistribution. A third-party catalogue entry is not a substitute for the source library's own rights record.

**Do not reuse The Olam's reviewed transcription.** Its current edition notice states that its digital restoration, editorial work, formatting, and presentation are © 2026 The Olam, all rights reserved, and that redistribution/repackaging/bundling is not permitted without written permission. Its reader may be used as a bibliographic/quality-comparison reference only, not as a source for copying text or corrections.

## Candidate B — 1874 Amharic New Testament

Digital Bible Society / Find.Bible catalogue record AMHN74 identifies an 1874 revised Amharic New Testament in the Abu Rumi/Krapf/Flad line and labels the source Public Domain / OPEN. The linked Internet Archive item NewTestamentEthiopicAmharic1874Book1 describes itself as section 1 of a multi-section New Testament, but its own Usage field says CC BY-NC-ND 3.0. That conflict must be resolved with the rights holder/source institution before reuse. It is not a complete Bible and must never be represented as one.

## Candidate C — 1962/2003 United Bible Societies Amharic New Testament

eBible.org provides structured formats including USFM, USFX, VPL, and plain text, but identifies the translation as © 1962, 2003 United Bible Societies, with kind permission of the Bible Society of Ethiopia. Its stated terms require the full copyright statement for every non-commercial use and written permission from the Bible Society of Ethiopia for every commercial use. The available corpus is New Testament only (7,369 verses in the 66-book catalogue metadata), not a full Bible. Do not bundle it unless the product's non-commercial status is confirmed and all stated conditions are met; any commercial use requires the stated written permission.

## Primary source verification — University of Hamburg

The primary catalogue record is item PPN167284715X, shelfmark ML:Amh/1262, held by the Staats- und Universitätsbibliothek Hamburg / Asien-Afrika-Institut. Its item-level metadata identifies *The Holy Bible: containing the Old and New Testaments*, Amharic, London, British and Foreign Bible Society, 1886, extent 756 + 275 pages. The record explicitly states Open Access and **Public Domain Mark 1.0**. The persistent resolver is https://resolver.sub.uni-hamburg.de/kitodo/PPN167284715X and the IIIF Presentation 2 manifest is https://iiif.sub.uni-hamburg.de/object/PPN167284715X/manifest.

The manifest is accessible and declares 1,045 image canvases in one sequence, with three ranges:
- "The Holy Bible": 1,045 canvases (the outer range).
- "The holy Bible": 766 canvases (PHYS_0001–PHYS_0766).
- "The New Testament of our Lord an Saviour Jesus Christ, in Amharic": 275 canvases (PHYS_0767–PHYS_1041).

The remaining canvases PHYS_1042–PHYS_1045 are additional leaves/end matter. All 1,045 canvases expose image resources. The first full-Bible range is therefore 766 scan images, and the separately catalogued New Testament range is 275 images. This does not yet prove page-by-page completeness: the primary catalogue's stated 756 + 275 page extent differs from the IIIF ranges by 10 pages in the Bible range and four additional canvases. Reconcile title pages, preliminaries, blank leaves, and numbering against the scan sequence and contents before signing off completeness.

**Rights finding:** The primary item's explicit Open Access / Public Domain Mark 1.0 label is a sufficient documented basis to begin an independent preservation/OCR workflow on the library scans, subject to retaining the institution's attribution and source metadata. It does not grant rights in third-party OCR, transcription, editorial corrections, formatting, or derivative text created by another project. Do not copy The Olam's 2026 digital restoration; work from the Hamburg page images independently.

**Current state:** primary source and item-level rights label verified; manifest/ranges inventoried; no page images have yet been downloaded into this repository, no OCR has been run, no verse segmentation or proofreading is complete, and no edition pack is enabled. The text must remain unavailable in the app until independent OCR, scan-to-text proofreading, verse-boundary validation, canon completeness checks, and an edition manifest are complete.

## Current implementation boundary

- The app's 66-book catalogue is navigation metadata, not Scripture text.
- No candidate text is copied into the repository by this change.
- The full-text search engine is edition-scoped and accepts only verse records whose edition provenance has been established.
- Search must remain explicitly unavailable when no approved corpus is installed; never return fabricated/sample verses to users.
- Historic and contemporary editions must be selectable and labelled separately.
- Every imported corpus needs a manifest containing title, edition identifier, publication/revision year, source institution, source URL, rights basis, attribution text, scope, file SHA-256, import-tool version, and editorial review status.

## Required verification before enabling a corpus

1. Capture the primary library/catalogue item and its item-level rights statement.
2. Confirm all volumes/sections cover the intended 66-book canon and identify any missing books/pages.
3. Download source scans directly from the institution; record exact source filenames and SHA-256 values.
4. Run independent OCR; preserve the page image, raw OCR, corrected text, and correction log as separate artifacts.
5. Validate every book/chapter/verse boundary against the scan. Flag uncertain readings rather than silently guessing.
6. Have the corpus pass completeness checks and sample-by-sample image comparison before packaging.
7. Publish the edition manifest and required attribution with the app's downloadable/offline data pack.
8. Enable verse reading and full-text search only for the reviewed, redistributable pack.
