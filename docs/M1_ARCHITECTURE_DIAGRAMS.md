# M1 — Architecture and Data-Flow Diagrams

These diagrams define the current 14-module FOODWISE architecture. They are design artifacts; implementation and runtime verification remain separate milestone gates.

## 1. System context

```mermaid
flowchart LR
  U[User] --> A[Android App - Kotlin / Compose]
  U --> W[Website / PWA - React / TypeScript]
  A --> D[Shared domain contracts and deterministic rules]
  W --> D
  D --> R[Repository interfaces]
  R --> LA[(Room / SQLite)]
  R --> LW[(IndexedDB)]
  D --> I[Import and provenance pipeline]
  I --> LA
  I --> LW
  D --> AI[Online AI gateway]
  AI -. per-request consent .-> P[User-selected AI provider]
  D -. optional opt-in .-> S[Future sync service]
```

## 2. Dependency direction

```mermaid
flowchart TB
  UI[Android Compose / Web React] --> APP[Application use cases]
  APP --> DOMAIN[Domain entities, policies and validation]
  DATA[Room / IndexedDB / import / remote adapters] --> DOMAIN
  DOMAIN --> PORTS[Repository and service interfaces]
  ADAPTERS[Platform-specific implementations] --> PORTS
```

Presentation depends on application/domain contracts. Domain must not depend on Compose, React, Room, IndexedDB, network SDKs or a specific AI provider.

## 3. Local-first write/read flow

```mermaid
sequenceDiagram
  actor User
  participant UI as Android or Web UI
  participant UC as Use case
  participant Repo as Repository
  participant DB as Local database
  User->>UI: Add or edit food/recipe/plan
  UI->>UC: Validated command
  UC->>Repo: Save transaction
  Repo->>DB: Commit local record
  DB-->>Repo: Success
  Repo-->>UC: Saved entity
  UC-->>UI: Updated state
  UI-->>User: Show saved result
```

Core personal workflows do not require an account, network connection or backend.

## 4. Lawful data and cookbook import flow

```mermaid
flowchart TD
  SRC[User file or approved source] --> INTAKE[File and source intake]
  INTAKE --> RIGHTS{License / permission valid?}
  RIGHTS -- No or unknown --> REJECT[Reject or hold for review]
  RIGHTS -- Yes --> PARSE[Parse / OCR / source adapter]
  PARSE --> STAGE[Staging records with original values]
  STAGE --> VALIDATE[Schema, units, food-state, duplicates and provenance checks]
  VALIDATE --> REVIEW{Required human/domain review passed?}
  REVIEW -- No --> HOLD[Keep out of production dataset]
  REVIEW -- Yes --> COMMIT[Versioned transactional import]
  COMMIT --> DB[(Local food / recipe database)]
  COMMIT --> AUDIT[Import report and audit trail]
```

Original source values and metadata are preserved. Unknown values remain unknown; a failed or unlicensed import is never silently promoted.

## 5. Online AI request and consent flow

```mermaid
sequenceDiagram
  actor User
  participant UI as App UI
  participant Gate as Consent and policy gate
  participant Router as Provider adapter
  participant Provider as User-selected provider
  User->>UI: Ask for assistance
  UI->>Gate: Task plus proposed context
  Gate->>User: Request data-sharing consent if needed
  User-->>Gate: Approve or decline
  alt Consent approved and provider configured
    Gate->>Router: Minimum approved context
    Router->>Provider: HTTPS request
    Provider-->>Router: Provider response
    Router-->>Gate: Schema and safety validation
    Gate-->>UI: Clearly labeled AI suggestion
  else Declined, missing key, offline or provider failure
    Gate-->>UI: No data sent; explain limitation and use deterministic fallback where possible
  end
```

No API key is embedded in the APK or public PWA bundle. Provider credentials are user-managed and stored using platform-appropriate protections; PWA credentials are session-only unless a separately reviewed secure design is approved.

## 6. Optional synchronization flow

```mermaid
sequenceDiagram
  participant Local as Local repository
  participant Queue as Opt-in sync queue
  participant API as Future sync API
  participant User
  Local->>Queue: Enqueue versioned change only if sync enabled
  Queue->>API: Authenticated idempotent change
  API-->>Queue: Remote version and changes
  Queue->>Local: Detect version conflict
  alt Safe deterministic merge
    Queue->>Local: Apply merge and record audit
  else User decision required
    Queue->>User: Present conflict preview
    User-->>Queue: Choose local, remote or merged value
    Queue->>Local: Apply explicit choice
  end
```

Sync remains optional and outside the core local data path. No destructive overwrite is allowed without a recoverable preview and explicit user choice.

## 7. Bounded-context ownership

| Context | Owns | Depends on |
|---|---|---|
| Dashboard | Read models and summary projections | Meal, nutrition, budget, grocery and pantry queries |
| Food catalogue | Canonical food identity, aliases and food state | Source/provenance |
| Nutrition | Nutrient definitions, values, units and calculations | Food catalogue and source records |
| Recipe library / studio | Books, recipes, ingredients, instructions and rights | Food catalogue, nutrition and provenance |
| Meal planning | Meal slots, plans, templates and schedules | Recipes, pantry, safety and budget |
| Pantry | Inventory, quantity, expiry and stock thresholds | Food catalogue and units |
| Grocery | Lists, items, purchase status and price observations | Recipes, plans and budget |
| Budget | Budgets, expenses and cost projections | Grocery, recipes and price observations |
| Food safety | Allergens, dietary constraints and handling guidance | Food/recipe ingredients and evidence |
| Food waste | Expiry, leftovers and waste events | Pantry and meal planning |
| Online AI gateway | Provider config, consent, request policy and chat metadata | Explicitly approved context from domain queries |
| Food image intelligence | Image assets, recognition candidates and confidence | Food catalogue; never authoritative nutrition |
| Optional sync | Versioned change queue and conflict records | Local repositories; opt-in only |
| Settings | Preferences, privacy and user-controlled configuration | Platform storage and feature policies |

## M1 architecture exit checks

- [x] Android and Web client boundaries are defined.
- [x] Domain/application/data dependency direction is defined.
- [x] Local-first write/read path is defined.
- [x] Lawful import and provenance gate is defined.
- [x] Online AI consent/provider boundary is defined.
- [x] Optional sync and conflict policy are defined.
- [x] Data ownership is assigned across all 14 active contexts.
- [x] No mandatory backend or paid service is required for core workflows.
