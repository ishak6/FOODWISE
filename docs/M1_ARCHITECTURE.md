# M1 — Architecture

**Status:** Accepted architecture baseline — 2026-12-04  
**Decision record:** [ADR-009](ADR/ADR-009-M1-ARCHITECTURE-DECISIONS.md)  
**Data-flow diagrams:** [M1_ARCHITECTURE_DIAGRAMS.md](M1_ARCHITECTURE_DIAGRAMS.md)

## Accepted platform decisions

- Android: native Kotlin + Jetpack Compose + Room/SQLite.
- Website/PWA: React + TypeScript + Vite + IndexedDB.
- Domain sharing: versioned language-neutral contracts and matching deterministic rules/golden fixtures. Do not introduce Kotlin Multiplatform until a separate proof-of-concept demonstrates a net benefit.
- Local-first: Guest Mode and core workflows must work without account, network or hosted backend.
- Remote services: optional adapters only; GitHub Pages is static hosting and is not treated as a backend.
- AI: Online AI gateway only in the current scope; provider adapter, explicit per-request consent, minimum-context transfer and validated responses. No API keys in APK or public PWA source.
- Sync: optional and off by default; versioned idempotent changes, conflict preview and explicit user resolution when needed.
- Import: staged, provenance-preserving and license-gated; human/domain review before production ingestion.
- Data ownership: bounded contexts and dependency direction are defined in the architecture diagrams.

## Dependency rules

Presentation -> application/use cases -> domain policies and entities. Platform data adapters implement repository/service interfaces. Domain logic must not depend on Compose, React, Room, IndexedDB, network frameworks or provider SDKs.

## M1 exit evidence

The architecture decision record and all system, dependency, local-first, import, AI consent, optional sync and data-ownership diagrams are committed. M1 does not claim that downstream modules, backend, AI provider, sync service or runtime UI are implemented.
