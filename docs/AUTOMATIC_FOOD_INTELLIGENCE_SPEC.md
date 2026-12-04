# FOODWISE Automatic Food Intelligence — Product Contract

**Status:** Approved product direction; implementation must be evidenced module by module.
**Platform:** Web/PWA first, Android parity later.
**Principle:** FOODWISE should perform calculations, cross-module updates, reminders, recommendations and explanations automatically after the user supplies the minimum required food data. It must never fabricate missing nutrition, price, ingredient, allergen or safety facts.

## User experience contract

The user should not have to manually repeat the same information in multiple modules. A food item, recipe, purchase, meal or photo that is saved once should become available to every relevant workflow through the shared local database. The app should prefill known information, calculate derived values, explain what it did, and ask only for missing facts that materially affect correctness.

Every automated result must show:
- Result and units (with serving size, date and food state where relevant).
- Inputs used and calculation method.
- Source/provenance, source date and region/currency when applicable.
- Confidence or limitations; unknown must remain explicitly unknown.
- A correction path so the user can edit a mistaken match or value.

## Automatic workflows

### 1. Food capture and shared food profile
- Accept typed food/ingredient, saved recipe, barcode where supported, or image where a configured vision service is available.
- Normalize common names and units without discarding the original user text.
- Create/reuse one canonical local food record and link it to Pantry, recipes, meals, grocery, nutrition, budget and waste records.
- Ask the user to confirm ambiguous food identity, raw/cooked/dried/prepared state, quantity or unit.
- Image recognition is a candidate suggestion, not proof of exact identity, ingredients, portion size or safety.

### 2. Recipe intelligence
- Search only connected/approved recipe sources and the user's own saved recipes.
- Filter by pantry ingredients, exclusions, available time, servings, budget and dietary preferences.
- Calculate missing ingredients and scale ingredient quantities when the recipe provides valid units.
- Show cookbook/source metadata and rights status. Do not bulk copy protected cookbook content or images.
- Never invent a recipe's book/page/author or imply an unverified recipe is sourced.

### 3. Meal planning
- Generate a day/week plan from available recipes, pantry stock, servings, budget, schedule and user constraints.
- Estimate nutrition only when all required sourced values exist; show partial totals and missing data otherwise.
- Avoid repeating meals where possible; explain why each meal was selected.
- On user approval, reserve/decrement pantry quantities only when recipe ingredient quantities and units can be reconciled. Otherwise create a review list, not a silent stock deduction.

### 4. Pantry and expiry
- Track quantity, unit, category, food state, purchase/opened date and best-before/use-by date separately.
- Calculate low-stock and use-soon alerts from configurable thresholds.
- Distinguish quality dates from safety dates; never claim food is safe solely because a date has not passed.
- Keep inventory edits and waste records consistent.

### 5. Grocery intelligence
- Derive a shopping list from selected meal plans and recipe ingredient requirements.
- Subtract pantry stock only for compatible units and confirmed usable quantities.
- Group by category; combine duplicates only when units and food identity are compatible.
- Allow purchased items to update Pantry after the user confirms actual quantity and price.

### 6. Nutrition intelligence
- Calculate nutrient totals from a trusted, region-appropriate dataset or product label with source attribution.
- Preserve nullable nutrient values; missing values are unknown, never zero.
- Keep raw/cooked/dried/prepared states distinct and scale values only with a valid serving basis.
- Show daily/weekly summaries, target comparisons and missing-data coverage. Personal targets require user-provided context and must not be presented as medical diagnosis.

### 7. Food budget
- Support user-defined daily/weekly/monthly budgets per currency.
- Calculate spending, remaining budget, category breakdown, average cost and recipe/meal cost only from recorded prices.
- Never combine unlike currencies without an explicitly selected, dated exchange rate and source.
- Distinguish estimated recipe cost from actual purchase expense.

### 8. Online AI and scanner
- Use AI only when the user configures a provider or a genuinely free, authorized provider is available.
- Explain whether data leaves the device and request consent before sending personal food/pantry data or images.
- Keep provider secrets out of exported backups and never expose keys in client-visible logs.
- AI may explain and suggest; deterministic code and cited datasets must own arithmetic and factual nutrition calculations.
- If no provider is configured, core pantry, recipe, meal, grocery, budget and local calculation workflows must still work.

### 9. Food safety and allergy
- Match saved allergens against structured, sourced ingredient/product data where available.
- Display exact matches, possible synonyms and unknown coverage separately.
- A missing match is never a declaration of allergen-free. Cross-contact and manufacturer warnings require label confirmation.
- Storage guidance must cite a recognized authority and account for food type and storage conditions; avoid unsupported safety guarantees.

### 10. Food waste
- Identify soon-to-expire pantry items and suggest recipes that use them.
- Record user-confirmed used, frozen, donated or discarded quantities.
- Calculate waste and cost metrics only from recorded quantities/prices.
- Expiry reminders are not proof of safety.

### 11. Dashboard and explanations
- Generate a daily overview from the same shared database: planned meals, pantry alerts, shopping needs, known nutrition totals, budget status and waste actions.
- Every card opens the underlying records and shows how its value was calculated.
- Provide a detailed explanation/history of automated suggestions and allow dismiss, correct or undo where safe.

### 12. Backup, privacy and sync
- Local-first workflows work without an account.
- Export/import must be atomic: validate the entire backup before replacing current data; failed restore must not leave partial deletion.
- Cloud sync is optional, encrypted in transit and at rest, conflict-aware and never silently overwrites newer user data.
- User controls data deletion, AI sharing and sync.

## Required acceptance gates

1. Shared data model and migration tests pass.
2. Every cross-module workflow has browser end-to-end tests using real interactions.
3. Calculations have unit tests, edge cases and source/provenance validation.
4. Offline core flows are verified; AI/network failures degrade gracefully.
5. Accessibility, responsive layouts, empty/error/loading states and keyboard interaction are checked.
6. A production build is deployed and the deployed site is opened and tested; CI success alone is not proof of deployment rendering.
7. Android must implement equivalent workflows before the product is called cross-platform complete.

## Non-goals / hard limits
- No fabricated nutrition, pricing, recipe provenance, allergen status or safety facts.
- No claim that image appearance proves ingredients, portion size or food safety.
- No mandatory paid API or account for core local workflows.
- Offline AI remains out of current scope unless the user explicitly adds it.
