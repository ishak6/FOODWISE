# Cookbook & Recipe Content Rights Audit Gate

**Status:** M0 open — no cookbook has been approved for bulk ingestion.  
**Rule:** A recipe appearing on a website, in a PDF, in a library catalogue, or in a search result is not evidence that FOODWISE may reproduce or redistribute it.

## 1. Required record for every candidate book
| Field | Required evidence |
|---|---|
| Title / subtitle | Exact title-page evidence |
| Author / editor / translator | Exact attribution |
| Publisher / edition / publication year | Copyright and edition page |
| ISBN / source URL | Bibliographic identifier and stable source |
| Jurisdiction / publication history | Evidence where obtainable; do not infer public-domain status from age alone |
| Copyright notice / rights holder | Photograph or transcription of rights page |
| License | Exact license text and scope, or written permission |
| Text rights | Explicit permission for recipe text, annotations and editorial material |
| Image rights | Separate explicit permission for photographs/illustrations |
| OCR / transformation rights | Whether scanning, OCR, extraction, translation, adaptation and indexing are permitted |
| Redistribution rights | Whether content can be bundled with the app or served to users |
| Attribution | Exact attribution required by license/permission |
| Decision / reviewer / date | Approved, limited use, metadata-only, rejected, or pending |

## 2. Allowed intake decisions
- **Approved — public domain:** documented jurisdiction-specific public-domain basis; keep evidence and review date.
- **Approved — open license:** license permits intended text/image/OCR/translation/redistribution use; comply with attribution, share-alike and other terms.
- **Approved — written permission:** permission is from the actual rights holder and expressly covers intended digital processing and distribution.
- **User-provided — private processing only:** accept only when user confirms lawful possession/authority; restrict processing and output to what applicable law permits. Do not expose the source book or bulk-derived text to other users by default.
- **Metadata-only:** retain bibliographic metadata and link to the lawful source; do not copy expressive text or images.
- **Rejected / pending:** no ingestion until the missing rights evidence is resolved.

## 3. Recipe-level content controls
- Store structured facts needed to cook (ingredient names/quantities, temperatures, times, steps) only after rights review of the source and jurisdiction. Do not assume every expressive description, headnote, introduction, illustration or photograph is free to copy.
- Preserve source title, author, publisher, edition/year, page, ISBN/URL, license/permission ID, rights scope and retrieval date.
- Keep image rights separate from text rights.
- Do not scrape, bulk-copy, or redistribute copyrighted cookbook text or images without authorization.
- AI-generated recipe suggestions must be clearly labeled as generated and are not cookbook-sourced. They cannot be presented as verified traditional or published recipes without a source.
- If the source is uncertain, retain a bibliographic pointer only and request human rights review.

## 4. M0 sample audit result
No specific cookbook source has yet passed item-level rights review in the repository evidence. Therefore:
- No cookbook corpus is approved.
- No cookbook text or images may be bulk-imported.
- Recipe Engine must support provenance and rights metadata before any corpus import.
- M0 remains open until at least one lawful sample source is fully audited and a permitted sample import is tested, or the project owner explicitly approves metadata-only sourcing for the initial release.

## 5. Release-blocking tests
- Every imported recipe has a non-null source record and rights decision.
- Every image has its own rights record.
- A rejected/pending source cannot enter the publish/export pipeline.
- Attribution is rendered in recipe detail and export where required.
- License obligations (including share-alike) are enforced on derived/redistributed material.
- Source removal/revocation can invalidate affected content and cached copies.
