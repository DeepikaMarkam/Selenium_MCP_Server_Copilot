package org.testingcart;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Helper class for common page operations
 */
public class SauceDemoPageHelper {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators
    private static final By USERNAME_INPUT = By.id("user-name");
    private static final By PASSWORD_INPUT = By.id("password");
    private static final By LOGIN_BUTTON = By.id("login-button");
    private static final By ERROR_MESSAGE = By.xpath("//*[@data-test='error']");
    private static final By BACKPACK_ADD_TO_CART = By.id("add-to-cart-sauce-labs-backpack");
    private static final By SHOPPING_CART_LINK = By.className("shopping_cart_link");
    private static final By INVENTORY_ITEM_NAME = By.className("inventory_item_name");
    private static final By CHECKOUT_BUTTON = By.id("checkout");
    private static final By FIRST_NAME_INPUT = By.id("first-name");
    private static final By LAST_NAME_INPUT = By.id("last-name");
    private static final By POSTAL_CODE_INPUT = By.id("postal-code");
    private static final By CONTINUE_BUTTON = By.id("continue");
    private static final By FINISH_BUTTON = By.id("finish");
    private static final By SUCCESS_MESSAGE = By.className("complete-header");

    public SauceDemoPageHelper(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    /**
     * Login with provided credentials
     */
    public void login(String username, String password) {
        wait.until(ExpectedConditions.presenceOfElementLocated(USERNAME_INPUT));
        driver.findElement(USERNAME_INPUT).sendKeys(username);
        driver.findElement(PASSWORD_INPUT).sendKeys(password);
        driver.findElement(LOGIN_BUTTON).click();
    }

    /**
     * Get error message text
     */
    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(ERROR_MESSAGE));
            return driver.findElement(ERROR_MESSAGE).getText();
        } catch (TimeoutException e) {
            return "";
        }
    }

    /**
     * Add Sauce Labs Backpack to cart
     */
    public void addBackpackToCart() {
        wait.until(ExpectedConditions.presenceOfElementLocated(BACKPACK_ADD_TO_CART));
        driver.findElement(BACKPACK_ADD_TO_CART).click();
    }

    /**
     * Click on shopping cart
     */
    public void goToCart() {
        wait.until(ExpectedConditions.presenceOfElementLocated(SHOPPING_CART_LINK));
        driver.findElement(SHOPPING_CART_LINK).click();
    }

    /**
     * Get item name from cart
     */
    public String getCartItemName() {
        wait.until(ExpectedConditions.presenceOfElementLocated(INVENTORY_ITEM_NAME));
        return driver.findElement(INVENTORY_ITEM_NAME).getText();
    }

    /**
     * Click checkout button
     */
    public void clickCheckout() {
        wait.until(ExpectedConditions.presenceOfElementLocated(CHECKOUT_BUTTON));
        driver.findElement(CHECKOUT_BUTTON).click();
    }

    /**
     * Fill checkout form
     */
    public void fillCheckoutForm(String firstName, String lastName, String postalCode) {
        wait.until(ExpectedConditions.presenceOfElementLocated(FIRST_NAME_INPUT));
        driver.findElement(FIRST_NAME_INPUT).sendKeys(firstName);
        driver.findElement(LAST_NAME_INPUT).sendKeys(lastName);
        driver.findElement(POSTAL_CODE_INPUT).sendKeys(postalCode);
    }

    /**
     * Click continue button
     */
    public void clickContinue() {
        wait.until(ExpectedConditions.presenceOfElementLocated(CONTINUE_BUTTON));
        driver.findElement(CONTINUE_BUTTON).click();
    }

    /**
     * Click finish button
     */
    public void clickFinish() {
        wait.until(ExpectedConditions.presenceOfElementLocated(FINISH_BUTTON));
        driver.findElement(FINISH_BUTTON).click();
    }

    /**
     * Get success message
     */
    public String getSuccessMessage() {
        wait.until(ExpectedConditions.presenceOfElementLocated(SUCCESS_MESSAGE));
        return driver.findElement(SUCCESS_MESSAGE).getText();
    }

    /**
     * Clear input field
     */
    public void clearField(By locator) {
        WebElement element = driver.findElement(locator);
        element.clear();
    }
}

