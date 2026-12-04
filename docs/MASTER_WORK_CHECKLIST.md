# FOODWISE Master Work Checklist (Single Source of Truth)

**Repository:** https://github.com/ishak6/FOODWISE  
**Branch:** `main`  
**Last verified:** 2026-12-04  
**Checklist version:** 1.0  
**Purpose:** Track every agreed product, platform, data, AI, quality and release requirement. Update this file whenever work changes. Never mark an item complete without implementation plus appropriate evidence.

## Status legend

- [x] **DONE** — implemented and evidence checked.
- [~] **PARTIAL** — some implementation exists; listed acceptance criteria remain open.
- [ ] **TODO** — not implemented or not verified.
- [D] **DEFERRED** — deliberately scheduled later; not silently dropped.
- [!] **BLOCKED / EXTERNAL GATE** — needs an external decision, data permission, service configuration or owner action.
- A passing build does not mean the product feature is complete. Design mockups are not runtime screens. A deployed shell is not a completed module.

## Verified snapshot

| Area | Status | Evidence / limitation |
|---|---|---|
| M0 requirements and audit harness | [x] Done | M0 audit workflow #47179112805 passed. |
| M1 architecture | [x] Done | ADR-009 finalized; system, dependency, local-first, import, Online AI consent, optional sync and 14-context ownership diagrams committed. |
| M2 design baseline | [x] Done | Tokens, six core design comps, screen specifications for all 14 active modules. Design comps are not runtime UI. |
| M3 Android/Web foundations | [~] Partial | Verified Gradle Wrapper committed; ktlintCheck passed in #47186489981; Web tests/build/npm audit/SBOM passed; Android SBOM, release build, unit/instrumentation verification and third-party notices remain in validation. |
| M4 database foundation | [~] Partial | Room v1 + IndexedDB CRUD; Room emulator instrumentation passed in #47179112913. Backup/restore and migration coverage remain open. |
| M5 food/nutrition schema | [~] Partial | Contracts, null semantics, units, source/license validator and allergen evidence model exist. Dataset-specific mapping/import and expert approval remain open. |
| Website/PWA | [~] Partial | Responsive shell deployed by workflow #47179112789; core food CRUD/theme/navigation exist, many modules are still placeholders. |
| Dependency security CI | [x] CI gate passed | Workflow #47179112789 dependency-fix and high-severity audit steps passed. This is not a complete application security audit. |
| Android device installation / real-device UI | [ ] Not verified | Hosted assemble and emulator instrumentation are not proof of physical-device installation or full UI walkthrough. |
| Full 14-module product | [ ] Not complete | See module-by-module checklist below. |
| Online AI | [ ] Not implemented | Active product scope; implement after core food workflows. |

| Final release audit | [ ] Not started | M18–M19. |

**Latest CI evidence**
- M0 audit: https://github.com/ishak6/FOODWISE/actions/runs/47179112805
- Android + Web build, unit tests and Room emulator instrumentation: https://github.com/ishak6/FOODWISE/actions/runs/47179112913
- Website security checks, tests, production build and Pages deployment: https://github.com/ishak6/FOODWISE/actions/runs/47179112789
- Expected Pages URL: https://ishak6.github.io/FOODWISE/ (workflow passed; still verify actual page rendering in browser/device before calling website acceptance complete).

---

# Part A — Milestone checklist (M0–M19)

## M0 — Requirements, feasibility and audit harness
- [x] Capture product vision, platform scope and zero-budget constraint.
- [x] Record all 14 active product modules; Offline AI is excluded from current scope.
- [x] Record Guest Mode, local-first, optional account/sync and privacy principles.
- [x] Record Online AI as the only currently planned AI engine.
- [x] Define cookbook-first sourcing and copyright/licensing boundaries.
- [x] Define nutrition provenance, food-state, null/unknown and unit rules.
- [x] Define deterministic allergen safety and price provenance requirements.
- [x] Create dataset audit tooling and automated tests.
- [x] Create XLSX/data-audit validation tooling and tests.
- [x] Create recipe provenance validation rules and tests.
- [x] Run M0 audit workflow successfully (#47179112805).
- [x] Synchronize M0 checklist with the user's latest scope decision (2026-12-04).

## M1 — Architecture and technical decisions
- [x] Native Android Kotlin + Jetpack Compose architecture.
- [x] React + TypeScript + Vite PWA architecture.
- [x] Android Room/SQLite and Web IndexedDB local persistence decision.
- [x] Repository/use-case boundaries and initial Add/Delete use cases.
- [x] Guest-first/local-first data flow and privacy boundaries.
- [x] Record architecture decisions in ADR-009.
- [x] Define Online AI provider/security boundary.
- [x] Complete architecture diagrams for sync, Online AI provider boundary, import pipeline and all 14 module data-ownership contexts.
- [x] Review architecture for all 14 active bounded contexts before implementation; repeat for any future scope addition.

## M2 — UI/UX design system and specification
- [x] Forest-green + warm-cream/white visual direction.
- [x] Dark forest/charcoal theme direction.
- [x] Typography, spacing, radii, icon and component tokens.
- [x] FOODWISE visual identity and PWA icon baseline.
- [x] Six core screen design comps.
- [x] Screen-by-screen specification for all 14 active modules.
- [x] Primary navigation and flow baseline.
- [x] Define runtime UI acceptance rules: mockups are not runtime UI; every visible control must work and be tested.
- [x] Assign runtime screen, theme, accessibility and visual-regression implementation to the owning feature/platform milestones (M6–M17), not the design-only M2 gate.

## M3 — Project setup, CI and developer experience
- [x] Android Gradle/Compose project foundation.
- [x] Web React/TypeScript/Vite project foundation.
- [x] PWA manifest, icon and service-worker app shell.
- [x] GitHub Actions build/test workflows.
- [x] Web tests and production build pass in latest CI.
- [x] Android assembleDebug and JVM unit tests pass in latest CI.
- [x] Pin JDK/Gradle/Android SDK/Node toolchains in CI.
- [x] Generate and commit standard Gradle Wrapper scripts/JAR with pinned Gradle 8.14.3 distribution SHA-256; official wrapper JAR checksum verified in bootstrap workflow #47183562367.
- [ ] Verify wrapper-based build and emulator tests on latest main.
- [x] Add Android lintDebug, Web npm audit --audit-level=high, TypeScript build and ktlintCheck gates; lint/audit/typecheck and ktlint passed in CI.
- [~] Generate CycloneDX SBOMs for Web and Android; Web SBOM passed (85 components with license metadata; see WEB_DEPENDENCY_LICENSE_AUDIT.md); Android SBOM run pending. Ship third-party notices including CC-BY attribution.
- [~] Unsigned release APK build and artifact retention configured; validate the artifact in CI. Production signing/keystore and final release verification remain open.
- [ ] Add PR checks and branch protection policy if desired/available.
- [ ] Add reproducible release build, signing configuration and artifact retention policy.

## M4 — Database, persistence, migration and backup
- [x] Room v1 schema and entities: Food, DataSource, FoodNutrient, FoodAllergen.
- [x] Referential integrity, foreign keys and cascade behavior.
- [x] Atomic transactional saveBundle.
- [x] Repository and Add/Delete use cases.
- [x] IndexedDB v1 local guest food store and CRUD tests.
- [x] Room in-memory emulator instrumentation test passed in CI #47179112913.
- [ ] Commit and review exported Room schema JSON in app/schemas.
- [ ] Add migration framework and migration tests for every future schema version.
- [ ] Implement user-controlled JSON/CSV data export with versioned format.
- [ ] Implement backup creation and backup integrity/checksum validation.
- [ ] Implement restore preview, validation, conflict handling and rollback on failure.
- [ ] Implement Web IndexedDB export/import and schema upgrade tests.
- [ ] Test app upgrade with existing user data; prove no data loss.
- [ ] Test low storage, interrupted write, corrupted import and recovery.
- [ ] Add database deletion/account deletion and clear-local-data flows.
- [ ] Document retention, backup location, encryption and user data ownership.

## M5 — Food identity, nutrition and source data
- [x] Food states: raw, cooked, dried, frozen, canned, prepared, unknown.
- [x] Nutrient amount nullable; unknown is null, never fabricated zero.
- [x] Explicit nutrient unit and basis grams.
- [x] Nutrient catalogue covering macros, fats, fibre, sugars, cholesterol, vitamins, minerals and choline.
- [x] Safe compatible mass-unit conversion.
- [x] Serving scaling preserves unknown values.
- [x] Source/license-gated import validator.
- [x] Deterministic allergen evidence/status model; unknown is not allergen-free.
- [ ] Verify each dataset's source authenticity, version, date, field meanings and license.
- [ ] Build source-specific FoodNetBD mapping; validate zero/null/missing semantics.
- [ ] Build source-specific FAO mapping; validate units, food states and food codes.
- [ ] Map source food codes to stable FOODWISE food IDs with duplicate/alias handling.
- [ ] Normalize units and basis without losing original source values.
- [ ] Preserve raw/cooked/dried/prepared distinctions; never silently substitute.
- [ ] Add staging import, validation report, rejected-row report and repeatable import.
- [ ] Add provenance and license/attribution display on food/nutrient detail.
- [ ] Have qualified nutrition/domain reviewer approve production dataset and mappings.
- [ ] Run coverage, outlier, duplicate, missing-value and regression audits before production import.
- [ ] Add dataset update/versioning and correction/retraction workflow.

## M6 — Recipe engine and recipe data model
- [ ] Design recipe, ingredient, instruction, serving, time, cuisine, diet, allergen, nutrition and source entities.
- [ ] Build recipe CRUD and local persistence.
- [ ] Build ingredient-to-food mapping with quantity and unit semantics.
- [ ] Build serving scaling and recipe nutrition/cost calculation.
- [ ] Build recipe validation and provenance/license validator.
- [ ] Preserve source title, author, publisher, edition/year, page, ISBN/source URL and license/permission status.
- [ ] Distinguish original source recipe from user-edited/AI-modified version.
- [ ] Build search/filter by ingredient, cuisine, region, language, diet, meal type and time.
- [ ] Add recipe favorites, collections, notes and history.
- [ ] Add recipe detail, empty/loading/error states and tests.
- [ ] Add Android and Web recipe screens and end-to-end tests.

## M7 — Cookbook library, discovery and lawful import
- [ ] Build cookbook/book catalog and metadata model.
- [ ] Build recipe discovery/library UI and search.
- [ ] Support Bengali and English UI/content metadata; extend language support as data permits.
- [ ] Prioritize cookbook/recipe-book sources rather than unsourced AI-generated recipes.
- [ ] Allow public-domain, openly licensed, licensed/permissioned and legally processable user-provided books only.
- [ ] Record copyright owner, license, permission evidence, allowed uses and attribution.
- [ ] Keep text and image rights separately recorded.
- [ ] Implement PDF upload, safe file validation, size limits and malware-safe processing strategy.
- [ ] Implement OCR/text extraction with page mapping and human correction.
- [ ] Preserve page number and book edition in every extracted recipe.
- [ ] Prevent bulk redistribution of protected cookbook text/images.
- [ ] Add import review, duplicate detection, rejection and deletion.
- [ ] Test OCR errors, scans, Bengali text, rotated pages and malformed PDFs.
- [ ] Build cookbook detail, import and recipe-source views.
- [!] Obtain/verify lawful source access and rights before importing any protected book.

## M8 — Smart meal planner
- [ ] Daily, weekly and monthly meal planning.
- [ ] Breakfast, lunch, dinner, snacks and drinks slots.
- [ ] Calendar and schedule navigation.
- [ ] Add recipe, custom meal and leftovers to plan.
- [ ] Swap, repeat, copy, move and remove meals.
- [ ] Meal-plan templates and history.
- [ ] Budget-aware and pantry-aware suggestions.
- [ ] Allergy/diet constraints enforced before recommendation.
- [ ] Nutrition totals by meal/day/week with unknowns handled honestly.
- [ ] Grocery list generation from selected plans.
- [ ] Android/Web screens, persistence, notifications (optional), tests and UI verification.

## M9 — Ingredient intelligence and pantry
- [ ] Ingredient/food search with aliases and Bengali names.
- [ ] Pantry inventory CRUD.
- [ ] Quantity, unit, package and food-state support.
- [ ] Food-specific volume-to-mass conversions only when sourced.
- [ ] Pantry expiry and best-before tracking.
- [ ] Raw/cooked/dried/frozen/canned state tracking.
- [ ] Missing ingredient detection for recipes.
- [ ] Substitution database with evidence and allergy checks.
- [ ] Low-stock thresholds and pantry-use suggestions.
- [ ] Pantry history and waste linkage.
- [ ] Android/Web screens, persistence and tests.

## M10 — Smart grocery manager
- [ ] Manual grocery lists and multiple lists.
- [ ] Generate list from recipes and meal plans.
- [ ] Aggregate compatible quantities without unsafe unit conversions.
- [ ] Category grouping, sort, search and duplicate detection.
- [ ] Purchased/remaining status and quantity adjustment.
- [ ] Price entry with currency, region, date and source.
- [ ] Budget estimate and actual spend comparison.
- [ ] Grocery history and reusable lists.
- [ ] Optional list sharing only with explicit account/sync consent.
- [ ] Offline edits and conflict handling.
- [ ] Android/Web screens, tests and full interaction verification.

## M11 — Complete nutrition intelligence
- [ ] Food nutrition detail and per-100g/per-serving views.
- [ ] Daily nutrition diary and meal aggregation.
- [ ] Macro/micronutrient summaries and charts.
- [ ] Food comparison using matching food state/basis.
- [ ] Recipe nutrition calculation and serving scaling.
- [ ] Daily/weekly/monthly reports and export.
- [ ] User goals and configurable targets with appropriate caveats.
- [ ] Source, confidence, unknown and estimate labels.
- [ ] Handle missing nutrients without presenting false totals as exact.
- [ ] Validate calculations with known reference cases and independent tests.
- [ ] Android/Web analytics screens and accessibility checks.

## M12 — Food budget engine
- [ ] Daily, weekly, monthly and per-meal budget settings.
- [ ] Expense and purchase records.
- [ ] Currency selection and formatting.
- [ ] Recipe ingredient cost calculation.
- [ ] Meal-plan cost estimates and low-cost suggestions.
- [ ] Pantry value and grocery remaining estimate where data supports it.
- [ ] Actual vs planned spending and history.
- [ ] Price provenance: amount, currency, date, region, source and user-entered flag.
- [ ] No invented/current price claims; stale price warnings.
- [ ] Test arithmetic, rounding, currency and missing-price cases.
- [ ] Android/Web budget UI and reports.

## M13 — Food safety, allergies and food waste
### Food Safety & Allergy Center
- [ ] Allergy profile and dietary restrictions.
- [ ] Ingredient-to-allergen mapping with evidence and source.
- [ ] Conservative unknown/ambiguous ingredient handling.
- [ ] Recipe and grocery allergen warnings.
- [ ] Cross-contact and label-reading education with clear limits.
- [ ] Safe storage, handling and expiry guidance from trusted sources.
- [ ] AI must never suppress or override deterministic allergen warnings.
- [ ] Review Bangladesh/local food-safety regulatory content before release.
### Food Waste Reduction
- [ ] Expiry and best-before alerts.
- [ ] Leftover inventory and storage date.
- [ ] Pantry-first recipe suggestions.
- [ ] Leftover meal planner.
- [ ] Waste log and analytics.
- [ ] Notifications with user controls.
- [ ] Tests for date/time zones, stale items and notification permissions.

## M14 — Online AI Engine (FIRST AI PRIORITY)
- [ ] Define provider adapter interface and model capability metadata.
- [ ] Support free/open provider options where available; no mandatory paid API.
- [ ] Provider/model selection and settings.
- [ ] Secure key entry/storage; never commit keys or log secrets.
- [ ] Server-side proxy only if required; do not expose privileged secrets in public Web bundle.
- [ ] User consent before sending personal food/allergy/health-related data to online providers.
- [ ] Data minimization and configurable context sharing.
- [ ] Recipe, meal-plan, natural-language food search and substitution assistance.
- [ ] Separate evidence-backed facts from model suggestions/estimates.
- [ ] Allergen and food-safety guardrails; AI cannot be sole authority.
- [ ] Rate limit, timeout, provider outage, malformed output and retry handling.
- [ ] Chat history controls, clear/delete/export and privacy notice.
- [ ] Model/provider tests, prompt-injection tests for imported content and abuse controls.
- [ ] Android/Web AI screens and end-to-end tests.
- [ ] Validate online AI with real configured providers before marking complete.

## M15 — Food Image Intelligence
- [ ] Camera/gallery permission explanations and consent.
- [ ] Capture/import image and local photo journal.
- [ ] Food/ingredient classification.
- [ ] Portion estimation with uncertainty range and limitations.
- [ ] Link recognized food to verified FOODWISE food records.
- [ ] Never present image-derived calories/nutrients as exact measurements.
- [ ] Image retention, deletion and privacy controls.
- [ ] Test low-light, mixed dishes, multiple foods and poor-quality images.
- [ ] Android camera flow and Web support where browser permissions allow.

## M16 — Optional cross-device cloud sync
- [ ] Keep sync optional; local guest mode must remain usable without account.
- [ ] Account creation/sign-in only if required and user-approved.
- [ ] Explicit guest-to-account migration preview and consent.
- [ ] Device registration and sync status.
- [ ] Versioned API and data schema.
- [ ] Offline queue and retry with idempotency.
- [ ] Conflict detection, merge preview and safe user choice.
- [ ] No silent destructive overwrite.
- [ ] Backup/restore and cross-device recovery.
- [ ] Encryption in transit and secure token storage.
- [ ] Account export/delete and revoke-device controls.
- [ ] Sync-disabled, interrupted, duplicate and stale-version tests.
- [!] Choose zero-cost hosting/backend only after capacity, privacy and maintenance trade-offs are documented.

## M17 — Website/PWA and Android-Web feature parity
- [~] React/TypeScript/Vite web foundation.
- [~] PWA manifest, icon and service-worker app shell.
- [~] Responsive forest-green/cream dashboard shell and navigation for 14 modules.
- [~] Guest food add/list/remove using IndexedDB.
- [~] Theme selection and local persistence.
- [~] GitHub Pages build/deploy workflow passed (#47179112789).
- [ ] Verify deployed site in desktop and mobile browsers; capture genuine screenshots.
- [ ] Replace every planned/placeholder page with real module functionality.
- [ ] Implement all recipe, planner, pantry, grocery, nutrition, budget and safety pages.
- [ ] Implement AI, recipe studio, food image, waste and sync pages when their milestones land.
- [ ] Implement complete forms, validation, empty/loading/error/success states and accessible interactions.
- [ ] Verify browser offline/online transitions and IndexedDB persistence.
- [ ] Verify Android-Web data model/behavior parity where features are shared.
- [ ] Verify PWA install/update/cache invalidation and base-path routing on GitHub Pages.
- [ ] Test Chrome, Firefox and other target browsers; document unsupported behavior.

## M18 — Security, privacy, performance and accessibility audit
- [ ] Threat model Android, Website, local database, imports, AI and optional sync.
- [ ] Secret scanning and credential hygiene.
- [ ] Dependency vulnerability audit for Android and Web; resolve critical/high findings.
- [ ] License/SBOM review for dependencies and datasets.
- [ ] Secure storage, network security, TLS and permission review.
- [ ] PDF/image import validation and resource-exhaustion defenses.
- [ ] AI prompt-injection and untrusted cookbook-content handling.
- [ ] Privacy review: data minimization, consent, retention, export and deletion.
- [ ] Android startup, memory, battery and database performance profiling.
- [ ] Web bundle, loading, caching and accessibility performance audit.
- [ ] WCAG-oriented keyboard, contrast, focus and screen-reader checks.
- [ ] Fix findings and rerun all affected tests; document accepted residual risks explicitly.

## M19 — Final integration, release and handoff
- [ ] Complete cross-module integration and data-flow regression tests.
- [ ] Full Android build and all unit/instrumentation/UI tests pass.
- [ ] Full Web tests, production build and browser E2E tests pass.
- [ ] Install APK on a real Android device and launch it.
- [ ] Test every screen, navigation path, button, form and destructive action.
- [ ] Test small/large screens, landscape, light/dark/system and accessibility.
- [ ] Test offline-first core flows, reconnect and failure recovery.
- [ ] Test backup/restore, import/export and optional sync if enabled.
- [ ] Capture genuine runtime screenshots and test evidence.
- [ ] Produce signed release APK/AAB as applicable and verify artifact checksum.
- [ ] Verify public Website URL and PWA install/update behavior.
- [ ] Complete security, privacy, performance, licensing and accessibility audit.
- [ ] Publish release notes, known limitations, setup and user documentation.
- [ ] Close every TODO or explicitly document approved deferral/blocker; no unexplained Pending items.
- [ ] Final acceptance review against this entire checklist.

---

# Part B — The 14 active product modules: acceptance checklist

This section is the product-level view. The detailed implementation tasks live in the matching milestones above. A module cannot be marked complete until every applicable row is implemented and tested on Android and Website/PWA.

## 01. Personal Food Dashboard
- [ ] Today's meal timeline and quick actions.
- [ ] Calories and nutrient summary with source/unknown indicators.
- [ ] Daily/weekly overview and trends.
- [ ] Grocery progress and pantry/expiry alerts.
- [ ] Food budget and spending summary.
- [ ] Water intake tracking.
- [ ] Personalized recommendations with explanation and safety constraints.
- [ ] Loading, empty, error and offline states.
- [ ] Android + Web UI, persistence and interaction tests.

## 02. Global Recipe Book Library / Recipe Engine
- [ ] Search, filters, cuisine/region/country/category/diet/language coverage.
- [ ] Cookbook/book catalog and provenance.
- [ ] Recipe detail: ingredients, quantities, steps, servings, prep/cook time, difficulty.
- [ ] Nutrition, allergens, permitted image and source attribution.
- [ ] Recipe save/favorite/collection/history.
- [ ] Recipe scaling, substitutions and ingredient mapping.
- [ ] Lawful import and license checks.
- [ ] Android + Web UI and tests.

## 03. Smart Meal Planner
- [ ] Daily, weekly and monthly calendar.
- [ ] Breakfast, lunch, dinner, snack and drink slots.
- [ ] Add/swap/repeat/copy/remove meals.
- [ ] Templates and history.
- [ ] Pantry-, budget-, nutrition- and allergy-aware suggestions.
- [ ] Nutrition totals and grocery-list generation.
- [ ] Android + Web UI and tests.

## 04. Ingredient Intelligence / Pantry
- [ ] Food/ingredient search and aliases.
- [ ] Inventory quantities, units, package and food state.
- [ ] Expiry and low-stock alerts.
- [ ] Missing ingredient detection.
- [ ] Evidence-backed substitutions.
- [ ] Safe unit conversions.
- [ ] Android + Web UI and tests.

## 05. Smart Grocery Manager
- [ ] Manual and generated grocery lists.
- [ ] Recipe/meal-plan quantity aggregation.
- [ ] Categories, duplicate detection and search.
- [ ] Purchased/remaining state and quantity edits.
- [ ] Price/date/currency/region/source capture.
- [ ] Budget comparison and history.
- [ ] Optional sharing/sync with consent.
- [ ] Android + Web UI and tests.

## 06. Complete Nutrition Intelligence
- [ ] Macro and micronutrient coverage.
- [ ] Raw/cooked/dried/prepared food-state distinction.
- [ ] Per-100g and per-serving display.
- [ ] Diary, meal/day totals, comparisons and reports.
- [ ] Unknown nutrient handling; no invented zeros.
- [ ] Source and estimate labels.
- [ ] Calculation validation and regression tests.
- [ ] Android + Web UI and tests.

## 07. Food Budget Engine
- [ ] Daily/weekly/monthly/per-meal budgets.
- [ ] Expense tracking and history.
- [ ] Recipe and meal-plan cost calculations.
- [ ] Low-cost recommendations.
- [ ] Trusted/user-entered price records with provenance.
- [ ] Currency formatting, rounding and arithmetic tests.
- [ ] Android + Web UI and tests.

## 08. Online AI Engine
- [ ] Configurable free/open provider and model selection.
- [ ] Recipe/meal assistance and natural-language search.
- [ ] Substitution and explanation features.
- [ ] Privacy consent and data minimization.
- [ ] Secret-safe provider integration.
- [ ] Safety/provenance guardrails and uncertainty labels.
- [ ] Provider failure/rate-limit handling and tests.

## 09. Food Image Intelligence
- [ ] Camera/gallery image input.
- [ ] Food and ingredient recognition.
- [ ] Approximate portion estimate with uncertainty.
- [ ] Link to verified food/nutrition records.
- [ ] Photo journal and deletion controls.
- [ ] Privacy and image quality tests.

## 10. Recipe Creator Studio
- [ ] Create/edit/delete user recipes.
- [ ] Recipe notes, collections and cookbook management.
- [ ] Lawful PDF upload and OCR review.
- [ ] Page-level provenance and rights metadata.
- [ ] Distinguish original, edited and AI-modified recipes.
- [ ] Android + Web UI and tests.

## 11. Food Safety & Allergy Center
- [ ] User allergy and dietary profile.
- [ ] Deterministic ingredient/allergen matching.
- [ ] Unknown/ambiguous status handled conservatively.
- [ ] Recipe/grocery warnings.
- [ ] Trusted storage/handling guidance.
- [ ] AI cannot override safety warning.
- [ ] Regulatory/content review and tests.

## 12. Food Waste Reduction
- [ ] Expiry alerts and leftover tracking.
- [ ] Pantry-first and leftover recipe suggestions.
- [ ] Waste history and analytics.
- [ ] Notification controls.
- [ ] Android + Web UI and tests.

## 13. Optional Cross-device Cloud Sync
- [ ] Sync off by default and local mode remains complete for supported features.
- [ ] Optional account/device management.
- [ ] Guest migration preview and explicit consent.
- [ ] Backup/restore and conflict resolution.
- [ ] Offline queue and retry.
- [ ] Encryption, export/delete and privacy controls.
- [ ] No silent overwrites; integration tests.

## 14. Settings & Customization
- [ ] Language and localization.
- [ ] Light/dark/system theme.
- [ ] Currency, units and region.
- [ ] Dietary preferences and allergies.
- [ ] Budget and nutrition goals.
- [ ] AI provider/model and online data-sharing consent.
- [ ] Online AI provider/model and data-sharing controls.
- [ ] Privacy, export, backup, restore and delete controls.
- [ ] Account and optional sync settings.
- [ ] Android + Web parity and tests.

---

# Part C — Global non-functional requirements

## Data quality and provenance
- [ ] Every imported food/nutrient/price/recipe record retains source metadata.
- [ ] Unknown data stays unknown; never fabricate values.
- [ ] Raw/cooked/dried/prepared states remain distinct.
- [ ] License/permission status is explicit and enforced.
- [ ] Data updates are versioned, auditable and reversible.

## Privacy and user control
- [ ] Guest/local-first baseline works without registration.
- [ ] Online AI/cloud transmission is disclosed and consented.
- [ ] Export, backup, restore and deletion are user-controlled.
- [ ] No secrets in repository, build output or logs.
- [ ] No unnecessary telemetry or personal-data collection.

## Engineering quality
- [ ] Every meaningful code change receives compile/type/syntax/integration/regression/security review.
- [ ] Add regression tests before root-cause fixes for nontrivial defects.
- [ ] Preserve all requirements and update this checklist with every milestone.
- [ ] Build/test after each meaningful milestone, not only at the end.
- [ ] Fix failing checks; do not merely report them.
- [ ] Record commit SHA, workflow URL, test result and artifact checksum for release evidence.

## UI and platform coverage
- [ ] Every visible button has a real, tested action.
- [ ] Every form has validation, save/edit/delete and failure handling as applicable.
- [ ] All screens support responsive layout and relevant themes.
- [ ] No visual mockup is described as implemented UI.
- [ ] No screenshot is described as runtime evidence unless captured from a running app/site.

---

# Part D — Next execution queue (strict milestone order)

1. [x] M0: closed; scope/checklist synchronized 2026-12-04; retain audit regression tests.
2. [x] M1: architecture decisions and all required diagrams complete; M1 closed 2026-12-04.
3. [x] M2: design baseline complete; runtime screens are implemented and verified in their feature milestones.
4. [ ] M3: close reproducibility, lint/static-analysis, license/dependency and release-build setup gaps.
5. [ ] M4: retain generated Room schema; add migrations, export/import, backup and restore.
6. [ ] M5: complete FoodNetBD/FAO mapping, staging import, provenance audit and expert approval.
7. [ ] M6: recipe engine and tested recipe/ingredient data model.
8. [ ] M7: cookbook library, lawful book import/OCR and recipe discovery.
9. [ ] M8: meal planner.
10. [ ] M9: pantry/ingredient intelligence.
11. [ ] M10: grocery manager.
12. [ ] M11: nutrition diary, analytics and reports.
13. [ ] M12: budget engine.
14. [ ] M13: food safety/allergy + food waste.
15. [ ] M14: Online AI Engine.
16. [ ] M15: food image intelligence.
17. [ ] M16: optional cloud sync.
18. [ ] M17: complete Website/PWA module parity and browser E2E.
19. [ ] M18: full security/privacy/performance/accessibility audit.
20. [ ] M19: complete integration, real-device install/run, screenshots, signed release and handoff.

## Checklist maintenance rule

For every task: assign/retain its ID or section, update status, add implementation path(s), test name/result, workflow URL or runtime evidence, and any blocker. Work strictly in milestone order: do not start the next milestone until the current milestone's exit criteria, defect fixes and tests pass. If work is incomplete, leave it [~], [ ], [D] or [!]. Never mark it [x] based only on intention, design, code presence or a successful unrelated build.


## Automatic Food Intelligence contract (2026-12-04)
- [x] Define the user's direction: FOODWISE should automatically calculate, connect, explain and recommend across food workflows after minimum user input.
- [x] Define provenance, unknown-data, food-state, currency and safety constraints.
- [x] Define cross-module workflows for food capture, recipes, meals, pantry, grocery, nutrition, budget, AI/scanner, safety, waste, dashboard and sync.
- [ ] Implement shared canonical food records and automatic cross-module updates.
- [ ] Implement source-backed nutrition lookup and deterministic serving/recipe calculations.
- [ ] Implement pantry-aware meal planning and generated grocery requirements.
- [ ] Implement price-backed meal/recipe costing and budget forecasts.
- [ ] Implement expiry-driven waste suggestions and detailed explainability.
- [ ] Implement AI consent, secure provider handling and graceful no-key fallback.
- [ ] Implement evidence-backed safety/allergen matching and uncertainty reporting.
- [ ] Pass browser end-to-end tests for each workflow and verify deployed website rendering.
- [ ] Implement Android parity after Web acceptance.

Detailed contract: `docs/AUTOMATIC_FOOD_INTELLIGENCE_SPEC.md`. This is a specification, not a claim that these automated capabilities are already implemented.
