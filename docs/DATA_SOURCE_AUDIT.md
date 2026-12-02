# M0 Data Source & Content Rights Audit

**Date:** 2026-12-03  
**Status:** Initial candidate audit; not production approval.

## Candidate source matrix

| Source | Intended use | License / access | Limitations and controls | Decision |
|---|---|---|---|---|
| USDA FoodData Central | Structured food and nutrient reference records | Public domain under CC0 1.0; attribution requested. API requires a data.gov key; default documented limit is 1,000 requests/hour/IP. | Coverage is not guaranteed for Bangladesh/local foods. Preserve source IDs, dataset type, release/date, nutrient IDs, units and food state. Never expose API keys in APK/PWA bundles or source control. | Candidate for evaluation, not a claim of complete coverage. |
| Open Food Facts | Packaged-food product/barcode metadata | Database under ODbL; contents under Database Contents License; product images under CC BY-SA. v3 is current/recommended. | Community data may be incomplete or inaccurate. Follow attribution/share-alike and image-specific terms; use descriptive User-Agent, caching and rate limits. | Candidate for packaged products, not sole authoritative nutrition source. |
| Public-domain/open-license cookbooks | Recipe discovery and lawful recipe records | Verify each title and edition individually. | Record title, author, publisher, edition/year, page, ISBN/source, license and permission. Check text, translation, illustrations and photos separately. | No bulk ingestion before item-level rights check. |
| User-provided cookbook/PDF | Personal import, OCR and extraction | Upload does not automatically grant redistribution rights. | Keep private by default; do not publish/share protected extracts by default; provide deletion and source metadata. | Private user-controlled import, subject to legal review. |
| User-entered food/prices | Local pantry, meals, budget | User-created data. | Store date, region, currency, quantity/unit, source and estimate/user-entered status. | Approved local-first input. |

## Data integrity requirements
1. Preserve source ID, source/release date, retrieval timestamp, license/attribution, verification state and transformation version.
2. Distinguish measured, database-reported, calculated, estimated and unknown values.
3. Unknown nutrient values remain null/unknown, never silently converted to zero.
4. Keep raw, cooked, dried, drained and prepared states distinct.
5. Volume-to-mass conversion requires ingredient-specific density or a measured source.
6. Prices require currency, region, quantity basis and date; stale prices are not current prices.
7. Recipe text provenance and image rights are independent.
8. AI suggestions are not presented as sourced cookbook recipes or verified nutrition facts.

## Operational controls
- No third-party API secrets in source, APK assets, PWA bundles or public config.
- Use secure server-side adapters or permitted offline datasets when credentials are secret.
- Apply caching, bounded retries, backoff, rate limits and explicit offline/error states.
- Keep source adapters behind domain interfaces.
- Respect API terms, attribution, database rights, image licenses and user-agent requirements.

## References
- USDA FDC API guide: https://fdc.nal.usda.gov/api-guide/
- Open Food Facts API/license guide: https://openfoodfacts.github.io/openfoodfacts-server/api/
- Open Food Facts API docs: https://github.com/openfoodfacts/openfoodfacts-server/blob/main/docs/api/index.md
- U.S. Copyright Office, Copyright Basics: https://www.copyright.gov/circs/circ01.pdf

## Open actions
- Measure Bangladesh/South Asia food coverage and missing nutrient rates.
- Inspect FDC download formats and update cadence; decide API vs offline import.
- Review ODbL implications for distribution and database combinations.
- Identify one verified public-domain/open-license cookbook sample and test provenance import.
- Review unresolved legal/licensing questions before shipping content.
