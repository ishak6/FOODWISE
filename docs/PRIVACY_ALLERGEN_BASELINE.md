# FOODWISE Privacy, Allergen & Safety Baseline

**Date:** 2026-12-03  
**Status:** Requirements baseline for M0; not medical/legal advice and not a substitute for regulatory review.

## 1. Privacy and data minimization
- Guest/local-first is the default. Do not require account creation for core local workflows.
- Collect only data needed for a feature. Do not request location, contacts, microphone, camera or storage access until the user invokes a feature that needs it.
- Explain the purpose before requesting sensitive permissions. Camera access is only for user-triggered food capture/import.
- Keep personal meal, allergy, pantry and budget data local unless the user explicitly enables a network feature that needs it.
- Before sending personal context to an online AI provider or sync backend, disclose categories of data, destination/provider and purpose; require explicit opt-in and allow revocation.
- No advertising SDK, cross-app tracking or telemetry by default. Any future analytics requires separate privacy review and opt-in decision.
- Provide user-accessible export, deletion, local reset and backup/restore controls. Document exactly what each action deletes and what cannot be recalled from third-party services.
- Never store API secrets in Android resources, web bundles, repository files or logs. Use platform secure storage for user credentials/tokens.
- Logs must avoid meal details, allergy profiles, tokens, identifiers and uploaded image contents unless strictly necessary and explicitly controlled.

## 2. Android data handling
- Use Android app sandbox and least-privilege permissions.
- Prefer system photo picker/document picker over broad media/storage permissions when possible.
- Keep permission requests contextual and support denial without crashing or blocking unrelated workflows.
- Review backup behavior for sensitive local records; do not assume app-private data is automatically appropriate for cloud backup.
- References: https://developer.android.com/privacy and https://developer.android.com/training/data-storage/shared/photopicker

## 3. Website/PWA data durability
- IndexedDB and Cache storage are browser-managed; best-effort origin data can be evicted under storage pressure.
- Request persistent storage only when justified, check quota/usage, handle QuotaExceededError, and show backup/export reminders.
- Never promise that browser-local data is permanent or safely backed up without a second copy.
- References: https://developer.mozilla.org/en-US/docs/Web/API/Storage_API/Storage_quotas_and_eviction_criteria

## 4. Allergen data model and matching
- Store allergens as normalized identifiers with localized display names, ingredient synonyms, source/version, and evidence/verification status.
- Keep user-declared allergies separate from preferences, intolerances and dietary choices; do not silently treat these as equivalent.
- Match recipe ingredient trees and packaged-food ingredient text against a versioned allergen/synonym taxonomy. Unknown or ambiguous ingredient text must produce an explicit unknown/needs-review state, not a safe/clear state.
- Show the exact matched ingredient and source evidence where available. Preserve warnings through recipe substitutions and AI modifications; re-run deterministic checks after every edit.
- Do not infer absence of cross-contact from an ingredient list. Do not label a food “allergy safe” based solely on AI, incomplete crowdsourced data, image recognition or missing label data.
- Provide conservative warnings for shared equipment/cross-contact statements and clearly explain that supplier/manufacturer information may change.
- Allergen rules must be versioned and reviewable. Changes require test cases and source review.

## 5. Codex baseline and regional extension
- Use the current Codex General Standard for the Labelling of Pre-packaged Foods (CXS 1-1985) as an international baseline, including its 2024 allergen-labelling revisions.
- Codex includes a global list and a separate risk-based regional/national list. Do not assume the global list alone is complete for Bangladesh or every user population.
- The app must maintain a regional extension process after review of applicable Bangladesh standards and authoritative local sources. Do not hard-code a claim of complete national compliance until that audit is complete.
- Source: https://www.fao.org/fao-who-codexalimentarius/codex-texts/all-standards/en/
- Revision announcement: https://www.fao.org/newsroom/detail/fao-who-codex-alimentarius-commission-adopts-new-standards-47session/en

## 6. Safety acceptance criteria
- No allergy match can be bypassed by AI output or a suggested substitution without deterministic re-check.
- Missing, ambiguous or unverified ingredient data never results in a green “safe” state.
- Every warning includes the trigger ingredient/data and an uncertainty explanation.
- Unit tests cover aliases, compound ingredients, nested ingredients, translations, false positives, unknown terms and edited recipes.
- No food-recognition model estimates allergy presence or absence from pixels.

## 7. Open M0 actions
- Audit current Bangladesh food-label/allergen rules and authoritative sources; legal/regulatory review required.
- Define taxonomy identifiers, synonyms, language coverage and version update process.
- Threat-model local database, export files, images, online AI and optional sync.
- Define retention and deletion behavior for each data category and provider.
- Test browser storage persistence/export behavior on target browsers.
