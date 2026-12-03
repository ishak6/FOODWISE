# M0 Android hosted-runner capability probe

**Purpose:** establish whether a clean GitHub-hosted Ubuntu runner can provision the Android toolchain before an application project exists.

## Probe contract

Workflow: `.github/workflows/m0-android-runner-probe.yml`

- Runner: `ubuntu-latest`
- JDK: Temurin 21
- Android SDK: setup-android action
- Installed packages: platform-tools, Android platform 35, build-tools 35.0.0
- Gradle: 8.14.3 provisioned with the official Gradle setup action
- Assertions: Java, ANDROID_HOME, sdkmanager, adb, platform directory, build-tools directory and Gradle executable/version.

## Interpretation

- A successful run proves the hosted runner can provision the selected baseline toolchain.
- It does **not** prove an Android app compiles: the repository has no Gradle Android project or Gradle Wrapper yet.
- AGP/Gradle/Kotlin versions and compile/target SDK must be locked in M1 against official compatibility data.
- A later M3 workflow must build the real Android project and run unit/lint/instrumented tests. This probe is not a substitute.

## Device matrix assumption for planning

Until the owner supplies a narrower support range, plan Android 8.0 (API 26) as the minimum supported OS and test API 26, 29, 33, 35 plus the owner's Android 13 physical device when available. This is a provisional product assumption, not a measured compatibility claim.

## Current evidence

The probe is committed and will run on push to main. Record the workflow run URL, job result, installed SDK packages and Gradle version here after GitHub Actions completes. No result is claimed before that run finishes.
