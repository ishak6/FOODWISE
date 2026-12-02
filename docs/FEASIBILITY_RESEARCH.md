# M0 Feasibility Research — Initial Evidence

**Research date:** 2026-12-03  
**Status:** Partial evidence only. This document does not close M0 or approve final architecture.

## 1. Android UI and build baseline

- Android's official Jetpack Compose setup page currently recommends Compose BOM **2026.09.00** and enabling Compose through the Android Gradle `buildFeatures` flag.
- This is a version reference, not a complete dependency lock. Android Gradle Plugin, Gradle wrapper, Kotlin, JDK, compile SDK, target SDK and minimum SDK must be selected together and verified by a reproducible build.
- The project repository has no Gradle wrapper, Android module or CI workflow yet. A local/emulator build environment is not available through the repository inspection performed for this report.

Source: https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler

## 2. Android + Web framework options

| Option | Evidence | Current assessment |
|---|---|---|
| Native Android: Kotlin + Jetpack Compose | Official Android Compose setup documentation is maintained and provides current dependency guidance. | Preferred for Android, consistent with the approved product specification. |
| Compose Multiplatform Web | Kotlin's platform-stability documentation currently labels Compose UI on WebAssembly as Beta, while Android is Stable. Kotlin 2.5.0 release notes (2026-12-02) report Kotlin/Wasm itself as Stable; compiler stability must not be confused with Compose Web UI stability. | Do not select as the production PWA UI without a browser/device proof-of-concept and explicit compatibility decision. |
| React + TypeScript PWA | Already proposed in the repository architecture; no implementation or benchmark yet. | Retain as the leading web candidate pending M1 evaluation. |
| Shared domain logic | KMP can share selected logic incrementally; the exact React interop, serialization and test boundary still needs a small proof-of-concept. | Do not force shared UI. Compare KMP domain module against language-neutral API/schema contracts before selecting. |

Sources:
- https://kotlinlang.org/docs/multiplatform/supported-platforms.html
- https://kotlinlang.org/docs/whatsnew25.html
- https://kotlinlang.org/docs/web-overview.html
- https://kotlinlang.org/docs/multiplatform/faq.html

## 3. Zero-cost static web hosting

GitHub Pages documentation states a recommended 1 GB source-repository limit, a 1 GB published-site limit, a soft 100 GB/month bandwidth limit, and a soft 10 builds/hour limit (the build-rate limit does not apply to custom GitHub Actions publishing workflows). GitHub Pages is static hosting; it is not a persistent database/API server.

Implication: a static PWA can be hosted there, but FOODWISE's core must remain local-first. Optional sync, authentication and online AI require a separately evaluated backend/provider; no always-on backend can be promised as free or unlimited.

Source: https://docs.github.com/en/pages/getting-started-with-github-pages/github-pages-limits

## 4. Candidate food data sources and license constraints

### USDA FoodData Central
USDA states that FoodData Central data are public domain and released under CC0 1.0. USDA requests source attribution. This is a promising nutrition-data candidate, but coverage, Bangladesh-specific foods, cooked/raw state matching, API limits/key handling, update cadence and field completeness still need a dataset audit.

Source: https://fdc.nal.usda.gov/api-guide/

### Open Food Facts
Open Food Facts documents its database under the Open Database License (ODbL), individual contents under the Database Contents License, and product images under CC BY-SA. Reuse must follow attribution and share-alike requirements; image rights must be assessed separately.

Source: https://openfoodfacts.github.io/openfoodfacts-server/api/tutorials/license-be-on-the-legal-side/

### Cookbooks and recipe text
Nutrition database licensing does not grant rights to cookbook text or photographs. Recipe ingestion must continue to require verified public-domain, open-license, licensed/permissioned, or otherwise lawfully processed user-provided sources. Protected cookbook text/photos must not be bulk copied or redistributed without permission.

## 5. Open risks and investigations still required

- Confirm target Android OS/device range and available JDK/Android SDK/build runner.
- Lock compatible AGP, Gradle, Kotlin, Compose compiler/plugin and SDK versions; run a clean CI build.
- Decide React PWA vs Kotlin/JS/Compose Web based on accessibility, browser matrix, bundle size, offline storage, testing and maintenance proof.
- Test shared-domain KMP interop with the chosen web stack; otherwise adopt versioned language-neutral schemas/contracts.
- Audit USDA and other candidate food datasets for coverage and source-specific completeness; do not fill missing values with invented zeros.
- Verify Open Food Facts attribution/ODbL obligations and image-specific license handling before distribution.
- Audit recipe/cookbook sources individually; no general recipe-site scraping assumption.
- Evaluate offline model license, binary size, RAM/CPU, device support and download/update process.
- Define allergen taxonomy, cross-contact limitations and deterministic rules with authoritative sources.
- Define privacy retention, local encryption, online AI consent, export/delete and optional-sync threat model.
- Record current free-tier quotas and failure modes for every proposed external dependency.

## 6. M0 conclusion

**M0 remains In progress.** The official documentation supports native Kotlin/Compose Android as the product baseline and confirms that GitHub Pages is suitable only for static PWA delivery. USDA FoodData Central is a viable CC0 candidate with attribution; Open Food Facts has additional ODbL/CC BY-SA obligations. The final web framework, shared-code boundary, SDK matrix, backend strategy, data-source mix, offline AI and safety taxonomy remain open. No app source code or APK is claimed at this stage.
