# ADR-009: FOODWISE Architecture Decisions

**Status:** Accepted — M1 architecture baseline  
**Date:** 2026-12-04

## Decisions

1. **Android client:** Kotlin + Jetpack Compose + Room/SQLite.
2. **Website/PWA:** React + TypeScript + Vite + IndexedDB.
3. **Domain sharing:** use versioned language-neutral contracts and matching deterministic rules/golden fixtures first. Do not force Kotlin Multiplatform before an Android↔Web proof-of-concept demonstrates value.
4. **Local-first data:** Guest Mode and supported core workflows work without registration, network or backend. Room and IndexedDB are the authoritative local stores on their platforms.
5. **Backend:** no mandatory backend for core features. GitHub Pages serves static PWA assets only. Any future hosted API must be optional, independently threat-modeled and compatible with the zero-budget constraint.
6. **Synchronization:** optional and disabled by default. Use versioned/idempotent operations, conflict detection and explicit user resolution for destructive or ambiguous conflicts.
7. **AI:** Online AI is the only AI engine in the currently approved scope. Use a provider adapter, configurable model, explicit per-request data-sharing consent, minimum necessary context, response schema/safety validation and deterministic fallback where possible.
8. **Credentials:** never embed provider keys in APK, source code or public PWA bundles. Android uses platform secure storage; browser credentials are session-only unless a separately reviewed architecture is approved.
9. **Imports and provenance:** all food, nutrition and cookbook imports pass through staging, license/permission validation, source preservation, schema/unit/food-state checks and required human/domain review.
10. **Dependency direction:** presentation -> application/use cases -> domain. Data and platform adapters implement domain-facing interfaces; domain does not depend on UI, persistence or network frameworks.
11. **Data ownership:** use the bounded contexts in M1_ARCHITECTURE_DIAGRAMS.md for all 14 active product modules.
12. **Cost:** no mandatory paid dependency or service.

## Consequences and trade-offs

- Android and Web may have separate persistence implementations; shared golden fixtures reduce calculation drift.
- Optional sync requires separate service selection, privacy review, threat model and conflict tests before implementation.
- Online AI availability depends on a user-configured provider, its terms, quotas and credentials; a free tier is not guaranteed.
- Nutrition and recipe production datasets remain gated by source authenticity, licensing and qualified review.
- UI/runtime and module completion are verified in later implementation milestones, not by this architecture decision.
