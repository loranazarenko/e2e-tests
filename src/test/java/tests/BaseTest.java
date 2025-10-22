package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

/**
 * Base test class that handles browser setup and teardown
 * All test classes should extend this class
 */
public class BaseTest {
    protected WebDriver driver;

    /**
     * Setup method - runs BEFORE each test
     * Initializes WebDriver and configures browser
     */
    @BeforeEach
    public void setUp() {
        // WebDriverManager automatically downloads and manages ChromeDriver
        WebDriverManager.chromedriver().setup();

        // Configure Chrome browser options
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized"); // Start with maximized window
        options.addArguments("--disable-blink-features=AutomationControlled"); // Hide automation detection

        // Uncomment for headless mode (no visible browser):
        // options.addArguments("--headless");
        // options.addArguments("--disable-gpu");
        // options.addArguments("--window-size=1920,1080");

        // Create ChromeDriver instance
        driver = new ChromeDriver(options);

        // Set implicit wait - wait up to 15 seconds for elements to appear
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

        // Set page load timeout
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
    }

    /**
     * Teardown method - runs AFTER each test
     * Closes browser and releases resources
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit(); // Close browser and terminate session
        }
    }
}
