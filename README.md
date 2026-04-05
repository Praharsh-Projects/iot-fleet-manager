# IoT Fleet Manager

A self-hosted Kotlin + Spring Boot backend for managing IoT/home-lab device fleets: registration, lifecycle state tracking, config profile assignment, and event auditing via REST and GraphQL.

## Why This Exists

If you run Raspberry Pis, local gateways, or sensor nodes, you often need one place to answer:
- What devices do I have?
- What firmware/config are they on?
- What changed and when?

This project is a practical backend system for that problem.

## Highlights

- Kotlin + Spring Boot layered architecture
- REST and GraphQL APIs side by side
- PostgreSQL persistence with Flyway migrations
- Status transition state machine for guardrails
- Audit event trail for status/config/firmware changes
- Docker Compose local deployment
- CI test workflow on GitHub Actions

## Architecture

```mermaid
flowchart TD
    UI[Client: REST or GraphQL] --> API[Spring Boot API]
    API --> SVC[Service Layer]
    SVC --> STM[Device Status State Machine]
    SVC --> EVT[Device Event Audit Service]
    SVC --> REPO[JPA Repositories]
    REPO --> DB[(PostgreSQL)]
```

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Kotlin (JVM 17) |
| Framework | Spring Boot |
| API | Spring MVC + Spring GraphQL |
| Data | Spring Data JPA + PostgreSQL |
| Migrations | Flyway |
| Testing | JUnit 5 + MockK |
| Deployment | Docker + Docker Compose |

## Data Model

- `devices`: core managed device records
- `config_profiles`: reusable JSON configuration payloads
- `device_config_assignments`: one active profile per device
- `device_events`: immutable audit trail

## Run Locally

### Option A: Docker Compose (recommended)

```bash
docker compose up --build
```

- API: `http://localhost:8080`
- GraphiQL: `http://localhost:8080/graphiql`
- Health: `http://localhost:8080/actuator/health`

### Option B: Local JVM run

```bash
./gradlew bootRun
```

Set DB env vars if not using defaults:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`

## REST API Quick Reference

### Devices

- `POST /api/v1/devices`
- `GET /api/v1/devices?type=SENSOR&status=ONLINE`
- `GET /api/v1/devices/{id}`
- `PUT /api/v1/devices/{id}`
- `PATCH /api/v1/devices/{id}/status`
- `DELETE /api/v1/devices/{id}`
- `GET /api/v1/devices/{id}/events`

### Profiles

- `POST /api/v1/profiles`
- `GET /api/v1/profiles`
- `GET /api/v1/profiles/{id}`
- `PUT /api/v1/profiles/{id}`

### Device Config Assignment

- `POST /api/v1/devices/{id}/config`
- `GET /api/v1/devices/{id}/config`
- `DELETE /api/v1/devices/{id}/config`

## GraphQL Examples

### Query devices

```graphql
query {
  devices(type: SENSOR, status: ONLINE) {
    id
    name
    status
    firmwareVersion
    configProfileId
  }
}
```

### Update status

```graphql
mutation {
  updateDeviceStatus(id: "REPLACE_WITH_UUID", status: ONLINE) {
    id
    name
    status
    lastSeenAt
  }
}
```

### Assign profile

```graphql
mutation {
  assignConfigProfile(
    deviceId: "REPLACE_WITH_DEVICE_UUID"
    profileId: "REPLACE_WITH_PROFILE_UUID"
    assignedBy: "admin"
  ) {
    id
    configProfileId
  }
}
```

## Example REST Payloads

### Register device

```json
{
  "name": "lab-sensor-01",
  "macAddress": "AA:BB:CC:DD:EE:11",
  "ipAddress": "192.168.1.20",
  "type": "SENSOR",
  "firmwareVersion": "1.0.3"
}
```

### Create profile

```json
{
  "name": "default-sensor-profile",
  "description": "Default telemetry collection policy",
  "settings": {
    "sampleRateSeconds": 10,
    "retryBudget": 3,
    "batchSize": 50
  }
}
```

### Update device status

```json
{
  "status": "ONLINE"
}
```

## Testing

```bash
./gradlew test
```

Current test coverage includes:
- state transition rules
- device service behavior
- config profile serialization behavior

## Design Decisions

- **Service layer + repositories:** controller code stays thin; business rules remain testable.
- **State machine for status:** prevents invalid lifecycle jumps.
- **Event audit model:** every meaningful change leaves traceable history.
- **JSON profile settings:** supports heterogeneous device configuration keys.

## Limitations

- No authentication/authorization layer yet.
- No background heartbeat ingestion endpoint yet.
- Config assignment history keeps only the current active assignment.

## Roadmap

1. Add JWT auth and RBAC.
2. Add heartbeat endpoint and scheduler-based stale-device detection.
3. Add profile versioning and rollback.
4. Add pagination + full-text device search.
