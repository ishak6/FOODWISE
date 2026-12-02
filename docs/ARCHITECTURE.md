# FOODWISE Architecture Blueprint

**Status:** Proposed baseline; confirm and refine during M1. This is not evidence of implemented architecture.

## 1. System context

- Android client: Kotlin + Jetpack Compose.
- Web client: responsive PWA; React + TypeScript is the current proposal pending M1 validation.
- Shared domain: Kotlin Multiplatform is proposed for reusable business rules where platform support and build complexity justify it.
- Local persistence: Room/SQLite on Android; IndexedDB on Web.
- Optional backend: Kotlin Ktor API and PostgreSQL for account, backup, and optional synchronization.
- Offline inference: evaluate ONNX Runtime and/or LiteRT with quantized models; choose per task/device after feasibility tests.
- Web inference: evaluate ONNX Runtime Web and WebGPU with fallback paths.
- Image processing: evaluate OpenCV or platform-native alternatives.
- API contracts: REST with OpenAPI.
- Quality: Kotlin/JUnit tests, browser automation (e.g. Playwright), GitHub Actions.

## 2. Layering

### Presentation
Compose screens and Web components; navigation; state management; accessibility; UI state (loading, content, empty, error).

### Domain
Entities, use cases, validation, nutrition calculations, budget calculations, allergen matching, meal planning rules, repository interfaces.

### Data
Local databases, import/export, source adapters, remote API adapters, cache, synchronization queue, model management, and provenance storage.

Dependency direction: Presentation → Domain; Data implements Domain interfaces. Domain logic must not depend on UI or network frameworks.

## 3. Offline-first flow
1. Validate user action locally.
2. Apply deterministic domain rules.
3. Persist to local database in a transaction.
4. Update UI from local state immediately.
5. If sync is enabled and network is available, enqueue/submit an idempotent sync operation.
6. If offline, retain the pending operation safely.
7. On reconnect, authenticate if needed, exchange versioned changes, detect conflicts, and merge only according to documented rules.
8. Ask the user when an important conflict cannot be safely resolved automatically.

## 4. AI routing
Task classifier → check device/model capability → local model if suitable → online provider only when enabled/consented → deterministic/rule-based fallback when possible → validate output and label uncertainty.

AI must not be the sole source of allergen safety decisions, medical advice, financial prices, or factual nutrition values. AI-generated recipe variants must be distinguished from sourced book recipes.

## 5. Food and recipe data model requirements

### Food record
Stable ID; canonical and alternate names; language; scientific name if available; country/region; category; raw/cooked/dried state; serving size; unit; nutrition basis; nutrient values and units; allergens; source; source date/version; verification status; license/attribution.

### Recipe record
Stable ID; localized names; ingredients and quantities; food-specific units; steps; prep/cook time; servings; cuisine/region; nutrition provenance; allergens; image rights; source book title; author; publisher; edition/year; page; ISBN/source where available; license/permission status; import provenance; modification history.

### Unit conversion
Do not assume volume-to-mass equivalence across ingredients. Cups/spoons to grams require ingredient-specific density or an explicit measured conversion source.

## 6. Security and privacy
- Minimize permissions and collected data.
- Store sensitive tokens in platform secure storage; never hard-code secrets.
- HTTPS for remote communication.
- Password hashing via a suitable established server-side password hashing scheme if passwords are managed by this project.
- Explicit consent before sending user data to online AI or cloud sync.
- Export/delete controls and clear retention behavior.
- Validate imported PDFs/images and protect against malformed files and resource exhaustion.
- Threat model and data-flow review required before release.

## 7. Hosting and cost constraints
GitHub Pages can host static PWA assets, not a persistent Ktor/PostgreSQL service. Backend hosting must be evaluated separately; free tiers have quotas and may change. Core local features must not depend on a paid or always-on backend.

## 8. Architecture decisions to close in M1
- React/TypeScript PWA versus supported Kotlin web approach.
- Exact shared KMP module boundaries.
- Ktor hosting and PostgreSQL provider strategy within zero-budget constraints.
- Local AI model families, licenses, device minimums, and download sizes.
- Food database source combination, licensing, attribution, and update cadence.
- Sync protocol, conflict policy, and account provider.
- Minimum Android SDK and supported browser matrix.
