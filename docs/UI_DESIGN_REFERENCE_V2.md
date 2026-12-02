# FOODWISE Premium UI Reference — v2

Status: New implementation target, based on the premium forest-green / warm-cream visual direction approved in the conversation. These are original vector screen comps, not running-app screenshots and not photographic assets.

## Screen references
- [Home Dashboard](./ui-final/home-dashboard.svg)
- [Recipe Library](./ui-final/recipe-library.svg)
- [Meal Planner](./ui-final/meal-planner.svg)
- [Nutrition Dashboard](./ui-final/nutrition-dashboard.svg)
- [Grocery Manager](./ui-final/grocery-manager.svg)
- [FOODWISE AI](./ui-final/ai-assistant.svg)

## Visual system
- Canvas: 390 × 844 mobile reference; responsive implementation must adapt rather than hard-code this size.
- Light surfaces: warm cream (#FBFAF5) and soft neutral cards (#F5F4EC).
- Primary: forest green (#244F3E); deep hero: #102D25.
- Typography: clean sans-serif, strong title hierarchy, restrained uppercase metadata.
- Components: 24px hero corners, 14–16px cards, pill navigation, generous whitespace.
- Data in these comps is illustrative placeholder content only. Never treat sample calories, prices, macros, or progress as real nutrition or financial facts.
- Food photography is not embedded. Production imagery must be original, public-domain, openly licensed, or properly licensed and provenance recorded.

## Acceptance
Implement each screen as native Android UI and responsive Web/PWA UI using shared design tokens. Add real data binding and working actions; support loading, empty, error, offline, and success states; verify Light/Dark/System, Bengali/English, small/large devices, landscape, accessibility, and all visible controls. Capture actual app screenshots after build/run. These references are not proof of implementation or runtime verification.
