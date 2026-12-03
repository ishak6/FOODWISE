# FOODWISE Requirements Traceability Matrix

**Baseline:** 2026-12-03  
**Source of truth:** `PRODUCT_SPEC.md`, `UI_UX_SPEC.md`, `ARCHITECTURE.md`, and `RECIPE_DATA_POLICY.md`  
**Status:** Baseline mapping created; implementation and verification are pending.

This matrix preserves the 14 currently approved active modules. A requirement is not complete merely because it is listed here. Each acceptance criterion must be implemented and supported by tests/runtime evidence in its assigned milestone.

| ID | Requirement / module | Minimum acceptance criteria | Planned milestone(s) | Verification evidence |
|---|---|---|---|---|
| FW-01 | Personal Food Dashboard | Dashboard reflects persisted meals, nutrient summaries, budget/expense data, grocery state, water intake and weekly overview; empty/loading/error states work. | M4, M8, M10–M12, M17 | Repository/UI tests; Android and browser screenshots |
| FW-02 | Global Recipe Book Library / Recipe Engine | Search/filter by language, region, cuisine, category, diet, ingredient and book; recipe detail includes quantities, steps, servings, time, nutrition, allergens and provenance/rights metadata. | M5–M7 | Search/filter tests; recipe fixtures; lawful-source audit |
| FW-03 | Smart Meal Planner | Daily/weekly/monthly plans, meal slots, calendar, repeat/swap, history/templates and budget-aware suggestions persist correctly. | M8, M12 | Domain tests; persistence and UI tests |
| FW-04 | Ingredient Intelligence & Pantry | Inventory supports quantity/unit, raw/cooked/dried state, expiry, missing-item detection and safe ingredient-specific conversions/substitutions. | M5, M9 | Unit-conversion tests; migration and CRUD tests |
| FW-05 | Smart Grocery Manager | Manual and recipe-generated lists, quantity aggregation, categories, duplicate handling, purchased/remaining state, history and price provenance work. | M10, M12 | Aggregation, CRUD and provenance tests |
| FW-06 | Complete Nutrition Intelligence | Supports specified macro/micronutrients, per-100g/per-serving basis, food state, comparison, diary, goals and reports; unknown values remain unknown and estimates are labeled. | M5, M11 | Reference-fixture calculations; unit and missing-data tests |
| FW-07 | Food Budget Engine | Daily/weekly/monthly/per-meal budgets, expenses, recipe costs, low-cost plans, optimization and history use dated, regional, user-entered or trusted prices. | M12 | Currency/rounding tests; price-source tests |
| FW-08 | Offline AI Engine | Feasible on-device tasks run without network after model/data availability; model size/device compatibility, consent, fallback and capability limits are explicit. | M15 (deferred; after Online AI) | Offline device tests; model/license and resource report |
| FW-09 | Online AI Engine | Configurable provider adapters support per-request/data-category consent before personal data transfer, secure credential handling, output validation, provider selection, quota/network failure handling and deterministic fallback; paid API is never mandatory. | M14 (first) | Mock-provider tests; consent, credential isolation, rate-limit, timeout and network-failure tests |
| FW-10 | Food Image Intelligence | Image recognition/classification and approximate portions expose confidence/uncertainty; no unverified output is presented as measured nutrition. | M15 | Test-set evaluation; permission, privacy and uncertainty tests |
| FW-11 | Recipe Creator Studio | Create/edit/delete/import, notes, collections, cookbook metadata, lawful PDF/OCR review and AI-modification labeling work. | M6–M7, M11 | CRUD/import/OCR tests; copyright and provenance checks |
| FW-12 | Food Safety & Allergy Center | User allergy profile and deterministic ingredient/allergen matching produce traceable warnings; AI is never the sole safety authority. | M5, M13 | Rule-based test matrix; false-negative review |
| FW-13 | Food Waste Reduction | Expiry alerts, leftovers, pantry-use suggestions, waste history and analytics are based on persisted inventory/events. | M9, M13 | Date-boundary, alert and analytics tests |
| FW-14 | Optional Cross-device Synchronization | Sync remains optional; backup/restore, offline queue, version checks, conflict detection and explicit user choice prevent silent destructive overwrite. | M16 | Multi-device, offline/online and conflict tests |
| FW-15 | Settings & Customization | Language, theme, currency, units, dietary/allergy preferences, budgets, AI, storage, privacy, export/delete, account and sync controls persist and apply. | M4, M14–M17 | Settings persistence, privacy and accessibility tests |
| FW-X01 | Offline-first / Guest Mode | Core local workflows function without registration or network; optional account migration previews data transfer and requires confirmation. | M3–M4, M16 | Airplane-mode and migration tests |
| FW-X02 | Android + Website/PWA parity | Native Kotlin/Compose Android app and responsive PWA share documented domain behavior and FOODWISE identity. | M3, M17 | Android build/UI tests; browser/responsive tests |
| FW-X03 | Privacy, security and user control | Least privilege, secure token handling, consent, export/delete, import validation and threat-model review are implemented. | M3, M14, M16, M18 | Security review, dependency scan and data-flow evidence |
| FW-X04 | Accessibility and responsive UX | Light/dark/system themes, scalable text, keyboard/touch accessibility, small/large/tablet/landscape/mobile/desktop layouts pass defined checks. | M2–M3, M17–M19 | Accessibility audit and screenshot matrix |
| FW-X05 | Copyright, licensing and provenance | Recipe content/images/data are used only under verified public-domain, open-license, licensed/permissioned or otherwise lawful user-provided conditions; attribution and provenance are retained. | M0, M5–M7, M18 | Source/license register and content audit |
| FW-X06 | ৳0 operating target | No paid API or hosted service is mandatory for core use; external free-tier limits and failure modes are documented. | M0–M1, M14–M17 | Cost/hosting feasibility record |

## Traceability rules

1. Keep IDs stable; add new IDs rather than repurposing an existing one. Retired IDs are never reused.
2. Link each implementation PR/commit and test report to the relevant IDs.
3. Mark each requirement Planned, In progress, Implemented, Verified, Blocked or Deferred; never infer Verified from code presence.
4. A feature cannot be marked Verified until its acceptance criteria and evidence are linked.
5. Any scope change requires explicit owner approval and a documented impact analysis.
