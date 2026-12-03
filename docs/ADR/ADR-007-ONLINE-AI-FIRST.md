# ADR-007 — Online AI First, Offline AI Later

**Date:** 2026-12-03  
**Status:** Accepted owner priority; implementation details remain subject to M1/M14 proof and security review.

## Decision

Implement FOODWISE's Online AI Engine first in M14. Defer the Offline AI Engine to M15, after Online AI is implemented and tested.

This changes AI delivery order only. FOODWISE remains a local-first application: core food records, recipes, pantry, meal planning, nutrition calculations, grocery and budget workflows must remain usable without network access.

## Online AI requirements for M14

- Provider adapters and configurable provider/model selection.
- Explicit user setting and per-request/data-category consent before transmitting personal context.
- Data minimization; no silent provider switching or hidden transmission.
- Credentials must not be embedded in Android or PWA clients. Use secure user-managed credentials where appropriate; shared server-side credentials require separate backend, budget, abuse-control and privacy review.
- Treat free tiers as optional and changeable; do not make a paid API mandatory.
- Validate structured outputs, label uncertainty and preserve source/provenance boundaries.
- Handle no consent, offline network, timeout, rate limit, quota exhaustion and provider errors with clear states and deterministic feature fallback.
- AI must not certify allergens, medical advice, or unverified nutrient values.

## Deferred Offline AI requirements for M15

Before implementation, benchmark model license, artifact size, download/storage behavior, RAM, CPU, latency, thermal impact and target-device compatibility. Model choice remains open until evidence exists.

## Consequences

- Online AI work is prioritized; Offline AI is not removed from scope.
- M0 does not need to close offline-model benchmarking.
- Zero-budget and local-first requirements remain unchanged.
- Online AI is optional and must not block core workflows.

