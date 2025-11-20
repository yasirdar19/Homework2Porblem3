public class ValidationResult {
    private boolean valid;
    private String fieldName;
    private String message;

    public ValidationResult(boolean valid, String fieldName, String message) {
        this.valid = valid;
        this.fieldName = fieldName;
        this.message = message;
    }

    public boolean isValid() { return valid; }
    public String getFieldName() { return fieldName; }
    public String getMessage() { return message; }

    public static ValidationResult ok() {
        return new ValidationResult(true, "", "");
    }
}
