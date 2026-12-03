# FOODWISE Project Status

**Last updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Working branch:** main

## Current state
- Requirements traceability: FW-01–FW-15 and cross-cutting requirements committed; all 15 modules remain in scope.
- M0 feasibility: in progress. Official-source research, source rights audit, privacy/allergen baseline, risk register, Bangladesh food data and regulation source audit are committed.
- Bangladesh nutrition candidates: FAO Food Composition Table for Bangladesh (2013 PDF/XLSX) and FoodNetBD 2026 v1 (600 foods; 33 nutrient fields; English/Bengali names; declared CC BY 4.0). FoodBD 2025 is an image benchmark candidate (3,523 images; 67 categories; 1,837 nutrition-annotated images; declared CC BY 4.0). No dataset binary has yet been row-level/image-level audited; none is approved for production ingestion.
- Bangladesh labelling law: the Ministry of Food's official law list provides the Bengali Gazette PDF for S.R.O. 93-Law/2017; its identity/date/pages were cross-checked against the BG Press archive. The 2017 English translation contains an explicit allergen declaration section, but is unofficial. Full Bengali clause review, amendment/current-status verification and qualified legal review remain open (see `docs/BANGLADESH_LABEL_LAW_AUDIT.md`).
- Initial architecture options: ADR-001 through ADR-006 drafted as candidates; not final until M1 proof-of-concept. Owner's AI sequencing decision is recorded: Online AI first (M14), Offline AI later (M15); core app remains local-first.
- Android: Kotlin + Jetpack Compose proposed. Website: React + TypeScript leading candidate. Shared domain boundary remains open.
- Food data: USDA FDC and Open Food Facts remain supplementary candidates with different license/quality constraints.
- Recipe content: title/edition-level rights audit template and release gates committed; no cookbook has passed item-level review, so no bulk ingestion is approved.
- UI reference audit: six SVG comps plus one PNG are inventoried; screenshot comparison protocol is committed. No runtime screenshot exists because no app has been built.
- Safety/privacy: local-first, consent, data minimization and conservative allergen matching requirements documented; legal review remains open.
- UI/UX: premium iOS-inspired forest-green/cream direction documented; six SVG design comps committed, not running-app screenshots.
- Build environment: current container has Java 21 and Node 22/npm, but no Gradle, Android SDK or adb. Android build/run cannot be truthfully claimed from this container; a GitHub Actions runner must be validated for Android builds.
- M0 data validation tooling: deterministic streaming CSV audit CLI, five unit-test cases and a GitHub Actions workflow are committed. The original two unit tests and Python syntax compilation passed locally under Python 3.13.5 on 2026-12-03; the expanded five-test suite passed on GitHub Actions Python 3.12. GitHub Actions run #47043152695 for commit `eb3f0e1` completed successfully: five unit tests and syntax check passed. The auditor now streams records and flags malformed row widths, ambiguous comma numerics, duplicate normalized names and missing files. Publisher source CSV/XLSX files still need to be acquired and audited.
- Source implementation: not started. APK not built. Website not deployed. Runtime UI tests/screenshots not established.

- Data acquisition follow-up: publisher metadata for FoodNetBD v1 was cross-checked against NLM; FAO Bangladesh FCT official XLSX/PDF links and FoodBD v2 image benchmark were recorded. Binary downloads remain blocked; see `docs/BANGLADESH_DATA_ACQUISITION.md`.
- GitHub Actions trigger broadened to every push/PR on `main`; verified successful runs now exist for commits `fdfb12b`, `496cc44` and `31ce49e`. Latest run evidence is recorded in `docs/evidence/M0_CI_EVIDENCE_2026-12-03.md`.

- FAO Bangladesh FCT 2013 searchable PDF reviewed: 381 foods, 87 components, 15 food-group counts, 100 g edible-portion basis, unique food codes and raw/cooked yield-retention notes documented. XLSX cell-level audit and reuse clearance remain open; see `docs/FAO_BANGLADESH_FCT_2013_PDF_AUDIT.md`.

## Work log — 2026-12-03
1. Re-checked main and committed requirement traceability.
2. Added official-source feasibility notes for Android Compose, Kotlin web maturity, GitHub Pages, ONNX Runtime Mobile and food data APIs.
3. Added data source/content rights audit and M1 architecture decision candidates.
4. Added privacy, Android permissions, PWA storage durability and Codex-based allergen baseline.
5. Added initial project risk register.
6. Reviewed FAO's Bangladesh FCT 2013 PDF/XLSX record, FoodNetBD 2026 v1 metadata/license, and FoodBD 2025 image dataset metadata/license.
7. Verified the Bangladesh Government Press 09-May-2017 Extraordinary Gazette archive entry for S.R.O. 93-Law/2017.
8. Reviewed Bangladesh packaged-food labelling regulation index, USDA GAIN unofficial English translation (including allergen section), and BFSA's 2023 draft list.
9. Inspected local build environment; Android toolchain is absent here.
10. Re-fetched committed files from GitHub to verify publication.
11. Ran the committed dataset-audit unit tests locally: 2 tests passed; Python syntax compilation passed. Evidence: `docs/evidence/M0_LOCAL_TEST_RUN_2026-12-03.md`.
12. Verified GitHub Actions run #47042410983 on latest `main` commit `31ce49e`: audit-tool unit tests and Python syntax check passed.
13. Recorded the Bangladesh 2017 allergen declaration provisions and preliminary risk/cost scores; controlling-language legal review remains open.

## Next gates — M0 remains open
1. Obtain and audit actual Bangladesh FCT XLSX and FoodNetBD CSV with the committed audit harness; calculate food-group coverage and per-nutrient missingness.
2. Apply the committed cookbook rights audit to a real candidate title and perform a lawful sample import only if its license/permission permits it.
3. Complete clause-by-clause review of the now-located official Bengali Gazette PDF, verify subsequent amendments/current status with BFSA/legal records, and obtain qualified legal interpretation.
4. Define Online AI provider adapter, explicit consent, secure credential and free-tier/quota fallback architecture for the first AI implementation milestone; offline model license/size/device feasibility is deferred until M15.
5. Confirm target Android OS/device range and test GitHub Actions Android toolchain.
6. Complete dependency cost/risk scoring and architecture decision records.
7. Close source-data acquisition/audit, lawful cookbook sample import or owner-approved metadata-only decision, Online AI provider/credential/consent architecture, Android build-runner/device matrix and final legal review.
8. Conduct M0 exit review against every checklist item. Only then start M1.

## Truthful delivery status
No application code, APK, deployed website or runtime screenshot is claimed. The audit harness has local and GitHub Actions test evidence; real publisher dataset validation remains unverified. No milestone may be marked complete without its build/run/test evidence.
