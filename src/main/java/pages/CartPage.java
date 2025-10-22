package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Page Object for SauceDemo shopping cart page
 */
public class CartPage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public CartPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Get the number of items currently in the cart
     * @return count of cart items
     */
    public int getCartItemsCount() {
        try {
            Thread.sleep(1000);

            // Try to find cart items by class name
            List<WebElement> items = driver.findElements(By.className("cart_item"));
            System.out.println("Items in cart: " + items.size());

            // If still 0, try to find by different selector
            if (items.isEmpty()) {
                items = driver.findElements(By.cssSelector(".cart_item"));
            }

            return items.size();
        } catch (Exception e) {
            System.out.println("Error getting cart count: " + e.getMessage());
            return 0;
        }
    }

    /**
     * Get list of product names in the cart
     * @return list of product names
     */
    public List<String> getCartItemNames() {
        try {
            List<WebElement> elements = driver.findElements(By.cssSelector(".inventory_item_name"));
            List<String> names = new ArrayList<>();
            for (WebElement element : elements) {
                names.add(element.getText());
            }
            return names;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    /**
     * Get list of product prices in the cart
     * @return list of prices as doubles
     */
    public List<Double> getCartItemPrices() {
        try {
            List<WebElement> elements = driver.findElements(By.cssSelector(".inventory_item_price"));
            List<Double> prices = new ArrayList<>();
            for (WebElement element : elements) {
                String priceText = element.getText().replace("$", "").trim();
                prices.add(Double.parseDouble(priceText));
            }
            return prices;
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    /**
     * Remove the first item from the cart
     */
    public void removeFirstItem() {
        try {
            // Find all remove buttons
            List<WebElement> buttons = driver.findElements(By.cssSelector("button[id*='remove']"));

            if (buttons.isEmpty()) {
                buttons = driver.findElements(By.cssSelector("[data-test*='remove']"));
            }

            if (!buttons.isEmpty()) {
                buttons.get(0).click();
                Thread.sleep(500);
            }
        } catch (Exception e) {
            System.out.println("Error removing item: " + e.getMessage());
        }
    }

    /**
     * Click checkout button to proceed to checkout page
     */
    public void proceedToCheckout() {
        try {
            WebElement btn = driver.findElement(By.id("checkout"));
            btn.click();
            Thread.sleep(500);
        } catch (Exception e) {
            System.out.println("Error clicking checkout: " + e.getMessage());
        }
    }

    /**
     * Click continue shopping button
     */
    public void continueShopping() {
        try {
            driver.findElement(By.id("continue-shopping")).click();
        } catch (Exception e) {
            System.out.println("Error clicking continue shopping: " + e.getMessage());
        }
    }
}
