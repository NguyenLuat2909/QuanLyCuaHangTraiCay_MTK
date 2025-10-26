package com.fruitshop.decorators;

/**
 * Interface cơ bản cho Database Operation
 * Sử dụng cho Decorator Pattern
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public interface DatabaseOperation {
    /**
     * Thực hiện thao tác database
     */
    void execute() throws Exception;
    
    /**
     * Lấy mô tả thao tác
     */
    String getDescription();
}
