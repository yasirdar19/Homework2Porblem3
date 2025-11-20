public class PasswordValidator extends AbstractValidator {

    @Override
    protected ValidationResult check(UserRegistration user) {
        String p = user.getPassword();

        if (p == null || p.length() < 8) {
            return new ValidationResult(false, "password", "Password must be 8+ chars.");
        }

        boolean up = false, low = false, dig = false;

        for (char c : p.toCharArray()) {
            if (Character.isUpperCase(c)) up = true;
            if (Character.isLowerCase(c)) low = true;
            if (Character.isDigit(c))     dig = true;
        }

        if (!up)  return new ValidationResult(false, "password", "Must include uppercase letter.");
        if (!low) return new ValidationResult(false, "password", "Must include lowercase letter.");
        if (!dig) return new ValidationResult(false, "password", "Must include digit.");

        return ValidationResult.ok();
    }
}
