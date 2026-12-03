# Bangladesh food-data source acquisition and audit status

**Review date:** 2026-12-03  
**Repository:** FOODWISE, branch `main`  
**Purpose:** record verified publisher metadata and distinguish source discovery from actual binary validation.

## Source A — FoodNetBD v1

- Publisher record: https://data.mendeley.com/datasets/23f7yxnvy7/1
- DOI: 10.17632/23f7yxnvy7.1
- Publisher metadata says: 600 food items, 33 nutrient variables per 100 g edible portion, English and Bengali Unicode names, 56 CSV columns, primary file `FoodNetBD.csv`.
- Declared license: CC BY 4.0.
- NLM Dataset Catalog independently indexes the same dataset and license: https://datasetcatalog.nlm.nih.gov/dataset?q=0003214084
- Publisher's described provenance includes FCTB, IFCT 2017, USDA FoodData Central and regional sources; row-level source citation/completeness fields are claimed by the publisher.

**Validation state:** landing-page metadata corroborated; CSV binary not acquired in this execution. No row count, column schema, numeric range, missingness, duplicate, source-citation or disease-tag audit is claimed. CC BY 4.0 is the publisher-declared license and must be retained with attribution; it does not establish scientific validity.

## Source B — Food Composition Table for Bangladesh (2013)

- FAO record: https://www.fao.org/food-composition/tables-and-databases/detail/%28country--date%29-title-1/en
- Official Excel: https://www.fao.org/fileadmin/templates/food_composition/documents/FCDB_7_4_14.xlsx
- Official PDF: https://www.fao.org/fileadmin/templates/food_composition/documents/FCT_10_2_14_final_version.pdf
- Bibliographic record identifies the 2013 table by Shaheen et al., University of Dhaka INFS/CARS, ISBN 978-984-33-7522-3.
- FAO/INFOODS Asia directory also lists the Bangladesh 2013 table and Excel version: https://www.fao.org/infoods/infoods/tables-and-databases/asia/en/

**Validation state:** official source links and bibliographic identity verified. XLSX/PDF binaries were not successfully downloaded into the project execution environment, so sheet structure, food coverage, nutrient missingness, units, food-state labels and licensing/redistribution terms still require file-level review. Do not assume free access means unrestricted republication.

## Source C — FoodBD meal-image benchmark (separate modality)

- Publisher record, version 2: https://data.mendeley.com/datasets/xh3ghf3jbg/2
- DOI: 10.17632/xh3ghf3jbg.2
- Publisher metadata describes 3,523 smartphone meal images, 67 food categories, and 1,837 nutrition-annotated images; declared CC BY 4.0.
- Related paper/data description: https://pmc.ncbi.nlm.nih.gov/articles/PMC12801922/

**Validation state:** candidate only. No archive, image, polygon annotation, split leakage, label quality, consent, or model benchmark audit has been performed. Keep separate from nutrition composition tables.

## Acquisition blockers and next evidence

1. The current execution environment cannot directly retrieve the Mendeley file payloads; previous direct download attempts failed. Publisher metadata pages are accessible, but that is not equivalent to downloading the data.
2. FAO's official XLSX/PDF links are identified, but no local binary has been obtained and inspected.
3. When binaries become available, preserve the original file and checksum; record download date, version, license text, attribution, file inventory, sheet/column dictionary, and transformation history.
4. Run `scripts/audit_food_dataset.py` against the actual UTF-8 CSV. For XLSX, first perform a documented, loss-aware export to CSV per sheet; do not silently coerce blanks, units, or food states.
5. Nutrition experts must review nutrient definitions, source hierarchy, preparation states, energy calculations and anomalous values. Disease tags are not clinical guidance and must not drive medical recommendations without independent clinical review.

## Gate decision

**M0 data-source acquisition: BLOCKED / NOT COMPLETE.** Metadata discovery is complete for the sources above; source-file acquisition and row-level validation are not. No dataset is approved for production ingestion.
