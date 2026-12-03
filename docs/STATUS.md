# FOODWISE Project Status
**Updated:** 2026-12-04  
**Repository:** https://github.com/ishak6/FOODWISE  
**Branch:** main

## Single source of truth
See **[MASTER_WORK_CHECKLIST.md](MASTER_WORK_CHECKLIST.md)** for the complete M0–M19, all 14 active product modules, platform, data, AI, QA and release checklist. This file is a short status snapshot; the master checklist governs task-level tracking.

## Milestone status
- M0: Complete — audit scripts/tests; latest M0 workflow #47179112805 passed.
- M1: Complete — ADR-009 finalized; system, dependency, local-first, import, Online AI consent, optional sync and 14-context ownership diagrams committed.
- M2: Complete design baseline — brand tokens, six core-screen design comps, 14-module screen specifications and navigation flows. Design comps are not implemented runtime screens.
- M3: In progress — verified Gradle Wrapper committed; Android lint and ktlint gates configured, Web audit/tests/build/SBOM passed. Android SBOM and integrated CI verification plus formal license-policy/release setup remain open.
- M4: Partial — Room v1 Food/DataSource/FoodNutrient/FoodAllergen entities, source-linked foreign keys, atomic saveBundle, repository and IndexedDB v1. **Room emulator instrumentation passed** in latest CI #47179112913. Backup/export/import/restore and migration coverage remain open.
- M5: Partial — Kotlin/TypeScript food and nutrient contracts, expanded nutrient catalogue, nullable values, safe unit conversions, serving scaling, deterministic allergen status and source/license-gated import validator. Dataset-specific mapping/staging import and nutrition expert approval remain open.
- M6–M13: Not implemented yet — recipe engine/cookbook, meal planner, pantry, grocery, nutrition, budget, safety/allergy and food-waste modules.
- M14 Online AI: Not implemented; active AI scope.
- M15 food image intelligence: Not implemented.
- M16 optional cloud sync: Not implemented.
- M17 Website/PWA: Partial — responsive shell, dashboard, navigation, guest food CRUD, theme and Pages deployment workflow. Most module pages remain placeholders.
- M18 security/performance/accessibility audit: Not complete. Dependency high-severity audit CI gate passed; this is not a full product security audit.
- M19 integration/release: Not complete; real-device install/run, full UI verification and release evidence remain open.

## Latest CI evidence
- M0 audit tests: https://github.com/ishak6/FOODWISE/actions/runs/47179112805 — success.
- Android + Web tests/build + Room emulator instrumentation: https://github.com/ishak6/FOODWISE/actions/runs/47179112913 — both jobs succeeded.
- Website dependency security checks, tests, production build and GitHub Pages deployment: https://github.com/ishak6/FOODWISE/actions/runs/47179112789 — build and deploy succeeded.
- Website URL: https://ishak6.github.io/FOODWISE/ — workflow succeeded; browser/device visual and functional acceptance still required.

## Truthful delivery status
This is a working foundation and partially deployed Website shell, not the complete FOODWISE product. Hosted Android build and emulator database instrumentation passed. Physical-device installation, all 14 active modules, full Android runtime UI, cross-platform parity and final release are not claimed.

## Next work
Follow the strict sequential queue in [MASTER_WORK_CHECKLIST.md](MASTER_WORK_CHECKLIST.md): finish M1 architecture exit criteria first, then proceed to M2/M3 and later milestones. Do not skip ahead while a milestone has unresolved defects or failed checks.
