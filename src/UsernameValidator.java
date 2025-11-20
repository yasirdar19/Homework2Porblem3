public class UsernameValidator extends AbstractValidator {

    @Override
    protected ValidationResult check(UserRegistration user) {
        String u = user.getUsername();

        if (u == null || u.trim().isEmpty()) {
            return new ValidationResult(false, "username", "Username cannot be empty.");
        }
        if (u.length() < 5) {
            return new ValidationResult(false, "username", "Username must be at least 5 characters.");
        }

        return ValidationResult.ok();
    }
}
