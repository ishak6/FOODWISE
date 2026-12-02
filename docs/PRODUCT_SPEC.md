# FOODWISE Product Specification

**Product:** FOODWISE — Personal Food & Nutrition Intelligence Platform  
**Platforms:** Native Android app + responsive Website/PWA  
**Project status:** Planning / M0 documentation baseline  
**Development authorization:** Granted by project owner on 2026-12-02  
**Budget target:** ৳0; prioritize free and open-source tools. Paid services are never mandatory.

## 1. Product vision

FOODWISE combines cookbook-based recipes, food and nutrition data, meal planning, pantry and grocery management, budgeting, food safety, food-waste reduction, and AI assistance in one offline-first platform.

The product must not claim features are implemented until code, tests, and runtime evidence prove them.

## 2. Non-negotiable product principles

- All 15 modules below remain in scope; do not silently omit or downgrade requirements.
- Android and Website experiences share consistent product behavior and branding.
- Offline-first: core personal data and supported features remain usable without an account or network.
- Guest Mode is the default; accounts and cloud sync are optional.
- Cookbook/recipe-book sources are the primary provenance for recipes.
- Food safety, allergen matching, nutrition calculations, and money calculations must use deterministic, traceable data/logic; AI is an assistant, not the sole authority.
- Never invent nutrition facts, food prices, citations, book metadata, or test results.
- Clearly label estimates, unknown values, source confidence, and limitations.
- Privacy, user control, accessibility, responsive behavior, and data integrity are release requirements.

## 3. Complete 15-module scope

### 01 — Personal Food Dashboard
Today's meals; calorie and nutrient summary; expenses; grocery status; recommendations; quick actions; water intake; weekly overview.

### 02 — Global Recipe Book Library / Recipe Engine
Search and browse recipes by language, country, region, cuisine, category, diet, ingredients, and cookbook. Cover Bengali, South Asian, East Asian, Southeast Asian, European, Mediterranean, Middle Eastern, African, American, Mexican, traditional/regional, vegan, and vegetarian cuisines. Recipe records must preserve provenance and rights metadata. Recipe details include ingredients and quantities, instructions, prep/cook time, servings, nutrition, allergens, difficulty, and permitted image/source information.

### 03 — Smart Meal Planner
Daily, weekly, and monthly plans; breakfast, lunch, dinner, snacks, and drinks; calendar; repeat/swap; history; templates; budget-aware recommendations.

### 04 — Ingredient Intelligence & Pantry
Ingredient search; pantry inventory; quantities and units; food-specific unit conversion; missing-item detection; substitutions; expiry; raw/cooked/dried states.

### 05 — Smart Grocery Manager
Manual and recipe-generated lists; quantity aggregation; purchased/remaining status; categories; price estimates from valid sources; duplicate detection; history; optional shared lists.

### 06 — Complete Nutrition Intelligence
Calories, protein, carbohydrates, total/saturated/unsaturated fat, fiber, sugar, cholesterol, sodium, vitamins A/B-complex/C/D/E/K, and available minerals including calcium, iron, magnesium, potassium, and zinc. Support per-100g and per-serving values, raw/cooked/dried states, comparisons, diary, goals, and reports. Unknown values remain unknown; estimates are explicitly labeled.

### 07 — Food Budget Engine
Daily/weekly/monthly/per-meal budgets; expense tracking; recipe cost calculator; low-cost plans; optimization; history. Prices must be user-entered, locally recorded with date/region, or from a trusted current source.

### 08 — Offline AI Engine
On-device capabilities where feasible: local recipe search/recommendations, ingredient matching, meal suggestions, supported food knowledge/chat, optional local image model. Include model download, storage, device compatibility, and fallback handling. Offline capability may be reduced and must be described honestly.

### 09 — Online AI Engine
Recipe and meal-plan assistance, natural-language search, substitutions, explanations, discovery, and configurable provider adapters. No paid API is mandatory. Show users when personal data is sent to an online provider and obtain appropriate consent.

### 10 — Food Image Intelligence
Food/ingredient recognition, classification, approximate portion estimation, photo journal, and recipe image discovery. Recognition and nutrition outputs are estimates unless verified by reliable data.

### 11 — Recipe Creator Studio
Create/edit/delete/import recipes; notes; collections; cookbook management; lawful PDF upload and OCR; share permitted user-created content; distinguish source recipe from AI-modified recipe.

### 12 — Food Safety & Allergy Center
User allergy profile; deterministic ingredient/allergen matching; warnings; storage and expiry guidance; food handling information; dietary preferences. AI must never be the only safety authority.

### 13 — Food Waste Reduction
Expiry alerts; leftovers; leftover recipe suggestions; pantry-use recommendations; waste history and analytics.

### 14 — Optional Cross-device Synchronization
Optional Android↔Web sync, backup/restore, device management, shared lists, pending offline queue, version checks, conflict detection, safe merge, and explicit user choice where needed. No silent destructive overwrite.

### 15 — Settings & Customization
Language, theme, currency, units, dietary preferences, allergies, budgets, AI provider/model, offline storage, privacy, export/delete, account, and sync controls.

## 4. Accounts and data ownership

- Guest Mode is the default and must support core local functionality.
- Account registration is optional.
- A signed-in user may keep cloud sync disabled.
- Guest-to-account migration must preview what will be uploaded and ask for confirmation.
- Prevent duplicates and accidental overwrites during migration.
- Provide user-controlled export, deletion, backup, restore, and sync settings.

## 5. Platforms and branding

- Android: native Kotlin + Jetpack Compose.
- Website: responsive PWA; framework selection is an M1 architecture decision, with React + TypeScript currently proposed.
- Use the approved FOODWISE premium iOS-inspired visual direction documented in [UI/UX Specification](UI_UX_SPEC.md).
- FOODWISE logo/brand identity must appear from the first splash/launch screen and remain consistent in onboarding, app icon, dashboard, and website.

## 6. Out of scope unless separately approved

Mandatory paid API subscriptions, mandatory account registration, mandatory cloud sync, unlicensed cookbook redistribution, unverified medical claims, fabricated global food coverage, and claims of perfect/error-free operation.
