-- Optional, repeatable Lab 10 demonstration dataset for MySQL `orders_db`.
-- Run manually only in a disposable / development database.
-- Requires the Order Service to have already created the `orders` table.
-- No passwords or customer personal data are embedded.
-- These customer IDs are demo placeholders, not real MongoDB references.

USE orders_db;

INSERT INTO orders (customer_id, product_name, quantity, price)
VALUES
    ('demo-customer-1', 'Laptop', 2, 850.00),
    ('demo-customer-1', 'Mouse', 3, 15.50),
    ('demo-customer-2', 'Keyboard', 1, 75.00);

-- Expected sales from these three inserted rows alone: 1821.50.
-- If the database already has orders, `/reports/overview` will include them too.
