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
