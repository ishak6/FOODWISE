# FOODWISE M0–M19 Roadmap
All milestones require implementation and evidence before closure.
| Milestone | Scope | Status |
|---|---|---|
| M0 | Requirements, feasibility, scope and risks | **Complete — 2026-12-03** |
| M1 | Architecture and technology decisions | **Complete — accepted ADR-009 plus system, dependency, local-first, import, Online AI consent, optional sync and 14-context ownership diagrams** |
| M2 | UI/UX design system and screen flows | **Complete — visual tokens, icon, six core prototypes, all-14-module screen specifications and navigation flows** |
| M3 | Android/Web project setup and CI | **In progress — wrapper, Android lint, ktlint and Web dependency audit/SBOM gates are implemented; Android SBOM, formal license review and reproducible release setup remain** |
| M4 | Local database, schema, migrations and persistence | **In progress — Room v1, source-linked nutrient/allergen tables, atomic save and IndexedDB; Room emulator persistence instrumentation passed in CI #47179112913; backup/restore and migration tests remain open** |
| M5 | Global food schema | **In progress — food/nutrient/allergen/source contracts and import validator implemented; dataset-specific mapping/staging import pending** |
| M6 | Recipe engine | Planned |
| M7 | Recipe discovery and cookbook | Planned |
| M8 | Meal planner | Planned |
| M9 | Ingredient inventory | Planned |
| M10 | Grocery manager | Planned |
| M11 | Nutrition engine | Planned |
| M12 | Budget engine | Planned |
| M13 | Food safety and waste | Planned |
| M14 | Online AI (first) | Planned |
| M15 | Food image intelligence | Planned |
| M16 | Optional cloud sync | Planned |
| M17 | Website PWA and cross-platform parity | Planned |
| M18 | Security and performance audit | Planned |
| M19 | Final integration and release | Planned |

## Milestone gate
Every milestone requires acceptance criteria, code, unit/integration/UI tests, build/run checks, security/privacy/performance/accessibility review, evidence and a truthful limitations list. No milestone is complete while required checks remain open.