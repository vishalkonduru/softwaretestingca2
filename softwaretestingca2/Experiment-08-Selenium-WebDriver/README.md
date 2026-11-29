# Experiment 8: Selenium WebDriver Login Automation

## Aim
Automate login functionality using Java Selenium WebDriver.

## Test data
- URL: https://practicetestautomation.com/practice-test-login/
- Username: `student`
- Password: `Password123`
- Expected heading: `Logged In Successfully`

## Prerequisites
JDK 17+, Maven, Google Chrome, and internet access.

## Run in VS Code PowerShell
Open this experiment folder in VS Code. Open the terminal in the folder containing `pom.xml`.

Check installations:
```powershell
java -version
mvn -version
```

Compile and run:
```powershell
mvn compile exec:java "-Dexec.mainClass=LoginAutomation"
```

## Expected output
```text
Test Passed: Login Successful
```

## Driver setup
Selenium 4.6+ includes Selenium Manager. `new ChromeDriver()` can automatically manage the matching ChromeDriver, so a hard-coded chromedriver.exe path is unnecessary. Chrome must still be installed.

## Result
The browser opens, enters the credentials, submits the form, checks the heading, prints the result, and closes the browser.
