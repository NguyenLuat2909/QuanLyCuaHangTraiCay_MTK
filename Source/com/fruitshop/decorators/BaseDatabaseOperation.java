package com.fruitshop.decorators;

/**
 * Lớp cơ bản cho Database Operation
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public abstract class BaseDatabaseOperation implements DatabaseOperation {
    protected String description;

    public BaseDatabaseOperation(String description) {
        this.description = description;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public abstract void execute() throws Exception;
}
