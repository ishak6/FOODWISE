# FOODWISE Project Status

**Last updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Working branch:** main

## Current state
- Requirements traceability: FW-01–FW-15 and cross-cutting requirements committed.
- M0 feasibility: in progress; framework, hosting, AI-runtime and data-license research is recorded in FEASIBILITY_RESEARCH.md and DATA_SOURCE_AUDIT.md.
- Initial architecture options: ADR-001 through ADR-006 drafted as candidates; not final and not yet backed by project proof-of-concept.
- Android: Kotlin + Jetpack Compose proposed.
- Website: React + TypeScript proposed as leading candidate; Compose Web remains subject to maturity/proof-of-concept.
- Shared domain: language-neutral contracts first is a proposed low-risk approach; KMP remains open pending interop experiment.
- Data: USDA FDC and Open Food Facts are candidates with different license and quality constraints. Recipe rights require title/edition-level review.
- UI/UX: premium iOS-inspired forest-green/cream direction documented; six SVG design comps committed. They are not running-app screenshots.
- Source implementation: not started. APK not built. Website not deployed. CI/tests not established.

## Work log — 2026-12-03
1. Re-checked main and committed requirement traceability.
2. Added official-source feasibility notes for Android Compose, Kotlin web maturity, GitHub Pages, ONNX Runtime Mobile and food data APIs.
3. Added data source/content rights audit.
4. Drafted six M1 architecture decision candidates.
5. Re-fetch committed files to verify publication.

## Next gates
1. Complete M0 device/toolchain, representative dataset, cookbook sample, privacy and allergen taxonomy investigations.
2. Close M0 with source-backed feasibility and owner-visible decisions.
3. Run M1 proof-of-concepts and finalize architecture ADRs.
4. Complete M2 screen flows/design tokens; then begin M3 app/PWA scaffold and CI.
5. Continue M4–M20 with build, test and runtime evidence at each gate.

## Truthful delivery status
No application code, APK, deployed website, automated test run or runtime screenshot is claimed yet. Current commits are planning/research artifacts only.
