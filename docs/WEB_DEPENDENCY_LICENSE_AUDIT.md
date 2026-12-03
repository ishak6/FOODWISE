# Web Dependency License Audit

**Evidence date:** 2026-12-04  
**CI run:** [FOODWISE M1-M5 Foundation CI #47185123392](https://github.com/ishak6/FOODWISE/actions/runs/47185123392)  
**Artifact:** `foodwise-web-sbom` (CycloneDX JSON)  
**SBOM SHA-256:** `70ccd70bedba50c87158be0081543f618ddbcc75c1cea90e404b321296ae7fe5`

## Results

- 85 dependency components inventoried.
- All 85 components contain license metadata.
- License identifiers observed:
  - MIT: 74
  - ISC: 5
  - Apache-2.0: 4
  - BSD-3-Clause: 1
  - CC-BY-4.0: 1
- No component with missing license metadata was found in this SBOM.
- `npm audit --audit-level=high` passed in the same CI run.

## Attribution follow-up

The CC-BY-4.0 component is `caniuse-lite@1.0.30001829`. Its attribution/license notice must be included in the final third-party notices shipped with the Website/PWA distribution. The MIT, ISC, Apache-2.0 and BSD-3-Clause notices must also be retained according to each package's license terms.

## Scope and limitations

This report covers the Web dependency graph from the cited CI run only. It is not an Android dependency audit, a legal opinion, or proof that all source content used by FOODWISE is licensed. Android SBOM generation and a unified release-time third-party notices bundle remain M3 exit criteria. Re-run the audit whenever the lockfile changes.
