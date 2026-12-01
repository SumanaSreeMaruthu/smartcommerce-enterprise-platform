# Kafka and Redis integration
## Kafka order status events
Order service persists an `order_outbox` entry after checkout reaches a terminal status, then a scheduled publisher sends JSON to `smartcommerce.order-events`. Inventory and Payment services consume the topic using distinct consumer groups and persist an idempotency receipt keyed by order ID + status.
**Important limitations:** Consumers currently record event receipts, not business-side inventory/payment transitions. Outbox publishing is at-least-once and can replay after crashes. The publisher has no distributed lock, so run one order-service instance until claiming/locking is added. Outbox entries are not yet guaranteed atomic with every order state change because checkout coordinates remote calls; this is not a fully durable Saga.
## Redis carts
`GET /api/v1/customer-carts/{customerId}`
`POST /api/v1/customer-carts/{customerId}/items` with `{"sku":"KB-101","quantity":2}`
`DELETE /api/v1/customer-carts/{customerId}/items/{sku}`
`DELETE /api/v1/customer-carts/{customerId}`
Cart items are stored as Redis hash fields and expire after seven days of additions. The original JPA cart endpoints remain available for compatibility; Redis carts are separate endpoints. Authentication is disabled by default for local development, so customer IDs are not verified.
