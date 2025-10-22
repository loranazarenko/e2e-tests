package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for SauceDemo checkout pages
 * Handles both checkout information form and order complete page
 */
public class CheckoutPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators for checkout form elements
    private final By firstNameInput = By.id("first-name");
    private final By lastNameInput = By.id("last-name");
    private final By postalCodeInput = By.id("postal-code");
    private final By continueButton = By.id("continue");
    private final By finishButton = By.id("finish");
    private final By completeHeader = By.className("complete-header");
    private final By completeText = By.className("complete-text");
    private final By cancelButton = By.id("cancel");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Fill in checkout information and proceed to order review
     * @param firstName first name
     * @param lastName last name
     * @param postalCode postal code
     */
    public void fillCheckoutInformation(String firstName, String lastName, String postalCode) {
        // Wait for first name field to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(firstNameInput));

        // Clear and fill first name field
        driver.findElement(firstNameInput).clear();
        driver.findElement(firstNameInput).sendKeys(firstName);

        // Clear and fill last name field
        driver.findElement(lastNameInput).clear();
        driver.findElement(lastNameInput).sendKeys(lastName);

        // Clear and fill postal code field
        driver.findElement(postalCodeInput).clear();
        driver.findElement(postalCodeInput).sendKeys(postalCode);

        // Click continue button
        driver.findElement(continueButton).click();
    }

    /**
     * Click finish button to complete the order
     */
    public void finishOrder() {
        // Wait for finish button to be clickable
        wait.until(ExpectedConditions.elementToBeClickable(finishButton));
        driver.findElement(finishButton).click();
    }

    /**
     * Get the order completion message header
     * @return completion message text
     */
    public String getOrderCompleteMessage() {
        // Wait for header to be visible
        wait.until(ExpectedConditions.visibilityOfElementLocated(completeHeader));
        return driver.findElement(completeHeader).getText();
    }

    /**
     * Get the detailed order completion text
     * @return detailed completion message
     */
    public String getOrderCompleteText() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(completeText));
        return driver.findElement(completeText).getText();
    }

    /**
     * Check if user is on the checkout complete page
     * @return true if URL contains "checkout-complete.html"
     */
    public boolean isOnCheckoutCompletePage() {
        return driver.getCurrentUrl().contains("checkout-complete.html");
    }

    /**
     * Click cancel button to abort checkout process
     */
    public void cancelCheckout() {
        driver.findElement(cancelButton).click();
    }
}
