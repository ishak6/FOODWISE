# M2 — FOODWISE Screen-by-Screen UI Specification

**Design direction:** premium, modern, iOS-inspired; forest green + warm cream; restrained elevation; rounded cards; readable typography; clean line icons. This is a design contract, not a claim that the screens are already implemented.

## Global shell
- Launch: FOODWISE identity, restore local guest session, no mandatory sign-in.
- Onboarding: explain local storage, permissions only when first needed, enter Guest Mode.
- Android primary destinations: Home, Recipes, Plan, Pantry, More. More contains Grocery, Nutrition, Budget, AI, Camera, Studio, Safety, Waste, Sync and Settings.
- Web: desktop sidebar + compact mobile navigation; keep the same destination names and domain behavior.
- Global search opens food, ingredient, recipe and cookbook results with source/region filters.
- Every destructive action has confirmation and undo where safe.

## Screen specifications by module

### FW-01 Personal Food Dashboard
Cards: today's meals, nutrient summary, budget used/remaining, grocery progress, water intake, weekly overview. Quick actions: add meal, log water, add grocery item, open planner. Empty state guides first setup; error state retains cached local summary.

### FW-02 Global Recipe Book Library / Recipe Engine
Search field, language/region/cuisine/category/diet/ingredient/book filters, sort and saved collections. Recipe detail: servings, ingredient quantities, food state, steps, prep/cook time, nutrition basis, allergen evidence, source book metadata, rights status and permitted image credit. Add-to-plan and add-missing-ingredients actions require user confirmation.

### FW-03 Smart Meal Planner
Day/week/month calendar; meal slots for breakfast/lunch/dinner/snacks/drinks; add/search recipe; repeat, swap, copy day, templates and history. Budget-aware suggestions are labeled estimates and never overwrite a plan without confirmation.

### FW-04 Ingredient Intelligence & Pantry
Inventory list/search, quantity and unit editor, raw/cooked/dried state, expiry date, storage location, missing-item detection and substitution notes. Volume-to-mass conversions require ingredient-specific density evidence.

### FW-05 Smart Grocery Manager
Manual and recipe-generated lists; categories; merged quantities; duplicate warnings; purchased/remaining state; price, currency, region, date and source; history. User-entered price is clearly distinguished from sourced price.

### FW-06 Complete Nutrition Intelligence
Food search/detail; diary by meal; per-100g/per-serving switch; macro/micronutrient table; compare foods; goals and reports. Show source, food state and missing-data status. Unknown values display “Unknown”, never zero by default.

### FW-07 Food Budget Engine
Daily/weekly/monthly/per-meal budget, expenses, recipe cost, low-cost plans and history. Every price shows currency and date; stale or missing prices are not presented as current.

### FW-08 Offline AI Engine (M15, deferred)
Model availability, license, download size, storage use, device compatibility and offline capabilities. Do not expose a working chat action until a supported model is installed and validated. Online AI remains first.

### FW-09 Online AI Engine (M14, first)
Provider/model selector, credential status, task selection and conversation. Before each data category leaves device, show exactly what will be sent and request consent. No API key embedded in app/web source; no silent provider switch. Show timeout, quota, offline and invalid-response states with deterministic fallback.

### FW-10 Food Image Intelligence
Explain camera/photo permission before request; capture/import; recognition candidates with confidence; portion estimate clearly labeled approximate; confirm/correct food and portion before logging. Never convert an image estimate into measured nutrition.

### FW-11 Recipe Creator Studio
Create/edit/delete, ingredients and units, steps, servings, notes, collections, cookbook metadata, PDF import/OCR review. Imported text requires rights decision; AI-modified recipes carry a distinct label and provenance.

### FW-12 Food Safety & Allergy Center
Allergy profile, ingredient/allergen rule results, evidence/source, unknown status, warnings, food storage and handling. Unknown evidence is not “safe”; AI cannot dismiss a deterministic warning.

### FW-13 Food Waste Reduction
Expiry timeline, leftovers, use-first suggestions, waste log and analytics. Suggestions are based on actual pantry records; unsafe or expired items are never promoted as safe to eat.

### FW-14 Optional Cross-device Sync
Explicit enable/disable, account status, last sync, device list, backup/restore and conflict review. Preview data before upload; no destructive overwrite without user choice.

### FW-15 Settings & Customization
Language, light/dark/system theme, currency, units, dietary preferences, allergies, budget, AI provider/model, privacy consent, storage, export/delete, account and optional sync.

## Shared interaction and state contract
- All forms validate before save and show field-level errors.
- Loading, empty, content, error, success and permission-denied states are designed for each applicable screen.
- Save/delete operations show confirmation and persist locally before UI success.
- Navigation preserves unsaved form state or warns before discarding.
- Minimum 48dp Android touch targets; keyboard/focus support on Web; scalable text; semantic labels; contrast checked against WCAG AA; reduced-motion support.
- Responsive breakpoints: compact mobile, expanded tablet, desktop. No clipped labels or horizontal overflow.
- Light/dark/system themes must preserve contrast and food-status meaning without relying on color alone.

## Design reference coverage
The six approved SVG comps cover Dashboard, Recipe Library, Meal Planner, Nutrition Dashboard, Grocery Manager and AI Assistant. The approved photo reference is an inspiration/reference asset only. Remaining module screens follow the component and state contracts above and require implementation screenshots during M20.
