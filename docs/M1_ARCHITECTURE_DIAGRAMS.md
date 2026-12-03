# M1 — Architecture and Data-Flow Diagrams
## System context
```mermaid
flowchart LR
 A[Android Compose] --> D[Domain and Use Cases]
 W[React PWA] --> D
 D --> R[Repository Contracts]
 R --> L[(Room SQLite / IndexedDB)]
 R -. optional opt-in .-> S[Future Sync API]
 D --> AI[Online AI Gateway M14]
 AI -. explicit consent .-> P[Configured Provider]
```
## Dependency direction
```mermaid
flowchart TB
 UI[Presentation] --> APP[Application / Use Cases]
 APP --> DOM[Domain Models and Rules]
 DATA[Room / IndexedDB / Import Adapters] --> DOM
```
Domain must not depend on Compose, React, database or network frameworks. No server call is required for core local workflows. Offline AI remains deferred to M15.