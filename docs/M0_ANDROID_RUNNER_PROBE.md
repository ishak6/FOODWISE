# M0 Android runner probe — execution log

## Attempt 1 — 2026-12-03

- Run: https://github.com/ishak6/FOODWISE/actions/runs/47046444718
- Runner: GitHub-hosted Ubuntu 26.04 (ubuntu-26.04)
- Java: Temurin 21.0.13 installed successfully.
- Failure: android-actions/setup-android@v3 used its default package list 'tools platform-tools'; Google's current SDK repository no longer contains the legacy 'tools' package. The action stopped before SDK platform/build-tools and Gradle verification.
- Root cause confirmed by the workflow log: 'Warning: Failed to find package tools'.
- Fix: override the action package list to platform-tools only; current command-line tools are managed by the action. Update checkout/setup-java to current supported major versions.
- This failure is an action configuration issue, not evidence that GitHub-hosted Android runners are unavailable.

## Status

A corrected workflow is being run. Do not mark Android runner capability verified until the corrected run completes all SDK and Gradle checks.


## Corrected run — 2026-12-03

- Run: https://github.com/ishak6/FOODWISE/actions/runs/47046527014
- Result: success.
- Verified Java 21, Android SDK platform 35, build-tools 35.0.0, platform-tools/ADB, and Gradle 8.14.3.
- This confirms hosted runner provisioning only; no app project exists and no Gradle Android app build was run.
