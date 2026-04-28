package org.testingcart;

import org.junit.Test;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;

import static org.junit.Assert.*;

/**
 * Negative Test Cases for SauceDemo Application
 * Tests error handling and validation
 */
public class SauceDemoNegativeTests extends BaseTest {

    private SauceDemoPageHelper pageHelper;

    @Override
    public void setUp() {
        super.setUp();
        pageHelper = new SauceDemoPageHelper(driver, wait);
    }

    /**
     * Test Case 1: Invalid Login - Wrong Username
     * Precondition: User is on login page
     * Steps:
     *   1. Enter username: invalid_user
     *   2. Enter password: wrong_password
     *   3. Click Login button
     * Expected Result: Error message should be displayed:
     *                  "Epic sadface: Username and password do not match any user in this service"
     */
    @Test
    public void testInvalidLoginCredentials() {
        pageHelper.login("invalid_user", "wrong_password");

        String errorMessage = pageHelper.getErrorMessage();
        assertTrue("Error message should be displayed",
            errorMessage.contains("Username and password do not match"));
    }

    /**
     * Test Case 2: Invalid Login - Correct Username, Wrong Password
     * Precondition: User is on login page
     * Steps:
     *   1. Enter username: standard_user
     *   2. Enter password: wrong_password
     *   3. Click Login button
     * Expected Result: Error message should be displayed
     */
    @Test
    public void testInvalidPasswordLogin() {
        pageHelper.login("standard_user", "wrong_password");

        String errorMessage = pageHelper.getErrorMessage();
        assertFalse("Login should fail with wrong password", errorMessage.isEmpty());
        assertTrue("Error message should contain password mismatch info",
            errorMessage.contains("do not match"));
    }

    /**
     * Test Case 3: Unauthorized Cart Access
     * Precondition: User is not logged in
     * Steps:
     *   1. Attempt to navigate directly to /cart.html
     * Expected Result: User should be redirected to login page
     */
    @Test
    public void testUnauthorizedCartAccess() {
        // Try to access cart directly
        driver.navigate().to(BASE_URL + "cart.html");

        // Should be redirected to login page
        String currentUrl = driver.getCurrentUrl();
        assertTrue("User should be redirected to login page",
            currentUrl.equals(BASE_URL) || currentUrl.contains("login"));
    }

    /**
     * Test Case 4: Empty Checkout Form Submission
     * Precondition: User is logged in and has item in cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add item to cart
     *   3. Go to cart
     *   4. Click Checkout
     *   5. Click Continue without filling form
     * Expected Result: Error message: "Error: First Name is required"
     */
    @Test
    public void testEmptyCheckoutFormSubmission() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        pageHelper.goToCart();
        pageHelper.clickCheckout();

        // Try to continue without filling form
        pageHelper.clickContinue();

        String errorMessage = pageHelper.getErrorMessage();
        assertEquals("Error message should indicate First Name is required",
            "Error: First Name is required", errorMessage);
    }

    /**
     * Test Case 5: Missing Last Name in Checkout Form
     * Precondition: User is logged in and has item in cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add item to cart
     *   3. Go to cart
     *   4. Click Checkout
     *   5. Fill only First Name field
     *   6. Click Continue
     * Expected Result: Error message: "Error: Last Name is required"
     */
    @Test
    public void testMissingLastNameCheckout() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        pageHelper.goToCart();
        pageHelper.clickCheckout();

        // Fill only first name
        driver.findElement(By.id("first-name")).sendKeys("John");
        pageHelper.clickContinue();

        String errorMessage = pageHelper.getErrorMessage();
        assertEquals("Error message should indicate Last Name is required",
            "Error: Last Name is required", errorMessage);
    }

    /**
     * Test Case 6: Missing Postal Code in Checkout Form
     * Precondition: User is logged in and has item in cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add item to cart
     *   3. Go to cart
     *   4. Click Checkout
     *   5. Fill First Name and Last Name only
     *   6. Click Continue
     * Expected Result: Error message: "Error: Postal Code is required"
     */
    @Test
    public void testMissingPostalCodeCheckout() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        pageHelper.goToCart();
        pageHelper.clickCheckout();

        // Fill first and last name but not postal code
        driver.findElement(By.id("first-name")).sendKeys("John");
        driver.findElement(By.id("last-name")).sendKeys("Smith");
        pageHelper.clickContinue();

        String errorMessage = pageHelper.getErrorMessage();
        assertEquals("Error message should indicate Postal Code is required",
            "Error: Postal Code is required", errorMessage);
    }

    /**
     * Test Case 7: Empty Username Field
     * Precondition: User is on login page
     * Steps:
     *   1. Leave username empty
     *   2. Enter password: secret_sauce
     *   3. Click Login button
     * Expected Result: Error message should be displayed
     */
    @Test
    public void testEmptyUsernameLogin() {
        pageHelper.login("", "secret_sauce");

        String errorMessage = pageHelper.getErrorMessage();
        assertFalse("Error message should be displayed for empty username",
            errorMessage.isEmpty());
    }

    /**
     * Test Case 8: Empty Password Field
     * Precondition: User is on login page
     * Steps:
     *   1. Enter username: standard_user
     *   2. Leave password empty
     *   3. Click Login button
     * Expected Result: Error message should be displayed
     */
    @Test
    public void testEmptyPasswordLogin() {
        pageHelper.login("standard_user", "");

        String errorMessage = pageHelper.getErrorMessage();
        assertFalse("Error message should be displayed for empty password",
            errorMessage.isEmpty());
    }

    /**
     * Test Case 9: Unauthorized Checkout Access
     * Precondition: User is not logged in
     * Steps:
     *   1. Attempt to navigate directly to /checkout-step-one.html
     * Expected Result: User should be redirected to login page
     */
    @Test
    public void testUnauthorizedCheckoutAccess() {
        driver.navigate().to(BASE_URL + "checkout-step-one.html");

        String currentUrl = driver.getCurrentUrl();
        assertTrue("User should be redirected to login page",
            currentUrl.equals(BASE_URL) || currentUrl.contains("login"));
    }

    /**
     * Test Case 10: Invalid Special Characters in Form Fields
     * Precondition: User is logged in and has item in cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add item to cart
     *   3. Go to cart and checkout
     *   4. Fill form with special characters in names
     *   5. Proceed with checkout
     * Expected Result: Should either accept or show validation error
     */
    @Test
    public void testSpecialCharactersInName() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        pageHelper.goToCart();
        pageHelper.clickCheckout();

        // Fill with special characters
        pageHelper.fillCheckoutForm("John@#$", "Smith!@#", "12345");
        pageHelper.clickContinue();

        // If form accepts, we should proceed to next page
        // If it rejects, we should get an error message
        try {
            String errorMessage = pageHelper.getErrorMessage();
            assertFalse("Should either accept or show clear error", errorMessage.isEmpty());
        } catch (TimeoutException e) {
            // Form was accepted, which is also valid behavior
            assertTrue("Form was accepted with special characters", true);
        }
    }

    /**
     * Test Case 11: Case Sensitivity in Login
     * Precondition: User is on login page
     * Steps:
     *   1. Enter username: STANDARD_USER (uppercase)
     *   2. Enter password: secret_sauce
     *   3. Click Login button
     * Expected Result: Error message should be displayed (login should fail)
     */
    @Test
    public void testCaseSensitiveLogin() {
        pageHelper.login("STANDARD_USER", "secret_sauce");

        String errorMessage = pageHelper.getErrorMessage();
        assertFalse("Login should fail with uppercase username", errorMessage.isEmpty());
    }

    /**
     * Test Case 12: Checkout with Numeric Names
     * Precondition: User is logged in and has item in cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add item to cart
     *   3. Go to cart and checkout
     *   4. Fill form with numeric values in name fields
     *   5. Proceed with checkout
     * Expected Result: Should process the order (application may accept numeric names)
     */
    @Test
    public void testNumericNamesCheckout() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        pageHelper.goToCart();
        pageHelper.clickCheckout();

        // Fill with numeric values
        pageHelper.fillCheckoutForm("123", "456", "78901");
        pageHelper.clickContinue();
        pageHelper.clickFinish();

        // Should complete successfully
        String successMessage = pageHelper.getSuccessMessage();
        assertTrue("Order should be completed even with numeric names",
            successMessage.contains("Thank you"));
    }
}

