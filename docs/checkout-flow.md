# Checkout orchestration (first implementation)

1. POST `/api/v1/checkout` to order service with `customerId`, `sku`, `quantity`, `amount`, `checkoutKey`.
2. Order service persists PENDING and requests an atomic stock reservation from inventory.
3. Inventory atomically decrements available and increments reserved, keyed by order reference.
4. Order service requests a simulated payment charge with an idempotency key.
5. On success, order becomes CONFIRMED. On payment failure, inventory release is attempted and order becomes PAYMENT_FAILED or COMPENSATION_REQUIRED.

**Limitations:** This is synchronous orchestration, not Kafka-based Saga. The stock reservation is not consumed/fulfilled yet; there is no durable retry worker for COMPENSATION_REQUIRED. Repeated checkout with a rejected key returns the existing order. No real payment provider is called. Do not use this implementation for real money or production orders.

Example:
```bash
curl -X POST http://localhost:8082/api/v1/stock -H 'Content-Type: application/json' -d '{"sku":"KB-101","available":20,"reserved":0}'
curl -X POST http://localhost:8084/api/v1/checkout -H 'Content-Type: application/json' -d '{"customerId":"customer-1","sku":"KB-101","quantity":2,"amount":99.98,"checkoutKey":"checkout-001"}'
```
