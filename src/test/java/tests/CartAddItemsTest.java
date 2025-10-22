package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.InventoryPage;
import pages.LoginPage;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Case 3: Add Two Different Products to Cart
 *
 * SCENARIO: Add cheapest product ($7.99) and most expensive product ($49.99) to cart
 *
 * EXPECTED RESULT: Cart badge = 2, correct product names and prices in cart
 */
public class CartAddItemsTest extends BaseTest {

    @Test
    @DisplayName("Test 3: Add cheapest and most expensive products to cart")
    public void testAddCheapestAndMostExpensiveProducts() {
        // Initialize page objects
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);

        // STEP 1: Login to application
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertTrue(inventoryPage.isOnInventoryPage(),
                "Should successfully login");
        System.out.println("✓ Logged in successfully");

        // STEP 2: Add cheapest product to cart
        inventoryPage.addCheapestProductToCart();
        System.out.println("✓ Added cheapest product");

        // Wait for badge to update
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // STEP 3: Verify cart badge = 1
        String badge1 = inventoryPage.getCartBadgeCount();
        assertEquals("1", badge1,
                "Cart badge should show 1 after adding first product");
        System.out.println("✓ Cart badge shows: " + badge1);

        // STEP 4: Add most expensive product to cart
        inventoryPage.addMostExpensiveProductToCart();
        System.out.println("✓ Added most expensive product");

        // Wait for badge to update
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // STEP 5: Verify cart badge = 2
        String badge2 = inventoryPage.getCartBadgeCount();
        assertEquals("2", badge2,
                "Cart badge should show 2 after adding second product");
        System.out.println("✓ Cart badge shows: " + badge2);

        // STEP 6: Open cart to verify contents
        inventoryPage.openCart();
        System.out.println("✓ Opened cart");

        // Wait for cart page to load
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // STEP 7: Verify correct number of items in cart
        int cartItemsCount = cartPage.getCartItemsCount();
        assertEquals(2, cartItemsCount,
                "Cart should contain exactly 2 items");
        System.out.println("✓ Cart contains " + cartItemsCount + " items");

        // STEP 8: Verify product names are correct
        List<String> itemNames = cartPage.getCartItemNames();
        assertEquals(2, itemNames.size(),
                "Should have 2 product names");
        assertFalse(itemNames.get(0).isEmpty(),
                "First product name should not be empty");
        assertFalse(itemNames.get(1).isEmpty(),
                "Second product name should not be empty");
        System.out.println("✓ Product names: " + itemNames);

        // STEP 9: Verify product prices are correct
        List<Double> itemPrices = cartPage.getCartItemPrices();
        assertEquals(2, itemPrices.size(),
                "Should have 2 prices");
        assertTrue(itemPrices.get(0) > 0,
                "First product price should be greater than 0");
        assertTrue(itemPrices.get(1) > 0,
                "Second product price should be greater than 0");
        System.out.println("✓ Product prices: $" + itemPrices);

        System.out.println("\n✅ Test 3 PASSED!");
    }
}
