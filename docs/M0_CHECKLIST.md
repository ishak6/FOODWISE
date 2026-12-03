# M0 — Requirements & Feasibility Checklist

**Status:** In progress  
**Branch:** main  
**Last updated:** 2026-12-03

## Requirements baseline
- [x] Product vision and Android + Website/PWA scope documented.
- [x] All 15 modules retained.
- [x] Stable FW-01–FW-15 IDs and initial acceptance criteria mapped.
- [x] Cookbook-first sourcing and provenance documented.
- [x] Nutrition fields, food states and unknown-value policy documented.
- [x] Premium iOS-inspired UI and brand requirements documented.
- [x] Guest Mode, optional account and optional sync documented.
- [x] ৳0 target and no mandatory paid API requirement documented.
- [x] Development rules, Diagnose process, Definition of Done and M0–M20 roadmap documented.

## Feasibility investigations
- [ ] Confirm target Android OS/device range and actual build runner availability.
- [x] Local execution environment inspected: Java 21 and Node 22/npm available; Gradle, Android SDK, adb and Android environment variables are absent. Android builds cannot run in this container; validate GitHub Actions runner capability before selecting CI as the authoritative Android build runner.
- [x] Reviewed official Compose setup and compiler configuration.
- [x] Reviewed AGP/Gradle compatibility; exact project toolchain lock pending.
- [x] Reviewed Kotlin Multiplatform maturity; Compose Web suitability remains unproven.
- [x] Reviewed GitHub Pages static-hosting limits; persistent backend not included.
- [x] Identified USDA FDC CC0 candidate and API key/rate-limit requirements.
- [x] Identified Open Food Facts ODbL/Database Contents License and CC BY-SA image terms and API constraints.
- [x] Identified Bangladesh Food Composition Table 2013 PDF/XLSX through FAO.
- [x] Identified FoodNetBD 2026 v1 (600 foods, 33 nutrient fields, bilingual names, declared CC BY 4.0); landing page inspected; actual CSV audit and numeric coverage benchmark remain open.
- [x] Identified FoodBD 2025 image dataset (3,523 images, 67 categories, 1,837 nutrition-annotated images, declared CC BY 4.0); archive audit remains open.
- [ ] Measure Bangladesh/South Asia food-data coverage and missing nutrient rates from the actual source files.
- [x] Review FAO FCTB 2013 PDF structure and methodology; 381 foods, 87 components, 15 group counts and provenance/food-state rules documented in `docs/FAO_BANGLADESH_FCT_2013_PDF_AUDIT.md`.
- [ ] Parse the official XLSX binary and perform cell-level audit; PDF text extraction is not a substitute.
- [x] Create a deterministic streaming CSV audit CLI, five unit-test cases and GitHub Actions workflow; malformed row widths, ambiguous comma numerics, empty/missing files and duplicate values are covered.
- [x] Verify GitHub Actions execution for the audit tooling; latest audit-tool commit `eb3f0e1` run #47043152695 passed five unit tests and Python syntax check. Actual publisher CSV/XLSX acquisition and source-data audit remain open.
- [x] Cross-check FoodNetBD publisher metadata against NLM and record FAO official XLSX/PDF source links plus FoodBD v2 benchmark metadata; binary acquisition remains blocked (see `docs/BANGLADESH_DATA_ACQUISITION.md`).
- [ ] Complete item-level cookbook/open-license source audit and sample import.
- [x] Define cookbook rights evidence schema, intake decisions, attribution controls and release-blocking tests; no book approved yet.
- [x] Reviewed ONNX Runtime Mobile availability at a high level.
- [x] Set AI implementation sequence: Online AI Engine first (M14), Offline AI Engine deferred to M15; offline model license/size/RAM/CPU/device benchmarking is no longer an M0 blocker and must be completed before M15 implementation.
- [x] Documented privacy/data-minimization and PWA storage durability baseline.
- [x] Documented Codex allergen baseline and conservative matching requirements.
- [x] Verified Bangladesh Government Press Extraordinary Gazette archive entry dated 09-May-2017 for S.R.O. 93-Law/2017, Packaged Food Labelling Regulations 2017; amendment/current-status legal review remains open.
- [x] Review the 2017 packaged-food labelling allergen section against the Gazette index and a published English translation; record the allergen groups and limitations.
- [x] Obtain the controlling Bengali Gazette PDF from the Ministry of Food's official law list; verify S.R.O. identity, Gazette date/pages and sampled provisions against the primary publication.
- [ ] Complete clause-by-clause Bengali text review, verify subsequent amendments/repeal/current legal status with BFSA records, and obtain qualified Bangladesh legal interpretation.
- [x] Add provisional likelihood/severity scoring and a zero-budget dependency cost assessment; revalidate estimates during M1 (see `docs/M0_RISK_AND_COST_ASSESSMENT.md`).

## M0 exit criteria
- [x] Every product module has a stable ID and initial acceptance criteria.
- [ ] All major technical/data dependencies have source-backed feasibility findings.
- [x] Open decisions and trade-offs have owner-visible decision records in ADR candidates, risk register and M0 evidence docs.
- [ ] M0 review confirms no scope loss and readiness for M1.
- [ ] M0 formally closed.

## Evidence log
| Date | Evidence | Result |
|---|---|---|
| 2026-12-02 | Baseline docs fetched from main | Baseline readable |
| 2026-12-03 | Repository tree and branch inspected | No Android/Web source project or CI yet |
| 2026-12-03 | Requirement matrix committed | All 15 modules mapped |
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
| 2026-12-03 | Owner priority decision: Online AI first; Offline AI deferred to M15 | AI delivery sequence updated in roadmap, architecture and traceability; core application remains local-first |
| 2026-12-03 | Bangladesh packaged-food labelling regulation text reviewed via official Gazette index and USDA GAIN unofficial English translation | Allergen declaration section and listed allergen groups recorded; Bengali Gazette remains controlling and amendment/legal review remains open; see `docs/BANGLADESH_LABEL_LAW_AUDIT.md` |
| 2026-12-03 | Retrieved official Bengali S.R.O. 93-Law/2017 PDF from Ministry of Food law list; cross-checked Gazette identity/date/pages and sampled sections against official publication and BG Press index | Primary source obtained; PDF text extraction uses legacy font encoding and does not support a reliable complete clause transcription here. Full Bengali legal review and amendment/current-status check remain open. |

