#!/usr/bin/env python3
"""Validate the Bible World Phase 1 brand assets and Android integration."""

from pathlib import Path
import re
import xml.etree.ElementTree as ET

ROOT = Path(__file__).resolve().parents[1]


def require(condition: bool, message: str) -> None:
    if not condition:
        raise SystemExit(f"FAIL: {message}")
    print(f"PASS: {message}")


def read(path: str) -> str:
    target = ROOT / path
    require(target.is_file(), f"required file exists: {path}")
    return target.read_text(encoding="utf-8")


def main() -> None:
    guide = read("docs/design/brand-system.md")
    mark = read("assets/brand/bible-world-mark.svg")
    lockup = read("assets/brand/bible-world-lockup.svg")
    vector = read("app/src/main/res/drawable/ic_bible_world_mark.xml")
    colors = read("app/src/main/java/et/bibleworld/app/ui/theme/Color.kt")
    theme = read("app/src/main/java/et/bibleworld/app/ui/theme/Theme.kt")
    app = read("app/src/main/java/et/bibleworld/app/ui/BibleWorldApp.kt")
    manifest = read("app/src/main/AndroidManifest.xml")
    amharic_strings = read("app/src/main/res/values/strings.xml")
    english_strings = read("app/src/main/res/values-en/strings.xml")

    for path, source in (
        ("assets/brand/bible-world-mark.svg", mark),
        ("assets/brand/bible-world-lockup.svg", lockup),
    ):
        root = ET.fromstring(source)
        require(root.tag.endswith("svg"), f"valid SVG XML: {path}")
        require(root.attrib.get("viewBox") is not None, f"scalable viewBox: {path}")

    ET.fromstring(vector)
    require(True, "valid Android vector drawable XML")

    for token, hex_value in {
        "WorldIndigo": "243B63",
        "WorldIndigoLight": "B7C7E5",
        "WorldTeal": "197D78",
        "WorldTealLight": "7CC8BE",
        "WorldGold": "E3AE4A",
        "WorldCoral": "E87962",
        "WarmCanvas": "FFF8EC",
        "DeepInk": "20283A",
        "NightBackground": "101827",
        "NightSurface": "1B2940",
    }.items():
        require(
            re.search(rf"val\\s+{token}\\s*=\\s*Color\\(0xFF{hex_value}\\)", colors) is not None,
            f"brand token {token} uses #{hex_value}",
        )

    require("ArnaGreen" not in colors + theme + app, "no ARNA color-token leakage in Android theme")
    require("ArnaGold" not in colors + theme + app, "no ARNA gold-token leakage in Android theme")
    require("R.drawable.ic_bible_world_mark" in app, "Android shell renders the Bible World mark")
    require('@drawable/ic_bible_world_mark' in manifest, "launcher icon uses the Bible World mark")
    require("የመጽሐፍ ቅዱስ ዓለም" in amharic_strings, "Amharic app name remains primary")
    require("Bible World" in english_strings, "English app name remains available")
    require("all-ages" in guide and "Amharic-first" in guide, "brand guide preserves all-ages Amharic-first scope")
    require("Tournament" in guide and "Discipleship" in guide, "brand guide preserves the 12 launch-mode scope")

    print("Bible World Phase 1 brand validation passed.")


if __name__ == "__main__":
    main()
