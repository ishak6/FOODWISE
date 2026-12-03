# M0 local test-run evidence — 2026-12-03

## Scope
Validated the committed FOODWISE dataset-audit CLI test cases using the exact source files fetched from `main` at commit `1bdc59d462fb9b9b3005f56a7c9447a46768a410`.

## Environment
- Python: 3.13.5
- Test command: `PYTHONPATH=scripts python -m unittest discover -s tests -v`
- Syntax command: `python -m py_compile scripts/audit_food_dataset.py`

## Results
```text
test_flags_duplicate_names_and_negative_numeric_candidates ... ok
test_reports_shape_missing_values_and_bengali_unicode ... ok

----------------------------------------------------------------------
Ran 2 tests in 0.007s

OK
```

Python syntax compilation completed with exit code 0 and no output.

## What this proves
- The two current unit-test cases pass against the fetched CLI implementation.
- The tested paths cover missing nutrient values remaining missing, Bengali Unicode detection, provenance-column detection, shape mismatch reporting, normalized duplicate-name detection, and negative numeric candidate flagging.

## What this does not prove
- No publisher CSV/XLSX dataset was available; no real dataset rows, nutrient coverage, food-group distribution, or source provenance were audited.
- No GitHub Actions run was observed for the current workflow.
- This is a local test run in the assistant's isolated execution environment, not a build or test on the user's Android device.
- No Android app, website, APK, or runtime UI has been built or tested.

## Reproduction
From repository root:
```bash
PYTHONPATH=scripts python -m unittest discover -s tests -v
python -m py_compile scripts/audit_food_dataset.py
```
