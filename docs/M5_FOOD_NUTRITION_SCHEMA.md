# M5 — Food & Nutrition Schema

## Food identity and state
Food records use stable IDs, canonical names, optional Bengali/localized names and explicit state: raw, cooked, dried, frozen, canned, prepared or unknown. Localized names are searchable attributes, never primary keys. Source food codes are retained separately from application IDs.

## Nutrients
Nutrient records carry nutrient ID, nullable amount, explicit unit, basis grams, food state and source ID. Supported units: g, mg, mcg, kcal, kJ and IU. Null means unknown; measured zero remains zero. Serving scaling preserves null. Mass-unit conversions are dimension-checked; energy and mass are never converted into one another. No raw/cooked/dried state is silently substituted.

The canonical catalogue covers energy, protein, carbohydrate, total/saturated/trans fat, mono/polyunsaturated fat, omega-3/6, fibre, sugars, cholesterol, sodium, potassium, calcium, phosphorus, iron, magnesium, zinc, copper, manganese, selenium, iodine, vitamins A/B-complex/C/D/E/K and choline.

## Provenance and licensing
Every imported food/nutrient value requires a source ID, source food code, source version/date, license/attribution and verification state. Room nutrient rows reference DataSource records. Production imports are blocked unless the source license state is approved. Review-required, rejected and unknown license states are not accepted as approved.

## Allergens
Allergen tags are deterministic and evidence-linked. Each row carries status and optional evidence source. Missing evidence is UNKNOWN, never allergen-free. AI cannot clear a deterministic warning.

## Validation
Kotlin FoodImportValidator checks canonical food ID/name, source IDs, source food code, approved license state and nutrient source/amount validity. Unit tests cover approved/review-required/missing-code cases. Dataset-specific FoodNetBD/FAO field mapping, staging import and nutrition expert approval remain open before production ingestion.