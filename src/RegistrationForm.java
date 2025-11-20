import javax.swing.*;
import java.awt.*;

public class RegistrationForm extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;
    private JTextField emailField;
    private JTextField phoneField;

    private JLabel usernameError;
    private JLabel passwordError;
    private JLabel emailError;
    private JLabel phoneError;

    public RegistrationForm() {
        setTitle("User Registration");
        setSize(450, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initUI();
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 5, 5));

        panel.add(new JLabel("Username:"));
        usernameField = new JTextField();
        panel.add(usernameField);
        usernameError = makeError(panel);

        panel.add(new JLabel("Password:"));
        passwordField = new JPasswordField();
        panel.add(passwordField);
        passwordError = makeError(panel);

        panel.add(new JLabel("Email:"));
        emailField = new JTextField();
        panel.add(emailField);
        emailError = makeError(panel);

        panel.add(new JLabel("Phone (optional):"));
        phoneField = new JTextField();
        panel.add(phoneField);
        phoneError = makeError(panel);

        JButton register = new JButton("Register");
        register.addActionListener(e -> validateForm());
        panel.add(register);

        add(panel);
    }

    private JLabel makeError(JPanel panel) {
        JLabel l = new JLabel(" ");
        l.setForeground(Color.RED);
        panel.add(l);
        return l;
    }

    private void clearErrors() {
        usernameError.setText(" ");
        passwordError.setText(" ");
        emailError.setText(" ");
        phoneError.setText(" ");
    }

    private void validateForm() {
        clearErrors();

        UserRegistration user = new UserRegistration(
                usernameField.getText(),
                new String(passwordField.getPassword()),
                emailField.getText(),
                phoneField.getText()
        );

        // Build the chain
        Validator v1 = new UsernameValidator();
        Validator v2 = new PasswordValidator();
        Validator v3 = new EmailValidator();
        Validator v4 = new PhoneNumberValidator();

        v1.setNext(v2);
        v2.setNext(v3);
        v3.setNext(v4);

        ValidationResult result = v1.validate(user);

        if (result.isValid()) {
            JOptionPane.showMessageDialog(this, "Registration Successful!");
        } else {
            showError(result);
        }
    }

    private void showError(ValidationResult r) {
        switch (r.getFieldName()) {
            case "username": usernameError.setText(r.getMessage()); break;
            case "password": passwordError.setText(r.getMessage()); break;
            case "email":    emailError.setText(r.getMessage()); break;
            case "phone":    phoneError.setText(r.getMessage()); break;
        }
    }

    public static void main(String[] args) {
        new RegistrationForm().setVisible(true);
    }
}
