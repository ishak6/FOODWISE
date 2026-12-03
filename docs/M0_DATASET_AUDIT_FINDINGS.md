# M0 dataset audit findings — 2026-12-03

## Evidence and reproducibility

GitHub Actions workflow run: https://github.com/ishak6/FOODWISE/actions/runs/47046646081

Artifacts:
- foodnetbd-source-audit
- fao-bangladesh-xlsx-audit

The exact downloaded files and JSON audit reports are retained in those workflow artifacts (expiry shown by GitHub Actions). SHA-256 values and source commit are recorded in docs/BANGLADESH_DATA_ACQUISITION.md.

## FoodNetBD

- Shape: 600 rows × 56 columns; matches the publisher description.
- Both English and Bengali names present on every row; Bengali Unicode in all 600.
- 0 duplicate normalized English names; 38 repeated Bengali labels. Repeated Bengali labels are not automatically errors because variants may differ; require canonical disambiguation by food ID, English name, category and preparation.
- All cells populated, so blank-cell missingness is 0% in this mirror. This does not prove nutrient completeness: 30 rows have Data_Completeness_Score below 0.7 and 71 below 0.8.
- Numeric zeros are frequent: Vitamin D 432/600 (72.0%), Vitamin B12 388/600 (64.7%), beta-carotene 325/600 (54.2%), Vitamin C 257/600 (42.8%), fibre 225/600 (37.5%), Vitamin A 178/600 (29.7%), total sugars 177/600 (29.5%) and carbohydrate 136/600 (22.7%). Zero may be biologically valid or used as a missing placeholder; source-by-source verification is mandatory.
- Energy-method screen: 362 Atwater, 188 Direct measurement, 50 Modified Atwater. A simple 4/9/4 screen has median absolute difference 2.5 kcal/100g for Atwater rows; four differ by >20 kcal/100g. This is a triage signal only, not a verdict: carbohydrate definitions and method-specific calculations must be reviewed.
- High-priority anomaly for expert review: Stevia Powder row reports 0 kcal but macronutrients imply a large energy value. Other spices and oils have large direct/modified-method residuals.
- 8 rows marked Analytical, 592 Compiled. Source citations exist for all rows but source identity and exact nutrient-value mapping must be checked.
- Disease tags are publisher-generated annotations, not clinical advice. FOODWISE must not treat them as safe/avoid recommendations.

## FAO Bangladesh FCT 2013 workbook

- 11 sheets; main table has 381 coded foods across 15 food groups.
- Main table columns A:AK contain substantive content; worksheet formatting extends to 256 columns.
- 45 scientific names and 28 edible-portion coefficients are blank.
- Nutrient missingness by field among 381 coded foods includes: magnesium 19 (5.0%), potassium 11 (2.9%), sodium 15 (3.9%), Vitamin A RAE 51 (13.4%), alpha-carotene 183 (48.0%), total cryptoxanthin 194 (50.9%), Vitamin E 135 (35.4%), folate 85 (22.3%).
- Some zero values coexist with blanks; preserve both states distinctly.
- Energy cells contain mixed text with kcal/kJ and require a dedicated parser and component definitions sheet.
- Retention/yield factors and annex sheets for amino acids, fatty acids, antioxidants, antinutrients and sugar must be handled separately.

## Data decision

Neither dataset is production-ready. FoodNetBD's mirror is not yet independently byte-verified against Mendeley's publisher payload. Both sources need nutritionist review, source mapping, unit/state reconciliation, zero-vs-unknown decisions and licensing/attribution approval. Unknown values must remain null; source-reported zeros must be retained as reported but marked unverified until source evidence supports them.
