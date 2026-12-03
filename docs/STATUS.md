# FOODWISE Project Status
**Updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Branch:** main

## Milestone status
- M0: Complete.
- M1: Complete — ADR-009, architecture boundaries and Mermaid data-flow diagrams committed; Add/Delete use cases have tests.
- M2: Complete design baseline — brand tokens, SVG app identity, six core-screen design comps, 15-module screen specifications and navigation flows committed. This does not mean all UI screens are implemented.
- M3: Complete foundation — Android Kotlin/Compose and React/TypeScript/Vite PWA projects, manifest/service worker, CI. Web build/tests and Android assembleDebug/JVM unit tests passed on CI.
- M4: In progress — Room v1 Food/DataSource/FoodNutrient/FoodAllergen entities, source-linked foreign keys, atomic saveBundle, repository and IndexedDB v1. Room emulator instrumentation is being verified.
- M5: In progress — Kotlin/TypeScript food and nutrient contracts, expanded nutrient catalogue, nullable values, safe unit conversions, serving scaling, deterministic allergen status and source/license-gated import validator. Dataset-specific mapping and staging import remain open.

## Implementation delivered
- Android: local food add/list/remove UI using Compose, Room, repository and use cases.
- Web: guest food add/list/remove using IndexedDB; PWA manifest, FOODWISE SVG icon and offline app-shell service worker.
- Database: Room entities for food, source, nutrient and allergen records; source references, referential integrity, cascade delete and transactional bundle persistence.
- Nutrition: food-state and nutrient unit models; null remains unknown; mass conversions reject incompatible dimensions.
- Validation: import validator requires source ID, source food code and approved license; unapproved/unknown licenses are blocked.
- Design: all 15 modules have screen-level behavior/state specs; six core screen reference comps remain design references, not runtime screenshots.

## CI evidence
- Latest complete Web + Android build/unit-test run: https://github.com/ishak6/FOODWISE/actions/runs/47060005426
- On that run, Web install/tests/build passed and Android assembleDebug + testDebugUnitTest passed. Android emulator Room instrumentation was still in progress at last check.
- Latest M0 audit workflow after docs update: https://github.com/ishak6/FOODWISE/actions/runs/47060152702 — success.
- Earlier successful APK artifact exists on run #47059045851, but it predates the latest Add/Delete and Room transaction changes; do not use it as the current delivery APK.

## Remaining M4–M5 work
See M1_M5_CHECKLIST.md. Immediate gates: finish Room emulator instrumentation, retain generated Room schema artifact, add versioned migration test when schema changes, and complete source-specific FoodNetBD/FAO mapping plus staging import validation.

## External data/legal gates
FoodNetBD mirror authenticity, numeric-zero interpretation, FAO unit/food-state mapping, licensing and nutrition expert approval remain mandatory before production data ingestion. Cookbook rights checks remain M6/M7. Bangladesh regulatory legal review remains M13. Online AI is first (M14); Offline AI is deferred (M15).

## Truthful delivery status
This is a working foundation, not the complete FOODWISE product. No physical-device installation, production website deployment, full 15-module runtime UI, or final release is claimed. No screenshots are claimed as runtime evidence.