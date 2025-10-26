package com.fruitshop.decorators;

import com.fruitshop.database.DatabaseManager;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Logging Decorator - Ghi log mọi thao tác database
 * Áp dụng Decorator Pattern
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class LoggingDecorator extends DatabaseOperationDecorator {
    private String entityType;
    private Integer entityId;
    private String user;
    private String actionType;

    public LoggingDecorator(DatabaseOperation operation, String actionType, 
                           String entityType, Integer entityId, String user) {
        super(operation);
        this.actionType = actionType;
        this.entityType = entityType;
        this.entityId = entityId;
        this.user = user;
    }

    @Override
    public void execute() throws Exception {
        // Log trước khi thực hiện
        logBefore();
        
        try {
            // Thực hiện thao tác gốc
            wrappedOperation.execute();
            
            // Log sau khi thực hiện thành công
            logSuccess();
        } catch (Exception e) {
            // Log khi có lỗi
            logError(e);
            throw e;
        }
    }

    private void logBefore() {
        String timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        System.out.println(String.format(
            "[%s] Bắt đầu: %s - %s (ID: %s) bởi %s",
            timestamp, actionType, entityType, entityId, user
        ));
    }

    private void logSuccess() {
        String timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        System.out.println(String.format(
            "[%s] Thành công: %s - %s (ID: %s)",
            timestamp, actionType, entityType, entityId
        ));
        
        // Lưu log vào database
        saveLogToDatabase(actionType + " thành công");
    }

    private void logError(Exception e) {
        String timestamp = LocalDateTime.now().format(
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")
        );
        System.err.println(String.format(
            "[%s] Lỗi: %s - %s (ID: %s) - %s",
            timestamp, actionType, entityType, entityId, e.getMessage()
        ));
        
        // Lưu log lỗi vào database
        saveLogToDatabase(actionType + " lỗi: " + e.getMessage());
    }

    private void saveLogToDatabase(String details) {
        String sql = """
            INSERT INTO activity_logs (action, entity_type, entity_id, user, details)
            VALUES (?, ?, ?, ?, ?)
            """;
        
        try (Connection conn = DatabaseManager.getInstance().getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, actionType);
            pstmt.setString(2, entityType);
            if (entityId != null) {
                pstmt.setInt(3, entityId);
            } else {
                pstmt.setNull(3, Types.INTEGER);
            }
            pstmt.setString(4, user);
            pstmt.setString(5, details);
            
            pstmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Lỗi lưu log vào database: " + e.getMessage());
        }
    }

    @Override
    public String getDescription() {
        return "Logged: " + wrappedOperation.getDescription();
    }
}
