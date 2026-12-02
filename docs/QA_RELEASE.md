# FOODWISE Quality Assurance & Release Criteria

## 1. General rule
A feature is not verified merely because code exists or a screen renders. Verification requires repeatable test results and, where applicable, actual device/browser runtime evidence.

## 2. Functional coverage
- All 15 product modules mapped to requirements and test cases.
- All screens and navigation paths.
- Every button, form, validation, dialog, permission path, and destructive action.
- Create/read/update/delete and persistence.
- Empty/loading/error/success states.
- Localization and unit/currency formatting.
- Data import/export and backup/restore.

## 3. Domain correctness
- Nutrition values use correct basis, units, and food state.
- Serving and recipe scaling calculations are tested.
- Ingredient-specific volume/mass conversions are source-backed.
- Budget totals and recipe costs are deterministic and auditable.
- Allergen matching uses explicit ingredient/allergen data and handles missing/ambiguous data conservatively.
- Cookbook attribution and license/permission metadata remain attached to imported recipes.
- AI estimates and recognition uncertainty are clearly labeled.

## 4. Platform and resilience
- Android: supported phones, small/large screens, tablet, landscape, light/dark/system.
- Website: mobile/tablet/desktop, supported browsers, keyboard and screen-reader basics.
- Offline mode, reconnect, interrupted operations, and low-storage behavior.
- AI unavailable/model missing/provider rate-limit paths.
- Sync disabled, delayed sync, duplicate events, stale versions, and conflicts.

## 5. Security and privacy
- No secrets or credentials in repository or logs.
- Least-privilege permissions.
- Secure token storage and HTTPS.
- Input validation and safe document/image import.
- Explicit online-AI/cloud consent.
- Data export/delete and account deletion behavior.
- Dependency and vulnerability review.
- No critical/high finding left unresolved without explicit documented owner acceptance.

## 6. Release evidence package
- Commit SHA and build environment.
- Build logs and test reports.
- APK artifact and install/run evidence.
- Genuine screenshots for major Android screens.
- Browser test report and screenshots for Website.
- Offline/online and sync test results.
- Security/performance/accessibility findings and remediation.
- Known limitations and version notes.

## 7. Release blockers
Crashes; data loss/corruption; incorrect allergy safety behavior; material nutrition or financial calculation errors; critical security/privacy defects; broken core navigation; unbuildable release; or undocumented licensing violations.
