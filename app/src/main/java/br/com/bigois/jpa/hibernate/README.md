# Hibernate with Jakarta Persistence

Uses Hibernate and an in-memory H2 database to demonstrate entity states, transaction boundaries, and JPQL reports in Java SE.

## Responsibilities

1. **Application (`HibernateApp`)** runs the bookstore and purchase order demos.
2. **Persistence setup (`JpaUtil`, `META-INF/persistence.xml`)** creates entity managers, configures H2, and loads the sample purchase data from `orders-seed.sql`.
3. **Bookstore demo (`BookStoreDemo`)** saves books and a chapter, updates a managed book, flushes a pending insert, and compares a detached book with its stored version.
4. **Purchase order demo (`OrderDemo`)** saves a supplier and a purchase order with its items. It uses `PurchaseOrderDao` to show the overall purchase total, the quantity and latest purchase date per product, and the total spent per supplier.

## Learning Notes

- Hibernate tracks changes to managed entities. Changing the genre of the managed copy of `1984` is enough for Hibernate to write the update when the transaction commits.
- `flush()` synchronizes pending changes with the database while the transaction is still open. The explicit flush example shows when Hibernate assigns the generated ID in this setup.
- Closing the entity manager detaches `Frankenstein`. A new entity manager loads the original genre after the detached instance is changed.
- `BookChapter` owns the relationship to `Book` through `book_id`. A purchase order cascades persistence to its line items.
- The reports use JPQL aggregates such as `SUM` to calculate totals and `MAX` to find the latest purchase date for each product.
- The product report uses Hibernate's implicit constructor projection. Passing `PurchaseReportVO.class` to `createQuery()` tells Hibernate to pass the selected values to the VO's constructor.
- The supplier report uses the standard JPQL `SELECT NEW` expression with the fully qualified name of `SupplierPurchaseReportVO`. A Java `record` simplifies this projection by providing the constructor that receives the supplier name and total spent.

## Concept Flow

```mermaid
flowchart LR
    New["New entity"] --> Persist["persist()"]
    Persist --> Managed["Managed entity"]
    Managed --> Flush["Flush pending SQL"]
    Flush --> Commit["Commit transaction"]
    Managed --> Close["Close entity manager"]
    Close --> Detached["Detached entity"]
```

## Implementation Flow

```mermaid
flowchart LR
    HibernateApp --> BookStoreDemo
    HibernateApp --> OrderDemo
    BookStoreDemo --> BookDaos["BookDao and BookChapterDao"]
    OrderDemo --> OrderDaos["SupplierDao, OrderItemDao and PurchaseOrderDao"]
    JpaUtil --> EntityManager
    BookDaos --> EntityManager
    OrderDaos --> EntityManager
    EntityManager --> H2["H2 in memory"]
    Seed["orders-seed.sql"] --> H2
```

## Running the Example

Run `HibernateApp.main` from the IDE with JDK 21. The example uses H2 in memory and loads the purchase data on startup.

## Test

`HibernateAppTest` checks that `HibernateApp.main` runs without throwing an exception.

```powershell
.\gradlew.bat :app:test --tests br.com.bigois.jpa.hibernate.HibernateAppTest
```
