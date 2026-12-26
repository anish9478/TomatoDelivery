# Tomato Delivery System

Java 21 / Spring Boot backend starter for the Tomato food-delivery dispatch assignment.

## Run locally

Requirements: JDK 21, Docker Desktop, Maven (or use `./mvnw` after adding the Maven wrapper).

1. Start infrastructure:
   ```bash
   docker compose up -d
   ```
2. Set environment variables (copy `.env.example` values into your IDE run configuration or shell).
   ```bash
   export EVAL_ENABLED=true
   export PAYMENT_WEBHOOK_SECRET=whsec_aiopen_r2_test
   ```
3. Start the application:
   ```bash
   mvn spring-boot:run
   ```
4. Swagger UI: http://localhost:8080/docs

## Current implementation status

This repository is an executable foundation, not a completed production submission. It includes:
- Spring Boot project, PostgreSQL/Redis/Kafka configuration and Docker Compose.
- Order creation with an idempotency-key record and basic legal state transitions.
- READY order event publication to Kafka and a dispatch consumer entry point.
- Redis GEO rider location ingestion.
- SSE tracking connection endpoint.
- HMAC-SHA256 payment signature verification with a five-minute replay window.
- Evaluation actor endpoint behind `EVAL_ENABLED`.

## Important work still required before evaluation

Do not submit this starter as a finished implementation yet. The following are intentionally marked as extension points:
- JWT issuance/validation and role enforcement; current security config is permissive for local API development.
- Payment event persistence, event-id deduplication, and payment-gated ACCEPTED transition.
- Real dispatch algorithm, 30-second offer expiry, offer APIs, atomic rider-capacity reservation and race tests.
- Rider-offer listing endpoint and complete evaluation actor token persistence/role-specific tokens.
- Persistent SSE fan-out of location/status events and ETA calculation.
- AI support tools backed by order/rider repositories and delay classification.
- Robust idempotency conflict handling under concurrent duplicate requests.
- Production migrations, rate limits, observability, and load tests.

## API contract started

- `POST /api/orders` (`Idempotency-Key`)
- `POST /api/orders/{id}/status`
- `GET /api/orders/{id}`
- `POST /api/riders/{id}/location`
- `GET /api/orders/{id}/track` (SSE)
- `POST /api/payments/webhook`
- `POST /api/eval/actors` (requires `EVAL_ENABLED=true`)

Order response includes `id`, `status`, and `total`.
