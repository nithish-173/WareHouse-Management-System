-- Create Warehouse Database
CREATE DATABASE IF NOT EXISTS warehouse_db;
USE warehouse_db;

-- Create Suppliers Table
CREATE TABLE suppliers (
    supplier_id INT AUTO_INCREMENT PRIMARY KEY,
    supplier_name VARCHAR(100) NOT NULL,
    contact_email VARCHAR(100),
    phone_number VARCHAR(20),
    address VARCHAR(255),
    city VARCHAR(50),
    country VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create Products Table
CREATE TABLE products (
    product_id INT AUTO_INCREMENT PRIMARY KEY,
    product_sku VARCHAR(50) UNIQUE NOT NULL,
    product_name VARCHAR(150) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    supplier_id INT NOT NULL,
    category VARCHAR(50),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (supplier_id) REFERENCES suppliers(supplier_id) ON DELETE CASCADE
);

-- Create Inventory Table
CREATE TABLE inventory (
    inventory_id INT AUTO_INCREMENT PRIMARY KEY,
    product_id INT NOT NULL UNIQUE,
    quantity INT NOT NULL DEFAULT 0,
    reorder_level INT,
    maximum_stock INT,
    last_restock_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    warehouse_location VARCHAR(100),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (product_id) REFERENCES products(product_id) ON DELETE CASCADE
);

-- Create Index for Quick Search
CREATE INDEX idx_product_name ON products(product_name);
CREATE INDEX idx_product_sku ON products(product_sku);
CREATE INDEX idx_supplier_id ON products(supplier_id);
CREATE INDEX idx_category ON products(category);
CREATE INDEX idx_quantity ON inventory(quantity);

-- Insert Sample Data
INSERT INTO suppliers (supplier_name, contact_email, phone_number, address, city, country) VALUES
('Tech Supplies Inc.', 'contact@techsupplies.com', '+1-800-123-4567', '123 Tech Street', 'San Francisco', 'USA'),
('Global Logistics Ltd.', 'info@globallogistics.com', '+44-20-7946-0958', '456 Logistics Ave', 'London', 'UK'),
('Asia Trading Co.', 'sales@asiatrading.com', '+86-10-1234-5678', '789 Trade Road', 'Beijing', 'China');

INSERT INTO products (product_name, description, price, supplier_id, category) VALUES
('Laptop Computer', 'High-performance laptop with 16GB RAM', 899.99, 1, 'Electronics'),
('Wireless Mouse', 'Ergonomic wireless mouse with long battery life', 29.99, 1, 'Accessories'),
('USB-C Cable', '6ft USB-C charging cable', 12.99, 2, 'Cables'),
('Monitor Stand', 'Adjustable monitor stand with storage', 49.99, 2, 'Furniture'),
('Keyboard', 'Mechanical gaming keyboard with RGB lighting', 79.99, 3, 'Accessories');

INSERT INTO inventory (product_id, quantity, reorder_level, maximum_stock, warehouse_location) VALUES
(1, 45, 10, 100, 'Shelf A1'),
(2, 150, 50, 300, 'Shelf B2'),
(3, 200, 100, 500, 'Drawer C1'),
(4, 30, 15, 80, 'Shelf D3'),
(5, 60, 20, 150, 'Shelf E2');

-- Display Database Summary
SELECT 'Database setup completed successfully!' AS Status;
