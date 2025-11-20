# User Registration Validation System

This project implements a basic User Registration form using the **Chain of Responsibility (CoR)** design pattern with a simple **Java Swing** interface.  
The goal is to validate each input step-by-step (username, password, email, phone) in a clean, modular way.

---

## Overview

The application displays a Swing form with four fields:

- **Username**
- **Password**
- **Email**
- **Phone Number** (optional)

When the user clicks **Register**, the input passes through a chain of validator classes.  
Each validator checks exactly one rule. If a validation fails:

- The chain stops immediately.
- An error message is shown in red under the correct input field.
- The console prints which validator failed.

If all input fields are valid, the program displays a success message.

---

## Design Pattern Used

### 🔹 Chain of Responsibility Pattern

The Chain of Responsibility (CoR) pattern is used to link multiple validator classes together.  
Each validator:

1. Performs one validation check.
2. Passes the request to the next validator if its check succeeds.
3. Stops the chain if its validation fails.

This structure makes the validation system:

- **Modular**
- **Re-usable**
- **Easy to extend**
- **Easy to rearrange**

### Validators Implemented

| Validator Class          | Responsibility |
|-------------------------|----------------|
| `UsernameValidator`     | Non-empty & at least 5 characters |
| `PasswordValidator`     | 8+ chars, uppercase, lowercase, digit |
| `EmailValidator`        | Valid email format (`name@domain.com`) |
| `PhoneNumberValidator`  | Optional; if provided, must be 10 digits |

All validators extend:

- `AbstractValidator` – handles chaining and passes the result to the next validator
- `Validator` – defines `setNextValidator()` and `validate()`

User input is stored using the `UserRegistration` class.

The Swing UI and chain setup are implemented in `RegistrationForm.java`.

---

## Features

✔ Clean Java Swing UI  
✔ Red error labels under the input fields  
✔ No exceptions used (returns simple error strings)  
✔ Optional phone number field  
✔ Console output showing which validator is running  
✔ Easy to add more validators later

---

## How to Run

1. Open the project in IntelliJ or any Java IDE.
2. Place all these files in the same folder (default package):

```
UserRegistration.java
Validator.java
AbstractValidator.java
UsernameValidator.java
PasswordValidator.java
EmailValidator.java
PhoneNumberValidator.java
RegistrationForm.java
```

3. Compile all files.
4. Run **RegistrationForm.java**.
5. A window titled “User Registration” will appear.

---

## Example Console Output

### Successful Validation
```
UsernameValidator: checking username...
PasswordValidator: checking password...
EmailValidator: checking email...
PhoneNumberValidator: checking phone number...
All validations passed. Registration successful!
```

### Failed Password Example
```
UsernameValidator: checking username...
PasswordValidator: checking password...
Validation failed: password: Password must contain at least one digit.
```

The UI simultaneously shows a red error message under the password field.

---

## Project Structure

```
UserRegistrationValidation/
│
├── UserRegistration.java
├── Validator.java
├── AbstractValidator.java
├── UsernameValidator.java
├── PasswordValidator.java
├── EmailValidator.java
├── PhoneNumberValidator.java
└── RegistrationForm.java // contains main()
```

---

## Class Descriptions

- **UserRegistration** – stores all user input fields.
- **Validator** – interface for all validator classes.
- **AbstractValidator** – base class that manages chain linking.
- **UsernameValidator** – checks username rules.
- **PasswordValidator** – checks password complexity rules.
- **EmailValidator** – verifies email format.
- **PhoneNumberValidator** – optional; validates numeric format and length.
- **RegistrationForm** – Swing-based UI; sets up and runs the CoR chain.

---

## Sources Used

- Lecture / Class Notes
- Java Swing Documentation
- GeeksForGeeks (regex basics)
- Chain of Responsibility pattern tutorials

---

## Author

**Yasir Dar**  
New College of Florida  
OOD – Homework 2, Problem 3

---

## Version

**1.0.0 — Last Updated: November 19, 2025**
