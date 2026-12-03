# FOODWISE M0–M20 Roadmap

All milestones are planned until work and evidence prove otherwise.

| Milestone | Scope | Exit evidence |
|---|---|---|
| M0 | Requirements, feasibility, product rules, scope baseline | Approved specs, traceability, constraints and risks documented — **COMPLETE 2026-12-03** |
| M1 | Architecture and technology decisions | Architecture diagrams, ADRs, data flows, feasibility results |
| M2 | UI/UX design system | Logo/brand assets, tokens, screen flows, reviewed prototypes |
| M3 | Project setup | Reproducible Android/Web project, CI baseline |
| M4 | Database foundation | Local schemas, migrations, persistence tests |
| M5 | Global food schema | Food/nutrient/allergen/source model and import validation |
| M6 | Recipe engine | Recipe model, provenance, servings, ingredient/unit logic |
| M7 | Recipe discovery and cookbook | Search, categories, book metadata, lawful import/source handling |
| M8 | Meal planner | Daily/weekly/monthly plans, persistence and rule tests |
| M9 | Ingredient inventory | Pantry, expiry, quantity and substitution foundations |
| M10 | Grocery manager | List generation, aggregation, purchased state, price provenance |
| M11 | Nutrition engine | Validated calculations, units, comparisons and reports |
| M12 | Budget engine | Expense/cost calculations and source-backed prices |
| M13 | Food safety and waste | Deterministic allergen matching, warnings, leftovers and expiry |
| M14 | Online AI (first) | Provider adapters, explicit consent, secure credential handling, output validation, quota/network failure handling, deterministic fallback and mock-provider tests |
| M15 | Offline AI (deferred) | Device/model license, size/RAM/CPU/thermal feasibility, optional model download, local inference and offline fallback tests |
| M16 | Food image intelligence | Recognition pipeline, uncertainty labels, device/browser tests |
| M17 | Optional cloud sync | Auth, backup/restore, offline queue, conflict tests |
| M18 | Website PWA and cross-platform | Responsive pages, browser tests, parity checks |
| M19 | Security and performance audit | Threat review, dependency/security scans, profiling, remediation |
| M20 | Final integration and release | Full regression, APK install/run, browser verification, release evidence |

## Milestone gate template
Every milestone must define:
- Requirements and exclusions.
- Dependencies and risks.
- File/module scope.
- Acceptance criteria.
- Unit/integration/UI/regression tests.
- Build/run checks.
- Security/privacy/performance/accessibility review.
- Screenshots, logs, test reports, and linked commits.
- Remaining limitations and owner decisions.

No milestone is complete while a release-blocking failure remains unresolved. Exceptions require explicit owner approval and a written risk record.
