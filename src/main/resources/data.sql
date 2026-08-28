INSERT INTO products (name, description, price, stock_quantity, category)
SELECT 'Hoa hồng đỏ', 'Bó hoa hồng đỏ tươi', 450000, 15, 'flower'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Hoa hồng đỏ');
INSERT INTO products (name, description, price, stock_quantity, category)
SELECT 'Hoa lan hồ điệp', 'Chậu lan hồ điệp', 850000, 8, 'flower'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Hoa lan hồ điệp');
INSERT INTO products (name, description, price, stock_quantity, category)
SELECT 'Hoa hướng dương', 'Bó hoa hướng dương', 350000, 12, 'flower'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Hoa hướng dương');
INSERT INTO products (name, description, price, stock_quantity, category)
SELECT 'Gấu bông', 'Gấu bông quà tặng', 280000, 6, 'gift'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Gấu bông');
INSERT INTO products (name, description, price, stock_quantity, category)
SELECT 'Hộp quà chocolate', 'Hộp chocolate cao cấp', 520000, 10, 'gift'
WHERE NOT EXISTS (SELECT 1 FROM products WHERE name = 'Hộp quà chocolate');
