# Portfolio architecture

The following describes how the illustrated components would relate in a larger implementation. It is not a deployment diagram of an employer system.

```mermaid
flowchart TD
    Intent["Scenario intent"] --> Adapter["Screen or browser adapter"]
    Adapter --> Observe["Observe UI or HTTP result"]
    Observe --> Policy["Evaluate expected state"]
    Policy --> Evidence["Structured result and evidence"]
    Observe --> Vision["Optional detection or OCR"]
    Vision --> Decision["Bounded action policy"]
    Decision --> Adapter
    Evidence --> Summary["Human-readable summary"]
```

## Boundaries

- Screen/page objects own locator details and interaction waits.
- Scenario code owns assertions about observable behavior.
- Detection adapters own inference and coordinate conversion; the planner owns action selection.
- Result objects retain observations without inventing diagnoses.
- Reporting turns structured outcomes into a short review summary.
- CRM permissions and financial calculations belong at server-controlled boundaries.

This repository contains selected excerpts from these layers. It does not wire them into a framework.
