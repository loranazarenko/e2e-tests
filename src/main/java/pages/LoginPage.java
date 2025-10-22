package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for SauceDemo login page
 * Encapsulates all interactions with the login page
 */
public class LoginPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators - CSS selectors and IDs to find elements on the page
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By errorMessage = By.cssSelector("[data-test='error']");

    /**
     * Constructor - initializes the page object with a WebDriver instance
     * @param driver WebDriver instance to interact with the browser
     */
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        // Wait up to 10 seconds for elements to appear
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Navigate to the SauceDemo login page
     */
    public void open() {
        driver.get("https://www.saucedemo.com/");
    }

    /**
     * Perform login with provided username and password
     * @param username user login name
     * @param password user password
     */
    public void login(String username, String password) {
        // Wait until the username field is visible before interacting with it
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));

        // Clear field and enter username
        driver.findElement(usernameInput).clear();
        driver.findElement(usernameInput).sendKeys(username);

        // Clear field and enter password
        driver.findElement(passwordInput).clear();
        driver.findElement(passwordInput).sendKeys(password);

        // Click login button
        driver.findElement(loginButton).click();
    }

    /**
     * Get the error message displayed on login page
     * @return error message text
     */
    public String getErrorMessage() {
        // Wait for error message to appear
        wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage));
        return driver.findElement(errorMessage).getText();
    }

    /**
     * Check if user is on the login page
     * @return true if on login page
     */
    public boolean isOnLoginPage() {
        String currentUrl = driver.getCurrentUrl();
        return currentUrl.equals("https://www.saucedemo.com/") ||
                currentUrl.equals("https://www.saucedemo.com");
    }

    /**
     * Check if login button is visible
     * @return true if button is displayed
     */
    public boolean isLoginButtonVisible() {
        try {
            return driver.findElement(loginButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
