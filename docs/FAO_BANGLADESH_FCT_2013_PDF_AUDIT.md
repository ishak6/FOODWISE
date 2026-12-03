# FAO Bangladesh FCT 2013 — PDF content audit (text extraction)

**Review date:** 2026-12-03  
**Source:** FAO-hosted *Food Composition Table for Bangladesh*, first edition, June 2013.  
**Canonical PDF:** https://www.fao.org/fileadmin/templates/food_composition/documents/FCT_10_2_14_final_version.pdf  
**Companion XLSX:** https://www.fao.org/fileadmin/templates/food_composition/documents/FCDB_7_4_14.xlsx  
**Review method:** searchable text extraction of the FAO-hosted PDF. This is a source-content review, not a binary workbook audit or independent laboratory validation.

## Confirmed source structure

The PDF identifies the University of Dhaka Institute of Nutrition and Food Science and Centre for Advanced Research in Sciences as the institutional authorship context; first edition June 2013; ISBN 978984337522-3.

The introduction states that the user table contains **381 foods and 87 components**. Food identification section enumerates 15 groups:

| Food group | Items |
|---|---:|
| Cereals and products | 43 |
| Pulses, legumes and products | 16 |
| Vegetables and products | 48 |
| Leafy vegetables | 36 |
| Starchy roots, tubers and products | 21 |
| Nuts, seeds and products | 16 |
| Spices, condiments and herbs | 20 |
| Fruits | 43 |
| Fish, shellfish and products | 72 |
| Meat, poultry and products | 16 |
| Eggs and products | 7 |
| Milk and products | 13 |
| Fat and oils | 12 |
| Beverages | 10 |
| Miscellaneous | 8 |
| **Total** | **381** |

The table documents a unique food code per entry, English and Bengali food names, and a 100 g edible-portion/fresh-weight basis for component values. The explanatory notes distinguish analytical, borrowed, estimated, calculated and aggregated values. It says most entries are raw; cooked foods and recipes use yield and retention factors.

## Data model implications for FOODWISE

1. Preserve source food code, English name, Bengali name, food group, preparation state, edible-portion coefficient, unit, denominator, and source/reference metadata.
2. Do not flatten cooked/recipe entries into raw ingredients. Retain yield-factor and retention-factor provenance.
3. Preserve the component tagname and unit. The PDF lists distinct components such as energy (kJ and kcal), water, protein, Soxhlet fat, carbohydrate available by difference, dietary fibre (or crude fibre where fibre is missing), minerals, vitamins, and fatty acids.
4. Do not assume every blank is zero. The PDF includes per-food statistical/source notes and tables with visibly blank component cells; null/unknown must remain distinct from zero.
5. Food group coverage is now source-documented at the PDF level, but matching these categories to FOODWISE taxonomy still requires a controlled mapping and expert review.

## Important limitations / unresolved checks

- The official XLSX binary has not been acquired in this execution environment. No sheet inventory, formula audit, cell-level missingness, hidden rows/columns, numeric range scan, or checksum is available.
- The PDF's searchable text extraction is not guaranteed to preserve every table cell perfectly. It is suitable for source structure and methodology review, not a substitute for parsing the workbook.
- The book's free-access status does not by itself grant permission to redistribute its tables or derived database. Obtain and record explicit reuse/redistribution terms or permission before shipping copied content.
- This table is a 2013 reference. Food matching, contemporary market foods, product reformulations, regional variety, and current nutrient analysis require separate assessment.
- Values compiled from other databases and analytical sources need value-level provenance; the source itself describes multiple evidence types. Do not present every value as directly measured in Bangladesh.

## Gate status

**PDF structure/methodology review: DONE (document-level only).**  
**XLSX binary audit: BLOCKED.**  
**License/reuse clearance: OPEN.**  
**Production data approval: NOT GRANTED.**

## Evidence pointers in the source PDF

- Bibliographic identity and edition: PDF pages ii–iv.
- Scope, 381 foods and 87 components: PDF page ix.
- Food group counts and unique food codes: PDF pages x–xi.
- Component names, units and INFOODS tagnames: PDF pages xi–xii.
- Main food composition tables begin around PDF page 80 onward; individual tables include food code, English/Bengali name and nutrient values.
