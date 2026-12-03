# M3 — Project Setup and CI

## Repository layout
- `app/`: native Android application.
- `web/`: React + TypeScript + Vite PWA.
- `docs/`: product, architecture, data and QA decisions.
- `scripts/`: deterministic data/provenance audit tools.
- `data/`: licensed or test-only fixtures; never place unlicensed source data here.

## Pinned toolchain
- JDK: 21 (CI: Temurin 21).
- Gradle: 8.14.3 via checked-in Gradle Wrapper; distribution SHA-256 is pinned and the wrapper JAR was checked against the official Gradle checksum.
- Android Gradle Plugin: 8.13.2.
- Kotlin: 2.2.20.
- Android compile SDK: 36; target SDK: 35; provisional minimum SDK: 26.
- Node.js: 22.
- React: 19.1.1; Vite: 7.1.7; TypeScript: 5.9.2; Vitest: 5.1.2.

## Build and verification commands
Android (JDK 21 and Android SDK 36 required; Gradle is provisioned by the wrapper):
```bash
./gradlew --no-daemon :app:ktlintCheck cyclonedxBom lintDebug assembleDebug testDebugUnitTest assembleRelease
./gradlew --no-daemon connectedDebugAndroidTest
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
The M1–M5 workflow provisions JDK 21 and Android SDK 36/build-tools 36.0.0, validates the checked-in Gradle Wrapper, and runs builds through ./gradlew. It runs ktlintCheck, Android lint, CycloneDX SBOM generation, assemble, JVM unit tests and Room emulator instrumentation. The Web job runs high-severity dependency audit, Vitest, TypeScript/Vite production build and npm CycloneDX SBOM generation. APK, SBOM and Room schema artifacts are uploaded.

## M3 remaining exit criteria
- [x] Commit standard Gradle Wrapper scripts/JAR and pin Gradle 8.14.3 distribution SHA-256; bootstrap generation and official JAR checksum validation passed in workflow #47183562367.
- [ ] Verify the checked-in wrapper end-to-end in the latest Android CI run.
- [x] Add ktlint formatting enforcement; ktlintCheck passed in workflow #47185123392.
- [x] Android lintDebug and Web TypeScript build provide platform static-analysis gates; Android lint passed in workflow #47183116988.
- [~] Web CycloneDX SBOM generated successfully (85 components; license metadata present for all components; see WEB_DEPENDENCY_LICENSE_AUDIT.md). Android SBOM generation is configured and awaiting CI; ship third-party notices including CC-BY attribution.
- [~] CI now builds and retains an unsigned release APK candidate via assembleRelease; verify it in the latest CI. Production signing/keystore handling remains a later release gate because no signing secret has been supplied.
- [ ] Confirm all new CI gates pass on the latest main commit.
- [ ] Document local setup and validate from a clean checkout.

Do not mark M3 complete until every required item above has evidence.