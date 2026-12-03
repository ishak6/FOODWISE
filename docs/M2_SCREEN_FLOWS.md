# M2 — Screen Flow Baseline
## Primary navigation
```mermaid
flowchart TD
 Launch[Splash / Welcome] --> Guest[Guest Mode]
 Guest --> Home[Dashboard]
 Home --> Meals[Meal Planner]
 Home --> Recipes[Recipe Library]
 Home --> Pantry[Pantry]
 Home --> Grocery[Grocery]
 Home --> Nutrition[Nutrition]
 Home --> More[More / Settings]
 Recipes --> Detail[Recipe Detail]
 Detail --> Plan[Add to Meal Plan]
 Detail --> Shop[Add Ingredients to Grocery]
 More --> Safety[Food Safety / Allergies]
 More --> Budget[Budget]
 More --> AI[Online AI - consent required]
```
## Design coverage rule
This is the navigation baseline, not a claim that every screen is implemented. Full Android and Web screen inventory remains in UI_UX_SPEC.md. Each destination needs empty/loading/error/success states, accessibility annotations and a verified interaction before release.