# FOODWISE Project Status
**Updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Branch:** main  
**M0:** Complete.  
**M1–M5:** Foundation implementation in progress; none is yet declared complete.

## Implemented and committed
- Architecture baseline: Android native Kotlin/Compose, React/TypeScript/Vite PWA, local-first guest mode, Room/SQLite on Android, no mandatory backend; ADR-009.
- UI foundation: forest-green/cream tokens and responsive direction; approved SVG comps remain references, not runtime screenshots.
- Android project: Gradle app module, Compose launcher screen, Room database v1.
- Database: Food, DataSource, FoodNutrient and FoodAllergen entities; DAO read/upsert/delete methods.
- Domain: explicit food states, nullable nutrient values, units, basis grams, source references and serving-size scaling.
- Web: React/TypeScript/Vite shell; guest food list stored locally in browser localStorage.
- Tests: Android unit tests for known/unknown nutrient scaling; Web tests for scaling, unknown preservation and invalid serving size.
- CI: m1-m5-build.yml builds Web and Android and uploads debug APK if Android build succeeds.

## Current CI evidence
- Web build and tests passed on run #47057923681: https://github.com/ishak6/FOODWISE/actions/runs/47057923681
- Android build/test was still running at last check. Do not treat it as passed until the run completes.
- Earlier Android run #47057760405 failed because SDK setup attempted to install obsolete tools; workflow corrected to install platform-tools, platform 35 and build-tools 35.0.0.
- Earlier M0 dataset-audit tests remain separately evidenced in M0_EXIT_REVIEW.md.

## M1–M5 remaining acceptance work
See M1_M5_CHECKLIST.md. Main gaps: architecture diagrams and repository/use-case proof; full screen-by-screen UI prototypes and theme/accessibility checks; Android build, wrapper and UI tests; Room schema export, migration and transactional tests; Web IndexedDB; canonical nutrient catalogue, source/food-code mapping, unit normalization, importer validation and nutrition expert review.

## Product/data release gates
All 15 modules remain in scope. Online AI is first (M14); Offline AI deferred to M15. FoodNetBD mirror authenticity and nutrition expert approval, FAO reuse/unit mapping, cookbook per-title rights, Bangladesh regulatory legal review, and FoodBD image dataset audit remain downstream gates. Do not silently import unverified data or convert unknown values to zero.

## Truthful delivery status
No production-ready app, APK verified on a physical device, deployed website, complete UI, or complete M1–M5 milestone closure is claimed. The committed app is an initial functional foundation (local food add/list on Android and Web), not the full FOODWISE product.