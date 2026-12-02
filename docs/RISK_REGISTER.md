# FOODWISE Initial M0 Risk Register

| ID | Risk | Impact | Mitigation / evidence required | Status |
|---|---|---|---|---|
| R-01 | Food datasets omit local foods or key nutrients | Incorrect/incomplete nutrition summaries | Coverage benchmark; unknown remains unknown; multiple sources and provenance | Open |
| R-02 | Cookbook text or photos used without sufficient rights | Copyright/legal exposure | Title/edition-level rights register; private import defaults; no bulk redistribution | Open |
| R-03 | Allergen taxonomy misses local ingredients or synonyms | Potential user harm | Codex baseline plus Bangladesh/regional audit; conservative unknown state; deterministic tests | Open |
| R-04 | AI generates unsupported nutrition or allergy claims | User harm and loss of trust | AI never authoritative for nutrition/allergens; source-backed calculation/rules and uncertainty labels | Mitigation defined; implementation pending |
| R-05 | Free API/hosting quotas change or service is unavailable | Feature outage or cost | Local-first core, caching, adapters, offline fallback; no unlimited-free promise | Open |
| R-06 | API secrets embedded in mobile/web client | Credential abuse and quota loss | No secrets in client; secure backend only if justified; scan artifacts | Mitigation defined; implementation pending |
| R-07 | Browser evicts local PWA data | User data loss | Persistent-storage request where justified, export/backup reminders, quota/error handling | Open |
| R-08 | Offline AI models exceed device storage/RAM/thermal budget | Poor performance or install friction | Model license/size benchmark; optional downloads; device compatibility and CPU fallback | Open |
| R-09 | Shared logic diverges between Android and Web | Inconsistent calculations | Versioned contracts, golden fixtures, parity tests; evaluate KMP only with evidence | Mitigation proposed |
| R-10 | Optional sync creates destructive conflicts or privacy leakage | Data loss/privacy breach | Explicit opt-in, encryption, versioning, conflict review, threat model and restore tests | Open |
| R-11 | App scope becomes too broad for zero budget | Delayed release and incomplete modules | M0–M20 gates, all 15 modules traceable, modular phased implementation; no silent omissions | Active control |
| R-12 | UI mockups mistaken for working app | False delivery confidence | Label comps as design-only; actual build/device/browser screenshots required for Verified | Active control |

Risk scoring (likelihood/severity) and owners will be added after device, data and provider evidence is collected. Do not mark risks closed merely because mitigations are documented.
