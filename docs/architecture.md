# Architecture

```mermaid
flowchart TD
    A[REST or GraphQL Client] --> B[Spring Boot API Layer]
    B --> C[Service Layer]
    C --> D[State Machine and Event Audit]
    C --> E[JPA Repositories]
    E --> F[(PostgreSQL)]
    C --> G[Flyway Migrations]
```

The service layer enforces status transition rules and creates audit events whenever status, firmware, or configuration assignments change.
