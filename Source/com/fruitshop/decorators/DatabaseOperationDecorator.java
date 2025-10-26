package com.fruitshop.decorators;

/**
 * Abstract Decorator cho Database Operation
 * Áp dụng Decorator Pattern
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public abstract class DatabaseOperationDecorator implements DatabaseOperation {
    protected DatabaseOperation wrappedOperation;

    public DatabaseOperationDecorator(DatabaseOperation operation) {
        this.wrappedOperation = operation;
    }

    @Override
    public void execute() throws Exception {
        wrappedOperation.execute();
    }

    @Override
    public String getDescription() {
        return wrappedOperation.getDescription();
    }
}
