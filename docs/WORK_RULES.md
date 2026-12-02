# FOODWISE Development Rules & Working Agreement

These rules govern all work in this repository. GitHub documentation is the project source of truth.

## 1. Requirement preservation
- Maintain a traceable checklist for every approved product requirement.
- Map each requirement to its module, milestone, implementation location, tests, and evidence.
- Never silently remove, replace, or weaken a feature.
- If a requirement is infeasible, unsafe, legally restricted, or blocked, document the evidence, options, impact, and required owner decision. Do not mark it complete.

## 2. Milestone execution pipeline
For each milestone M0→M20:
1. Define the complete milestone checklist and acceptance criteria before implementation.
2. Complete the current milestone's scoped work.
3. Immediately run its relevant build/run or validation gate.
4. While validation runs, prepare the next milestone's plan; do not let planning hide current failures.
5. Re-check the current milestone, fix failures, and rerun affected tests.
6. Start the next milestone only when the current gate passes or an explicitly documented owner-approved exception exists.
7. After the final milestone, run full integration, security, performance, accessibility, privacy, and release-readiness audits.

## 3. Continuous code review
After each meaningful file or code section:
- Check syntax, types, compile compatibility, API contracts, dependency versions, integration, regressions, security, privacy, performance, and logic.
- Review surrounding code and current repository history before making risky changes.
- Prefer official documentation and reproducible evidence over assumptions.
- Keep changes small, coherent, and reviewable.
- Do not claim a build, test, installation, or screenshot happened unless it actually happened.

## 4. Diagnose protocol for non-trivial bugs
1. Collect complete logs, stack traces, reproduction steps, environment, and expected/actual behavior.
2. Inspect `git diff` and recent history (`git log --oneline -10`) where available.
3. Compare the failing state with the last known working state.
4. Form one evidence-backed hypothesis at a time.
5. Add a failing regression test before the root-cause fix where practical.
6. Make the smallest justified fix; run the regression and relevant suite.
7. Record evidence and remaining risk.
8. After three unsuccessful fix attempts, stop repeating patches and present architecture/root-cause options for an owner decision.

## 5. Build, run, and UI verification
- Build actual deliverables; a design mockup is not a functioning app.
- Install and run the APK on a device/emulator when available.
- Exercise every screen, navigation path, button, form, validation, persistence action, and error/empty/loading state.
- Test offline/online transitions, data migration, and sync conflict behavior.
- Run the Website in a real browser and test responsive breakpoints.
- Capture genuine screenshots and relevant logs as evidence.
- Fix failures during verification and retest; do not merely list known failures for the owner to fix later.

## 6. Git and GitHub workflow
- Keep `main` as the owner-requested working branch unless the owner changes this rule.
- Before changes, inspect current branch, working tree, latest commits, and relevant files.
- Use descriptive, scoped commits and keep changes traceable.
- Never rewrite history or force-push without explicit approval.
- Keep documentation, decisions, roadmap, known limitations, test results, and release notes in GitHub.
- Never commit credentials, API keys, signing keys, private data, or generated secrets.
- Do not add large binary model/book/image datasets to Git; use documented lawful external or release storage where appropriate.
- Use Issues/PRs/checklists when useful, but do not create noise or claim work exists if it does not.

## 7. Definition of Done
A task is done only when:
- Its acceptance criteria are met.
- Relevant code review is complete.
- Build/type/lint checks pass where applicable.
- Unit, integration, regression, and UI checks pass where applicable.
- Security/privacy and data-integrity implications are reviewed.
- Actual evidence is recorded and linked.
- Documentation matches the shipped behavior.
- Known limitations and exceptions are explicit.

"Pending" must not be left ambiguous at handoff. Resolve it or explain exactly what remains, why, its impact, and what approval is needed.

## 8. Honest status labels
Use only:
- **Planned** — documented, not implemented.
- **In progress** — active implementation.
- **Implemented** — code exists, not necessarily verified.
- **Verified** — relevant tests/runtime evidence passed.
- **Blocked** — dependency or decision prevents progress.
- **Deferred** — owner-approved later scope.
Never call a planned feature implemented or a code-only feature verified.
