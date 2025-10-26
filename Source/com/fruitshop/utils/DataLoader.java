package com.fruitshop.utils;

import com.fruitshop.database.DatabaseManager;
import java.sql.*;

/**
 * Utility class để load dữ liệu mẫu vào database
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class DataLoader {
    
    public static void loadSampleData() {
        DatabaseManager dbManager = DatabaseManager.getInstance();
        Connection conn = dbManager.getConnection();
        
        try {
            // Kiểm tra xem đã có dữ liệu chưa
            Statement checkStmt = conn.createStatement();
            ResultSet rs = checkStmt.executeQuery("SELECT COUNT(*) as count FROM products");
            if (rs.next() && rs.getInt("count") > 0) {
                System.out.println("Database đã có dữ liệu. Không load lại.");
                return;
            }
            
            System.out.println("Đang load dữ liệu mẫu...");
            
            // Insert products
            String[] productInserts = {
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Táo Fuji', 'Táo', 'kg', 45000, 50.0, 'Nhật Bản')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Cam Sành', 'Cam', 'kg', 25000, 100.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Nho xanh không hạt', 'Nho', 'kg', 120000, 30.0, 'Úc')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Dưa hấu không hạt', 'Dưa', 'trái', 35000, 40.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Xoài cát Hòa Lộc', 'Xoài', 'kg', 65000, 60.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Thanh long ruột đỏ', 'Thanh long', 'kg', 28000, 80.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Dâu tây Đà Lạt', 'Dâu', 'hộp', 55000, 25.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Bưởi da xanh', 'Bưởi', 'trái', 40000, 35.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Sầu riêng Monthong', 'Sầu riêng', 'kg', 150000, 20.0, 'Thái Lan')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Chôm chôm', 'Chôm chôm', 'kg', 35000, 45.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Măng cụt', 'Măng cụt', 'kg', 85000, 30.0, 'Thái Lan')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Dứa mật', 'Dứa', 'trái', 32000, 50.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Ổi nữ hoàng', 'Ổi', 'kg', 38000, 55.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Mít Thái', 'Mít', 'kg', 42000, 40.0, 'Việt Nam')",
                "INSERT INTO products (name, category, unit, price, stock_quantity, origin) VALUES ('Lê Hàn Quốc', 'Lê', 'kg', 95000, 25.0, 'Hàn Quốc')"
            };
            
            // Insert customers
            String[] customerInserts = {
                "INSERT INTO customers (full_name, phone, email, address, loyalty_points) VALUES ('Nguyễn Văn An', '0901234567', 'nguyenvanan@email.com', '123 Nguyễn Huệ, Q.1, TP.HCM', 150)",
                "INSERT INTO customers (full_name, phone, email, address, loyalty_points) VALUES ('Trần Thị Bình', '0912345678', 'tranthib@email.com', '456 Lê Lợi, Q.1, TP.HCM', 200)",
                "INSERT INTO customers (full_name, phone, email, address, loyalty_points) VALUES ('Lê Minh Cường', '0923456789', 'leminhc@email.com', '789 Hai Bà Trưng, Q.3, TP.HCM', 100)",
                "INSERT INTO customers (full_name, phone, email, address, loyalty_points) VALUES ('Phạm Thị Diệu', '0934567890', 'phamthid@email.com', '321 Trần Hưng Đạo, Q.5, TP.HCM', 75)",
                "INSERT INTO customers (full_name, phone, email, address, loyalty_points) VALUES ('Hoàng Văn Em', '0945678901', 'hoangvane@email.com', '654 Phan Xích Long, Phú Nhuận, TP.HCM', 50)"
            };
            
            // Insert staff
            String[] staffInserts = {
                "INSERT INTO staff (full_name, phone, email, position, salary, hire_date) VALUES ('Võ Thị Giang', '0956789012', 'vothigiang@shop.com', 'Quản lý', 15000000, '2023-01-15')",
                "INSERT INTO staff (full_name, phone, email, position, salary, hire_date) VALUES ('Đặng Văn Hùng', '0967890123', 'dangvanh@shop.com', 'Nhân viên bán hàng', 8000000, '2023-03-20')",
                "INSERT INTO staff (full_name, phone, email, position, salary, hire_date) VALUES ('Bùi Thị Lan', '0978901234', 'buithilan@shop.com', 'Nhân viên bán hàng', 8000000, '2023-05-10')",
                "INSERT INTO staff (full_name, phone, email, position, salary, hire_date) VALUES ('Phan Văn Khoa', '0989012345', 'phanvank@shop.com', 'Thủ kho', 9000000, '2023-02-28')"
            };
            
            Statement stmt = conn.createStatement();
            
            // Insert products
            for (String sql : productInserts) {
                stmt.executeUpdate(sql);
            }
            System.out.println("✓ Đã thêm " + productInserts.length + " sản phẩm");
            
            // Insert customers
            for (String sql : customerInserts) {
                stmt.executeUpdate(sql);
            }
            System.out.println("✓ Đã thêm " + customerInserts.length + " khách hàng");
            
            // Insert staff
            for (String sql : staffInserts) {
                stmt.executeUpdate(sql);
            }
            System.out.println("✓ Đã thêm " + staffInserts.length + " nhân viên");
            
            System.out.println("==> Load dữ liệu mẫu thành công!");
            
        } catch (SQLException e) {
            System.err.println("Lỗi khi load dữ liệu mẫu:");
            e.printStackTrace();
        }
    }
    
    public static void main(String[] args) {
        loadSampleData();
    }
}
