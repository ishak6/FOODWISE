# FOODWISE Project Status

**Last updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Working branch:** main

## Current state
- Requirements traceability: FW-01–FW-15 and cross-cutting requirements committed.
- M0 feasibility: in progress; initial official-source research, data-source audit, privacy/allergen baseline and risk register committed.
- Initial architecture options: ADR-001 through ADR-006 drafted as candidates; not final until M1 proof-of-concept.
- Android: Kotlin + Jetpack Compose proposed. Website: React + TypeScript leading candidate. Shared domain boundary remains open.
- Food data: USDA FDC and Open Food Facts are candidate sources with different license/quality constraints; Bangladesh coverage benchmark remains open.
- Recipe content: title/edition-level rights audit required; no bulk cookbook ingestion approved.
- Safety/privacy: local-first, consent, data minimization and conservative allergen matching requirements documented; Bangladesh regulatory review remains open.
- UI/UX: premium iOS-inspired forest-green/cream direction documented; six SVG design comps committed, not running-app screenshots.
- Source implementation: not started. APK not built. Website not deployed. CI/tests not established.

## Work log — 2026-12-03
1. Re-checked main and committed requirement traceability.
2. Added official-source feasibility notes for Android Compose, Kotlin web maturity, GitHub Pages, ONNX Runtime Mobile and food data APIs.
3. Added data source/content rights audit and M1 architecture decision candidates.
4. Added privacy, Android permissions, PWA storage durability and Codex-based allergen baseline.
5. Added initial project risk register.
6. Re-fetched committed files from GitHub to verify publication.

## Next gates
1. Complete Android device/toolchain and representative food/cookbook coverage investigations.
2. Audit Bangladesh allergen/food-label requirements and finalize privacy data flows.
3. Complete M0 review and close only evidence-backed criteria.
4. Run M1 proof-of-concepts and finalize architecture decisions.
5. Complete M2 design system and screen flows; then begin M3 Android/PWA scaffold and CI.
6. Continue M4–M20 with build, test and runtime evidence at each gate.

## Truthful delivery status
No application code, APK, deployed website, automated test run or runtime screenshot is claimed yet. Current commits are planning/research artifacts only.
