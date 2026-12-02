# FOODWISE UI Design Reference

Status: **Approved visual direction — implementation reference**
Platform scope: Android app + Website/PWA
Related specification: [UI/UX Specification](./UI_UX_SPEC.md)

## 1. Reference source and fidelity

The user previously shared UI reference photos in ChatGPT and asked that they guide FOODWISE design. Those photos established the visual direction for the Home Dashboard, Recipe Library, Meal Planner, Nutrition Dashboard, Grocery screens, and AI Assistant.

**Important asset limitation:** the original reference photos are not currently available as image files in this repository or the active project workspace. This document preserves their described design direction; it does not claim that the original screenshots have been uploaded or archived. If the user supplies the images again as files, add the originals under `docs/ui-references/` without modifying them and update this document with their filenames and screen mapping.

Use the reference photos as visual guidance, not as permission to copy third-party branding, proprietary assets, or copyrighted photography.

## 1A. Repository visual mockup references

The following original FOODWISE screen mockups were created for this project and committed as SVG image assets. They are the working visual references for implementation; they are not screenshots of a running build and do not replace final in-app screenshot QA.

| Screen | Repository image |
|---|---|
| Home Dashboard | [home-dashboard.svg](./ui-references/home-dashboard.svg) |
| Recipe Library | [recipe-library.svg](./ui-references/recipe-library.svg) |
| Smart Meal Planner | [meal-planner.svg](./ui-references/meal-planner.svg) |
| Nutrition Dashboard | [nutrition-dashboard.svg](./ui-references/nutrition-dashboard.svg) |
| Smart Grocery Manager | [grocery-manager.svg](./ui-references/grocery-manager.svg) |
| FOODWISE AI Assistant | [ai-assistant.svg](./ui-references/ai-assistant.svg) |

These SVGs are editable vector mockups with illustrative food symbols, not photographic food assets. Use them to guide layout, hierarchy, spacing, colors, and navigation. Replace illustrative food symbols with properly licensed or original food photography during asset production. Preserve the locked visual direction below.

## 2. Locked visual direction

- Premium, modern, iOS-inspired interface.
- Primary palette: forest green with warm cream/white light surfaces.
- Dark theme: deep forest green and charcoal surfaces with accessible contrast.
- Rounded cards, restrained elevation, generous spacing, and clear visual hierarchy.
- Modern, highly legible typography.
- Minimal, consistent line icons.
- High-quality food photography with consistent crop and aspect-ratio treatment.
- Clean bottom navigation on mobile.
- Subtle, purposeful transitions and animations; avoid distracting motion.
- Light, Dark, and System theme modes.
- Consistent design tokens and components across Android and Web/PWA.
- Responsive layouts for compact and large phones, tablets, desktop widths, and landscape orientation.
- No clipped controls, overlapping content, accidental truncation, or horizontal overflow.

## 3. Reference screen families

| Reference screen | Required design treatment |
|---|---|
| Home Dashboard | Premium overview cards, clear daily food/nutrition summary, prominent next actions |
| Recipe Library | Food-photo-led recipe discovery, readable recipe cards, filters and search |
| Meal Planner | Clear day/week structure, meal slots, planned recipe cards, progress cues |
| Nutrition Dashboard | Legible macro/micronutrient summaries, charts, daily targets and report states |
| Grocery Manager | Scannable list rows, category grouping, quantity/price hierarchy, clear completion states |
| AI Assistant | Distinct conversation layout, clear input/action affordances, transparent AI status and uncertainty |

These are design families, not permission to omit any of the 15 product modules or their required screens.

## 4. FOODWISE brand placement

The FOODWISE logo/brand identity must be present from the first launch experience:
- Splash/launch screen
- Onboarding
- App icon
- Main dashboard and appropriate app chrome
- Website header and favicon
- Branded loading/initialization states

Do not invent or substitute an unrelated logo. Establish a single approved logo asset set and use it consistently across platforms.

## 5. Design-system implementation requirements

Create reusable, documented tokens for:
- Color roles (including semantic success, warning, error, and information)
- Typography scale and text roles
- Spacing and layout grid
- Corner radii and elevation
- Icon sizing and stroke conventions
- Image aspect ratios, crops, and placeholders
- Navigation, cards, buttons, fields, chips, dialogs, sheets, and charts
- Light/Dark/System theme behavior
- Motion duration and reduced-motion behavior

Build shared visual rules and platform-appropriate components; do not force identical implementation where Android and Web platform conventions differ.

## 6. Screen-state requirements

Every applicable screen must define and test:
- Loading and refresh
- Empty state
- Normal populated state
- Validation and recoverable error
- Offline/unavailable state
- Success/confirmation
- Permission-denied state
- Long text, large quantities, and missing/estimated data

Nutrition and AI estimates must visibly disclose uncertainty. Unknown nutrient values must not be displayed as zero.

## 7. Responsive and accessibility requirements

- Support compact and large Android phones, tablets, desktop web, and landscape.
- Respect system font scaling and readable touch targets.
- Provide sufficient contrast in both themes.
- Provide content descriptions/accessible names for meaningful controls and images.
- Do not communicate status using color alone.
- Support keyboard navigation and visible focus on Web.
- Respect reduced-motion preferences.
- Verify localization/layout behavior for Bengali and English text.

## 8. Design Generator scope

The FOODWISE Design Generator must support:
- Android screen and Website page generation
- Reusable components and design tokens
- Color, typography, icon, navigation, and theme configuration
- Responsive preview
- Iterative revision
- Accessibility and design-consistency checks
- Visual regression comparison

Generated screens are not accepted solely because they look plausible. They must compile/render and pass interaction, responsive, accessibility, and visual regression checks.

## 9. Visual QA acceptance gate

For each implemented screen:
1. Compare against this reference guide and the relevant approved reference image (when available).
2. Capture screenshots for light and dark themes and representative device sizes.
3. Check spacing, typography, color, imagery, icon consistency, hierarchy, and branding.
4. Test all visible controls and navigation actions.
5. Check loading, empty, error, offline, and success states.
6. Run screenshot/visual regression checks where practical.
7. Fix defects and repeat validation before marking the screen complete.

## 10. Change control

The visual direction above is the baseline. Any material change to the palette, typography, navigation model, branding, or overall visual identity must be recorded in the UI/UX specification and approved by the user before implementation.
