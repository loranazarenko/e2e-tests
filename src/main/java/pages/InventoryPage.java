package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for SauceDemo inventory (product catalog) page
 */
public class InventoryPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators for inventory page elements
    private final By cartBadge = By.className("shopping_cart_badge");
    private final By cartLink = By.className("shopping_cart_link");
    private final By menuButton = By.id("react-burger-menu-btn");
    private final By logoutLink = By.id("logout_sidebar_link");
    private final By inventoryItems = By.className("inventory_item");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Add the cheapest product (Sauce Labs Onesie - $7.99) to cart
     */
    public void addCheapestProductToCart() {
        try {
            System.out.println("Adding cheapest product...");
            // Wait for button to be clickable and click it
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("add-to-cart-sauce-labs-onesie")
            ));
            button.click();
            System.out.println("✓ Cheapest product added");
            // Wait for DOM to update with new cart badge
            Thread.sleep(1500);
        } catch (Exception e) {
            System.out.println("❌ Error adding cheapest product: " + e.getMessage());
        }
    }

    /**
     * Add the most expensive product (Sauce Labs Fleece Jacket - $49.99) to cart
     */
    public void addMostExpensiveProductToCart() {
        try {
            System.out.println("Adding most expensive product...");
            WebElement button = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("add-to-cart-sauce-labs-fleece-jacket")
            ));
            button.click();
            System.out.println("✓ Most expensive product added");
            Thread.sleep(1500);
        } catch (Exception e) {
            System.out.println("❌ Error adding most expensive product: " + e.getMessage());
        }
    }

    /**
     * Get the cart badge count (number in the shopping cart icon)
     * @return cart item count as string
     */
    public String getCartBadgeCount() {
        try {
            // Wait for badge to be visible
            WebElement badge = wait.until(ExpectedConditions.visibilityOfElementLocated(cartBadge));
            String count = badge.getText();
            System.out.println("Cart badge: " + count);
            return count;
        } catch (Exception e) {
            return "0";
        }
    }

    /**
     * Navigate to shopping cart page
     */
    public void openCart() {
        driver.findElement(cartLink).click();
        try {
            Thread.sleep(500); // Wait for page to load
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * Logout from the application using hamburger menu
     */
    public void logout() {
        try {
            // Click hamburger menu button
            WebElement menuBtn = driver.findElement(menuButton);
            menuBtn.click();
            System.out.println("✓ Clicked menu button");

            // Wait a bit for menu animation
            Thread.sleep(1000);

            // Wait for logout link to be visible and clickable
            WebElement logoutBtn = wait.until(
                    ExpectedConditions.elementToBeClickable(logoutLink)
            );
            logoutBtn.click();
            System.out.println("✓ Clicked logout link");

            // Wait for redirect
            Thread.sleep(2000);

            // Manually navigate to login page to ensure we're there
            driver.navigate().to("https://www.saucedemo.com/");
            Thread.sleep(500);

        } catch (Exception e) {
            System.out.println("❌ Logout error: " + e.getMessage());
            // Still try to navigate to login page
            try {
                driver.navigate().to("https://www.saucedemo.com/");
                Thread.sleep(500);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    /**
     * Get count of inventory items displayed on the page
     * @return number of items
     */
    public int getInventoryItemsCount() {
        return driver.findElements(inventoryItems).size();
    }

    /**
     * Check if user is on the inventory page
     * @return true if URL contains "inventory.html"
     */
    public boolean isOnInventoryPage() {
        return driver.getCurrentUrl().contains("inventory.html");
    }
}
