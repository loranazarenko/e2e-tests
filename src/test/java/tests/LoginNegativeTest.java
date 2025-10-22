package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Case 2: Negative Login Scenario
 *
 * SCENARIO: Attempt to login with locked-out user account
 *
 * EXPECTED RESULT: Error message displayed, remains on login page
 */
public class LoginNegativeTest extends BaseTest {

    @Test
    @DisplayName("Test 2: Login with locked-out user displays error")
    public void testLockedOutUserLogin() {
        LoginPage loginPage = new LoginPage(driver);

        // STEP 1: Navigate to login page
        loginPage.open();
        System.out.println("✓ Opened login page");

        // STEP 2: Attempt login with locked-out user
        loginPage.login("locked_out_user", "secret_sauce");
        System.out.println("✓ Entered locked-out user credentials and clicked Login");

        // STEP 3: Verify error message appears
        String errorMessage = loginPage.getErrorMessage();
        assertNotNull(errorMessage,
                "Error message should be displayed");
        assertTrue(errorMessage.contains("Epic sadface: Sorry, this user has been locked out"),
                "Error message should indicate user is locked out. Got: " + errorMessage);
        System.out.println("✓ Error message displayed: " + errorMessage);

        // STEP 4: Verify still on login page (redirect did not occur)
        assertTrue(loginPage.isOnLoginPage(),
                "Should remain on login page after failed login");
        assertTrue(loginPage.isLoginButtonVisible(),
                "Login button should be visible");
        System.out.println("✓ Remained on login page");

        System.out.println("\n✅ Test 2 PASSED!");
    }
}
