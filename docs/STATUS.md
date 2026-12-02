# FOODWISE Project Status

**Last updated:** 2026-12-03  
**Repository:** https://github.com/ishak6/FOODWISE  
**Working branch:** main

## Current state
- M0 documentation baseline: committed and readable from `main`.
- Requirements traceability: initial FW-01–FW-15 and cross-cutting FW-X01–FW-X06 matrix committed; implementation/test links remain pending.
- M0 feasibility: in progress; initial official-source research is recorded in [M0 Feasibility Research](FEASIBILITY_RESEARCH.md).
- Product scope: all 15 modules remain required; see [Product Specification](PRODUCT_SPEC.md) and [Requirements Traceability Matrix](REQUIREMENTS_TRACEABILITY.md).
- Work rules: active; milestones must pass their gates and no build/test/runtime claim is made without evidence.
- Android baseline: Kotlin + Jetpack Compose remains the approved product direction; exact SDK/toolchain lock is pending.
- Web baseline: responsive PWA remains required; React + TypeScript is the leading candidate, but final M1 decision is pending.
- Shared logic: KMP vs language-neutral contracts remains open pending a proof-of-concept.
- Data: USDA FoodData Central is a CC0 candidate with requested attribution; Open Food Facts has ODbL/Database Contents License and CC BY-SA image obligations. Dataset audit remains pending.
- UI/UX direction: premium iOS-inspired forest-green/cream visual language documented; six SVG design references are committed under `docs/ui-final/`. These are design comps, not running-app screenshots.
- Source implementation: not started. Recent commits are M0 planning/research only.
- APK: not built. Website: not deployed. Automated tests/CI: not established. Runtime screenshots: not available.

## Work started — 2026-12-03
1. Re-checked repository permissions, `main` HEAD, root tree and existing documentation.
2. Confirmed there is no Android or Web source project in the current repository tree.
3. Added stable requirement IDs for all 15 modules and cross-cutting constraints.
4. Recorded initial official-source research for Compose, Kotlin web stability, GitHub Pages and food-data licensing.
5. Kept implementation behind M0/M1/M2 gates as required by the committed working agreement.

## Next execution gates
1. Complete remaining M0 feasibility investigations and evidence.
2. Close M1 architecture decisions with ADRs and verified dependency/version choices.
3. Complete M2 design system and screen flows using approved references.
4. Start M3 project setup: native Android + responsive PWA scaffold, reproducible CI and baseline tests.
5. Continue M4–M20 with build/run and QA gates.

## Evidence policy
A planning document, generated mockup or source-code commit is not proof of a working feature. APK installation, real-device UI checks, browser tests, screenshots and logs must be linked only after they actually exist.
