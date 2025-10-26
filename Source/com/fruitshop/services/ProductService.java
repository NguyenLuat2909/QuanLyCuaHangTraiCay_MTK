package com.fruitshop.services;

import com.fruitshop.database.DatabaseManager;
import com.fruitshop.models.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class cho Product
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class ProductService {
    private DatabaseManager dbManager;

    public ProductService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Lấy tất cả sản phẩm
     */
    public List<Product> getAllProducts() throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products ORDER BY name";
        
        try (Connection conn = dbManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                products.add(extractProductFromResultSet(rs));
            }
        }
        return products;
    }

    /**
     * Lấy sản phẩm theo ID
     */
    public Product getProductById(int id) throws SQLException {
        String sql = "SELECT * FROM products WHERE id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                return extractProductFromResultSet(rs);
            }
        }
        return null;
    }

    /**
     * Tìm kiếm sản phẩm theo tên
     */
    public List<Product> searchProductsByName(String keyword) throws SQLException {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT * FROM products WHERE name LIKE ? ORDER BY name";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, "%" + keyword + "%");
            ResultSet rs = pstmt.executeQuery();
            
            while (rs.next()) {
                products.add(extractProductFromResultSet(rs));
            }
        }
        return products;
    }

    /**
     * Thêm sản phẩm mới
     */
    public int addProduct(Product product) throws SQLException {
        String sql = """
            INSERT INTO products (name, category, unit, price, stock_quantity, origin, description)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getCategory());
            pstmt.setString(3, product.getUnit());
            pstmt.setDouble(4, product.getPrice());
            pstmt.setDouble(5, product.getStockQuantity());
            pstmt.setString(6, product.getOrigin());
            pstmt.setString(7, product.getDescription());
            
            int affectedRows = pstmt.executeUpdate();
            
            if (affectedRows > 0) {
                ResultSet rs = pstmt.getGeneratedKeys();
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }
        return -1;
    }

    /**
     * Cập nhật sản phẩm
     */
    public boolean updateProduct(Product product) throws SQLException {
        String sql = """
            UPDATE products 
            SET name = ?, category = ?, unit = ?, price = ?, 
                stock_quantity = ?, origin = ?, description = ?, updated_at = CURRENT_TIMESTAMP
            WHERE id = ?
            """;
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, product.getName());
            pstmt.setString(2, product.getCategory());
            pstmt.setString(3, product.getUnit());
            pstmt.setDouble(4, product.getPrice());
            pstmt.setDouble(5, product.getStockQuantity());
            pstmt.setString(6, product.getOrigin());
            pstmt.setString(7, product.getDescription());
            pstmt.setInt(8, product.getId());
            
            return pstmt.executeUpdate() > 0;
        }
    }

    /**
     * Xóa sản phẩm
     */
    public boolean deleteProduct(int id) throws SQLException {
        String sql = "DELETE FROM products WHERE id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        }
    }

    /**
     * Cập nhật số lượng tồn kho
     */
    public boolean updateStock(int productId, double quantity) throws SQLException {
        String sql = "UPDATE products SET stock_quantity = stock_quantity + ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        
        try (Connection conn = dbManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setDouble(1, quantity);
            pstmt.setInt(2, productId);
            
            return pstmt.executeUpdate() > 0;
        }
    }

    /**
     * Extract Product từ ResultSet
     */
    private Product extractProductFromResultSet(ResultSet rs) throws SQLException {
        Product product = new Product();
        product.setId(rs.getInt("id"));
        product.setName(rs.getString("name"));
        product.setCategory(rs.getString("category"));
        product.setUnit(rs.getString("unit"));
        product.setPrice(rs.getDouble("price"));
        product.setStockQuantity(rs.getDouble("stock_quantity"));
        product.setOrigin(rs.getString("origin"));
        product.setDescription(rs.getString("description"));
        product.setCreatedAt(rs.getTimestamp("created_at"));
        product.setUpdatedAt(rs.getTimestamp("updated_at"));
        return product;
    }
}
