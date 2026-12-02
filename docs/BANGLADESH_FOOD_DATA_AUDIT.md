# M0 — Bangladesh Food Data & Regulatory Source Audit

**Date:** 2026-12-03  
**Status:** Evidence gathered; implementation-grade validation remains open  
**Scope:** Bangladesh food composition, bilingual coverage, packaged-food labelling and allergen safety.

## 1. Candidate food composition sources

### 1.1 Food Composition Table for Bangladesh (2013)
- Publisher/authors: Institute of Nutrition and Food Science and Centre for Advanced Research in Sciences, University of Dhaka; FAO record.
- Formats exposed by FAO: PDF and Excel workbook.
- The FAO record describes free access and identifies the 2013 table and electronic workbook.
- Source links:
  - FAO record: https://www.fao.org/food-composition/tables-and-databases/detail/(country--date)-title-1/en
  - PDF: https://www.fao.org/fileadmin/templates/food_composition/documents/FCT_10_2_14_final_version.pdf
  - XLSX: https://www.fao.org/fileadmin/templates/food_composition/documents/FCDB_7_4_14.xlsx
- Use: primary historical Bangladesh-specific baseline, subject to workbook inspection and explicit reuse/attribution review.
- Limitation: publication is from 2013; do not represent it as a current laboratory survey or assume every modern food/preparation variant is present.

### 1.2 FoodNetBD (2026, version 1)
- Dataset: 600 foods, 33 nutrient variables per 100 g edible portion, English and Bengali names, 56 CSV columns; published 2026-07-27.
- Declared license: Creative Commons Attribution 4.0 International (CC BY 4.0).
- Declared source hierarchy includes Bangladesh FCT, IFCT 2017, USDA FoodData Central and supplementary regional databases. Dataset description says rows include source citation, source type, completeness and energy-calculation method.
- Dataset page: https://data.mendeley.com/datasets/23f7yxnvy7/1
- DOI: https://doi.org/10.17632/23f7yxnvy7.1
- Use: high-priority machine-readable bilingual candidate, with attribution and license record retained.
- Safety limitation: disease tags are dataset annotations, not individualized medical advice, validated diagnosis, or a substitute for clinician/dietitian review. Do not use its safe/restrict/avoid tags as the sole clinical decision authority.
- Validation required before production: inspect actual CSV; validate schema and all 600 records; calculate missingness per nutrient and food; check duplicate/ambiguous foods, Bengali Unicode, source references, edible-portion basis, raw/cooked/dried/prepared state, unit consistency, implausible values, and source attribution. Cross-check a representative sample against the underlying FCT/IFCT/FDC references.

### 1.3 USDA FoodData Central and Open Food Facts
- Retain as supplementary sources only, with source-specific license and quality rules in DATA_SOURCE_AUDIT.md.
- Never silently merge values from different sources or preparation states. Each nutrient observation must retain source, source ID, date/version where available, unit, edible-portion basis, food state and derivation method.
- Open Food Facts community-submitted values require quality/provenance checks; product-label data must not be treated as analytical composition data.

## 2. Coverage benchmark — not yet measured
A numeric coverage percentage is deliberately **not** claimed yet. The dataset landing page establishes declared size and schema but does not provide a validated coverage matrix in the inspected page. M0 cannot close until the CSV/XLSX files are downloaded and audited.

Required benchmark groups:
- Staple grains and cereals (rice varieties, wheat, flour, flattened rice, puffed rice).
- Pulses/legumes (lentils, chickpeas, beans, peas).
- Fish and seafood (common freshwater and marine species; raw and cooked states).
- Meat, poultry and eggs.
- Milk and dairy.
- Vegetables, leafy greens, roots and tubers.
- Fruits and local/regional produce.
- Oils, fats, nuts and seeds.
- Spices, condiments, beverages and common prepared foods.
- Cooking/preparation variants: raw, boiled, steamed, fried, dried, fermented and mixed dishes where source data supports them.

For every benchmark group report:
1. Number of distinct foods and aliases.
2. Bengali-name coverage and Unicode integrity.
3. Nutrient completeness by field (not only overall average).
4. Percentage with explicit source citation and source type.
5. Percentage with known food state and edible-portion basis.
6. Duplicate, conflicting and suspicious-value counts.
7. Coverage gaps and fallback-source usage.

Unknown nutrient values remain null/unknown. Never convert missing values to zero.

## 3. Bangladesh packaged-food and allergen regulation
- FAOLEX indexes Bangladesh's Packaged Food Labelling Regulations, S.R.O. No. 93-Law/2017 (dated 2017-04-19), covering general packaged-food labelling, nutrition declarations, traceability and packaged/processed foods containing allergenic or intolerance-producing ingredients.
- Official BFSA page lists a 2023 packaged-food labelling regulation under **Draft Regulations for WTO Notification**. Treat it as a draft unless an authoritative Gazette/commencement source proves otherwise.
- Source links:
  - 2017 regulation record: https://faolex.fao.org/en/documents/LEX-FAOC248438/packaged-food-labelling-regulations-s-r-o-no-93-law-2017-bgd-2017
  - BFSA draft list: https://bfsa.gov.bd/pages/static-pages/6922dc26933eb65569e0ea67
  - Ministry of Food law/rules index: https://mofood.gov.bd/pages/static-pages/694032f235ce18e1c05648fd
- Do not claim legal compliance from an index/summary alone. Before a compliance claim, obtain the authoritative Gazette text, amendments, commencement status and legal review.
- App behaviour baseline: ingredient-level allergen matching is deterministic and conservative; unknown/ambiguous ingredient composition produces an uncertainty warning; cross-contact is not inferred absent evidence; user-defined allergies are not sent to cloud services without explicit consent.

## 4. Rights and attribution controls
- Store a source record for every imported dataset/version, including title, authors/institution, publication date/version, license, source URL, retrieval date and attribution text.
- CC BY 4.0 reuse requires attribution and license notice; preserve any dataset-specific notices and indicate modifications.
- A public landing page or free download does not by itself prove a cookbook or dataset is public domain or grant redistribution rights.
- Cookbook title/edition-level rights review remains a separate gate. No bulk import or redistribution of copyrighted cookbook text or images is approved.

## 5. M0 decision
**Decision:** Bangladesh-specific food composition candidates are sufficiently identified to proceed with a controlled data-validation spike in a later milestone, but production ingestion is not approved yet. Numeric coverage, actual file integrity, legal text review and clinical-safety review remain open. Keep M0 open until these checks have evidence.
