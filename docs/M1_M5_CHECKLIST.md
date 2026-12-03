# M1–M5 Execution Checklist
**Current state:** M0, M1 and M2 complete; M3 foundation exists but reproducibility/static-analysis/release setup gaps remain; M4–M5 are in progress. The complete project checklist is [MASTER_WORK_CHECKLIST.md](MASTER_WORK_CHECKLIST.md).

## M1 — Architecture — COMPLETE (2026-12-04)
- [x] Choose native Kotlin/Compose Android and React/TypeScript PWA.
- [x] Choose Room/SQLite Android persistence and local-first guest model.
- [x] Record architecture boundaries and Online-first AI priority in ADR-009.
- [x] Add system context, dependency, local-first, import, Online AI consent, optional sync and data-ownership diagrams.
- [x] Add repository/use-case boundary with unit-tested Add and Delete use cases.
- [x] Record local-first, privacy and no-client-secret constraints.
- [x] Assign ownership boundaries for all 14 active product contexts.
- [x] Finalize ADR-009 with platform, persistence, sync, Online AI and import decisions.
- [x] Record Online AI provider implementation/security proof as M14 work; current architecture contains one AI engine.

## M2 — UI/UX design baseline — COMPLETE
- [x] Record forest-green/cream visual tokens, typography, spacing and responsive direction.
- [x] Add FOODWISE SVG identity and PWA icon.
- [x] Preserve six approved core-screen SVG prototype comps and photo reference.
- [x] Write screen-by-screen specification for all 14 active modules.
- [x] Add primary navigation and screen-flow baseline.
- [x] Specify light/dark/system themes, accessibility, touch targets and responsive states.
- [ ] Implement and runtime-verify themes/navigation in the application (implementation/release gate, not design-baseline blocker).

## M3 — Project setup — IN PROGRESS
- [x] Create Android Gradle project, Compose launcher and application module.
- [x] Create React/TypeScript/Vite PWA with manifest, icon and service worker.
- [x] Add GitHub Actions build/test workflow.
- [x] Web install, unit tests and production build pass.
- [x] Android assembleDebug and JVM unit tests pass on hosted runner (#47179112913).
- [x] Pin JDK21, Gradle8.14.3, Android SDK/build-tools and Node22 toolchains in CI.
- [x] Android lintDebug passed in workflow #47183116988; Web npm audit, tests and build passed in workflow #47185123392.
- [x] ktlintCheck passed in workflow #47185123392.
- [x] Generate and commit standard Gradle Wrapper scripts/JAR with Gradle 8.14.3 distribution SHA-256; wrapper JAR checksum verified in bootstrap workflow #47183562367.
- [ ] Validate wrapper-based build and emulator tests on latest main CI.
- [x] Add ktlint formatting enforcement and Android lint / TypeScript static-analysis gates.
- [~] Web CycloneDX SBOM generated (85 components, all with license metadata; audit recorded in docs/WEB_DEPENDENCY_LICENSE_AUDIT.md); Android SBOM configured, awaiting latest CI. Ship third-party notices including CC-BY attribution.
- [~] Unsigned assembleRelease APK build and artifact retention are configured; production signing and release verification remain open.
- [ ] Full Android UI/browser end-to-end coverage is a later M17/M19 release gate.

## M4 — Database — IN PROGRESS
- [x] Add Room/SQLite database schema version 1 and configure Room schema export.
- [x] Add Food, DataSource, FoodNutrient and FoodAllergen tables.
- [x] Add source foreign keys, cascade behavior and atomic saveBundle transaction.
- [x] Add Food repository and Add/Delete use cases.
- [x] Add browser IndexedDB v1 guest-food storage and CRUD unit tests.
- [x] Pass Room database instrumentation test on Android emulator in CI #47179112913.
- [ ] Commit/review generated Room schema artifact and add migration tests when schema version changes.
- [ ] Add export/import, backup and restore tests.

## M5 — Food & nutrition schema — IN PROGRESS
- [x] Add Kotlin and TypeScript food-state and nutrient-value contracts.
- [x] Preserve nullable unknown values and explicit unit/basis; never default unknown to zero.
- [x] Add macro/micronutrient catalogue and safe mass-unit conversion.
- [x] Add serving-size scaling and tests.
- [x] Add source/license-gated FoodImportValidator and tests.
- [x] Add deterministic allergen evidence/status model; unknown is not allergen-free.
- [ ] Complete source-specific FoodNetBD/FAO field, unit and food-state mapping and staging-import validation.
- [ ] Nutrition expert review and production-data approval before ingestion.

## Exit policy
A milestone is complete only when its own acceptance criteria and evidence pass. Dataset provenance, expert approval and production licensing remain explicit gates; no unverified data is silently promoted. Online AI is planned at M14; Offline AI is outside current scope.
