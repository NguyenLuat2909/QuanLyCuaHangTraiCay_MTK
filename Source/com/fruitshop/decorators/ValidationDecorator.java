package com.fruitshop.decorators;

/**
 * Validation Decorator - Kiểm tra dữ liệu trước khi thực hiện thao tác
 * Áp dụng Decorator Pattern
 * Tác giả: Nguyễn Thị Luật - 2212412
 */
public class ValidationDecorator extends DatabaseOperationDecorator {
    private ValidationRule[] rules;

    public ValidationDecorator(DatabaseOperation operation, ValidationRule... rules) {
        super(operation);
        this.rules = rules;
    }

    @Override
    public void execute() throws Exception {
        // Validate trước khi thực hiện
        validate();
        
        // Nếu validation thành công, thực hiện thao tác gốc
        wrappedOperation.execute();
    }

    private void validate() throws ValidationException {
        for (ValidationRule rule : rules) {
            if (!rule.isValid()) {
                throw new ValidationException(rule.getErrorMessage());
            }
        }
    }

    @Override
    public String getDescription() {
        return "Validated: " + wrappedOperation.getDescription();
    }

    /**
     * Interface cho validation rule
     */
    public interface ValidationRule {
        boolean isValid();
        String getErrorMessage();
    }

    /**
     * Exception khi validation thất bại
     */
    public static class ValidationException extends Exception {
        public ValidationException(String message) {
            super(message);
        }
    }
}
