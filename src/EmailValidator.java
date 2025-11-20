public class EmailValidator extends AbstractValidator {

    @Override
    protected ValidationResult check(UserRegistration user) {
        String email = user.getEmail();


        if (email == null || email.trim().isEmpty()) {
            return new ValidationResult(false, "email", "Email cannot be empty.");
        }

        email = email.trim();
        int atIndex = email.indexOf('@');
        int lastAtIndex = email.lastIndexOf('@');
        if (atIndex <= 0 || atIndex != lastAtIndex) {
            return new ValidationResult(false, "email", "Email must contain exactly one '@' symbol.");
        }

        String local = email.substring(0, atIndex);
        String domain = email.substring(atIndex + 1);

        if (local.isEmpty()) {
            return new ValidationResult(false, "email", "Email username cannot be empty.");
        }

        if (domain.isEmpty()) {
            return new ValidationResult(false, "email", "Email domain cannot be empty.");
        }

        int dotIndex = domain.indexOf('.');
        if (dotIndex <= 0 || dotIndex == domain.length() - 1) {
            return new ValidationResult(false, "email", "Email domain must contain a valid '.' extension.");
        }
        if (email.contains(" ")) {
            return new ValidationResult(false, "email", "Email cannot contain spaces.");
        }

        return ValidationResult.ok();
    }
}
