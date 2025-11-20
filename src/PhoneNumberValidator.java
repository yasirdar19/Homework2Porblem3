public class PhoneNumberValidator extends AbstractValidator {

    @Override
    protected ValidationResult check(UserRegistration user) {
        String p = user.getPhone();

        // optional field
        if (p == null || p.isBlank()) {
            return ValidationResult.ok();
        }

        // must be exactly 10 digits
        if (!p.matches("\\d{10}")) {
            return new ValidationResult(false, "phone", "Phone must be exactly 10 digits.");
        }

        return ValidationResult.ok();
    }
}
