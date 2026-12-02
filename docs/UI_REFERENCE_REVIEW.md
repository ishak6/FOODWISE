# FOODWISE UI Reference Review — 2026-12-02

## Scope
Reviewed the six committed SVG files under `docs/ui-final/`, the v2 design guide, and the Android/web UI specification. This is a source-level SVG and documentation review only; no browser/device render, Android build, or interaction test has been run.

## Fixes applied in this review
- Updated `UI_UX_SPEC.md` to point to the approved Premium UI Reference v2 instead of the older first-pass guide.
- Set the active bottom-navigation indicator to the corresponding tab on Home, Recipes, Planner, Nutrition, Grocery/More, and AI.
- Removed empty placeholder text nodes from the AI reference.
- Shortened the AI sample reply slightly to reduce horizontal overflow risk.
- Kept sample nutrition and currency values explicitly illustrative; they are not production data.

## Known limitations — not marked as fixed
- These are static SVG comps. Bottom-navigation labels and indicators are not interactive controls.
- The six screens still share a common visual scaffold and illustrative abstract hero art; they do not yet match the intended production-quality food-photography treatment.
- Grocery and AI navigation placement is provisional. Final information architecture must define access to every module, including Pantry, Budget, Food Safety, Food Waste, Sync, and Settings.
- The sample data has no provenance and must not be connected to real user-facing nutrition or cost calculations.
- No responsive layout, dark theme, Bengali typography, accessibility, touch-target, or browser/device rendering test has been performed.

## Acceptance gate before calling UI complete
- [ ] Render all six SVGs in a real browser and inspect screenshots at 360, 390, 430, tablet, and desktop widths.
- [ ] Resolve clipping, contrast, typography, safe-area, and overflow findings from rendered screenshots.
- [ ] Replace abstract hero art with legally usable, provenance-tracked food imagery where appropriate.
- [ ] Implement native Android Compose screens and responsive Web/PWA screens from shared design tokens.
- [ ] Wire all navigation, cards, forms, and actions to real state and persistence.
- [ ] Verify loading, empty, error, offline, success, and permission-denied states.
- [ ] Test light/dark/system, Bengali/English, font scaling, landscape, and accessibility.
- [ ] Attach actual Android and browser screenshots plus build/test evidence.

## Current truthful status
Design references: committed. Documentation cross-reference: corrected. SVG source edits: committed with this review. Native app, website, runtime rendering, and interaction validation: not started / not verified.
