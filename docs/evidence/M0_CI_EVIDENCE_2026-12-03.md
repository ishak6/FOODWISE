# M0 CI Evidence — Dataset Audit Hardening

**Repository:** https://github.com/ishak6/FOODWISE  
**Branch:** `main`  
**Commit:** `eb3f0e1d779cbef11cdee04b3929eb80d6bf3b53`  
**Workflow run:** [#47043152695](https://github.com/ishak6/FOODWISE/actions/runs/47043152695)  
**Conclusion:** Success  
**Runner:** GitHub-hosted Ubuntu; Python 3.12

## Verified steps

| Step | Result |
|---|---|
| Checkout | Success |
| Set up Python | Success |
| Run audit tool unit tests | Success |
| Check Python syntax | Success |
| Complete job | Success |

The workflow runs:

```sh
PYTHONPATH=scripts python -m unittest discover -s tests -v
python -m py_compile scripts/audit_food_dataset.py
```

The expanded suite contains five tests covering:
1. Expected-shape reporting, missing-value counts and Bengali Unicode names.
2. Duplicate normalized English/Bengali names and negative numeric candidates.
3. Short/long CSV rows and rejection of ambiguous comma-formatted numbers.
4. Missing input-file handling.
5. Empty-file behavior and explicit schema issues.

## Implementation hardening in this commit

- Stream rows rather than retaining the entire CSV in memory.
- Report row-width mismatches with row numbers, missing header cells and extra-field counts.
- Do not silently turn an ambiguous value such as `1,2` into `12`.
- Preserve missing nutrient values as missing; never fill them with zero.
- Include bounded duplicate-name examples and cap malformed-row details in the JSON report.
- Keep negative numeric values as review flags, not automatic corrections.

## Scope limitations

This run validates the audit tool only. No publisher CSV/XLSX binary was available in CI, so no actual food coverage, nutrient missingness, source accuracy, clinical label or production-ingestion approval is claimed. Android and PWA builds are outside this workflow.

**Gate:** audit-tool regression suite and syntax check = DONE. Actual publisher-file audit = OPEN.
