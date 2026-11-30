import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginLogoutAutomation {

    // CHANGE THESE VALUES FOR THE WEBSITE GIVEN IN THE EXAM
    private static final String WEBSITE_URL = "https://example.com/login";
    private static final String USERNAME = "your_username";
    private static final String PASSWORD = "your_password";

    // Replace these IDs with the actual IDs from the website
    private static final By USERNAME_FIELD = By.id("username");
    private static final By PASSWORD_FIELD = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login");
    private static final By LOGOUT_BUTTON = By.id("logout");

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        try {
            driver.manage().window().maximize();
            driver.get(WEBSITE_URL);

            // Login
            driver.findElement(USERNAME_FIELD).sendKeys(USERNAME);
            driver.findElement(PASSWORD_FIELD).sendKeys(PASSWORD);
            driver.findElement(LOGIN_BUTTON).click();

            // Wait until the logout button appears after successful login
            WebElement logout = wait.until(
                ExpectedConditions.visibilityOfElementLocated(LOGOUT_BUTTON)
            );
            System.out.println("Login successful");

            // Logout
            logout.click();

            // Verify logout by waiting for the username field to appear again
            wait.until(
                ExpectedConditions.visibilityOfElementLocated(USERNAME_FIELD)
            );
            System.out.println("Logout successful");
            System.out.println("Login and Logout Test Passed");

        } catch (Exception e) {
            System.out.println("Login and Logout Test Failed");
            System.out.println("Reason: " + e.getMessage());

        } finally {
            driver.quit();
        }
    }
}
