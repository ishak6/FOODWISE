# M0 cookbook candidate rights audit and sample import

**Candidate:** The Boston Cooking-School Cook Book, revised 1910 edition  
**Author:** Fannie Merritt Farmer (1857–1915)  
**Publisher:** Little, Brown, and Company, Boston  
**Publication year:** 1910  
**Primary text source:** https://www.gutenberg.org/files/65061/65061-h/65061-h.htm  
**Scanned page evidence:** https://en.wikisource.org/wiki/Page:The_Boston_cooking-school_cook_book_(1910).djvu/480  
**Verified printed page:** 414 (Baked Custard appears on the scanned page; the printed page number is visible in the scan).  
**Rights:** original edition copyright notices list 1896–1906, published during the author's lifetime. Fannie Merritt Farmer died in 1915. Bangladesh Copyright Act 2023 s.22's ordinary life-plus-60 term supports public-domain status for the original work in Bangladesh; the Wikisource transcription is CC BY-SA 4.0. This legal assessment is preliminary, not counsel's opinion.

## Sample recipe provenance/import test

- Recipe: Baked Custard, printed p. 414.
- Test fixture: data/recipe-source-fixtures/fannie-farmer-1910-baked-custard.json
- Validator: scripts/validate_recipe_provenance.py
- Text: a short test transcription/adaptation is included for provenance-validator tests and is attributed to the Wikisource CC BY-SA 4.0 transcription.
- Images: none imported; image rights are tracked separately and required by the validator if an image is ever added.
- AI generation: false.
- ISBN: not assigned for this historical edition.
- Later/posthumous editions: excluded; do not mix in the 1918 edition or modern introductions, annotations, scans or images without a separate rights review.

## Gate decision

The candidate's source, edition, printed page, author/publisher, text rights evidence and attribution have been captured. The sample metadata/content record passes the M0 provenance validator. This is a test fixture only; it is not a production cookbook approval or a production recipe importer. Before any release, preserve the exact license attribution/share-alike obligations and have counsel confirm the territorial rights analysis.
