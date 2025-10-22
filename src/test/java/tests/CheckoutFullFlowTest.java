package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.CartPage;
import pages.CheckoutPage;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Case 5: Complete Purchase Checkout Flow
 *
 * SCENARIO: Full purchase process from login to order confirmation
 *
 * EXPECTED RESULT: Order completed successfully with confirmation message
 */
public class CheckoutFullFlowTest extends BaseTest {

    @Test
    @DisplayName("Test 5: Complete purchase checkout flow")
    public void testFullCheckoutFlow() {
        // Initialize page objects
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // STEP 1: Login to application
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        assertTrue(inventoryPage.isOnInventoryPage(),
                "Should successfully login");
        System.out.println("✓ Logged in successfully");

        // STEP 2: Add product to cart
        inventoryPage.addCheapestProductToCart();
        System.out.println("✓ Added product to cart");

        // Wait for cart update
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // STEP 3: Verify cart badge updated
        String badgeCount = inventoryPage.getCartBadgeCount();
        assertEquals("1", badgeCount,
                "Cart badge should show 1 after adding product");

        // STEP 4: Open cart
        inventoryPage.openCart();
        System.out.println("✓ Opened cart");

        // Wait for cart page to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Debug: Check URL and page content
        System.out.println("Current URL: " + driver.getCurrentUrl());

        // STEP 5: Verify item in cart and proceed to checkout
        int itemsCount = cartPage.getCartItemsCount();

        // If cart is showing 0, try to wait and refresh
        if (itemsCount == 0) {
            System.out.println("Cart showing 0 items, waiting and retrying...");
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            itemsCount = cartPage.getCartItemsCount();
        }

        assertEquals(1, itemsCount,
                "Cart should contain 1 item. Found: " + itemsCount);
        System.out.println("✓ Cart verified with " + itemsCount + " item");

        cartPage.proceedToCheckout();
        System.out.println("✓ Proceeded to checkout");

        // STEP 6: Fill in checkout information
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        checkoutPage.fillCheckoutInformation("Ivan", "Petrenko", "01001");
        System.out.println("✓ Filled checkout information");

        // STEP 7: Complete the order
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        checkoutPage.finishOrder();
        System.out.println("✓ Completed order");

        // STEP 8: Verify order success page
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        assertTrue(checkoutPage.isOnCheckoutCompletePage(),
                "Should be redirected to order complete page");

        // STEP 9: Verify confirmation message
        String completeMessage = checkoutPage.getOrderCompleteMessage();
        assertNotNull(completeMessage,
                "Order completion message should be present");
        assertTrue(completeMessage.contains("Thank you for your order"),
                "Message should confirm order success. Got: " + completeMessage);
        System.out.println("✓ Order confirmation message: " + completeMessage);

        System.out.println("\n✅ Test 5 PASSED!");
    }
}
