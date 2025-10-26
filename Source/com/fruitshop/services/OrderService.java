package com.fruitshop.services;

import com.fruitshop.database.DatabaseManager;
import com.fruitshop.models.Order;
import com.fruitshop.models.OrderDetail;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Service class cho Order
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class OrderService {
    private DatabaseManager dbManager;

    public OrderService() {
        this.dbManager = DatabaseManager.getInstance();
    }

    /**
     * Tạo đơn hàng mới
     */
    public int createOrder(Order order) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        PreparedStatement detailPstmt = null;
        PreparedStatement stockPstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbManager.getConnection();
            conn.setAutoCommit(false);
            
            // Insert order
            String orderSql = """
                INSERT INTO orders (customer_id, staff_id, total_amount, discount, 
                                   final_amount, status, payment_method, notes)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;
            
            pstmt = conn.prepareStatement(orderSql, Statement.RETURN_GENERATED_KEYS);
            pstmt.setObject(1, order.getCustomerId(), Types.INTEGER);
            pstmt.setInt(2, order.getStaffId());
            pstmt.setDouble(3, order.getTotalAmount());
            pstmt.setDouble(4, order.getDiscount());
            pstmt.setDouble(5, order.getFinalAmount());
            pstmt.setString(6, order.getStatus());
            pstmt.setString(7, order.getPaymentMethod());
            pstmt.setString(8, order.getNotes());
            
            pstmt.executeUpdate();
            rs = pstmt.getGeneratedKeys();
            int orderId = -1;
            if (rs.next()) {
                orderId = rs.getInt(1);
            }
            
            // Insert order details
            String detailSql = """
                INSERT INTO order_details (order_id, product_id, product_name, quantity, unit_price, subtotal)
                VALUES (?, ?, ?, ?, ?, ?)
                """;
            
            detailPstmt = conn.prepareStatement(detailSql);
            
            // Update stock
            String stockSql = "UPDATE products SET stock_quantity = stock_quantity + ? WHERE id = ?";
            stockPstmt = conn.prepareStatement(stockSql);
            
            for (OrderDetail detail : order.getDetails()) {
                // Insert detail
                detailPstmt.setInt(1, orderId);
                detailPstmt.setInt(2, detail.getProductId());
                detailPstmt.setString(3, detail.getProductName());
                detailPstmt.setDouble(4, detail.getQuantity());
                detailPstmt.setDouble(5, detail.getUnitPrice());
                detailPstmt.setDouble(6, detail.getSubtotal());
                detailPstmt.executeUpdate();
                
                // Update stock (negative quantity to decrease)
                stockPstmt.setDouble(1, -detail.getQuantity());
                stockPstmt.setInt(2, detail.getProductId());
                stockPstmt.executeUpdate();
            }
            
            conn.commit();
            return orderId;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            // Close resources
            if (rs != null) try { rs.close(); } catch (SQLException e) { }
            if (pstmt != null) try { pstmt.close(); } catch (SQLException e) { }
            if (detailPstmt != null) try { detailPstmt.close(); } catch (SQLException e) { }
            if (stockPstmt != null) try { stockPstmt.close(); } catch (SQLException e) { }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Lấy tất cả đơn hàng
     */
    public List<Order> getAllOrders() throws SQLException {
        List<Order> orders = new ArrayList<>();
        String sql = "SELECT * FROM orders ORDER BY created_at DESC";
        
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbManager.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery(sql);
            
            while (rs.next()) {
                Order order = extractOrderFromResultSet(rs);
                loadOrderDetails(order);
                orders.add(order);
            }
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { }
            if (stmt != null) try { stmt.close(); } catch (SQLException e) { }
            // Không đóng connection vì nó được quản lý bởi DatabaseManager
        }
        return orders;
    }

    /**
     * Lấy đơn hàng theo ID
     */
    public Order getOrderById(int id) throws SQLException {
        String sql = "SELECT * FROM orders WHERE id = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbManager.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Order order = extractOrderFromResultSet(rs);
                loadOrderDetails(order);
                return order;
            }
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { }
            if (pstmt != null) try { pstmt.close(); } catch (SQLException e) { }
            // Không đóng connection
        }
        return null;
    }

    /**
     * Load chi tiết đơn hàng
     */
    private void loadOrderDetails(Order order) throws SQLException {
        String sql = "SELECT * FROM order_details WHERE order_id = ?";
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        
        try {
            conn = dbManager.getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, order.getId());
            rs = pstmt.executeQuery();
            
            while (rs.next()) {
                OrderDetail detail = new OrderDetail();
                detail.setId(rs.getInt("id"));
                detail.setOrderId(rs.getInt("order_id"));
                detail.setProductId(rs.getInt("product_id"));
                detail.setProductName(rs.getString("product_name"));
                detail.setQuantity(rs.getDouble("quantity"));
                detail.setUnitPrice(rs.getDouble("unit_price"));
                detail.setSubtotal(rs.getDouble("subtotal"));
                order.getDetails().add(detail);
            }
        } finally {
            if (rs != null) try { rs.close(); } catch (SQLException e) { }
            if (pstmt != null) try { pstmt.close(); } catch (SQLException e) { }
            // Không đóng connection
        }
    }

    /**
     * Extract Order từ ResultSet
     */
    private Order extractOrderFromResultSet(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setId(rs.getInt("id"));
        order.setCustomerId((Integer) rs.getObject("customer_id"));
        order.setStaffId(rs.getInt("staff_id"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setDiscount(rs.getDouble("discount"));
        order.setFinalAmount(rs.getDouble("final_amount"));
        order.setStatus(rs.getString("status"));
        order.setPaymentMethod(rs.getString("payment_method"));
        order.setNotes(rs.getString("notes"));
        order.setCreatedAt(rs.getTimestamp("created_at"));
        return order;
    }
    
    /**
     * Xóa đơn hàng
     */
    public void deleteOrder(int orderId) throws SQLException {
        Connection conn = null;
        PreparedStatement pstmt = null;
        
        try {
            conn = dbManager.getConnection();
            conn.setAutoCommit(false);
            
            // Xóa order details trước
            String deleteDetailsSql = "DELETE FROM order_details WHERE order_id = ?";
            pstmt = conn.prepareStatement(deleteDetailsSql);
            pstmt.setInt(1, orderId);
            pstmt.executeUpdate();
            pstmt.close();
            
            // Xóa order
            String deleteOrderSql = "DELETE FROM orders WHERE id = ?";
            pstmt = conn.prepareStatement(deleteOrderSql);
            pstmt.setInt(1, orderId);
            pstmt.executeUpdate();
            
            conn.commit();
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            throw e;
        } finally {
            if (pstmt != null) try { pstmt.close(); } catch (SQLException e) { }
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
