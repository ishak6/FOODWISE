#!/usr/bin/env python3
"""Inspect an XLSX food-composition workbook without rewriting source values.

This is a structural audit only. It does not interpret nutrient units, certify
scientific validity, or infer that blank cells mean zero.
"""
from __future__ import annotations

import argparse
import json
import sys
import zipfile
from pathlib import Path
from typing import Any

from openpyxl import load_workbook


def audit(path: Path) -> dict[str, Any]:
    if not path.is_file():
        raise FileNotFoundError(f"XLSX file does not exist: {path}")
    if not zipfile.is_zipfile(path):
        raise ValueError(f"Not a valid XLSX/ZIP container: {path}")

    workbook = load_workbook(path, read_only=False, data_only=False)
    sheets: list[dict[str, Any]] = []
    try:
        for worksheet in workbook.worksheets:
            non_empty_by_column: dict[str, int] = {}
            formula_count = 0
            non_empty_cells = 0
            rows_with_values = 0
            preview: list[list[str | int | float | bool | None]] = []

            for row_index, row in enumerate(worksheet.iter_rows(), start=1):
                row_values: list[str | int | float | bool | None] = []
                row_has_value = False
                for cell in row:
                    value = cell.value
                    if value is not None:
                        row_has_value = True
                        non_empty_cells += 1
                        col = cell.column_letter
                        non_empty_by_column[col] = non_empty_by_column.get(col, 0) + 1
                    if cell.data_type == "f":
                        formula_count += 1
                    if row_index <= 10:
                        if isinstance(value, (str, int, float, bool)) or value is None:
                            row_values.append(value[:160] if isinstance(value, str) else value)
                        else:
                            row_values.append(str(value)[:160])
                if row_has_value:
                    rows_with_values += 1
                if row_index <= 10:
                    preview.append(row_values)

            sheets.append({
                "title": worksheet.title,
                "state": worksheet.sheet_state,
                "max_row": worksheet.max_row,
                "max_column": worksheet.max_column,
                "merged_range_count": len(worksheet.merged_cells.ranges),
                "non_empty_cells": non_empty_cells,
                "rows_with_values": rows_with_values,
                "formula_count": formula_count,
                "non_empty_by_column": non_empty_by_column,
                "preview_first_10_rows": preview,
            })
    finally:
        workbook.close()

    return {
        "source_file": path.name,
        "format": "xlsx",
        "sheet_count": len(sheets),
        "sheets": sheets,
        "limitations": [
            "Structural inspection only; no nutrient semantics, units, food states or analytical accuracy are validated.",
            "Formula cells are counted but formulas are not recalculated.",
            "The first ten rows are previews only; header rows and data regions require human confirmation.",
            "Blank cells remain blank and are never interpreted as zero.",
            "This report does not establish redistribution rights or production approval.",
        ],
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("xlsx_file", type=Path)
    parser.add_argument("--report", type=Path)
    args = parser.parse_args()
    try:
        result = audit(args.xlsx_file)
        rendered = json.dumps(result, ensure_ascii=False, indent=2) + "\n"
        if args.report:
            args.report.parent.mkdir(parents=True, exist_ok=True)
            args.report.write_text(rendered, encoding="utf-8")
        print(rendered, end="")
    except (OSError, ValueError, zipfile.BadZipFile) as exc:
        print(f"Audit failed: {exc}", file=sys.stderr)
        return 2
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
