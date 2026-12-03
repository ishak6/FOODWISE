# M4 — Database Foundation

## Android
Room/SQLite schema version 1. Entities: Food, DataSource, FoodNutrient and FoodAllergen. Food IDs are stable strings; localized labels are not keys. Nutrient records reference both their food and data source; allergen evidence references a source when known. Deleting a food cascades its nutrient/allergen rows. Deleting a source is restricted while nutrient facts depend on it; nullable allergen evidence is set null.

FoodDao supports ordered reads, upserts, deletion and an atomic @Transaction saveBundle operation that writes source, food, nutrient and allergen rows together. Room schema export is configured through KSP to app/schemas. Future schema-version increments require explicit migration code and tests; version 1 has no prior on-device schema to migrate from.

## Web
The guest food list uses IndexedDB database foodwise-local, object store foods, version 1. Add/list/delete operations are asynchronous and locally persisted. Unit tests use fake-indexeddb. This is the initial data store; future complex relational data requires versioned object-store migrations and export/backup coverage.

## Privacy and integrity
No food data is sent to a server. Guest data stays on-device. Source IDs, source food codes, licensing and verification metadata must be preserved. Backup/export, restore and account migration remain future acceptance gates.

## Verification
Android assembleDebug and JVM unit tests pass in CI. A Room in-memory instrumentation test verifies transactional persistence and cascade deletion on an Android emulator; latest workflow evidence is linked from docs/STATUS.md.