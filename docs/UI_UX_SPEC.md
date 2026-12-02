# FOODWISE UI/UX and Branding Specification

> **Primary visual reference:** [Premium UI Reference v2](./UI_DESIGN_REFERENCE_V2.md). It supersedes the earlier first-pass SVG concepts in `ui-references/`. The v2 files are editable vector comps—not photographs or running-app screenshots.

## 1. Approved visual direction

The owner selected a **Premium, Modern, iOS-inspired** visual direction based on the UI reference images shown in the planning conversation. The v2 vector comps are committed in `docs/ui-final/`; they are design targets only and must not be represented as shipped screens or as photographic assets.

### Visual rules
- Primary: forest green.
- Light surfaces: warm cream and clean white.
- Dark surfaces: deep forest green and charcoal.
- Cards: rounded corners, restrained elevation, generous spacing.
- Typography: clean, modern, readable hierarchy.
- Icons: consistent minimal line icon family.
- Photography: high-quality food imagery with consistent crop and treatment.
- Navigation: clean Android bottom navigation; responsive website navigation with desktop sidebar and compact mobile navigation.
- Motion: subtle, purposeful transitions; avoid excessive animation.
- Maintain consistent spacing, typography, colors, radii, icon sizes, and component behavior across every screen.

## 2. Logo and brand placement
The FOODWISE logo/identity must be present from the first launch experience:
- Splash/launch screen.
- Onboarding and welcome.
- App icon.
- Dashboard/header.
- Website header and favicon.
- Loading/brand surfaces where appropriate.

Use one coherent logo asset family and documented light/dark variants. Final logo artwork must be approved and checked at small icon sizes before release.

## 3. Themes and responsive behavior
- Light, dark, and system-following themes.
- Android phone sizes, small screens, large screens, tablets, and landscape.
- Web mobile, tablet, and desktop breakpoints.
- Respect system font scaling and accessibility settings.
- Avoid clipped text, overlapping controls, horizontal overflow, and inaccessible contrast.

## 4. Android screen inventory
1. Splash / Welcome / Onboarding / Guest / Optional Account.
2. Home Dashboard.
3. Meals: daily, weekly, monthly, history.
4. Recipes: discover, categories, book library, recipe details, cookbook details.
5. Ingredients: pantry, search, ingredient detail, expiry.
6. Grocery: lists, item details, history.
7. Nutrition: diary, food details, compare, analytics, reports.
8. Budget: overview, expenses, recipe cost, recommendations.
9. AI: chat, model/provider settings, history.
10. Food Camera: capture, permission explanation, recognition, result.
11. Recipe Studio: create, edit, import, OCR review, collections.
12. Food Safety: allergies, warnings, storage.
13. Food Waste: leftovers, expiry, reports.
14. Sync: status, devices, backup, restore, conflict resolution.
15. Settings: profile, language, theme, privacy, units, currency, data controls.

Every screen needs navigation, loading, empty, error, success, and permission-denied states where applicable. Every visible control must have a defined and tested action.

## 5. Website page inventory
Landing/intro; dashboard; recipe-book library; global food database; recipe detail; meal calendar; pantry; grocery manager; nutrition analytics; budget; AI assistant; food camera/recognition where browser permissions allow; recipe studio; food safety; waste analytics; sync/backup; account/settings; help and documentation.

## 6. Design Generator scope
The planned design generator must support:
- Android screen and Website page generation.
- Reusable components and design tokens.
- Layout, color, typography, icon, navigation, and theme generation.
- Light/dark/system previews.
- Responsive previews.
- Design revision and comparison.
- Accessibility and consistency checks.
- Visual regression checks against approved references.

Generated designs are proposals until implemented and verified on actual Android devices and browsers. Do not promise a defect-free or “perfect” result; use measurable QA and fix detected issues.

## 7. Required UI verification
- Compare actual screens against approved reference direction.
- Check spacing, typography, contrast, truncation, clipping, alignment, and touch targets.
- Test every navigation item, button, form, dialog, and state.
- Capture genuine device/browser screenshots for release evidence.
