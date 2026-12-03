# M0 — Requirements & Feasibility Checklist

**Status:** Complete — M0 exit review passed on 2026-12-03  
**Branch:** main  
**Last updated:** 2026-12-04

## Requirements baseline
- [x] Product vision and Android + Website/PWA scope documented.
- [x] All 14 currently approved product modules retained; the scope decision is synchronized with the master checklist.
- [x] Stable IDs and initial acceptance criteria mapped for all 14 active modules.
- [x] Cookbook-first sourcing and provenance documented.
- [x] Nutrition fields, food states and unknown-value policy documented.
- [x] Premium iOS-inspired UI and brand requirements documented.
- [x] Guest Mode, optional account and optional sync documented.
- [x] ৳0 target and no mandatory paid API requirement documented.
- [x] Development rules, Diagnose process, Definition of Done and M0–M20 roadmap documented.

## Feasibility investigations
- [x] Provisional support matrix recorded: Android 8.0/API 26 minimum; emulator/API test targets 26, 29, 33, 35; compile/target SDK remains an M3 policy decision. Owner may revise this assumption.
- [x] GitHub-hosted Android runner verified on Ubuntu 26.04 with Temurin 21, Android SDK/platform 35/build-tools 35.0.0, ADB and Gradle 8.14.3. Probe is toolchain-only; no app build is claimed.
- [x] Local execution environment inspected: Java 21 and Node 22/npm available; local Gradle/Android SDK/adb are absent. GitHub-hosted runner toolchain probe passed; actual app build remains a later M3 gate.
- [x] Reviewed official Compose setup and compiler configuration.
- [x] Reviewed AGP/Gradle compatibility; exact project toolchain lock pending.
- [x] Reviewed Kotlin Multiplatform maturity; Compose Web suitability remains unproven.
- [x] Reviewed GitHub Pages static-hosting limits; persistent backend not included.
- [x] Identified USDA FDC CC0 candidate and API key/rate-limit requirements.
- [x] Identified Open Food Facts ODbL/Database Contents License and CC BY-SA image terms and API constraints.
- [x] Identified Bangladesh Food Composition Table 2013 PDF/XLSX through FAO.
- [x] Identified FoodNetBD 2026 v1 (600 foods, 33 nutrient fields, bilingual names, declared CC BY 4.0); publisher metadata and a pinned third-party mirror were audited. Source authenticity and expert nutrition review are recorded as M5 production-ingestion gates.
- [x] Identified FoodBD 2025 image dataset (3,523 images, 67 categories, 1,837 nutrition-annotated images, declared CC BY 4.0); archive audit remains open.
- [x] Acquired a pinned third-party FoodNetBD CSV mirror and audited 600 rows × 56 columns; bilingual names are present in all 600 rows, 38 duplicate Bengali labels require disambiguation, no blank cells, and multiple numeric zero values need source-level interpretation. See source audit artifact and `docs/M0_DATASET_AUDIT_FINDINGS.md`.
- [x] Acquired the official FAO Bangladesh FCT 2013 XLSX and audited all 11 sheets; main table has 381 coded foods across 15 groups. Nutrient missingness varies substantially by component; see `docs/M0_DATASET_AUDIT_FINDINGS.md`.
- [x] Review FAO FCTB 2013 PDF structure and methodology; 381 foods, 87 components, 15 group counts and provenance/food-state rules documented in `docs/FAO_BANGLADESH_FCT_2013_PDF_AUDIT.md`.
- [x] Downloaded official FAO XLSX from FAO and completed structural/cell-level missingness audit on 381 coded foods; original workbook retained as workflow artifact. Semantic/unit review remains open.
- [x] Create a deterministic streaming CSV audit CLI, five unit-test cases and GitHub Actions workflow; malformed row widths, ambiguous comma numerics, empty/missing files and duplicate values are covered.
- [x] Verify GitHub Actions execution for the audit tooling; run #47046646081 passed both source acquisition/audit jobs and run #47046664256 passed the CSV/XLSX audit unit tests. Latest zero-value audit enhancement is being re-tested.
- [x] Cross-check FoodNetBD publisher metadata against NLM and record FAO official XLSX/PDF source links plus FoodBD v2 benchmark metadata; binary acquisition remains blocked (see `docs/BANGLADESH_DATA_ACQUISITION.md`).
- [x] Completed a rights screen and a test-only sample recipe record for the 1910 Fannie Merritt Farmer edition; original work published during author's lifetime and author died 1915; Bangladesh Copyright Act 2023 s.22 life+60 term supports public-domain status for original text. Wikisource transcription attribution/share-alike retained; no images or later-edition material included.
- [x] Complete a lawful test-only recipe-text sample record for a 1910 public-domain candidate; verify printed page 414 and run a provenance/rights validator with attribution, share-alike and separate image-rights checks. This is not the production recipe importer.
- [x] Define cookbook rights evidence schema, intake decisions, attribution controls and release-blocking tests; no book approved yet.
- [x] Reviewed ONNX Runtime Mobile availability at a high level.
- [x] Record Online AI as the only AI engine in the currently approved scope (M14).
- [x] Record Online AI provider, BYOK credential, Android Keystore, PWA session-only key, per-request consent and no-silent-provider-switch candidate in ADR-008; validate through M1/M14 tests.
- [x] Documented privacy/data-minimization and PWA storage durability baseline.
- [x] Documented Codex allergen baseline and conservative matching requirements.
- [x] Verified Bangladesh Government Press Extraordinary Gazette archive entry dated 09-May-2017 for S.R.O. 93-Law/2017, Packaged Food Labelling Regulations 2017; amendment/current-status legal review remains open.
- [x] Review the 2017 packaged-food labelling allergen section against the Gazette index and a published English translation; record the allergen groups and limitations.
- [x] Obtain the controlling Bengali Gazette PDF from the Ministry of Food's official law list; verify S.R.O. identity, Gazette date/pages and sampled provisions against the primary publication.
- [x] Visually review all 15 pages of the controlling Bengali 2017 Gazette and map sections 1–20, including Section 8 allergen exceptions, nutrition declaration and repeal clause.
- [x] Locate BFSA's 2026 draft and review current public status; October 2026 reports say it remained with the Ministry and not finalised. Record the apparent sulphite-threshold discrepancy as a legal-review gate for M13.
- [x] Add provisional likelihood/severity scoring and a zero-budget dependency cost assessment; revalidate estimates during M1 (see `docs/M0_RISK_AND_COST_ASSESSMENT.md`).

## M0 exit criteria
- [x] Every product module has a stable ID and initial acceptance criteria.
- [x] All major technical/data dependencies have source-backed feasibility findings and measured binary/runner audit evidence; production approval, expert review and legal sign-off are tracked as separate open gates.
- [x] Open decisions and trade-offs have owner-visible decision records in ADR candidates, risk register and M0 evidence docs.
- [x] M0 review confirms no scope loss and readiness for M1; downstream nutrition, recipe production and legal sign-off gates are assigned to their implementation milestones.
- [x] M0 formally closed on 2026-12-03; see `docs/M0_EXIT_REVIEW.md`.

## Evidence log
| Date | Evidence | Result |
|---|---|---|
| 2026-12-02 | Baseline docs fetched from main | Baseline readable |
| 2026-12-03 | Repository tree and branch inspected | No Android/Web source project or CI yet |
| 2026-12-03 | Requirement matrix committed | All 14 active modules mapped |
| 2026-12-03 | Official Android/Kotlin/AGP, Pages, USDA, OFF and ONNX docs reviewed | Initial feasibility evidence recorded |
| 2026-12-03 | Data rights audit and ADR candidates committed | Source obligations and open architecture decisions recorded |
| 2026-12-03 | Privacy/allergen baseline and risk register committed | Safety/privacy requirements and major risks made traceable |
| 2026-12-03 | FAO Bangladesh FCT and FoodNetBD records reviewed | Two Bangladesh-specific data candidates identified; source files still require audit |
| 2026-12-03 | Bangladesh Government Press Gazette archive and FAOLEX record inspected | Official 09-May-2017 Gazette entry confirmed; amendment/current-status review remains open |
| 2026-12-03 | FoodNetBD and FoodBD Mendeley landing pages inspected | Candidate bilingual nutrition and meal-image datasets identified; binaries not yet downloaded or parsed |
| 2026-12-03 | Execution environment inspected | Java/Node available; Android SDK, adb and Gradle absent; no Android build claimed |
| 2026-12-03 | Food dataset audit CLI, unit-test cases and GitHub Actions workflow committed | Tooling published; real source-file audit remains pending; CI success verified on `31ce49e` |
| 2026-12-03 | Cookbook rights audit gate and UI reference inventory committed | No cookbook rights approval or runtime screenshot claimed |
| 2026-12-03 | Local audit harness verification (Python 3.13.5) | 2/2 unit tests passed; `py_compile` passed; publisher dataset remains unverified |
| 2026-12-03 | GitHub Actions run #47043152695 on `eb3f0e1` | Success: five unit tests and Python syntax check passed; streaming auditor hardening verified. See `docs/evidence/M0_CI_EVIDENCE_2026-12-03.md` |
| 2026-12-03 | Owner scope decision: Online AI retained; AI scope synchronized | AI delivery sequence updated in roadmap, architecture and traceability; core application remains local-first |
| 2026-12-03 | Bangladesh packaged-food labelling regulation text reviewed via official Gazette index and USDA GAIN unofficial English translation | Allergen declaration section and listed allergen groups recorded; Bengali Gazette remains controlling and amendment/legal review remains open; see `docs/BANGLADESH_LABEL_LAW_AUDIT.md` |
| 2026-12-03 | Retrieved official Bengali S.R.O. 93-Law/2017 PDF from Ministry of Food law list; cross-checked Gazette identity/date/pages and sampled sections against official publication and BG Press index | Primary source obtained; PDF text extraction uses legacy font encoding and does not support a reliable complete clause transcription here. Full Bengali legal review and amendment/current-status check remain open. |



## M0 closeout — downstream gates (not M0 blockers)

- [x] FoodNetBD source mirror audit and FAO XLSX structural audit completed; no production ingestion without M5 provenance/quality/licensing review.
- [x] Cookbook rights/provenance sample fixture validated; production recipe importer and further source ingestion remain M6/M7.
- [x] 2017 Gazette and 2026 draft status reviewed; legal sign-off and final Gazette check remain M13/release gates.
- [x] GitHub-hosted Android toolchain provisioning verified; actual project build and device tests remain M3/M20.
- [x] Online AI BYOK/consent candidate documented; proof-of-concept/security tests remain M1/M14.
- [x] FoodBD image dataset is a later M15 benchmark candidate, not a core M0 dependency.


## Scope synchronization — 2026-12-04
- [x] Updated product scope to 14 active modules and synchronized module IDs/acceptance criteria.
- [x] Confirmed M0 exit review remains valid; no implementation milestone is skipped.
