# Order Reference Integrity

Persists two orders with the same reference and translates the resulting constraint violation into a domain exception.

## Responsibilities

1. **Application Entry Point (`OrderIntegrityApp`):** opens an isolated H2 database and tries the same reference twice.
2. **Entity (`Order`):** declares the named unique constraint on `order_ref` and a check requiring positive quantities.
3. **Service (`OrderService`):** persists each order in its own transaction and translates duplicate references into `OrderIntegrityViolationException`.

## Learning Notes

- Run `OrderIntegrityApp.main()` to see `Order reference already exists` for the second insert.
- The database enforces `uk_orders_order_ref` even when concurrent requests use the same reference.
- The service checks both the violation kind and the constraint name.
  H2 includes the schema and backing index in the reported name, so the service extracts the constraint identifier before comparing it.
- A quantity of zero triggers a separate check constraint.
  The service propagates that Hibernate exception so callers can distinguish it from a duplicate reference.
- The tests run both cases against H2 and confirm that the failed duplicate insert leaves one order stored.

## Concept Flow

```mermaid
flowchart LR
    Insert["Insert order"] --> Constraint["Database checks constraints"]
    Constraint --> Saved["Order saved"]
    Constraint --> Rejected["Database rejects insert"]
```

## Implementation Flow

```mermaid
flowchart LR
    OrderIntegrityApp --> OrderService --> Hibernate --> H2
    H2 -->|rejected insert| Violation["Hibernate ConstraintViolationException"]
    Violation -->|duplicate reference| Duplicate["OrderIntegrityViolationException"]
    Violation -->|invalid quantity| Propagate["Propagate original exception"]
```
