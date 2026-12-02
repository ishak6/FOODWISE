# M0 — Requirements & Feasibility Checklist

**Status:** In progress  
**Branch:** `main`  
**Last updated:** 2026-12-03  
**Rule:** A checkbox is checked only after evidence is linked.

## Requirements baseline
- [x] Product vision and Android + Website/PWA platform scope documented.
- [x] All 15 required modules documented.
- [x] Stable FW-01–FW-15 requirement IDs and initial acceptance criteria mapped in [Requirements Traceability Matrix](REQUIREMENTS_TRACEABILITY.md).
- [x] Cookbook-first recipe sourcing and provenance fields documented.
- [x] Nutrition field and food-state requirements documented.
- [x] Premium iOS-inspired Android UI and consistent branding requirements documented.
- [x] Guest Mode, optional account, and optional cloud sync policy documented.
- [x] ৳0 budget target and no mandatory paid API requirement documented.
- [x] Development workflow, diagnosis, review, and Definition of Done documented.
- [x] M0–M20 roadmap and release QA requirements documented.
- [x] Owner authorized development on 2026-12-02; baseline is retained unless corrections are requested.

## Feasibility investigations
- [ ] Confirm minimum Android SDK/device support and available build environment.
- [x] Initial official documentation review completed for Compose setup and Kotlin web target stability; final toolchain compatibility lock remains open.
- [ ] Select Android/Web shared-code boundaries; document trade-offs and proof-of-concept.
- [x] GitHub Pages static-hosting limits reviewed; backend/sync strategy remains open.
- [ ] Audit candidate food/nutrition dataset licenses, attribution, API terms, coverage, and update policy.
- [ ] Audit cookbook source discovery, public-domain status, open-license terms, and permission workflow.
- [ ] Evaluate on-device AI model licenses, download sizes, memory/CPU requirements, and supported devices.
- [ ] Evaluate image recognition feasibility and estimate uncertainty.
- [ ] Define privacy/data retention and online AI consent requirements.
- [ ] Define food allergen taxonomy and deterministic matching requirements.
- [ ] Identify technical, legal, data-quality, cost, and operational risks.

## M0 exit criteria
- [x] Every requirement has an identifier and initial traceable acceptance criteria.
- [ ] Feasibility findings and source links are complete for all major dependencies and data sources.
- [ ] Open decisions have options, trade-offs, and owner decision points.
- [ ] No unapproved feature removal or hidden scope reduction.
- [ ] M0 review completed; M1 architecture inputs are ready.

## Evidence log
| Date | Evidence | Result |
|---|---|---|
| 2026-12-02 | README and planning documents fetched back from `main` | Documentation baseline readable |
| 2026-12-03 | Repository tree and `main` HEAD re-checked | No Android/Web source project exists yet |
| 2026-12-03 | FW-01–FW-15 and FW-X01–FW-X06 matrix created | All approved modules and cross-cutting constraints mapped; implementation pending |
| 2026-12-03 | Official Android/Kotlin, GitHub Pages, USDA and Open Food Facts documentation reviewed | Initial framework, hosting and data-license evidence recorded in [FEASIBILITY_RESEARCH.md](FEASIBILITY_RESEARCH.md) |
