# Registration Form Automation

## Objective
Automate the registration form on the DemoQA practice form page using Selenium WebDriver and Chrome.

## What the program does
1. Opens the DemoQA automation practice form.
2. Enters the first name, last name, email, gender, and mobile number.
3. Submits the form.
4. Checks whether the confirmation heading says **Thanks for submitting the form**.
5. Prints a success message when the confirmation is found.

## Requirements
- JDK 17 or later
- Maven
- Google Chrome
- Internet connection

The shared `pom.xml` in this folder downloads Selenium Java 4.25.0. Selenium Manager automatically manages the compatible ChromeDriver.

## Run from VS Code PowerShell

Open PowerShell in this `others` folder.

The Java source filename must match its public class name. Create a correctly named copy:

```powershell
Copy-Item .\registration.java .\RegistrationTest.java
```

Compile and execute:

```powershell
mvn compile
mvn exec:java "-Dexec.mainClass=RegistrationTest"
```

## Expected result
After successful form submission, the terminal should display:

```text
Test Passed: Registration Successful
```

## Notes
- The test uses sample details: Bhanu Prakash, bhanu@example.com, and 9876543210.
- Demo websites can change their page layout or validation behavior, which may require locator updates.
- Close Chrome if the program does not exit cleanly.
