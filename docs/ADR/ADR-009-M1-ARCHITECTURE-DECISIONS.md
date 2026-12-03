# ADR-009: FOODWISE Architecture Decisions
**Status:** Accepted foundation for M1-M5.
- Android: native Kotlin, Jetpack Compose, Room/SQLite, repository boundary.
- Web: React + TypeScript + Vite PWA; local-first guest experience.
- Shared domain: versioned contracts and matching deterministic rules. Do not force KMP before browser/build proof.
- No mandatory backend for M0-M5; GitHub Pages is static hosting only.
- Android min API 26 provisional; compile/target API 35.
- UI -> use case/domain -> repository -> local persistence. Remote adapters are optional.
- Nutrition values are nullable, unit-bearing, food-state-specific and source-linked. Null means unknown; zero is only a measured source value.
- Online AI first at M14; Offline AI deferred to M15. Never embed API keys in APK/PWA.
- No paid dependency is mandatory.