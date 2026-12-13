-- Fictional supplier CNPJs with valid check digits
INSERT INTO suppliers (id, name, document) VALUES
    (1, 'Morning Supply', '71938462999701'),
    (2, 'Oak Wholesale', '80652741999886'),
    (3, 'Maple Distribution', '93814657999944');

INSERT INTO items (id, name, type, unit_price) VALUES
    (1, 'Ground Coffee', 'CN', 18.90),
    (2, 'Black Tea', 'CN', 8.50),
    (3, 'Brown Sugar', 'RW', 6.25),
    (4, 'Cocoa Powder', 'RW', 12.40),
    (5, 'Paper Cups', 'CN', 9.80),
    (6, 'Grinder Maintenance', 'SV', 75.00),
    (7, 'Reusable Storage Crate', 'OT', 24.90),
    (8, 'Sparkling Water', 'FP', 4.20);

-- Create 100 orders over 90 days, rotating through the three suppliers
INSERT INTO purchase_orders (id, order_date, supplier_id, total)
SELECT order_number,
       DATEADD(DAY, FLOOR((order_number - 1) * 0.9), DATE '2026-09-01'),
       1 + MOD(order_number - 1, 3),
       0
FROM SYSTEM_RANGE(1, 100) AS orders(order_number);

-- Give each order two distinct products and vary the quantities
INSERT INTO purchase_order_items (purchase_order_id, item_id, quantity, unit_price)
SELECT orders.id, items.id, 1 + MOD(orders.id * line_number, 12), items.unit_price
FROM purchase_orders AS orders
CROSS JOIN SYSTEM_RANGE(1, 2) AS lines(line_number)
JOIN items ON items.id = 1 + MOD(orders.id - 1 + (line_number - 1) * 3, 8);

UPDATE purchase_orders AS orders
SET total = (
    SELECT SUM(lines.quantity * lines.unit_price)
    FROM purchase_order_items AS lines
    WHERE lines.purchase_order_id = orders.id
);

-- Explicit IDs do not advance the H2 identity counters
ALTER TABLE suppliers ALTER COLUMN id RESTART WITH 4;
ALTER TABLE items ALTER COLUMN id RESTART WITH 9;
ALTER TABLE purchase_orders ALTER COLUMN id RESTART WITH 101;
