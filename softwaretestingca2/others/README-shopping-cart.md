# E-Commerce Shopping Cart Automation

## Objective
Automate a basic shopping-cart flow on the SauceDemo practice website using Selenium WebDriver and Chrome.

## What the program does
1. Opens the SauceDemo website.
2. Enters the standard practice username and password.
3. Clicks the login button.
4. Adds the Sauce Labs Backpack to the cart.
5. Opens the shopping cart.
6. Checks whether the cart contains **Sauce Labs Backpack**.
7. Prints whether the test passed or failed.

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
Copy-Item .\shoppingcartsele.java .\ECommerceTest.java
```

Compile and execute:

```powershell
mvn compile
mvn exec:java "-Dexec.mainClass=ECommerceTest"
```

## Expected result

If the product appears in the cart:

```text
Test Passed: Product Added
```

Otherwise:

```text
Test Failed
```

## Notes
- The test uses SauceDemo's standard practice account credentials.
- This is a UI automation demonstration, not a real purchase. It does not proceed to checkout or place an order.
- If the website changes, update the element locators in the Java program.
