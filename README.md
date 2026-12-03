# FOODWISE
**Personal Food & Nutrition Intelligence Platform** — native Android + responsive Website/PWA.

All 15 modules remain in scope: dashboard, cookbook/recipe library, meal planner, pantry, grocery manager, nutrition, budget, Offline AI (later), Online AI (first), food image intelligence, recipe studio, food safety/allergy, food waste, optional sync and settings.

## Current status
M0 is complete. M1–M5 foundation work is in progress; see docs/M1_M5_CHECKLIST.md and docs/STATUS.md. The current source contains an Android Compose starter with Room-backed local food records and a React/TypeScript Web starter with local guest food records. This is not yet the full product.

## Build
- Android (JDK 21, Android SDK 35, Gradle 8.14.3): gradle assembleDebug testDebugUnitTest.
- Web (Node 22): cd web && npm install && npm test && npm run build.
- CI: .github/workflows/m1-m5-build.yml. A debug APK is uploaded only after a successful Android build.

## Product and design rules
Local-first guest use; optional account/sync; zero mandatory paid APIs; cookbook-first recipes with verified provenance and rights; nutrition unknowns stay null; allergens are deterministic and evidence-backed; Online AI precedes Offline AI. Forest-green and warm-cream visual direction; see docs/UI_UX_SPEC.md.

## Key documents
- Product specification: docs/PRODUCT_SPEC.md
- Architecture and ADR-009: docs/ARCHITECTURE.md, docs/ADR/ADR-009-M1-ARCHITECTURE-DECISIONS.md
- UI/UX specification: docs/UI_UX_SPEC.md
- M0–M20 roadmap: docs/ROADMAP.md
- M1–M5 execution checklist: docs/M1_M5_CHECKLIST.md
- QA/release criteria: docs/QA_RELEASE.md