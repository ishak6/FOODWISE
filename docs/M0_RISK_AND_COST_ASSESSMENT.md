# M0 Risk & Zero-Budget Dependency Assessment

**Date:** 2026-12-03  
**Status:** Provisional planning assessment; scores must be revisited with measured M1 evidence.

## Scoring method

Likelihood (L) and severity (S) use 1–5 scales. Risk score = L × S. Scores are engineering prioritization estimates, not measured probabilities. Any severity 5 risk requires explicit controls even when likelihood is low.

| Risk | L | S | Score | Priority | Required control / next evidence |
|---|---:|---:|---:|---|---|
| Incomplete or mismatched food composition data | 4 | 5 | 20 | Critical | Source-level coverage, state matching, value-level provenance, null preservation, expert review |
| Unsupported nutrition/allergen AI output | 3 | 5 | 15 | Critical | Deterministic data-backed calculations; AI cannot certify safety |
| Project scope exceeds zero-budget delivery capacity | 5 | 4 | 20 | Critical | M0–M20 gates, all 15 modules traceable, vertical slices, no silent scope loss |
| Cookbook rights uncertainty | 3 | 5 | 15 | Critical | Item-level rights records; metadata-only fallback; no unlicensed copying |
| Allergen taxonomy gaps / local synonyms | 3 | 5 | 15 | Critical | Bangladesh baseline + controlled taxonomy; unknown state; legal review |
| API/hosting free-tier changes or outages | 4 | 3 | 12 | High | Local-first core, adapters, quotas, offline fallback; never promise unlimited free |
| Client-side secret leakage | 3 | 5 | 15 | Critical | No secrets in APK/PWA; server-side secret storage only if a backend is justified |
| PWA storage eviction / device data loss | 3 | 4 | 12 | High | Export/restore, storage persistence request, quota/error handling |
| Deferred offline model exceeds storage/RAM/thermal budget | 4 | 3 | 12 | High | Not an M0/M14 blocker; before M15, optional download, quantization, license and model/device benchmark required |
| Android/Web domain logic diverges | 3 | 3 | 9 | Medium | Versioned contracts and shared golden fixtures |
| Sync conflict or privacy failure | 3 | 5 | 15 | Critical | Opt-in only, threat model, encryption, versioning and conflict recovery |
| UI mockups mistaken for working screens | 3 | 4 | 12 | High | Runtime screenshots and interaction evidence required for Done |

## Zero-budget operating-cost assessment

| Dependency | Baseline cost target | Cost/availability risk | M0 decision |
|---|---|---|---|
| Android development/build | ৳0 using local tools or GitHub-hosted CI within account quotas | Hosted CI quota and Android SDK setup need verification | Do not claim Android CI until a clean Gradle build is actually run |
| Static PWA hosting | ৳0 target using GitHub Pages | Static-only; quota and bandwidth limits; no persistent API/database | Suitable for static PWA only |
| Local database/storage | ৳0 | Device/browser capacity, backup and eviction risks | Preferred for core Guest mode |
| USDA FoodData Central | Public-domain CC0 dataset; API usage may have keys/limits | Quotas, network availability, Bangladesh coverage | Supplementary candidate; cache and audit |
| Open Food Facts | No mandatory data fee; ODbL/Database Contents License and CC BY-SA image obligations | Attribution/share-alike, API limits and quality variation | Optional adapter after compliance audit |
| Online AI (first AI milestone) | ৳0 target via optional free tiers or user-supplied provider credentials | Free tier can change, rate-limit or disappear; user credentials and personal data need strict protection | Implement M14 with provider adapters, explicit consent, credential isolation, quotas and deterministic fallback; never required for core |
| Offline AI (later) | No per-request API fee after download | Model artifact, app size, RAM, latency, thermal and license costs | Defer to M15; benchmark before implementation |
| Optional sync/backend | ৳0 cannot be guaranteed | Free quotas, storage, egress, auth and maintenance | Not required for core; provider choice deferred |

## M0 decisions and constraints

- The application must remain useful for core local workflows without login, network, paid API or hosted backend.
- Free online AI and optional sync are best-effort add-ons, not guaranteed free infrastructure.
- No credentials or private API keys may be embedded in Android or browser clients.
- Static GitHub Pages hosting must not be treated as a database or server runtime.
- No offline model is approved until its license, size, memory, latency and target-device compatibility are measured.
- These scores do not close the risks; they create a prioritized evidence backlog for M1.

**Gate:** provisional risk and dependency cost scoring = DONE. Risk mitigations and M1 measurements = OPEN.
