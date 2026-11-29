# Experiment 1: Introduction to Software Testing, SDLC and STLC

## Aim
Understand software testing, SDLC, STLC, and the structure of a test case.

## Key concepts
- **Software testing:** checking whether software meets requirements and finding defects.
- **SDLC:** Requirement Analysis → Design → Implementation → Testing → Deployment → Maintenance.
- **STLC:** Requirement Analysis → Test Planning → Test Case Design → Test Environment Setup → Test Execution → Test Cycle Closure.
- **Test case:** documents the test input/action and the expected result.

## Sample login test cases

| Test Case ID | Description | Input | Expected output |
|---|---|---|---|
| TC001 | Valid login | Username: admin; Password: admin123 | Redirect to dashboard/home |
| TC002 | Invalid password | Username: admin; Password: wrongpass | Show “Invalid login” |

## Exercise: password strength validation
Requirement: minimum 8 characters, at least one uppercase letter, one number, and one special character.

| ID | Password | Expected result | Reason |
|---|---|---|---|
| TC01 | Abcdef1! | Strong | Meets all requirements |
| TC02 | Ab1! | Weak | Fewer than 8 characters |
| TC03 | abcdefg1! | Weak | No uppercase letter |
| TC04 | Abcdefgh! | Weak | No number |
| TC05 | Abcdefg1 | Weak | No special character |
| TC06 | ABCDEFG1! | Strong | Meets all requirements |

## Result
The SDLC and STLC stages were reviewed and sample login/password-strength test cases were designed.
