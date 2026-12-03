#!/usr/bin/env python3
"""Audit a locally supplied FoodNetBD-style CSV without changing source data.

Usage:
  python scripts/audit_food_dataset.py path/to/FoodNetBD.csv --report build/food-data-audit.json

The report is deterministic JSON. Missing nutrient values remain missing; this tool
never fills or converts them to zero. It streams rows and flags malformed records.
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
EXTRA_FIELDS_KEY = "__foodwise_extra_fields__"
MISSING_TOKENS = {"", "na", "n/a", "null", "none", "-", "unknown"}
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
    return next((header for header in headers if norm(header) in aliases), None)


def parse_number(value: str) -> float | None:
    value = value.strip()
    if value.casefold() in MISSING_TOKENS:
        return None
    # Do not strip commas: "1,2" is ambiguous and must not silently become 12.
    try:
        result = float(value)
    except ValueError:
        return None
    return result if math.isfinite(result) else None


def audit(path: Path) -> dict[str, Any]:
    if not path.is_file():
        raise FileNotFoundError(f"CSV file does not exist: {path}")

    with path.open("r", encoding="utf-8-sig", newline="") as handle:
        reader = csv.DictReader(handle, restkey=EXTRA_FIELDS_KEY, restval=None)
        headers = reader.fieldnames or []
        normalized_headers = [norm(h) for h in headers]
        duplicate_headers = sorted(
            h for h, count in Counter(normalized_headers).items() if h and count > 1
        )
        blank_headers = [index for index, header in enumerate(headers, start=1) if not header.strip()]
        english_col = find_column(headers, NAME_ALIASES["english_name"])
        bengali_col = find_column(headers, NAME_ALIASES["bengali_name"])
        if english_col is None:
            english_col = next((h for h in headers if "english" in norm(h) and "name" in norm(h)), None)
        if bengali_col is None:
            bengali_col = next((h for h in headers if "bengali" in norm(h) and "name" in norm(h)), None)

        missing_by_column = Counter()
        numeric_acc: dict[str, dict[str, Any]] = {}
        suspicious_negative = Counter()
        english_counts = Counter()
        bengali_counts = Counter()
        english_non_empty = 0
        bengali_non_empty = 0
        bengali_unicode_rows = 0
        malformed_rows = []
        row_count = 0
        provenance_columns = [h for h in headers if any(hint in norm(h) for hint in PROVENANCE_HINTS)]

        for row in reader:
            row_count += 1
            extra = row.get(EXTRA_FIELDS_KEY)
            missing_cells = [h for h in headers if row.get(h) is None]
            if extra or missing_cells:
                malformed_rows.append({
                    "row_number": row_count + 1,
                    "extra_field_count": len(extra or []),
                    "missing_header_cells": missing_cells,
                })

            for header in headers:
                raw = row.get(header)
                value = "" if raw is None else str(raw).strip()
                if value.casefold() in MISSING_TOKENS:
                    missing_by_column[header] += 1

                key = norm(header)
                if any(hint in key for hint in NON_NUTRIENT_HINTS):
                    continue
                stats = numeric_acc.setdefault(header, {
                    "numeric_count": 0,
                    "missing_or_non_numeric_count": 0,
                    "min": None,
                    "max": None,
                    "negative_count": 0,
                    "zero_count": 0,
                })
                number = parse_number(value)
                if number is None:
                    stats["missing_or_non_numeric_count"] += 1
                else:
                    stats["numeric_count"] += 1
                    stats["min"] = number if stats["min"] is None else min(stats["min"], number)
                    stats["max"] = number if stats["max"] is None else max(stats["max"], number)
                    if number == 0:
                        stats["zero_count"] += 1
                    if number < 0:
                        stats["negative_count"] += 1
                        suspicious_negative[header] += 1

            if english_col:
                name = str(row.get(english_col) or "").strip()
                if name:
                    english_non_empty += 1
                    english_counts[norm(name)] += 1
            if bengali_col:
                name = str(row.get(bengali_col) or "").strip()
                if name:
                    bengali_non_empty += 1
                    bengali_counts[unicodedata.normalize("NFC", name)] += 1
                    if any("\u0980" <= ch <= "\u09ff" for ch in name):
                        bengali_unicode_rows += 1

    numeric_stats = {
        header: stats for header, stats in numeric_acc.items()
        if stats["numeric_count"] > 0
    }
    duplicate_english = sorted(name for name, count in english_counts.items() if name and count > 1)
    duplicate_bengali = sorted(name for name, count in bengali_counts.items() if name and count > 1)

    issues: list[str] = []
    if row_count != EXPECTED_ROWS:
        issues.append(f"Expected {EXPECTED_ROWS} data rows from dataset description; found {row_count}.")
    if len(headers) != EXPECTED_COLUMNS:
        issues.append(f"Expected {EXPECTED_COLUMNS} columns from dataset description; found {len(headers)}.")
    if duplicate_headers:
        issues.append("Duplicate normalized column headers detected.")
    if blank_headers:
        issues.append("Blank column headers detected.")
    if malformed_rows:
        issues.append(f"{len(malformed_rows)} rows have a different field count from the header.")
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
        "rows": row_count,
        "columns": len(headers),
        "headers": headers,
        "expected_shape": {"rows": EXPECTED_ROWS, "columns": EXPECTED_COLUMNS},
        "shape_matches_description": row_count == EXPECTED_ROWS and len(headers) == EXPECTED_COLUMNS,
        "name_columns": {"english": english_col, "bengali": bengali_col},
        "name_quality": {
            "english_non_empty": english_non_empty,
            "bengali_non_empty": bengali_non_empty,
            "bengali_unicode_rows": bengali_unicode_rows,
            "duplicate_english_normalized_values": len(duplicate_english),
            "duplicate_bengali_values": len(duplicate_bengali),
            "duplicate_english_examples": duplicate_english[:20],
            "duplicate_bengali_examples": duplicate_bengali[:20],
        },
        "missing_by_column": {h: missing_by_column[h] for h in headers},
        "numeric_field_stats_candidate_only": numeric_stats,
        "suspicious_negative_values": dict(suspicious_negative),
        "provenance_columns_detected": provenance_columns,
        "malformed_rows": malformed_rows[:100],
        "malformed_rows_truncated": len(malformed_rows) > 100,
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
    try:
        result = audit(args.csv_file)
        rendered = json.dumps(result, ensure_ascii=False, indent=2) + "\n"
        if args.report:
            args.report.parent.mkdir(parents=True, exist_ok=True)
            args.report.write_text(rendered, encoding="utf-8")
        print(rendered, end="")
    except (UnicodeError, csv.Error, OSError, ValueError) as exc:
        print(f"Audit failed: {exc}", file=sys.stderr)
        return 2
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
