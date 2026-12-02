# FOODWISE

**Personal Food & Nutrition Intelligence Platform** — Android + responsive Website/PWA.

FOODWISE brings cookbook-based recipes, nutrition intelligence, meal planning, pantry and grocery management, budgeting, food safety, food-waste reduction, and offline/online AI assistance into one offline-first product.

> **Project state:** M0 documentation baseline. Planned features are not yet implemented. See [Project Status](docs/STATUS.md).

## Product scope
All 15 modules are required: Dashboard; Global Cookbook/Recipe Library; Meal Planner; Ingredient Intelligence/Pantry; Grocery Manager; Nutrition Intelligence; Budget Engine; Offline AI; Online AI; Food Image Intelligence; Recipe Creator Studio; Food Safety & Allergy Center; Food Waste Reduction; Optional Cloud Sync; Settings & Customization.

## Design direction
Premium, modern, iOS-inspired UI across Android screens: forest-green and warm cream/white palette, deep forest/charcoal dark theme, rounded cards, clean typography, minimal line icons, high-quality food photography, clean navigation, and subtle motion. FOODWISE branding appears from the first splash/launch screen. See the [Premium UI Reference v2](docs/UI_DESIGN_REFERENCE_V2.md) and its six screen assets in [docs/ui-final](docs/ui-final/), alongside the [UI Design Reference Guide](docs/UI_DESIGN_REFERENCE.md), legacy [UI Reference Images](docs/ui-references/), and [UI/UX Specification](docs/UI_UX_SPEC.md).

## Documentation
- [Complete Product & Feature Specification](docs/PRODUCT_SPEC.md)
- [Development Rules & Working Agreement](docs/WORK_RULES.md)
- [Architecture Blueprint](docs/ARCHITECTURE.md)
- [UI Design Reference Guide](docs/UI_DESIGN_REFERENCE.md)
- [UI/UX & Branding Specification](docs/UI_UX_SPEC.md)
- [M0–M20 Roadmap](docs/ROADMAP.md)
- [QA & Release Criteria](docs/QA_RELEASE.md)
- [Cookbook, Recipe & Food Data Policy](docs/RECIPE_DATA_POLICY.md)
- [Current Project Status](docs/STATUS.md)

## Key product rules
- Guest Mode and local-first core use; account and cloud sync are optional.
- Cookbook/recipe-book sources are the primary recipe provenance.
- Preserve book title, author, publisher, edition/year, page, ISBN/source where available, and license/permission status.
- Never redistribute copyrighted cookbook content without permission.
- Never invent nutrition facts, prices, source metadata, or test results.
- Allergen safety and critical calculations must use deterministic, traceable data.
- Paid APIs are not mandatory; budget target is ৳0.

## Development workflow
Follow [WORK_RULES.md](docs/WORK_RULES.md). Requirements are traceable; every milestone has build/test/review gates; bugs use evidence-based diagnosis; features are not “verified” without real test evidence.

## Roadmap
See [M0–M20 Roadmap](docs/ROADMAP.md). Current state and next steps are in [STATUS.md](docs/STATUS.md).

## Build status
No APK, production Website, or runtime verification is claimed by this documentation baseline. Setup and build instructions will be added after the M1/M3 technology and project setup decisions are verified.


## Photo UI reference
- [Six-screen FOODWISE UI photo reference (JPG)](docs/ui-photo-reference/foodwise-all-six-screens.jpg)
