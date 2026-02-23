CREATE DATABASE IF NOT EXISTS inventory_db;
USE inventory_db;

CREATE TABLE IF NOT EXISTS inventory_items (
    product_id   VARCHAR(50) PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    quantity     INT NOT NULL,
    price        DOUBLE NOT NULL,
    description  VARCHAR(255)
);

SELECT * FROM inventory_items;