package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.InventoryPage;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Case 1: Positive Login/Logout Scenario
 *
 * SCENARIO: Successful login with valid credentials → verify catalog → logout
 *
 * EXPECTED RESULT: User successfully logs in, sees product catalog, logs out,
 * and returns to login page
 */
public class LoginPositiveTest extends BaseTest {

    @Test
    @DisplayName("Test 1: Successful login, catalog verification, and logout")
    public void testSuccessfulLoginAndLogout() {
        // Initialize page objects
        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);

        // STEP 1: Navigate to login page
        loginPage.open();
        System.out.println("✓ Opened login page");

        // STEP 2: Login with valid credentials
        loginPage.login("standard_user", "secret_sauce");
        System.out.println("✓ Entered username and password, clicked Login");

        // STEP 3: Verify successful login - should be on inventory page
        assertTrue(inventoryPage.isOnInventoryPage(),
                "User should be redirected to inventory page after login");
        System.out.println("✓ Redirected to inventory page");

        // STEP 4: Verify catalog is loaded with products
        int itemsCount = inventoryPage.getInventoryItemsCount();
        assertTrue(itemsCount > 0,
                "Catalog should contain products. Found: " + itemsCount);
        System.out.println("✓ Catalog contains " + itemsCount + " products");

        // STEP 5: Click hamburger menu and logout
        inventoryPage.logout();
        System.out.println("✓ Clicked logout from menu");

        // STEP 6: Wait and verify returned to login page
        try {
            Thread.sleep(2000); // Give more time for redirect
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Verify we're on login page
        assertTrue(loginPage.isOnLoginPage(),
                "Should be on login page after logout");
        assertTrue(loginPage.isLoginButtonVisible(),
                "Login button should be visible after logout");
        System.out.println("✓ Returned to login page");

        System.out.println("\n✅ Test 1 PASSED!");
    }
}
