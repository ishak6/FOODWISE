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
- [x] Reviewed official Compose setup and compiler configuration.
- [x] Reviewed AGP/Gradle compatibility; exact project toolchain lock pending.
- [x] Reviewed Kotlin Multiplatform maturity; Compose Web suitability remains unproven.
- [x] Reviewed GitHub Pages static-hosting limits; persistent backend not included.
- [x] Identified USDA FDC CC0 candidate and API key/rate-limit requirements.
- [x] Identified Open Food Facts ODbL/Database Contents License and CC BY-SA image terms and API constraints.
- [ ] Measure Bangladesh/South Asia food-data coverage and missing nutrient rates.
- [ ] Complete item-level cookbook/open-license source audit and sample import.
- [x] Reviewed ONNX Runtime Mobile availability at a high level.
- [ ] Evaluate candidate model licenses, sizes, RAM/CPU and device performance.
- [x] Documented privacy/data-minimization and PWA storage durability baseline.
- [x] Documented Codex allergen baseline and conservative matching requirements.
- [ ] Audit Bangladesh food-label/allergen rules and authoritative local sources.
- [ ] Complete risk scoring and operating-cost analysis for external dependencies.

## M0 exit criteria
- [x] Every product module has a stable ID and initial acceptance criteria.
- [ ] All major technical/data dependencies have source-backed feasibility findings.
- [ ] Open decisions and trade-offs have owner-visible decision records.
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
