CREATE DATABASE IF NOT EXISTS fastfood_online
    CHARACTER SET utf8 COLLATE utf8_unicode_ci;
USE fastfood_online;

DROP TABLE IF EXISTS order_details;
DROP TABLE IF EXISTS orders;
DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS categories;
DROP TABLE IF EXISTS users;

-- 1. Bang tai khoan (3 vai tro: session null = guest, role = 'user' / 'admin')
CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    fullname VARCHAR(100) NOT NULL,
    phone VARCHAR(20),
    address VARCHAR(255),
    role VARCHAR(20) NOT NULL DEFAULT 'user',
    status TINYINT(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 2. Bang danh muc mon an
CREATE TABLE categories (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 3. Bang mon an (ON DELETE RESTRICT bao ve danh muc dang co mon)
CREATE TABLE products (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    category_id INT NOT NULL,
    price DECIMAL(10,0) NOT NULL,
    image VARCHAR(255),
    description TEXT,
    status TINYINT(1) NOT NULL DEFAULT 1,
    CONSTRAINT fk_products_category FOREIGN KEY (category_id)
        REFERENCES categories(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 4. Bang don hang (ON DELETE RESTRICT bao toan lich su don hang cua user)
CREATE TABLE orders (
    id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT NOT NULL,
    customer_name VARCHAR(100) NOT NULL,
    phone VARCHAR(20) NOT NULL,
    address VARCHAR(255) NOT NULL,
    total_amount DECIMAL(12,0) NOT NULL,
    status VARCHAR(30) NOT NULL DEFAULT 'Chờ xác nhận',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_orders_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- 5. Bang chi tiet don hang (ON DELETE RESTRICT bao toan lich su mon da ban)
CREATE TABLE order_details (
    id INT AUTO_INCREMENT PRIMARY KEY,
    order_id INT NOT NULL,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,0) NOT NULL,
    CONSTRAINT fk_order_details_order FOREIGN KEY (order_id)
        REFERENCES orders(id) ON DELETE CASCADE,
    CONSTRAINT fk_order_details_product FOREIGN KEY (product_id)
        REFERENCES products(id) ON DELETE RESTRICT
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ==================== DU LIEU MAU ====================
INSERT INTO users (username, password, fullname, phone, address, role, status) VALUES
('admin', '123456', 'Quản Trị Viên', '0905000001', '54 Nguyễn Lương Bằng, Đà Nẵng', 'admin', 1),
('user1', '123456', 'Nguyễn Văn An', '0905111222', '123 Tôn Đức Thắng, Liên Chiểu, Đà Nẵng', 'user', 1),
('user2', '123456', 'Trần Thị Bình', '0905333444', '45 Điện Biên Phủ, Thanh Khê, Đà Nẵng', 'user', 1);

INSERT INTO categories (name, description) VALUES
('Burger', 'Các loại burger bò, gà nóng giòn chuẩn vị'),
('Gà rán', 'Gà rán giòn cay và sốt đặc biệt'),
('Pizza', 'Pizza đế giòn nhiều phô mai kéo sợi'),
('Đồ uống', 'Trà trái cây và nước giải khát mát lạnh'),
('Combo theo mùa', 'Danh mục khuyến mãi sắp ra mắt (chưa có món)');

INSERT INTO products (name, category_id, price, image, description, status) VALUES
('Burger Bò Phô Mai', 1, 55000, 'burger_bo.jpg', 'Bánh mì mềm kẹp thịt bò nướng, phô mai cheddar tan chảy và rau xà lách tươi.', 1),
('Burger Gà Giòn Cay', 1, 49000, 'burger_ga.jpg', 'Ức gà chiên giòn tẩm gia vị cay nhẹ kèm sốt mayonnaise đặc trưng.', 1),
('Gà Rán Giòn Cay (2 Miếng)', 2, 68000, 'ga_ran_cay.jpg', 'Hai miếng gà rán lớp vỏ giòn rụm, thịt mềm ngọt bên trong.', 1),
('Gà Rán Sốt Mật Ong', 2, 72000, 'ga_mat_ong.jpg', 'Gà rán phủ sốt mật ong tỏi thơm lừng, vị ngọt mặn hài hòa.', 1),
('Pizza Hải Sản Cỡ Vừa', 3, 139000, 'pizza_hai_san.jpg', 'Tôm, mực tươi, thanh cua kết hợp phô mai Mozzarella béo ngậy.', 1),
('Pizza Xúc Xích Phô Mai', 3, 119000, 'pizza_xuc_xich.jpg', 'Xúc xích hun khói đậm đà cùng lớp phô mai vàng óng.', 1),
('Trà Đào Cam Sả', 4, 29000, 'tra_dao.jpg', 'Trà đen ủ lạnh thanh mát kết hợp đào miếng giòn và hương sả dịu nhẹ.', 1),
('Coca-Cola Lạnh', 4, 18000, 'coca.jpg', 'Nước ngọt có gas giải khát sảng khoái dùng kèm đồ ăn nhanh.', 1);

INSERT INTO orders (user_id, customer_name, phone, address, total_amount, status) VALUES
(2, 'Nguyễn Văn An', '0905111222', '123 Tôn Đức Thắng, Liên Chiểu, Đà Nẵng', 128000, 'Chờ xác nhận');

INSERT INTO order_details (order_id, product_id, quantity, unit_price) VALUES
(1, 1, 2, 55000),
(1, 8, 1, 18000);