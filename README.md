# SmartCommerce Enterprise Platform

A Java 21 / Spring Boot 3 multi-module e-commerce and inventory platform with five independently runnable REST services.

## Current implementation

- Catalog API: `/api/v1/products` (8081)
- Inventory API: `/api/v1/stock` (8082)
- Cart API: `/api/v1/carts` (8083)
- Order API: `/api/v1/orders` (8084)
- Payment API: `/api/v1/payments` (8085)

Each service contains separate entity, repository, DTO, controller, service interface and service implementation layers, plus a Spring Boot context test. All APIs support list, fetch, create and delete operations. This is the **initial foundation**, not a completed checkout platform: Kafka, payment simulation, inventory reservation, distributed Saga, authentication, production persistence, and Angular integration are not yet implemented.

## Build

```bash
mvn clean verify
mvn -pl catalog-service spring-boot:run
```

Use `mvn -pl <service-name> spring-boot:run` in separate terminals to run the remaining services. H2 is used for local development; set database environment variables to configure other JDBC drivers once dependencies are added.

## API example

```bash
curl -X POST http://localhost:8081/api/v1/products -H 'Content-Type: application/json' -d '{"name":"Wireless Keyboard","description":"Compact","price":49.99,"category":"Accessories"}'
curl http://localhost:8081/api/v1/products
```

## Planned phases

1. Inventory reservation with concurrency controls and order orchestration.
2. Kafka events, outbox, idempotent payment simulation and resilience patterns.
3. Angular storefront and AG Grid administration console.
4. PostgreSQL/Flyway, JWT security, Docker Compose, integration tests and observability.
