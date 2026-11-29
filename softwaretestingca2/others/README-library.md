# Library Catalogue Automation

## Objective
Use Selenium WebDriver to open the Books to Scrape practice website, collect the book titles and prices displayed on the page, and print them in the terminal.

## What the program does
1. Opens the Books to Scrape website.
2. Finds all book product cards on the page using the `.product_pod` CSS selector.
3. Reads each book's title and displayed price.
4. Prints the title and price for every book found.
5. Prints a completion message.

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
Copy-Item .\library.java .\LibraryTest.java
```

Compile and execute:

```powershell
mvn compile
mvn exec:java "-Dexec.mainClass=LibraryTest"
```

## Expected result

The terminal displays book titles and prices, followed by:

```text
Test Passed: Book Catalogue Loaded
```

## Notes
- The program reads the books shown on the website's current catalogue page.
- It does not buy books or modify website data.
- The site structure or number of displayed books may change over time.
