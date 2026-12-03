# M1–M5 Execution Checklist
**Current state:** Foundation implementation in progress. No M1–M5 milestone is declared complete until all exit evidence passes.

## M1 — Architecture
- [x] Choose native Kotlin/Compose Android and React/TypeScript PWA.
- [x] Choose Room/SQLite Android persistence and local-first guest model.
- [x] Record architecture boundaries and AI priority in ADR-009.
- [x] Add system context and data-flow diagrams.
- [ ] Prove repository/use-case boundaries with integration tests.
- [ ] Complete Online AI adapter/consent threat model (implementation remains M14).

## M2 — UI/UX
- [x] Record forest-green/cream visual tokens and responsive direction.
- [x] Preserve full screen inventory and approved design references.
- [x] Add primary navigation flow baseline.
- [ ] Complete all Android and Web screen specifications/prototypes.
- [ ] Add light/dark/system theme and navigation implementation.
- [ ] Verify accessibility, text scaling, responsive layouts and screenshot comparison.

## M3 — Project setup
- [x] Create Android Gradle project and Compose entry screen.
- [x] Create React/TypeScript/Vite PWA project shell.
- [x] Add GitHub Actions workflow for Web and Android build/test.
- [ ] Pass Android assembleDebug and unit tests on hosted runner.
- [ ] Add Gradle wrapper and reproducible local developer commands.
- [ ] Add Android instrumentation/UI tests and browser e2e tests.

## M4 — Database
- [x] Add Room/SQLite database version 1.
- [x] Add food, source, nutrient and allergen persistence entities and DAO operations.
- [x] Add browser IndexedDB guest-food storage and CRUD tests.
- [ ] Export and commit Room schema; add migration tests.
- [ ] Add repository/use-case layer and transactional multi-table writes.
- [ ] Add import/export, backup and delete tests.

## M5 — Food & nutrition schema
- [x] Add Kotlin and TypeScript food-state and nutrient-value contracts.
- [x] Preserve nullable unknown values and explicit nutrient units/basis.
- [x] Add deterministic serving-size scaling and unit tests.
- [x] Add canonical nutrient identifiers and safe mass-unit conversion.
- [x] Add source/license-gated food import validator.
- [ ] Add food-code/source provenance and quality/verification state end-to-end.
- [ ] Add ingredient/allergen evidence and conservative unknown state.
- [ ] Validate import pipeline against FoodNetBD and FAO audited files.
- [ ] Obtain nutrition expert review before production ingestion.

## Exit policy
M1–M5 are not complete while any unchecked acceptance item remains. Dataset mirror authenticity, expert review and licensing are production gates; no unverified data is silently promoted.