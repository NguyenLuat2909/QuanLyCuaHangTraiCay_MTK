package com.fruitshop.database;

import java.io.File;
import java.sql.*;

/**
 * Lớp quản lý kết nối Database sử dụng Singleton Pattern
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class DatabaseManager {
    private static DatabaseManager instance;
    private Connection connection;
    private static final String DB_PATH = "Database/fruitshop.db";
    private static final String JDBC_URL = "jdbc:sqlite:" + DB_PATH;

    // Private constructor để ngăn tạo instance từ bên ngoài
    private DatabaseManager() {
        try {
            // Load SQLite JDBC driver
            Class.forName("org.sqlite.JDBC");
            
            // Tạo thư mục Database nếu chưa tồn tại
            File dbFile = new File(DB_PATH);
            File dbDir = dbFile.getParentFile();
            if (dbDir != null && !dbDir.exists()) {
                dbDir.mkdirs();
            }
            
            // Kết nối đến database
            connection = DriverManager.getConnection(JDBC_URL);
            System.out.println("Kết nối database thành công!");
            
            // Khởi tạo schema nếu database mới
            initializeDatabase();
            
        } catch (ClassNotFoundException e) {
            System.err.println("Không tìm thấy SQLite JDBC driver!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Lỗi kết nối database!");
            e.printStackTrace();
        }
    }

    /**
     * Lấy instance duy nhất của DatabaseManager (Singleton Pattern)
     */
    public static synchronized DatabaseManager getInstance() {
        if (instance == null) {
            instance = new DatabaseManager();
        }
        return instance;
    }

    /**
     * Lấy connection để thực hiện các truy vấn
     * Mỗi lần gọi sẽ trả về connection hiện tại nếu còn mở
     * KHÔNG tự động đóng connection này trong try-with-resources
     */
    public Connection getConnection() {
        try {
            // Kiểm tra nếu connection đã đóng, tạo mới
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(JDBC_URL);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return connection;
    }
    
    /**
     * Tạo connection mới cho transaction riêng biệt
     * Sử dụng cho các thao tác cần transaction riêng
     */
    public Connection createNewConnection() throws SQLException {
        return DriverManager.getConnection(JDBC_URL);
    }

    /**
     * Khởi tạo database schema từ file SQL
     */
    private void initializeDatabase() {
        String schemaSQL = """
            CREATE TABLE IF NOT EXISTS products (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                name TEXT NOT NULL,
                category TEXT NOT NULL,
                unit TEXT NOT NULL,
                price REAL NOT NULL,
                stock_quantity REAL NOT NULL DEFAULT 0,
                origin TEXT,
                description TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            );
            
            CREATE TABLE IF NOT EXISTS customers (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                full_name TEXT NOT NULL,
                phone TEXT UNIQUE NOT NULL,
                email TEXT,
                address TEXT,
                loyalty_points INTEGER DEFAULT 0,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            );
            
            CREATE TABLE IF NOT EXISTS staff (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                full_name TEXT NOT NULL,
                phone TEXT UNIQUE NOT NULL,
                email TEXT,
                position TEXT NOT NULL,
                salary REAL,
                hire_date DATE,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            );
            
            CREATE TABLE IF NOT EXISTS orders (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                customer_id INTEGER,
                staff_id INTEGER NOT NULL,
                total_amount REAL NOT NULL DEFAULT 0,
                discount REAL DEFAULT 0,
                final_amount REAL NOT NULL DEFAULT 0,
                status TEXT DEFAULT 'Hoàn thành',
                payment_method TEXT DEFAULT 'Tiền mặt',
                notes TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (customer_id) REFERENCES customers(id),
                FOREIGN KEY (staff_id) REFERENCES staff(id)
            );
            
            CREATE TABLE IF NOT EXISTS order_details (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                order_id INTEGER NOT NULL,
                product_id INTEGER NOT NULL,
                product_name TEXT NOT NULL,
                quantity REAL NOT NULL,
                unit_price REAL NOT NULL,
                subtotal REAL NOT NULL,
                FOREIGN KEY (order_id) REFERENCES orders(id) ON DELETE CASCADE,
                FOREIGN KEY (product_id) REFERENCES products(id)
            );
            
            CREATE TABLE IF NOT EXISTS activity_logs (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                action TEXT NOT NULL,
                entity_type TEXT NOT NULL,
                entity_id INTEGER,
                user TEXT,
                details TEXT,
                created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            );
            
            CREATE INDEX IF NOT EXISTS idx_products_name ON products(name);
            CREATE INDEX IF NOT EXISTS idx_customers_phone ON customers(phone);
            CREATE INDEX IF NOT EXISTS idx_orders_date ON orders(created_at);
            CREATE INDEX IF NOT EXISTS idx_order_details_order ON order_details(order_id);
            """;

        try (Statement stmt = connection.createStatement()) {
            // Tách và thực thi từng câu lệnh SQL
            String[] sqlStatements = schemaSQL.split(";");
            for (String sql : sqlStatements) {
                if (!sql.trim().isEmpty()) {
                    stmt.execute(sql.trim());
                }
            }
            System.out.println("Khởi tạo database schema thành công!");
        } catch (SQLException e) {
            System.err.println("Lỗi khởi tạo database schema!");
            e.printStackTrace();
        }
    }

    /**
     * Đóng kết nối database
     */
    public void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Đã đóng kết nối database.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Kiểm tra kết nối database
     */
    public boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }
}
