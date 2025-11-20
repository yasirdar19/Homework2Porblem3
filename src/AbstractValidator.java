public abstract class AbstractValidator implements Validator {

    protected Validator next;

    @Override
    public void setNext(Validator next) {
        this.next = next;
    }

    @Override
    public ValidationResult validate(UserRegistration user) {
        ValidationResult result = check(user);

        if (!result.isValid()) {
            return result;
        }

        if (next != null) {
            return next.validate(user);
        }

        return ValidationResult.ok();
    }

    protected abstract ValidationResult check(UserRegistration user);
}

