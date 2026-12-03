# M1–M5 Execution Checklist
**Current state:** M1–M3 foundations complete; M4–M5 implementation and evidence gates remain in progress.

## M1 — Architecture
- [x] Choose native Kotlin/Compose Android and React/TypeScript PWA.
- [x] Choose Room/SQLite Android persistence and local-first guest model.
- [x] Record architecture boundaries and Online-first AI priority in ADR-009.
- [x] Add system context and data-flow diagrams.
- [x] Add repository/use-case boundary with unit-tested Add and Delete use cases.
- [x] Record security, local-first and no-client-secret constraints.
- [ ] Online AI provider threat model and provider proof (M14 implementation gate).

## M2 — UI/UX
- [x] Record forest-green/cream visual tokens, responsive direction and typography.
- [x] Add FOODWISE SVG identity and PWA icon.
- [x] Preserve six approved core-screen SVG prototype comps and photo reference.
- [x] Write screen-by-screen specification for all 15 modules.
- [x] Add primary navigation and screen-flow baseline.
- [ ] Implement light/dark/system themes and production navigation.
- [ ] Runtime accessibility, text scaling, responsive screenshot comparison.

## M3 — Project setup
- [x] Create Android Gradle project, Compose launcher and application module.
- [x] Create React/TypeScript/Vite PWA with manifest and service worker.
- [x] Add GitHub Actions build/test workflow.
- [x] Web install, unit tests and production build pass.
- [x] Android assembleDebug and JVM unit tests pass on hosted runner (run #47060005426).
- [ ] Add Gradle wrapper for one-command local builds.
- [ ] Full Android UI and browser end-to-end tests (release verification).

## M4 — Database
- [x] Add Room/SQLite database schema version 1.
- [x] Add Food, DataSource, FoodNutrient and FoodAllergen tables.
- [x] Add source foreign keys, cascade behavior and atomic saveBundle transaction.
- [x] Add Food repository and Add/Delete use cases.
- [x] Add browser IndexedDB v1 CRUD storage and unit tests.
- [ ] Pass Room database instrumentation test on Android emulator (workflow run #47060005426 is in progress).
- [ ] Commit generated Room schema artifact and add migration test when schema version changes.
- [ ] Add export/import, backup and restore tests.

## M5 — Food & nutrition schema
- [x] Add Kotlin and TypeScript food-state and nutrient-value contracts.
- [x] Preserve nullable unknown values and explicit unit/basis; never default unknown to zero.
- [x] Add macro/micronutrient catalogue and safe mass-unit conversion.
- [x] Add serving-size scaling and tests.
- [x] Add source/license-gated FoodImportValidator and tests.
- [x] Add deterministic allergen evidence/status model; unknown is not allergen-free.
- [ ] Complete source-specific FoodNetBD/FAO field, unit and food-state mapping and staging-import validation.
- [ ] Nutrition expert review and production-data approval before ingestion.

## Exit policy
A milestone is complete only when its own acceptance criteria and evidence pass. Dataset provenance, expert approval and production licensing remain explicit gates; no unverified data is silently promoted. Offline AI remains deferred to M15; Online AI remains first at M14.