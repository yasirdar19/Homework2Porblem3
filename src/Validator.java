public interface Validator {
    void setNext(Validator next);
    ValidationResult validate(UserRegistration user);
}
