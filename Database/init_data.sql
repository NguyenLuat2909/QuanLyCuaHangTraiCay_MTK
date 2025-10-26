-- Dữ liệu khởi tạo cho hệ thống Quản lý Cửa hàng Trái cây
-- Tác giả: Nguyễn Thị Luật - 2212412

-- Thêm dữ liệu mẫu cho bảng products
INSERT INTO products (name, category, unit, price, stock_quantity, origin, description) VALUES
('Táo Fuji', 'Táo', 'kg', 85000, 50, 'Nhật Bản', 'Táo Fuji ngọt, giòn, màu đỏ đẹp'),
('Táo Envy', 'Táo', 'kg', 120000, 30, 'New Zealand', 'Táo Envy cao cấp, vỏ đỏ bóng'),
('Cam Sành', 'Cam', 'kg', 35000, 100, 'Việt Nam', 'Cam Sành Hà Giang, ngọt thanh'),
('Cam Cara', 'Cam', 'kg', 65000, 60, 'Úc', 'Cam Cara ruột đỏ, giàu vitamin'),
('Xoài Cát Chu', 'Xoài', 'kg', 45000, 80, 'Việt Nam', 'Xoài Cát Chu Đồng Tháp, thơm ngọt'),
('Xoài Úc', 'Xoài', 'quả', 55000, 40, 'Úc', 'Xoài Úc size lớn, ruột vàng'),
('Nho Mỹ', 'Nho', 'kg', 180000, 25, 'Mỹ', 'Nho Mỹ không hạt, ngọt'),
('Nho Ninh Thuận', 'Nho', 'kg', 90000, 45, 'Việt Nam', 'Nho Ninh Thuận tươi ngon'),
('Dưa hấu không hạt', 'Dưa', 'quả', 45000, 70, 'Việt Nam', 'Dưa hấu Bắc Giang, ngọt mát'),
('Dưa lưới', 'Dưa', 'quả', 85000, 35, 'Việt Nam', 'Dưa lưới thơm ngon'),
('Thanh Long Ruột Đỏ', 'Thanh Long', 'kg', 25000, 120, 'Việt Nam', 'Thanh long Bình Thuận'),
('Sầu Riêng Ri6', 'Sầu Riêng', 'kg', 150000, 20, 'Việt Nam', 'Sầu riêng Đắk Lắk, cơm vàng'),
('Bưởi Da Xanh', 'Bưởi', 'quả', 50000, 55, 'Việt Nam', 'Bưởi da xanh Bến Tre'),
('Măng Cụt', 'Măng Cụt', 'kg', 95000, 30, 'Việt Nam', 'Măng cụt tươi, vỏ tím'),
('Dâu Tây Đà Lạt', 'Dâu', 'hộp', 75000, 40, 'Việt Nam', 'Dâu tây Đà Lạt hộp 250g');

-- Thêm dữ liệu mẫu cho bảng staff
INSERT INTO staff (full_name, phone, email, position, salary, hire_date) VALUES
('Nguyễn Văn An', '0912345678', 'an.nv@fruitshop.vn', 'Quản lý', 15000000, '2023-01-15'),
('Trần Thị Bình', '0987654321', 'binh.tt@fruitshop.vn', 'Thu ngân', 10000000, '2023-03-20'),
('Lê Văn Cường', '0909876543', 'cuong.lv@fruitshop.vn', 'Bán hàng', 9000000, '2023-06-01'),
('Phạm Thị Dung', '0938765432', 'dung.pt@fruitshop.vn', 'Bán hàng', 9000000, '2023-08-10');

-- Thêm dữ liệu mẫu cho bảng customers
INSERT INTO customers (full_name, phone, email, address, loyalty_points) VALUES
('Hoàng Văn Nam', '0901234567', 'nam.hv@gmail.com', '123 Nguyễn Huệ, Q1, TP.HCM', 150),
('Võ Thị Mai', '0912345679', 'mai.vt@gmail.com', '456 Lê Lợi, Q1, TP.HCM', 250),
('Đặng Văn Phong', '0923456780', 'phong.dv@gmail.com', '789 Trần Hưng Đạo, Q5, TP.HCM', 80),
('Ngô Thị Hương', '0934567890', 'huong.nt@gmail.com', '321 Võ Văn Tần, Q3, TP.HCM', 320),
('Bùi Văn Toàn', '0945678901', 'toan.bv@gmail.com', '654 Hai Bà Trưng, Q3, TP.HCM', 100);

-- Thêm dữ liệu mẫu cho đơn hàng
INSERT INTO orders (customer_id, staff_id, total_amount, discount, final_amount, status, payment_method, notes) VALUES
(1, 2, 525000, 25000, 500000, 'Hoàn thành', 'Tiền mặt', 'Khách hàng thân thiết'),
(2, 3, 780000, 30000, 750000, 'Hoàn thành', 'Chuyển khoản', 'Giao hàng tận nơi'),
(3, 2, 340000, 0, 340000, 'Hoàn thành', 'Tiền mặt', '');

-- Thêm chi tiết đơn hàng
INSERT INTO order_details (order_id, product_id, product_name, quantity, unit_price, subtotal) VALUES
(1, 1, 'Táo Fuji', 3, 85000, 255000),
(1, 5, 'Xoài Cát Chu', 2, 45000, 90000),
(1, 11, 'Thanh Long Ruột Đỏ', 3, 25000, 75000),
(1, 13, 'Bưởi Da Xanh', 2, 50000, 100000),
(2, 2, 'Táo Envy', 2, 120000, 240000),
(2, 7, 'Nho Mỹ', 1, 180000, 180000),
(2, 12, 'Sầu Riêng Ri6', 2, 150000, 300000),
(2, 15, 'Dâu Tây Đà Lạt', 1, 75000, 75000),
(3, 4, 'Cam Cara', 3, 65000, 195000),
(3, 9, 'Dưa hấu không hạt', 2, 45000, 90000),
(3, 14, 'Măng Cụt', 1, 95000, 95000);
