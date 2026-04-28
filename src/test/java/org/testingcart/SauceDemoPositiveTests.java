package org.testingcart;

import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Positive Test Cases for SauceDemo Application
 * Tests successful user workflows
 */
public class SauceDemoPositiveTests extends BaseTest {

    private SauceDemoPageHelper pageHelper;

    @Override
    public void setUp() {
        super.setUp();
        pageHelper = new SauceDemoPageHelper(driver, wait);
    }

    /**
     * Test Case 1: Successful Login
     * Precondition: User is on login page
     * Steps:
     *   1. Enter username: standard_user
     *   2. Enter password: secret_sauce
     *   3. Click Login button
     * Expected Result: User should be logged in and redirected to inventory page
     */
    @Test
    public void testSuccessfulLogin() {
        pageHelper.login("standard_user", "secret_sauce");
        // Verify we're on the inventory page by checking URL
        assertTrue("User should be logged in", driver.getCurrentUrl().contains("inventory"));
    }

    /**
     * Test Case 2: Add Item to Cart
     * Precondition: User is logged in
     * Steps:
     *   1. Login with valid credentials
     *   2. Click "Add to cart" button for Sauce Labs Backpack
     * Expected Result: Item should be added to cart
     */
    @Test
    public void testAddBackpackToCart() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        // Verify the cart badge appears
        assertTrue("Item should be added to cart",
            driver.findElement(org.openqa.selenium.By.className("shopping_cart_badge")).isDisplayed());
    }

    /**
     * Test Case 3: Verify Item in Cart
     * Precondition: User is logged in and item is added to cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add Sauce Labs Backpack to cart
     *   3. Click Shopping Cart link
     * Expected Result: Sauce Labs Backpack should be visible in cart
     */
    @Test
    public void testVerifyItemInCart() {
        pageHelper.login("standard_user", "secret_sauce");
        pageHelper.addBackpackToCart();
        pageHelper.goToCart();

        String cartItemName = pageHelper.getCartItemName();
        assertEquals("Item name should match", "Sauce Labs Backpack", cartItemName);
    }

    /**
     * Test Case 4: Complete Checkout Process
     * Precondition: User is logged in and has item in cart
     * Steps:
     *   1. Login with valid credentials
     *   2. Add Sauce Labs Backpack to cart
     *   3. Go to cart
     *   4. Click Checkout button
     *   5. Fill in checkout form: First Name, Last Name, Postal Code
     *   6. Click Continue button
     *   7. Click Finish button
     * Expected Result: Order should be completed and success message displayed
     */
    @Test
    public void testCompleteCheckoutProcess() {
        // Login
        pageHelper.login("standard_user", "secret_sauce");

        // Add item to cart
        pageHelper.addBackpackToCart();

        // Go to cart
        pageHelper.goToCart();

        // Checkout
        pageHelper.clickCheckout();

        // Fill checkout details
        pageHelper.fillCheckoutForm("John", "Smith", "75001");
        pageHelper.clickContinue();

        // Finish checkout
        pageHelper.clickFinish();

        // Verify success message
        String successMessage = pageHelper.getSuccessMessage();
        assertEquals("Success message should be displayed", "Thank you for your order!", successMessage);
    }

    /**
     * Test Case 5: End-to-End Purchase Workflow
     * Precondition: None
     * Steps:
     *   1. Navigate to login page
     *   2. Login with standard_user credentials
     *   3. Verify user is on inventory page
     *   4. Add Sauce Labs Backpack to cart
     *   5. Navigate to cart
     *   6. Verify item is in cart
     *   7. Proceed to checkout
     *   8. Fill in shipping details with random data
     *   9. Complete the purchase
     *   10. Verify order confirmation
     * Expected Result: Complete purchase should be successful with confirmation message
     */
    @Test
    public void testEndToEndPurchaseWorkflow() {
        // Step 1 & 2: Login
        pageHelper.login("standard_user", "secret_sauce");

        // Step 3: Verify login
        assertTrue("User should be on inventory page", driver.getCurrentUrl().contains("inventory"));

        // Step 4: Add item
        pageHelper.addBackpackToCart();

        // Step 5: Go to cart
        pageHelper.goToCart();

        // Step 6: Verify item in cart
        String cartItem = pageHelper.getCartItemName();
        assertEquals("Backpack should be in cart", "Sauce Labs Backpack", cartItem);

        // Step 7: Checkout
        pageHelper.clickCheckout();

        // Step 8 & 9: Fill form and complete
        pageHelper.fillCheckoutForm("TestUser", "Automation", "12345");
        pageHelper.clickContinue();
        pageHelper.clickFinish();

        // Step 10: Verify success
        String successMessage = pageHelper.getSuccessMessage();
        assertTrue("Success message should contain 'Thank you'",
            successMessage.contains("Thank you for your order"));
    }

    /**
     * Test Case 6: Multiple Items Checkout
     * Precondition: None
     * Steps:
     *   1. Login with valid credentials
     *   2. Add multiple items to cart
     *   3. Go to cart
     *   4. Proceed to checkout and complete order
     * Expected Result: Order with multiple items should be successful
     */
    @Test
    public void testMultipleItemsCheckout() {
        pageHelper.login("standard_user", "secret_sauce");

        // Add multiple items
        pageHelper.addBackpackToCart();
        pageHelper.addBackpackToCart(); // Adding the same item again

        pageHelper.goToCart();
        pageHelper.clickCheckout();
        pageHelper.fillCheckoutForm("TestUser", "MultiItem", "99999");
        pageHelper.clickContinue();
        pageHelper.clickFinish();

        String successMessage = pageHelper.getSuccessMessage();
        assertEquals("Success message should be displayed", "Thank you for your order!", successMessage);
    }
}

