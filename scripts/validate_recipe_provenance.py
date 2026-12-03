#!/usr/bin/env python3
"""Validate recipe-source provenance and rights before any content import."""
from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path
from typing import Any
from urllib.parse import urlparse

ALLOWED_TEXT_LICENSES = {"public_domain", "CC-BY-4.0", "CC-BY-SA-4.0", "licensed", "permission_granted"}
REQUIRED_BOOK = ("title", "author", "publisher", "edition", "publication_year", "source_url")
REQUIRED_RECIPE = ("title", "page_start", "page_end", "ingredients", "method")
REQUIRED_RIGHTS = ("text_license_status", "underlying_work_status", "jurisdiction", "evidence_url", "attribution")


def is_http_url(value: Any) -> bool:
    if not isinstance(value, str):
        return False
    parsed = urlparse(value)
    return parsed.scheme in {"http", "https"} and bool(parsed.netloc)


def validate(record: dict[str, Any]) -> list[str]:
    errors: list[str] = []
    book = record.get("book")
    recipe = record.get("recipe")
    rights = record.get("rights")
    if not isinstance(book, dict):
        return ["book must be an object"]
    if not isinstance(recipe, dict):
        return ["recipe must be an object"]
    if not isinstance(rights, dict):
        return ["rights must be an object"]

    for field in REQUIRED_BOOK:
        if book.get(field) in (None, ""):
            errors.append(f"book.{field} is required")
    if book.get("publication_year") is not None and (
        not isinstance(book["publication_year"], int) or not 1400 <= book["publication_year"] <= 2100
    ):
        errors.append("book.publication_year must be a plausible integer year")
    if book.get("source_url") and not is_http_url(book["source_url"]):
        errors.append("book.source_url must be an HTTP(S) URL")

    for field in REQUIRED_RECIPE:
        if recipe.get(field) in (None, ""):
            errors.append(f"recipe.{field} is required")
    start, end = recipe.get("page_start"), recipe.get("page_end")
    if start is not None and (not isinstance(start, int) or start < 1):
        errors.append("recipe.page_start must be a positive integer")
    if end is not None and (not isinstance(end, int) or end < 1):
        errors.append("recipe.page_end must be a positive integer")
    if isinstance(start, int) and isinstance(end, int) and start > end:
        errors.append("recipe.page_start cannot exceed recipe.page_end")
    if not isinstance(recipe.get("ingredients"), list) or not recipe.get("ingredients"):
        errors.append("recipe.ingredients must be a non-empty list")
    if not isinstance(recipe.get("method"), str) or not recipe.get("method").strip():
        errors.append("recipe.method must be non-empty text")

    for field in REQUIRED_RIGHTS:
        if rights.get(field) in (None, ""):
            errors.append(f"rights.{field} is required")
    license_status = rights.get("text_license_status")
    if license_status not in ALLOWED_TEXT_LICENSES:
        errors.append("rights.text_license_status is not an approved import status")
    if rights.get("evidence_url") and not is_http_url(rights["evidence_url"]):
        errors.append("rights.evidence_url must be an HTTP(S) URL")
    if license_status == "CC-BY-SA-4.0":
        if rights.get("share_alike") is not True:
            errors.append("CC-BY-SA-4.0 imports must preserve share_alike=true")
        if not rights.get("attribution"):
            errors.append("CC-BY-SA-4.0 imports require attribution")

    assets = record.get("assets", {})
    if not isinstance(assets, dict):
        errors.append("assets must be an object")
        assets = {}
    if assets.get("image_included") is True:
        if not assets.get("image_license_status") or not assets.get("image_evidence_url"):
            errors.append("images require separate image_license_status and image_evidence_url")
        elif not is_http_url(assets["image_evidence_url"]):
            errors.append("assets.image_evidence_url must be an HTTP(S) URL")

    if record.get("generated_by_ai") is True and not record.get("ai_generation_disclosure"):
        errors.append("AI-generated recipe content requires an explicit disclosure")
    if record.get("record_status") != "test_fixture":
        errors.append("this validator accepts only explicitly marked test_fixture records")
    return errors


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("json_file", type=Path)
    args = parser.parse_args()
    try:
        record = json.loads(args.json_file.read_text(encoding="utf-8"))
        if not isinstance(record, dict):
            raise ValueError("top-level JSON value must be an object")
        errors = validate(record)
        if errors:
            print(json.dumps({"valid": False, "errors": errors}, ensure_ascii=False, indent=2))
            return 1
        print(json.dumps({"valid": True, "record": record}, ensure_ascii=False, indent=2))
        return 0
    except (OSError, json.JSONDecodeError, ValueError) as exc:
        print(f"Validation failed: {exc}", file=sys.stderr)
        return 2


if __name__ == "__main__":
    raise SystemExit(main())
