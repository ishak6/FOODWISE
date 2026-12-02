# FOODWISE Project Status

**Last updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Working branch:** main

## Current state
- Requirements traceability: FW-01–FW-15 and cross-cutting requirements committed; all 15 modules remain in scope.
- M0 feasibility: in progress. Official-source research, source rights audit, privacy/allergen baseline, risk register, Bangladesh food data and regulation source audit are committed.
- Bangladesh nutrition candidates: FAO Food Composition Table for Bangladesh (2013 PDF/XLSX) and FoodNetBD 2026 v1 (600 foods; 33 nutrient fields; English/Bengali names; declared CC BY 4.0). Neither is approved for production ingestion until the source files and row-level quality/provenance are audited.
- Bangladesh labelling law: 2017 packaged-food labelling regulation identified in FAOLEX; BFSA's 2023 packaged-food labelling item is listed as a draft. Gazette/amendment/commencement review is still required.
- Initial architecture options: ADR-001 through ADR-006 drafted as candidates; not final until M1 proof-of-concept.
- Android: Kotlin + Jetpack Compose proposed. Website: React + TypeScript leading candidate. Shared domain boundary remains open.
- Food data: USDA FDC and Open Food Facts remain supplementary candidates with different license/quality constraints.
- Recipe content: title/edition-level rights audit required; no bulk cookbook ingestion approved.
- Safety/privacy: local-first, consent, data minimization and conservative allergen matching requirements documented; legal review remains open.
- UI/UX: premium iOS-inspired forest-green/cream direction documented; six SVG design comps committed, not running-app screenshots.
- Build environment: current container has Java 21 and Node 22/npm, but no Gradle, Android SDK or adb. Android build/run cannot be truthfully claimed from this container; a GitHub Actions runner must be validated for Android builds.
- Source implementation: not started. APK not built. Website not deployed. CI/tests not established.

## Work log — 2026-12-03
1. Re-checked main and committed requirement traceability.
2. Added official-source feasibility notes for Android Compose, Kotlin web maturity, GitHub Pages, ONNX Runtime Mobile and food data APIs.
3. Added data source/content rights audit and M1 architecture decision candidates.
4. Added privacy, Android permissions, PWA storage durability and Codex-based allergen baseline.
5. Added initial project risk register.
6. Reviewed FAO's Bangladesh FCT 2013 PDF/XLSX record and FoodNetBD 2026 v1 metadata/license.
7. Reviewed Bangladesh packaged-food labelling regulation index and BFSA's 2023 draft list.
8. Inspected local build environment; Android toolchain is absent here.
9. Re-fetched committed files from GitHub to verify publication.

## Next gates — M0 remains open
1. Obtain and audit actual Bangladesh FCT XLSX and FoodNetBD CSV; calculate food-group coverage and per-nutrient missingness.
2. Complete item-level cookbook/open-license source audit and a lawful sample import.
3. Verify authoritative Bangladesh Gazette text, amendments and commencement status for labelling/allergen rules.
4. Evaluate offline model license, artifact size and target-device runtime feasibility.
5. Confirm target Android OS/device range and test GitHub Actions Android toolchain.
6. Complete dependency cost/risk scoring and architecture decision records.
7. Conduct M0 exit review against every checklist item. Only then start M1.

## Truthful delivery status
No application code, APK, deployed website, automated test run or runtime screenshot is claimed. Current commits are planning/research artifacts only. No milestone may be marked complete without its build/run/test evidence.
