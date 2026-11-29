# Experiment 2: Manual Testing

## Aim
Design functional and non-functional test cases for a sample login application.

## Application under test
Login page containing username, password, Login button, Remember Me checkbox, and Forgot Password link.

## Functional test cases

| ID | Test | Input / action | Expected output |
|---|---|---|---|
| TC01 | Valid login | Username: user; Password: 1234 | Login succeeds and redirects to home |
| TC02 | Invalid password | Username: user; Password: abcd | Incorrect credentials error |
| TC03 | Blank username | Username empty; Password: 1234 | “Username is required” |
| TC04 | Blank fields | Leave both fields empty and submit | “Enter username and password” |
| TC05 | Remember Me | Select checkbox and log in | Login credentials/session are retained according to requirements |

## Non-functional test cases

| ID | Type | Test | Expected result |
|---|---|---|---|
| NFC01 | Performance | Measure login response time | Completes within 2 seconds |
| NFC02 | Usability | Check readability of labels and controls | Clear labels and readable text (at least 12px) |
| NFC03 | Security | Enter password in password field | Characters are masked |

## Manual execution procedure
1. Open the sample login application in a browser.
2. Execute each test case using the stated input/action.
3. Compare the actual behavior with the expected output.
4. Mark each test case Pass or Fail.
5. Record a defect when actual and expected results differ.

## Result
Functional and non-functional test cases were designed for the sample login application.
