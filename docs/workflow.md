# Typical Workflow

1. Register a device via `POST /api/v1/devices`.
2. Create a profile via `POST /api/v1/profiles`.
3. Assign the profile via `POST /api/v1/devices/{id}/config`.
4. Update status via `PATCH /api/v1/devices/{id}/status`.
5. Query history via `GET /api/v1/devices/{id}/events`.

The same operations are available via GraphQL at `/graphql` with GraphiQL enabled.
