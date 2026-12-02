# Initial M1 Architecture Decision Candidates

**Date:** 2026-12-03  
**Status:** Proposed options for proof-of-concept; not final until M1 gate passes.

## ADR-001 — Native Android
**Candidate:** Kotlin + Jetpack Compose + Material 3. Native Android APIs, lifecycle, accessibility and UI tests fit the approved requirements. Risk: AGP/Gradle/Kotlin/JDK/SDK versions must be locked together. Proof: clean CI build, emulator/device launch, Compose UI test, theme/font-scale check.
Source: https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler

## ADR-002 — Website/PWA
**Candidate:** React + TypeScript responsive PWA. Kotlin/Wasm compiler stability must not be confused with Compose Multiplatform Web UI maturity. React offers mature browser tooling and static hosting compatibility. Proof: responsive shell, IndexedDB, service worker/offline behavior, browser matrix and accessibility checks.
Source: https://kotlinlang.org/docs/multiplatform/supported-platforms.html

## ADR-003 — Shared business logic
**Candidate:** Begin with versioned language-neutral contracts and deterministic golden test fixtures; evaluate Kotlin Multiplatform only after an Android↔Web interop proof-of-concept. Risk: duplicate implementations. Mitigation: shared fixtures, golden tests and documented algorithms. Proof: same nutrition/unit fixtures yield identical results on both clients.

## ADR-004 — Local-first data
**Candidate:** Room/SQLite on Android and IndexedDB on Web, repository interfaces, explicit export/import. Core Guest workflows require no account, network or hosted backend. Risk: browser storage eviction and user-managed backup burden. Proof: offline CRUD, migrations, export/import round-trip and quota handling.

## ADR-005 — Optional synchronization
**Candidate:** Defer provider selection until a zero-cost provider/terms comparison; isolate behind SyncRepository. Never promise unlimited free hosting. Proof: provider quota audit, threat model, backup/restore and multi-device conflict prototype.

## ADR-006 — Nutrition and packaged-food sources
**Candidate:** Evaluate USDA FDC as CC0 data with attribution and Open Food Facts under ODbL/Database Contents License with CC BY-SA image terms. Risks: coverage gaps, community data quality, API limits and licensing. Proof: representative coverage audit, attribution, license register, import validation and unknown-value handling.
Sources: https://fdc.nal.usda.gov/api-guide/ and https://openfoodfacts.github.io/openfoodfacts-server/api/

## M1 exit gate
No ADR becomes final until proof-of-concept results, dependency versions, browser/device matrix, build evidence, privacy review and owner-visible trade-offs are recorded.
