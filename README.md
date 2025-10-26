# HỆ THỐNG QUẢN LÝ CỬA HÀNG TRÁI CÂY

## Thông tin dự án
- **Tên đề tài:** Quản lý Cửa hàng Bán Trái cây
- **Sinh viên:** Nguyễn Thị Luật
- **Mã số sinh viên:** 2212412
- **Môn học:** Mẫu Thiết kế (Design Patterns)
- **Ngày tạo:** 26/10/2025

## Mô tả dự án
Ứng dụng quản lý cửa hàng bán trái cây được xây dựng bằng Java, sử dụng Java Swing cho giao diện người dùng và SQLite làm cơ sở dữ liệu. Dự án áp dụng các mẫu thiết kế:
- **Singleton Pattern:** Quản lý kết nối database
- **Decorator Pattern:** Logging và Validation

## Tính năng chính

### 1. Quản lý Sản phẩm
- Thêm, sửa, xóa sản phẩm trái cây
- Tìm kiếm sản phẩm theo tên
- Quản lý tồn kho
- Hiển thị thông tin: tên, loại, giá, số lượng, xuất xứ

### 2. Quản lý Khách hàng
- Thêm, sửa, xóa thông tin khách hàng
- Quản lý điểm tích lũy khách hàng thân thiết
- Lưu trữ thông tin liên hệ

### 3. Quản lý Đơn hàng
- Tạo đơn hàng mới với dialog chi tiết
- Chọn khách hàng (hoặc khách vãng lai)
- Thêm nhiều sản phẩm vào giỏ hàng
- Tự động tính toán tổng tiền, giảm giá, thành tiền
- Kiểm tra tồn kho trước khi thêm sản phẩm
- Chọn hình thức thanh toán (Tiền mặt, Chuyển khoản, Thẻ)
- Xem danh sách đơn hàng
- Xem chi tiết đơn hàng

### 4. Thống kê
- Thống kê tổng quan về sản phẩm, khách hàng, đơn hàng
- Báo cáo hoạt động kinh doanh

## Công nghệ sử dụng

### Ngôn ngữ & Framework
- **Java:** JDK 11+
- **Java Swing:** Giao diện người dùng
- **JDBC:** Kết nối database

### Database
- **SQLite:** Cơ sở dữ liệu nhẹ, không cần server
- **SQLite JDBC Driver:** sqlite-jdbc-3.42.0.0.jar

## Mẫu thiết kế (Design Patterns)

### 1. Singleton Pattern
**Vị trí:** `com.fruitshop.database.DatabaseManager`

**Mô tả:** Đảm bảo chỉ có một instance duy nhất của DatabaseManager trong toàn bộ ứng dụng, quản lý kết nối database tập trung.

**Lợi ích:**
- Tiết kiệm tài nguyên
- Quản lý kết nối hiệu quả
- Tránh xung đột khi nhiều thread truy cập

### 2. Decorator Pattern
**Vị trí:** `com.fruitshop.decorators.*`

**Các Decorator:**
- **LoggingDecorator:** Ghi log mọi thao tác CRUD vào database và console
- **ValidationDecorator:** Kiểm tra dữ liệu trước khi thực hiện thao tác

**Lợi ích:**
- Thêm chức năng động mà không thay đổi code gốc
- Dễ bảo trì và mở rộng
- Tuân thủ nguyên tắc Open/Closed

## Cấu trúc dự án

```
2212412_NguyenThiLuat_QuanLyCuaHangTraiCay_MTK/
│
├── Source/                          # Mã nguồn
│   └── com/fruitshop/
│       ├── Main.java               # Entry point
│       ├── models/                 # Domain models
│       │   ├── Product.java
│       │   ├── Customer.java
│       │   ├── Staff.java
│       │   ├── Order.java
│       │   └── OrderDetail.java
│       ├── database/               # Database layer
│       │   └── DatabaseManager.java  (Singleton)
│       ├── decorators/             # Decorator Pattern
│       │   ├── DatabaseOperation.java
│       │   ├── BaseDatabaseOperation.java
│       │   ├── DatabaseOperationDecorator.java
│       │   ├── LoggingDecorator.java
│       │   └── ValidationDecorator.java
│       ├── services/               # Business logic
│       │   ├── ProductService.java
│       │   ├── CustomerService.java
│       │   └── OrderService.java
│       └── views/                  # GUI
│           ├── MainFrame.java
│           └── CreateOrderDialog.java
│
├── Executable/                     # File thực thi
│   ├── run.bat                    # Script chạy ứng dụng
│   └── BUILD.md                   # Hướng dẫn build
│
├── Database/                       # Database
│   ├── schema.sql                 # Database schema
│   ├── init_data.sql              # Dữ liệu khởi tạo
│   └── fruitshop.db               # SQLite database (auto-generated)
│
├── Doc/                            # Tài liệu
│   ├── BaoCao_2212412_NguyenThiLuat.docx
│   └── screenshots/
│
├── lib/                            # Thư viện ngoài
│   └── sqlite-jdbc-3.42.0.0.jar
│
└── GitHub_Info.txt                 # Thông tin GitHub
```

## Database Schema

### Bảng products (Sản phẩm)
- id, name, category, unit, price, stock_quantity, origin, description
- Lưu trữ thông tin các loại trái cây

### Bảng customers (Khách hàng)
- id, full_name, phone, email, address, loyalty_points
- Quản lý thông tin khách hàng và điểm tích lũy

### Bảng staff (Nhân viên)
- id, full_name, phone, email, position, salary, hire_date
- Quản lý thông tin nhân viên

### Bảng orders (Đơn hàng)
- id, customer_id, staff_id, total_amount, discount, final_amount, status, payment_method
- Lưu thông tin đơn hàng

### Bảng order_details (Chi tiết đơn hàng)
- id, order_id, product_id, product_name, quantity, unit_price, subtotal
- Chi tiết các sản phẩm trong đơn hàng

### Bảng activity_logs (Nhật ký hoạt động)
- id, action, entity_type, entity_id, user, details
- Ghi log mọi thao tác (Decorator Pattern)

## Hướng dẫn cài đặt

### 1. Yêu cầu hệ thống
- Java JDK 11 trở lên
- Windows OS (hoặc Linux/Mac với điều chỉnh script)

### 2. Tải thư viện
Tải SQLite JDBC Driver:
- URL: https://github.com/xerial/sqlite-jdbc/releases
- File: sqlite-jdbc-3.42.0.0.jar
- Đặt vào thư mục `lib/`

### 3. Biên dịch và chạy
```bash
# Cách 1: Sử dụng file .bat (Windows Command Prompt)
cd Executable
run.bat

# Cách 2: Sử dụng PowerShell script (Khuyến nghị)
.\Executable\compile.ps1

# Cách 3: Thủ công - Biên dịch
javac -encoding UTF-8 -d bin -cp "lib/*" ^
    Source/com/fruitshop/Main.java ^
    Source/com/fruitshop/models/*.java ^
    Source/com/fruitshop/database/*.java ^
    Source/com/fruitshop/decorators/*.java ^
    Source/com/fruitshop/services/*.java ^
    Source/com/fruitshop/views/*.java

# Cách 3: Thủ công - Chạy
java -cp "bin;lib/*" com.fruitshop.Main
```

### 4. Khởi tạo dữ liệu mẫu
Database sẽ tự động tạo khi chạy lần đầu. Để thêm dữ liệu mẫu:
```bash
sqlite3 Database/fruitshop.db < Database/init_data.sql
```

## Hướng dẫn sử dụng

### Giao diện chính
- **Tab Sản phẩm:** Quản lý danh sách trái cây
- **Tab Khách hàng:** Quản lý thông tin khách hàng
- **Tab Đơn hàng:** Tạo và xem đơn hàng
- **Tab Thống kê:** Xem báo cáo tổng quan

### Các chức năng
1. **Thêm mới:** Click nút "Thêm", nhập thông tin, click OK
2. **Sửa:** Chọn dòng cần sửa, click "Sửa", chỉnh sửa, click OK
3. **Xóa:** Chọn dòng cần xóa, click "Xóa", xác nhận
4. **Tìm kiếm:** Nhập từ khóa, click "Tìm kiếm"
5. **Làm mới:** Click "Làm mới" để reload dữ liệu
6. **Tạo đơn hàng:**
   - Click "Tạo đơn hàng" trong tab Đơn hàng
   - Chọn khách hàng (hoặc để "Khách vãng lai")
   - Chọn sản phẩm và số lượng, click "Thêm vào giỏ"
   - Nhập giảm giá (nếu có)
   - Chọn hình thức thanh toán
   - Click "Tạo đơn hàng" để hoàn tất

## Screenshots
(Thêm ảnh chụp màn hình vào thư mục Doc/screenshots/)

## Tính năng nổi bật

### 1. Áp dụng Design Patterns
- **Singleton:** DatabaseManager đảm bảo chỉ một kết nối database
- **Decorator:** LoggingDecorator ghi log tự động, ValidationDecorator kiểm tra dữ liệu

### 2. Giao diện thân thiện
- Sử dụng Java Swing với layout rõ ràng
- Tab navigation dễ dàng
- Table view hiển thị dữ liệu trực quan
- Dialog tạo đơn hàng trực quan với giỏ hàng

### 3. Tạo đơn hàng hoàn chỉnh
- Chọn khách hàng hoặc khách vãng lai
- Thêm nhiều sản phẩm vào giỏ hàng
- Tự động tính toán tổng tiền
- Kiểm tra tồn kho tự động
- Cập nhật tồn kho sau khi đặt hàng

### 4. Quản lý database hiệu quả
- SQLite nhẹ, không cần server
- Schema rõ ràng với foreign keys
- Indexes để tối ưu truy vấn
- Transaction để đảm bảo tính toàn vẹn dữ liệu

### 5. Code clean và dễ bảo trì
- Tách biệt concerns: models, services, views
- Tuân thủ OOP principles
- Comment rõ ràng

## Hướng phát triển

### Hoàn thiện
✅ Chức năng tạo đơn hàng với dialog chi tiết - **Đã hoàn thành!**

### Giai đoạn tiếp theo
1. Thêm báo cáo thống kê nâng cao (biểu đồ)
2. Xuất hóa đơn PDF
3. Quản lý nhân viên và phân quyền
4. Backup/Restore database
5. Thêm mẫu thiết kế: Factory, Observer, Strategy
6. In hóa đơn và báo cáo

### Cải tiến
- Thêm unit tests
- Tối ưu performance
- Responsive UI
- Multi-language support

## Tác giả
**Nguyễn Thị Luật**
- MSSV: 2212412

## License
Dự án này được phát triển cho mục đích học tập tại trường.

## Tài liệu tham khảo
1. Design Patterns: Elements of Reusable Object-Oriented Software - Gang of Four
2. Head First Design Patterns - Eric Freeman
3. Java Swing Documentation - Oracle
4. SQLite Documentation
5. JDBC Tutorial - Oracle

---
*Dự án cuối kỳ môn Mẫu Thiết kế - 2025*
