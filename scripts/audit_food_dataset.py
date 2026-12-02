#!/usr/bin/env python3
"""Audit a locally supplied FoodNetBD-style CSV without changing source data.

Usage:
  python scripts/audit_food_dataset.py path/to/FoodNetBD.csv --report build/food-data-audit.json

The report is deterministic JSON. Missing nutrient values remain missing; this tool
never fills or converts them to zero. Column names are discovered conservatively.
"""
from __future__ import annotations

import argparse
import csv
import json
import math
import re
import sys
import unicodedata
from collections import Counter
from pathlib import Path
from typing import Any

EXPECTED_ROWS = 600
EXPECTED_COLUMNS = 56
NAME_ALIASES = {
    "english_name": {"englishname", "foodnameenglish", "nameenglish", "foodenglish"},
    "bengali_name": {"bengaliname", "foodnamebengali", "namebengali", "foodbengali"},
}
PROVENANCE_HINTS = ("source", "citation", "reference", "completeness", "energycalculation")
NON_NUTRIENT_HINTS = (
    "name", "food", "id", "code", "source", "citation", "reference", "tag",
    "group", "category", "state", "method", "note", "unit", "completeness",
    "calculation", "remark", "description",
)


def norm(value: str) -> str:
    return re.sub(r"[^a-z0-9]+", "", value.casefold())


def find_column(headers: list[str], aliases: set[str]) -> str | None:
    for header in headers:
        if norm(header) in aliases:
            return header
    return None


def parse_number(value: str) -> float | None:
    value = value.strip()
    if not value or value.casefold() in {"na", "n/a", "null", "none", "-", "unknown"}:
        return None
    try:
        result = float(value.replace(",", ""))
    except ValueError:
        return None
    return result if math.isfinite(result) else None


def audit(path: Path) -> dict[str, Any]:
    with path.open("r", encoding="utf-8-sig", newline="") as handle:
        reader = csv.DictReader(handle)
        headers = reader.fieldnames or []
        rows = list(reader)

    normalized_headers = [norm(h) for h in headers]
    duplicate_headers = sorted({h for h in normalized_headers if normalized_headers.count(h) > 1})
    english_col = find_column(headers, NAME_ALIASES["english_name"])
    bengali_col = find_column(headers, NAME_ALIASES["bengali_name"])
    if english_col is None:
        english_col = next((h for h in headers if "english" in norm(h) and "name" in norm(h)), None)
    if bengali_col is None:
        bengali_col = next((h for h in headers if "bengali" in norm(h) and "name" in norm(h)), None)

    missing_by_column: dict[str, int] = {}
    numeric_stats: dict[str, dict[str, Any]] = {}
    suspicious_negative: dict[str, int] = {}
    for header in headers:
        values = [str(row.get(header, "") or "").strip() for row in rows]
        missing = sum(v.casefold() in {"", "na", "n/a", "null", "none", "-", "unknown"} for v in values)
        missing_by_column[header] = missing
        key = norm(header)
        if any(hint in key for hint in NON_NUTRIENT_HINTS):
            continue
        numbers = [parse_number(v) for v in values]
        numbers = [v for v in numbers if v is not None]
        if numbers:
            numeric_stats[header] = {
                "numeric_count": len(numbers),
                "missing_or_non_numeric_count": len(rows) - len(numbers),
                "min": min(numbers),
                "max": max(numbers),
                "negative_count": sum(v < 0 for v in numbers),
            }
            if any(v < 0 for v in numbers):
                suspicious_negative[header] = sum(v < 0 for v in numbers)

    english_names = [str(r.get(english_col, "") or "").strip() for r in rows] if english_col else []
    bengali_names = [str(r.get(bengali_col, "") or "").strip() for r in rows] if bengali_col else []
    duplicate_english = [name for name, count in Counter(norm(n) for n in english_names if n).items() if count > 1]
    duplicate_bengali = [name for name, count in Counter(unicodedata.normalize("NFC", n) for n in bengali_names if n).items() if count > 1]
    bengali_unicode_rows = sum(any("\u0980" <= ch <= "\u09ff" for ch in name) for name in bengali_names)
    provenance_columns = [h for h in headers if any(hint in norm(h) for hint in PROVENANCE_HINTS)]

    issues: list[str] = []
    if len(rows) != EXPECTED_ROWS:
        issues.append(f"Expected {EXPECTED_ROWS} data rows from dataset description; found {len(rows)}.")
    if len(headers) != EXPECTED_COLUMNS:
        issues.append(f"Expected {EXPECTED_COLUMNS} columns from dataset description; found {len(headers)}.")
    if duplicate_headers:
        issues.append("Duplicate normalized column headers detected.")
    if not english_col:
        issues.append("Could not identify an English food-name column.")
    if not bengali_col:
        issues.append("Could not identify a Bengali food-name column.")
    if bengali_col and bengali_unicode_rows == 0:
        issues.append("No Bengali Unicode characters detected in the identified Bengali-name column.")
    if suspicious_negative:
        issues.append("Negative numeric values require field-specific expert review; they are not auto-corrected.")
    if not provenance_columns:
        issues.append("No obvious source/provenance/completeness columns detected.")

    return {
        "source_file": path.name,
        "encoding": "utf-8-sig",
        "rows": len(rows),
        "columns": len(headers),
        "headers": headers,
        "expected_shape": {"rows": EXPECTED_ROWS, "columns": EXPECTED_COLUMNS},
        "shape_matches_description": len(rows) == EXPECTED_ROWS and len(headers) == EXPECTED_COLUMNS,
        "name_columns": {"english": english_col, "bengali": bengali_col},
        "name_quality": {
            "english_non_empty": sum(bool(n) for n in english_names),
            "bengali_non_empty": sum(bool(n) for n in bengali_names),
            "bengali_unicode_rows": bengali_unicode_rows,
            "duplicate_english_normalized_values": len(duplicate_english),
            "duplicate_bengali_values": len(duplicate_bengali),
        },
        "missing_by_column": missing_by_column,
        "numeric_field_stats_candidate_only": numeric_stats,
        "suspicious_negative_values": suspicious_negative,
        "provenance_columns_detected": provenance_columns,
        "issues_requiring_human_review": issues,
        "limitations": [
            "Column discovery is heuristic; confirm the dataset data dictionary before interpreting fields.",
            "Negative values are flagged, not assumed invalid; nutrient-specific semantics require expert review.",
            "No nutrient values, disease tags, allergen status, or clinical recommendations are validated by this script.",
            "This report does not prove dataset completeness, analytical accuracy, legal suitability, or clinical safety.",
        ],
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("csv_file", type=Path)
    parser.add_argument("--report", type=Path)
    args = parser.parse_args()
    if not args.csv_file.is_file():
        parser.error(f"CSV file does not exist: {args.csv_file}")
    try:
        result = audit(args.csv_file)
    except (UnicodeError, csv.Error, OSError) as exc:
        print(f"Audit failed: {exc}", file=sys.stderr)
        return 2
    rendered = json.dumps(result, ensure_ascii=False, indent=2) + "\n"
    if args.report:
        args.report.parent.mkdir(parents=True, exist_ok=True)
        args.report.write_text(rendered, encoding="utf-8")
    print(rendered, end="")
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
