CREATE TABLE IF NOT EXISTS orders (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_number VARCHAR(255) UNIQUE NOT NULL,
    total_amount DECIMAL(19,2)
);

CREATE TABLE IF NOT EXISTS order_items (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    order_id BIGINT,
    product_name VARCHAR(255),
    price DECIMAL(19,2),
    quantity INTEGER,
    FOREIGN KEY (order_id) REFERENCES orders(id)
);
