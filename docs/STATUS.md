# FOODWISE Project Status
**Updated:** 2026-12-04  
**Repository:** https://github.com/ishak6/FOODWISE  
**Branch:** main

## Single source of truth
See **[MASTER_WORK_CHECKLIST.md](MASTER_WORK_CHECKLIST.md)** for the complete M0–M20, all 15 product modules, platform, data, AI, QA and release checklist. This file is a short status snapshot; the master checklist governs task-level tracking.

## Milestone status
- M0: Complete — audit scripts/tests; latest M0 workflow #47179112805 passed.
- M1: Complete — ADR-009, architecture boundaries/data-flow and repository/use-case baseline.
- M2: Complete design baseline — brand tokens, six core-screen design comps, 15-module screen specifications and navigation flows. Design comps are not implemented runtime screens.
- M3: Complete foundation — Android Kotlin/Compose and React/TypeScript/Vite PWA projects, manifest/service worker and CI. Latest Web tests/build and Android assembleDebug/JVM tests passed.
- M4: Partial — Room v1 Food/DataSource/FoodNutrient/FoodAllergen entities, source-linked foreign keys, atomic saveBundle, repository and IndexedDB v1. **Room emulator instrumentation passed** in latest CI #47179112913. Backup/export/import/restore and migration coverage remain open.
- M5: Partial — Kotlin/TypeScript food and nutrient contracts, expanded nutrient catalogue, nullable values, safe unit conversions, serving scaling, deterministic allergen status and source/license-gated import validator. Dataset-specific mapping/staging import and nutrition expert approval remain open.
- M6–M13: Not implemented yet — recipe engine/cookbook, meal planner, pantry, grocery, nutrition, budget, safety/allergy and food-waste modules.
- M14 Online AI: Not implemented; first AI priority.
- M15 Offline AI: Deferred until Online AI is stable.
- M16 food image intelligence: Not implemented.
- M17 optional cloud sync: Not implemented.
- M18 Website/PWA: Partial — responsive shell, dashboard, navigation, guest food CRUD, theme and Pages deployment workflow. Most module pages remain placeholders.
- M19 security/performance/accessibility audit: Not complete. Dependency high-severity audit CI gate passed; this is not a full product security audit.
- M20 integration/release: Not complete; real-device install/run, full UI verification and release evidence remain open.

## Latest CI evidence
- M0 audit tests: https://github.com/ishak6/FOODWISE/actions/runs/47179112805 — success.
- Android + Web tests/build + Room emulator instrumentation: https://github.com/ishak6/FOODWISE/actions/runs/47179112913 — both jobs succeeded.
- Website dependency security checks, tests, production build and GitHub Pages deployment: https://github.com/ishak6/FOODWISE/actions/runs/47179112789 — build and deploy succeeded.
- Website URL: https://ishak6.github.io/FOODWISE/ — workflow succeeded; browser/device visual and functional acceptance still required.

## Truthful delivery status
This is a working foundation and partially deployed Website shell, not the complete FOODWISE product. Hosted Android build and emulator database instrumentation passed. Physical-device installation, all 15 modules, full Android runtime UI, cross-platform parity and final release are not claimed.

## Next work
Follow the ordered queue in [MASTER_WORK_CHECKLIST.md](MASTER_WORK_CHECKLIST.md), starting with M4 backup/export/restore and M5 source-specific data mapping/import validation.
