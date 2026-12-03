# ADR-008: Online AI provider and credential handling candidate

**Status:** M0 candidate; validate in M1 proof-of-concept and implement in M14  
**Owner priority:** Online AI first; Offline AI deferred to M15

## Context

FOODWISE must provide an optional Online AI Engine without making paid APIs mandatory, embedding provider secrets in clients, or transmitting personal food/health data without clear consent. The core app remains local-first and usable without AI.

## Decision candidate

1. Use a provider-neutral adapter boundary with explicit provider/model selection. Implement provider-specific adapters behind a common request/response contract; do not assume every provider is OpenAI-compatible.
2. Use user-managed API credentials (BYOK) for direct-to-provider requests. No provider secret is embedded in the APK, PWA bundle, repository or static hosting.
3. Android: store credentials only when the user opts in, encrypted with a key protected by Android Keystore; decrypt only for request execution; redact secrets from logs/crash reports.
4. PWA: hold credentials in memory for the active session by default; do not persist raw API keys in localStorage, IndexedDB or service-worker caches. Ask the user to re-enter after reload unless a separately reviewed secure backend is later approved.
5. Require per-request confirmation showing provider, model, data categories and the exact context being sent. Default to the minimum necessary fields; exclude health/allergy/profile details unless the user explicitly selects them for that request.
6. Never silently switch provider/model, silently retry with a different provider, or send data to a fallback provider. A deterministic local fallback may explain that Online AI is unavailable.
7. Handle timeouts, HTTP errors, rate limits, quotas, invalid credentials, malformed responses and cancellation. Redact request headers and secrets from logs.
8. Validate structured output against schemas; label uncertain or generated content. AI cannot determine allergen safety, certify nutrition values, diagnose disease or override source-backed deterministic rules.
9. Free tiers are optional and subject to change. No paid API or account is mandatory for core app workflows.

## Consequences

- No backend is required for the initial BYOK path; static GitHub Pages remains viable for the PWA.
- Browser credentials are session-only, reducing convenience but avoiding insecure persistent storage.
- Android credential persistence requires a security-reviewed Keystore implementation and migration/deletion tests.
- Direct provider calls expose selected request data to the selected provider; consent UI and data minimization are mandatory.
- A server-side proxy may be considered later only if hosting, operating cost, privacy, key custody and abuse controls are separately approved.

## Acceptance evidence required in M1/M14

- Threat model and data-flow diagram.
- Mock-provider tests for consent denial, cancellation, timeout, 401/403, 429, 5xx, malformed JSON and schema-invalid output.
- Tests proving secrets are not written to logs, analytics, crash reports, APK resources or PWA persistent storage.
- Tests proving no provider switch or request occurs without explicit user confirmation.
- Android Keystore lifecycle tests and PWA reload/session-clearing tests.
- Deterministic fallback and no-network core-workflow tests.

## Open questions

- Final provider list and per-provider free-tier/quota policies.
- Whether a user explicitly opts into a future server-side key proxy.
- Exact data-category taxonomy and consent-copy review.
