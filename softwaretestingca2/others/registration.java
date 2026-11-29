import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationTest {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://demoqa.com/automation-practice-form");

        driver.findElement(By.id("firstName"))
              .sendKeys("Bhanu");

        driver.findElement(By.id("lastName"))
              .sendKeys("Prakash");

        driver.findElement(By.id("userEmail"))
              .sendKeys("bhanu@example.com");

        driver.findElement(By.id("gender-radio-1"))
              .click();

        driver.findElement(By.id("userNumber"))
              .sendKeys("9876543210");

        driver.findElement(By.id("submit")).click();

        if (driver.findElement(By.id("example-modal-sizes-title-lg"))
                  .getText().equals("Thanks for submitting the form")) {

            System.out.println("Test Passed: Registration Successful");
        }

        driver.quit();
    }
}
