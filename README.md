# FOODWISE
**Personal Food & Nutrition Intelligence Platform** — native Android + responsive Website/PWA.

The 14 active modules are: dashboard, cookbook/recipe library, meal planner, pantry, grocery manager, nutrition, budget, Online AI, food image intelligence, recipe studio, food safety/allergy, food waste, optional sync and settings. Offline AI is not part of the current scope; it can be reconsidered later if needed.

## Current status
M0, M1 and M2 are complete. M3 project setup/CI is in progress: the verified Gradle Wrapper is committed; Android lint and ktlint checks are configured, and Web tests/build/high-severity dependency audit/SBOM passed. Android SBOM and final integrated CI verification remain open. M4–M5 are partially complete; Room emulator instrumentation now passes in hosted CI, while backup/restore and production food-data mapping remain open. The current source contains an Android Compose starter with Room-backed local food records and a React/TypeScript Web starter with local guest food records. The Website shell is deployed, but most module pages are not yet implemented. This is not yet the full product.

**The single source of truth for all completed, partial, deferred and remaining work is [docs/MASTER_WORK_CHECKLIST.md](docs/MASTER_WORK_CHECKLIST.md). Update it after every task; do not silently omit requirements.**

## Build
- Android (JDK 21, Android SDK 35, Gradle 8.14.3): `./gradlew :app:ktlintCheck cyclonedxBom lintDebug assembleDebug testDebugUnitTest assembleRelease`.
- Web (Node 22): `cd web && npm install && npm test && npm run build`.
- CI: `.github/workflows/m1-m5-build.yml`.
- Website: https://ishak6.github.io/FOODWISE/

## Product and design rules
Local-first guest use; optional account/sync; zero mandatory paid APIs; cookbook-first recipes with verified provenance and rights; nutrition unknowns stay null; allergens are deterministic and evidence-backed; Online AI is the only AI engine in the current scope. Forest-green and warm-cream visual direction; see `docs/UI_UX_SPEC.md`.

## Key documents
- **Master checklist (all work):** `docs/MASTER_WORK_CHECKLIST.md`
- Product specification: `docs/PRODUCT_SPEC.md`
- Architecture and ADR-009: `docs/ARCHITECTURE.md`, `docs/ADR/ADR-009-M1-ARCHITECTURE-DECISIONS.md`
- UI/UX specification: `docs/UI_UX_SPEC.md`
- M0–M19 roadmap: `docs/ROADMAP.md`
- M1–M5 execution checklist: `docs/M1_M5_CHECKLIST.md`
- QA/release criteria: `docs/QA_RELEASE.md`
