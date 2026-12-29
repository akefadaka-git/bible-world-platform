#!/usr/bin/env python3
"""Validate essential Bible World foundation files using Python's standard library."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1]
REQUIRED = [
    "README.md",
    "CONTRIBUTING.md",
    "SECURITY.md",
    "docs/product/product-requirements.md",
    "docs/architecture/system-architecture.md",
    "docs/bible/canon-66-books.md",
    "docs/safety/child-protection.md",
    "docs/decisions/0001-technology-baseline.md",
]

OLD_TESTAMENT = [
    "Genesis", "Exodus", "Leviticus", "Numbers", "Deuteronomy", "Joshua",
    "Judges", "Ruth", "1 Samuel", "2 Samuel", "1 Kings", "2 Kings",
    "1 Chronicles", "2 Chronicles", "Ezra", "Nehemiah", "Esther", "Job",
    "Psalms", "Proverbs", "Ecclesiastes", "Song of Solomon", "Isaiah",
    "Jeremiah", "Lamentations", "Ezekiel", "Daniel", "Hosea", "Joel",
    "Amos", "Obadiah", "Jonah", "Micah", "Nahum", "Habakkuk",
    "Zephaniah", "Haggai", "Zechariah", "Malachi",
]
NEW_TESTAMENT = [
    "Matthew", "Mark", "Luke", "John", "Acts", "Romans", "1 Corinthians",
    "2 Corinthians", "Galatians", "Ephesians", "Philippians", "Colossians",
    "1 Thessalonians", "2 Thessalonians", "1 Timothy", "2 Timothy", "Titus",
    "Philemon", "Hebrews", "James", "1 Peter", "2 Peter", "1 John",
    "2 John", "3 John", "Jude", "Revelation",
]


def fail(message: str) -> None:
    print(f"FAIL: {message}")
    sys.exit(1)


for relative in REQUIRED:
    path = ROOT / relative
    if not path.is_file() or path.stat().st_size == 0:
        fail(f"required file missing or empty: {relative}")

canon = (ROOT / "docs/bible/canon-66-books.md").read_text(encoding="utf-8")
old = re.search(r"## Old Testament — 39 books\n(.*?)(?=\n## New Testament)", canon, re.S)
new = re.search(r"## New Testament — 27 books\n(.*?)(?=\n## Data and editorial rules)", canon, re.S)
if not old or not new:
    fail("canon section headings not found")


def numbered_entries(section: str) -> list[str]:
    matches = re.findall(r"^(\d+)\.\s+(.+)$", section, re.M)
    expected_numbers = [str(index) for index in range(1, len(matches) + 1)]
    actual_numbers = [number for number, _ in matches]
    if actual_numbers != expected_numbers:
        fail("canon numbering must be consecutive and start at 1")
    return [name for _, name in matches]


old_books = numbered_entries(old.group(1))
new_books = numbered_entries(new.group(1))
if old_books != OLD_TESTAMENT:
    fail("Old Testament entries must match the exact 39-book canonical list and order")
if new_books != NEW_TESTAMENT:
    fail("New Testament entries must match the exact 27-book canonical list and order")
if len(set(old_books + new_books)) != 66:
    fail("canon must contain 66 unique book names")

readme = (ROOT / "README.md").read_text(encoding="utf-8")
if "የመጽሐፍ ቅዱስ ዓለም" not in readme:
    fail("primary Amharic product name missing from README")
if "MIT license applies to project code only" not in readme:
    fail("README must clarify that code license does not license media/content")

print("PASS: required foundation files are present")
print("PASS: canon matches the exact ordered 39-book Old Testament and 27-book New Testament")
print("PASS: canon contains 66 unique book names")
print("PASS: primary Amharic product identity and licensing boundary are documented")
