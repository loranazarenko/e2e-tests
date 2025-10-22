package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Case 4: Remove Item from Cart
 *
 * SCENARIO: Add 2 products → Remove first product → Verify cart updated
 *
 * EXPECTED RESULT: Item removed, cart count updated to 1, badge updated
 */
public class CartRemoveItemTest extends BaseTest {

    @Test
    @DisplayName("Test 4: Remove item from cart updates cart count and badge")
    public void testRemoveItemFromCart() {
        // Initialize page objects
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        // STEP 1: Login and add 2 products
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addCheapestProductToCart();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        inventoryPage.addMostExpensiveProductToCart();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("✓ Logged in and added 2 products");

        // STEP 2: Open cart
        inventoryPage.openCart();
        System.out.println("✓ Opened cart");

        // Wait longer for cart page to fully load
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // STEP 3: Verify initial cart count = 2
        int initialItemsCount = cartPage.getCartItemsCount();

        // If still 0, refresh and try again
        if (initialItemsCount == 0) {
            System.out.println("Cart showing 0 items, retrying...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            initialItemsCount = cartPage.getCartItemsCount();
        }

        assertEquals(2, initialItemsCount,
                "Initial cart should contain 2 items");
        System.out.println("✓ Initial cart contains: " + initialItemsCount + " items");

        // STEP 4: Remove first item from cart
        cartPage.removeFirstItem();

        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("✓ Removed first item from cart");

        // STEP 5: Verify cart count updated to 1
        int updatedItemsCount = cartPage.getCartItemsCount();
        assertEquals(1, updatedItemsCount,
                "Cart should contain 1 item after removal");
        System.out.println("✓ Updated cart contains: " + updatedItemsCount + " item");

        // STEP 6: Navigate back to inventory and verify badge updated
        driver.navigate().to("https://www.saucedemo.com/inventory.html");

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        String badge = inventoryPage.getCartBadgeCount();
        assertEquals("1", badge,
                "Cart badge should show 1 after removing one item");
        System.out.println("✓ Cart badge updated to: " + badge);

        System.out.println("\n✅ Test 4 PASSED!");
    }
}
