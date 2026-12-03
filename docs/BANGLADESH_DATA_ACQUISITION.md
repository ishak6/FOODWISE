# Bangladesh food data acquisition update

**Review date:** 2026-12-03

## FoodNetBD: third-party GitHub mirror located

A public GitHub repository was found containing the path `data/raw/nutrition/FoodNetBD.csv`:

- Repository: https://github.com/minhaz2000/nirapod
- Pinned commit: `cd1f7bea96afe7b8c29919898e9f40240e89adbd`
- File path: `data/raw/nutrition/FoodNetBD.csv`
- Its README states that the CSV is the 600-food, 56-column FoodNetBD dataset, identifies the Mendeley v1 record and declares CC BY 4.0.
- Upstream publisher record: https://data.mendeley.com/datasets/23f7yxnvy7/1

**Trust boundary:** this is a third-party mirror, not the publisher's own file endpoint. Its README and the Mendeley/NLM metadata are consistent, but an independent byte-for-byte comparison against the publisher's original download has not been established. Do not silently promote the mirror to the canonical source. Preserve the publisher DOI, attribution and mirror provenance separately.

Mendeley Data's current API documentation says API access uses OpenID Connect/OAuth2 and requires client registration; its file listing/content endpoints are documented as authenticated. This explains why a direct unauthenticated API download is not a dependable route. The public landing page still offers a browser Download All control. See https://data.mendeley.com/api/docs/ and https://data.mendeley.com/datasets/23f7yxnvy7/1.

## Automated source-audit workflow

Workflow: `.github/workflows/m0-source-data-audit.yml`

- FoodNetBD job downloads the mirror at a pinned commit, records SHA-256 and provenance, and runs the existing streaming CSV auditor.
- FAO job downloads the official FAO XLSX, records SHA-256 and runs the structural XLSX auditor.
- Both jobs upload reports and source copies as workflow artifacts; neither source file is committed into the application repository.
- The workflow is intentionally triggered by changes to the audit workflow/script so the external source download is not repeated on every documentation commit.

## FAO workbook

Official source: https://www.fao.org/fileadmin/templates/food_composition/documents/FCDB_7_4_14.xlsx

The publisher directory notes that the Excel version is slow to download. A new GitHub-hosted runner workflow attempts a bounded retry download and audits the workbook if retrieved. No download or audit success is claimed until its workflow run finishes.

## Production ingestion gate

Even after a structural audit passes:
- confirm the mirror matches the publisher payload or obtain the official file;
- audit every source citation and value-level provenance;
- review nutrient definitions, units, food states, outliers and missingness with a qualified nutrition reviewer;
- verify redistribution terms and attribution;
- keep disease tags out of clinical decision-making unless independently validated.

No data is yet approved for production ingestion.


## Actual binary audit results — 2026-12-03

### FoodNetBD CSV (third-party mirror, not yet canonical)

- Downloaded at pinned mirror commit: `cd1f7bea96afe7b8c29919898e9f40240e89adbd`.
- SHA-256: `e7a79d6239b0ff5ee65bcf027f8cee91115d3ed8447a082dddd5afc674664115`.
- Structural audit: 600 rows × 56 columns; exact publisher-described shape.
- English and Bengali name fields populated in all 600 rows; Bengali Unicode detected in all 600 rows.
- No blank cells in the 56 columns; no normalized duplicate English names; 38 repeated Bengali labels.
- Source citation, source type, completeness score and energy method populated for all rows.
- Completeness score median 0.879, minimum 0.182; 30 rows score below 0.7 and 71 below 0.8.
- Important warning: many nutrient fields contain numeric zero values (e.g. Vitamin D 432/600, Vitamin B12 388/600, beta-carotene 325/600, fibre 225/600). These may be true zeros or missing-value conventions. Do not treat them as verified zeros until source-level review; do not automatically convert them to null.
- A screening-only 4/9/4 energy comparison found 4 Atwater-labelled rows differ by more than 20 kcal/100g; Direct measurement and Modified Atwater rows have larger differences, which require method-specific expert review rather than automatic correction.
- No missing-cell rate can be inferred from this file because all cells are populated. Completeness scores and zero-value patterns must be assessed separately.
- Evidence artifact: GitHub Actions run #47046646081, artifact `foodnetbd-source-audit`.

### FAO Bangladesh FCT 2013 XLSX (official FAO download)

- Downloaded from the official FAO XLSX URL.
- SHA-256: `899a0346fd8a8e0cc65c87688ae719cd7d3f0c99bf15c2aa8a53ce2314cfa9e0`.
- Workbook has 11 sheets: Introduction, Components, Key Foods, Retention & Yield Factors, UserDB_Main_table, amino acids, fatty acids, antioxidants, antinutrients, sugar and bibliography.
- Main table: 381 coded foods, 15 food-group codes; matches the published PDF's stated food count.
- Main table is formatted to 256 columns but substantive data occupies A:AK; many trailing columns are empty formatting.
- Among 381 coded foods, Bengali and English names and source/bibliography identifiers are populated. Scientific names are blank for 45 foods; edible-portion coefficient is blank for 28.
- Nutrient missingness varies by component: magnesium 19/381 (5.0%), potassium 11/381 (2.9%), sodium 15/381 (3.9%), Vitamin A RAE 51/381 (13.4%), alpha-carotene 183/381 (48.0%), total cryptoxanthin 194/381 (50.9%), Vitamin E 135/381 (35.4%), folate 85/381 (22.3%). See the audit artifact for every component.
- Energy is stored as mixed text (kcal/kJ) in the main table and needs an explicit parser/data dictionary; it must not be naively imported as a single numeric field.
- Workbook also contains retention/yield factors and separate nutrient annexes; these must be modelled deliberately, not flattened into the primary table.
- Evidence artifact: GitHub Actions run #47046646081, artifact `fao-bangladesh-xlsx-audit`.

### Current data gate

The binary acquisition and structural audit steps are now complete. Production ingestion remains blocked pending source-to-publisher verification for the mirror, scientific/nutrition review, unit and food-state mapping, zero-versus-unknown resolution, license/attribution sign-off and expert approval. Neither dataset is approved as clinically safe or production-ready.
