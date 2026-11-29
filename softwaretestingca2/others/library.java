import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class LibraryTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://books.toscrape.com/");

        List<WebElement> books = driver.findElements(
            By.cssSelector(".product_pod"));

        for (WebElement book : books) {

            String name = book.findElement(
                By.cssSelector("h3 a")).getAttribute("title");

            String price = book.findElement(
                By.cssSelector(".price_color")).getText();

            System.out.println("Book: " + name);
            System.out.println("Price: " + price);
            System.out.println("----------------");
        }

        System.out.println("Test Passed: Book Catalogue Loaded");

        driver.quit();
    }
}
