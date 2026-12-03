# M3 — Project Setup and CI

## Repository layout
- `app/`: native Android application.
- `web/`: React + TypeScript + Vite PWA.
- `docs/`: product, architecture, data and QA decisions.
- `scripts/`: deterministic data/provenance audit tools.
- `data/`: licensed or test-only fixtures; never place unlicensed source data here.

## Pinned toolchain
- JDK: 21 (CI: Temurin 21).
- Gradle: 8.14.3 (pinned in GitHub Actions; Gradle Wrapper is not yet committed).
- Android Gradle Plugin: 8.13.2.
- Kotlin: 2.2.20.
- Android compile SDK: 36; target SDK: 35; provisional minimum SDK: 26.
- Node.js: 22.
- React: 19.1.1; Vite: 7.1.7; TypeScript: 5.9.2; Vitest: 5.1.2.

## Build and verification commands
Android (on a machine with Android SDK and Gradle 8.14.3):
```bash
gradle lintDebug assembleDebug testDebugUnitTest
gradle connectedDebugAndroidTest
```

Web:
```bash
cd web
npm install
npm audit --audit-level=high
npm test
npm run build
```

## CI gates
The M1–M5 workflow provisions JDK 21, Android SDK 36/build-tools 36.0.0 and Gradle 8.14.3. It runs Android lint, assemble, JVM unit tests and Room emulator instrumentation. The Web job runs high-severity dependency audit, Vitest and TypeScript/Vite production build. Successful APK and Room schema artifacts are uploaded.

## M3 remaining exit criteria
- [ ] Commit and verify the standard Gradle Wrapper scripts, wrapper JAR and pinned distribution checksum.
- [ ] Add formatting enforcement and Kotlin static-analysis configuration.
- [ ] Add dependency license/SBOM report and policy gate for Android and Web.
- [ ] Add reproducible release build configuration and artifact retention/verification.
- [ ] Confirm all new CI gates pass on the latest main commit.
- [ ] Document local setup and validate from a clean checkout.

Do not mark M3 complete until every required item above has evidence.