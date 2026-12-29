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
    return re.findall(r"^\d+\.\s+.+$", section, re.M)

old_books = numbered_entries(old.group(1))
new_books = numbered_entries(new.group(1))
if len(old_books) != 39:
    fail(f"expected 39 Old Testament books; found {len(old_books)}")
if len(new_books) != 27:
    fail(f"expected 27 New Testament books; found {len(new_books)}")
if len(old_books) + len(new_books) != 66:
    fail("expected exactly 66 canon entries")

readme = (ROOT / "README.md").read_text(encoding="utf-8")
if "የመጽሐፍ ቅዱስ ዓለም" not in readme:
    fail("primary Amharic product name missing from README")
if "MIT license applies to project code only" not in readme:
    fail("README must clarify that code license does not license media/content")

print("PASS: required foundation files are present")
print("PASS: canon contains 39 Old Testament + 27 New Testament = 66 books")
print("PASS: primary Amharic product identity and licensing boundary are documented")
