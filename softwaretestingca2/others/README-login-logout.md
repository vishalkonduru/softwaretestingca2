# Selenium Login and Logout Automation

## Objective
Automate login and logout on a website using Selenium WebDriver with Java and Chrome.

## Requirements
- Windows
- JDK 17 or later
- Apache Maven
- Google Chrome
- Internet connection for Maven dependencies and Selenium Manager

## Files
- `LoginLogoutAutomation.java` - Selenium program that logs in, verifies the logout control appears, clicks logout, and verifies that the login field appears again.
- `pom.xml` - Maven configuration shared by the Selenium programs in this `others` folder.

## 1. Configure the website

Open `LoginLogoutAutomation.java`. Change the values in the configuration section:

```java
private static final String WEBSITE_URL = "https://example.com/login";
private static final String USERNAME = "your_username";
private static final String PASSWORD = "your_password";

private static final By USERNAME_FIELD = By.id("username");
private static final By PASSWORD_FIELD = By.id("password");
private static final By LOGIN_BUTTON = By.id("login");
private static final By LOGOUT_BUTTON = By.id("logout");
```

Replace the URL and credentials with the test website details. Replace each ID with the actual element ID from that website.

### How to find the element IDs
1. Open the website in Chrome.
2. Right-click the username field and select **Inspect**.
3. Find its HTML element and check its `id` attribute.
4. Repeat for the password field, login button, and logout button.
5. Update the matching `By.id("...")` value in the Java file.

If an element does not have an ID, change its locator to another Selenium locator, for example:
- `By.name("username")`
- `By.cssSelector("button[type='submit']")`
- `By.linkText("Logout")`

The locator must match the actual website. There is no universal login/logout selector that works on every website.

## 2. Open PowerShell

Navigate to this folder:

```powershell
cd path\to\softwaretestingca2\others
```

For example, if the repository is in your Downloads folder:

```powershell
cd "$HOME\Downloads\softwaretestingca2\softwaretestingca2\others"
```

## 3. Check Java and Maven

```powershell
java -version
mvn -version
```

## 4. Compile the program

```powershell
mvn clean compile
```

## 5. Execute the program

```powershell
mvn exec:java "-Dexec.mainClass=LoginLogoutAutomation"
```

## Expected output

When the website's locators and credentials are correct:

```text
Login successful
Logout successful
Login and Logout Test Passed
```

If an incorrect URL, locator, or credential is used, the test may fail or time out.

## Program flow

```text
Start
  |
Launch Chrome
  |
Open Login Page
  |
Enter Username and Password
  |
Click Login
  |
Wait for Logout Button
  |
Click Logout
  |
Wait for Login Field
  |
Print Test Passed
  |
Close Browser
  |
End
```

## Important notes
- Selenium Manager in Selenium 4.6+ can manage the browser driver automatically. Keep Chrome installed.
- The program uses IDs as example locators. Update them for the website given in the exam.
- Use a permitted test account only. Do not commit real passwords or private credentials to GitHub.
- Some websites use CAPTCHA, OTP, pop-ups, or multi-factor authentication. This basic script does not bypass those protections.
