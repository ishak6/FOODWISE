# FOODWISE M0 data audit tooling

This tooling is an M0 validation aid, not production nutrition data and not an app feature.

## Run the tests

```bash
PYTHONPATH=scripts python -m unittest discover -s tests -v
python -m py_compile scripts/audit_food_dataset.py
```

## Audit a source CSV

Download the source dataset yourself from its publisher, then run:

```bash
python scripts/audit_food_dataset.py /path/to/FoodNetBD.csv --report build/foodnetbd-audit.json
```

The report records the observed row/column shape, missing values by column, candidate numeric ranges, Bengali Unicode name coverage, duplicate normalized names, candidate negative values and detectable provenance columns.

**Important:** the script does not fill missing nutrient values, infer allergens, validate disease tags, or certify clinical accuracy. Heuristic column discovery requires confirmation against the publisher's data dictionary. It is not a substitute for a food-composition expert review.
